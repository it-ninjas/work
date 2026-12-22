package ch.sbb.tafy.quote.v4;

import ch.sbb.tafy.quote.v4.controller.Quote;
import ch.sbb.tafy.quote.v4.persistence.QuoteEntity;
import ch.sbb.tafy.quote.v4.persistence.QuoteRepository;
import ch.sbb.tafy.quote.v4.service.QuoteService;
import ch.sbb.tafy.quote.v4.service.QuoteDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyIterable;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.when;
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

    @MockitoBean
    private QuoteRepository repository;

    private List<QuoteEntity> store;

    @BeforeEach
    void setUp() {
        store = new ArrayList<>();

        when(repository.findAll()).thenAnswer(invocation -> new ArrayList<>(store));
        when(repository.save(any(QuoteEntity.class))).thenAnswer(invocation -> {
            QuoteEntity entity = invocation.getArgument(0);
            store.removeIf(existing -> Objects.equals(existing.getQuote(), entity.getQuote()));
            store.add(entity);
            return entity;
        });
        doAnswer(invocation -> {
            Iterable<QuoteEntity> toDelete = invocation.getArgument(0);
            for (QuoteEntity entity : toDelete) {
                store.remove(entity);
            }
            return null;
        }).when(repository).deleteAll(anyIterable());
    }

    @Test
    void getAllQuotes_returnsList() throws Exception {
        store.add(newEntity("Alice"));
        store.add(newEntity("Bob"));

        mockMvc.perform(get("/v4/quote").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].quote").value("Alice"))
                .andExpect(jsonPath("$[1].quote").value("Bob"))
                .andExpect(jsonPath("$[0].lastModified").exists());
    }

    @Test
    void getQuote_byPathVariable_found() throws Exception {
        store.add(newEntity("Alice"));

        mockMvc.perform(get("/v4/quote/Alice").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quote").value("Alice"));
    }

    @Test
    void getQuote_byPathVariable_notFound() throws Exception {
        mockMvc.perform(get("/v4/quote/Charlie").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void getQuote_byQueryParam_found() throws Exception {
        store.add(newEntity("Alice"));

        mockMvc.perform(get("/v4/quote/query").param("quote", "Alice").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quote").value("Alice"));
    }

    @Test
    void createQuote_success() throws Exception {
        QuoteDTO request = new QuoteDTO("Charlie");

        mockMvc.perform(post("/v4/quote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quote").value("Charlie"));
    }

    @Test
    void createQuote_alreadyExists_badRequest() throws Exception {
        store.add(newEntity("Alice"));
        QuoteDTO request = new QuoteDTO("Alice");

        mockMvc.perform(post("/v4/quote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateQuote_success() throws Exception {
        store.add(newEntity("Alice"));
        QuoteDTO request = new QuoteDTO("Alice");

        mockMvc.perform(put("/v4/quote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quote").value("Alice"));
    }

    @Test
    void updateQuote_notFound() throws Exception {
        QuoteDTO request = new QuoteDTO("Daniel");

        mockMvc.perform(put("/v4/quote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteQuote_success() throws Exception {
        store.add(newEntity("Bob"));

        mockMvc.perform(delete("/v4/quote/Bob"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteQuote_notFound() throws Exception {
        mockMvc.perform(delete("/v4/quote/Nobody"))
                .andExpect(status().isNotFound());
    }

    private QuoteEntity newEntity(String quote) {
        QuoteEntity entity = new QuoteEntity();
        entity.setQuote(quote);
        entity.setLastModified(LocalDateTime.now().minusMinutes(1));
        return entity;
    }
}


