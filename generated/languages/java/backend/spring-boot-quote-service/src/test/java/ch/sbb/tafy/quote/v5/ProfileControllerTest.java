package ch.sbb.tafy.quote.v5;

import ch.sbb.tafy.quote.v5.controller.Profile;
import ch.sbb.tafy.quote.v5.persistence.ProfileEntity;
import ch.sbb.tafy.quote.v5.persistence.ProfileRepository;
import ch.sbb.tafy.quote.v5.service.ProfileDTO;
import ch.sbb.tafy.quote.v5.service.ProfileService;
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

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(Profile.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(ProfileService.class)
class ProfileControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ProfileRepository repository;

    private List<ProfileEntity> store;
    private Long idCounter;

    @BeforeEach
    void setUp() {
        store = new ArrayList<>();
        idCounter = 1L;

        // Mock findAll
        when(repository.findAll()).thenAnswer(invocation -> new ArrayList<>(store));

        // Mock save
        when(repository.save(any(ProfileEntity.class))).thenAnswer(invocation -> {
            ProfileEntity entity = invocation.getArgument(0);
            if (entity.getId() == null) {
                // Use reflection to set the ID since setId doesn't exist
                try {
                    var field = ProfileEntity.class.getDeclaredField("id");
                    field.setAccessible(true);
                    field.set(entity, idCounter++);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
            store.removeIf(existing -> existing.getId().equals(entity.getId()));
            store.add(entity);
            return entity;
        });

        // Mock findById
        when(repository.findById(any(Long.class))).thenAnswer(invocation -> {
            Long id = invocation.getArgument(0);
            return store.stream()
                    .filter(entity -> entity.getId().equals(id))
                    .findFirst();
        });

        // Mock findByEmail
        when(repository.findByEmail(anyString())).thenAnswer(invocation -> {
            String email = invocation.getArgument(0);
            return store.stream()
                    .filter(entity -> entity.getEmail().equals(email))
                    .findFirst();
        });

        // Mock delete
        doAnswer(invocation -> {
            ProfileEntity entity = invocation.getArgument(0);
            store.remove(entity);
            return null;
        }).when(repository).delete(any(ProfileEntity.class));
    }

    @Test
    void getAllProfiles_returnsList() throws Exception {
        store.add(newEntity("alice@example.com"));
        store.add(newEntity("bob@example.com"));

        mockMvc.perform(get("/v5/profile").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("alice@example.com"))
                .andExpect(jsonPath("$[1].email").value("bob@example.com"))
                .andExpect(jsonPath("$[0].quotes").isArray());
    }

    @Test
    void getAllProfiles_emptyList() throws Exception {
        mockMvc.perform(get("/v5/profile").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void getProfileById_found() throws Exception {
        ProfileEntity profile = newEntity("alice@example.com");
        // Set ID using reflection since setId doesn't exist
        setIdViaReflection(profile, 1L);
        store.add(profile);

        mockMvc.perform(get("/v5/profile/1").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("alice@example.com"))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getProfileById_notFound() throws Exception {
        mockMvc.perform(get("/v5/profile/999").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void getProfileByEmail_found() throws Exception {
        store.add(newEntity("alice@example.com"));

        mockMvc.perform(get("/v5/profile/email/alice@example.com").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("alice@example.com"));
    }

    @Test
    void getProfileByEmail_notFound() throws Exception {
        mockMvc.perform(get("/v5/profile/email/nobody@example.com").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void createProfile_success() throws Exception {
        ProfileDTO request = new ProfileDTO();
        request.setEmail("charlie@example.com");

        mockMvc.perform(post("/v5/profile")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("charlie@example.com"))
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void createProfile_emailAlreadyExists_badRequest() throws Exception {
        store.add(newEntity("alice@example.com"));

        ProfileDTO request = new ProfileDTO();
        request.setEmail("alice@example.com");

        mockMvc.perform(post("/v5/profile")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateProfile_success() throws Exception {
        ProfileEntity profile = newEntity("alice@example.com");
        setIdViaReflection(profile, 1L);
        store.add(profile);

        ProfileDTO request = new ProfileDTO();
        request.setEmail("alice_updated@example.com");

        mockMvc.perform(put("/v5/profile/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("alice_updated@example.com"))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void updateProfile_notFound() throws Exception {
        ProfileDTO request = new ProfileDTO();
        request.setEmail("nobody@example.com");

        mockMvc.perform(put("/v5/profile/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateProfile_emailAlreadyExists_badRequest() throws Exception {
        ProfileEntity profile1 = newEntity("alice@example.com");
        setIdViaReflection(profile1, 1L);
        ProfileEntity profile2 = newEntity("bob@example.com");
        setIdViaReflection(profile2, 2L);
        store.add(profile1);
        store.add(profile2);

        ProfileDTO request = new ProfileDTO();
        request.setEmail("bob@example.com");

        mockMvc.perform(put("/v5/profile/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteProfile_success() throws Exception {
        ProfileEntity profile = newEntity("alice@example.com");
        setIdViaReflection(profile, 1L);
        store.add(profile);

        mockMvc.perform(delete("/v5/profile/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteProfile_notFound() throws Exception {
        mockMvc.perform(delete("/v5/profile/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteProfileByEmail_success() throws Exception {
        store.add(newEntity("bob@example.com"));

        mockMvc.perform(delete("/v5/profile/email/bob@example.com"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteProfileByEmail_notFound() throws Exception {
        mockMvc.perform(delete("/v5/profile/email/nobody@example.com"))
                .andExpect(status().isNotFound());
    }

    private ProfileEntity newEntity(String email) {
        return new ProfileEntity(email);
    }

    private void setIdViaReflection(ProfileEntity entity, Long id) {
        try {
            var field = ProfileEntity.class.getDeclaredField("id");
            field.setAccessible(true);
            field.set(entity, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}








