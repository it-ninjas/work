package ch.sbb.tafy.quote.v3;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(Quote.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(QuoteService.class)
class QuoteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private QuoteService quoteCachingService;

    @Test
    void getAllQuotes_returnsList() throws Exception {
        // ensure known state
        // controller constructor already caches Alice and Bob, but make sure
        quoteCachingService.cacheQuote("Alice");
        quoteCachingService.cacheQuote("Bob");

        mockMvc.perform(get("/v3/quote").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].quote").value("Alice"))
                .andExpect(jsonPath("$[1].quote").value("Bob"));
    }

    @Test
    void getQuote_byName_found() throws Exception {
        quoteCachingService.cacheQuote("Alice");
        Optional<QuoteDTO> a = quoteCachingService.findQuote("Alice");
        // sanity
        assertTrue(a.isPresent());

        mockMvc.perform(get("/v3/quote/Alice").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quote").value("Alice"));
    }

    @Test
    void getQuote_byName_notFound() throws Exception {
        // choose a name not present
        quoteCachingService.deleteCachedName("Charlie");
        Optional<QuoteDTO> maybe = quoteCachingService.findQuote("Charlie");
        assertFalse(maybe.isPresent());

        mockMvc.perform(get("/v3/quote/Charlie").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void getQuote_queryParam_found() throws Exception {
        quoteCachingService.cacheQuote("Alice");

        mockMvc.perform(get("/v3/quote/query").param("name", "Alice").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quote").value("Alice"));
    }

    @Test
    void createQuote_success() throws Exception {
        QuoteDTO request = new QuoteDTO("Charlie");
        // ensure not present
        quoteCachingService.deleteCachedName("Charlie");

        mockMvc.perform(post("/v3/quote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quote").value("Charlie"));

        // verify service state
        assertTrue(quoteCachingService.findQuote("Charlie").isPresent());
    }

    @Test
    void createQuote_alreadyExists_badRequest() throws Exception {
        QuoteDTO request = new QuoteDTO("Alice");
        quoteCachingService.cacheQuote("Alice");

        mockMvc.perform(post("/v3/quote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateQuote_success() throws Exception {
        QuoteDTO request = new QuoteDTO("Alice");
        quoteCachingService.cacheQuote("Alice");
        QuoteDTO before = quoteCachingService.findQuote("Alice").get();

        mockMvc.perform(put("/v3/quote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quote").value("Alice"));

        QuoteDTO after = quoteCachingService.findQuote("Alice").get();
        // lastModified should be updated (after >= before)
        assertTrue(!after.getLastModified().isBefore(before.getLastModified()));
    }

    @Test
    void updateQuote_notFound() throws Exception {
        QuoteDTO request = new QuoteDTO("Daniel");
        quoteCachingService.deleteCachedName("Daniel");

        mockMvc.perform(put("/v3/quote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteQuote_success() throws Exception {
        quoteCachingService.cacheQuote("Bob");

        mockMvc.perform(delete("/v3/quote/Bob"))
                .andExpect(status().isNoContent());

        assertFalse(quoteCachingService.findQuote("Bob").isPresent());
    }

    @Test
    void deleteQuote_notFound() throws Exception {
        quoteCachingService.deleteCachedName("Nobody");

        mockMvc.perform(delete("/v3/quote/Nobody"))
                .andExpect(status().isNotFound());
    }
}
