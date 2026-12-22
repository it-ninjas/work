package ch.sbb.tafy.quote.v8;

import ch.sbb.tafy.quote.v8.controller.Profile;
import ch.sbb.tafy.quote.v8.service.ProfileDTO;
import ch.sbb.tafy.quote.v8.service.ProfileService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(Profile.class)
@AutoConfigureMockMvc
@Import(ProfileControllerIntegrationTest.SecurityTestConfig.class)
class ProfileControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ProfileService profileService;

    @TestConfiguration
    static class SecurityTestConfig {
        @Bean
        UserDetailsService userDetailsService() {
            return new InMemoryUserDetailsManager(
                    User.withUsername("admin").password("{noop}admin-password").roles("ADMIN").build(),
                    User.withUsername("user").password("{noop}user-password").roles("USER").build(),
                    User.withUsername("creator").password("{noop}creator-password").roles("USER").build()
            );
        }
    }

    @Test
    void getAllProfiles_unauthenticated_returnsUnauthorized() throws Exception {
        mockMvc.perform(get("/v8/profile"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void getAllProfiles_userRole_returnsOkWithCurrentRoleExpression() throws Exception {
        when(profileService.getAllProfiles()).thenReturn(List.of());

        mockMvc.perform(get("/v8/profile")
                        .with(httpBasic("user", "user-password")))
                .andExpect(status().isOk());
    }

    @Test
    void getAllProfiles_adminRole_returnsOk() throws Exception {
        when(profileService.getAllProfiles()).thenReturn(List.of(new ProfileDTO(1L, "alice@example.com")));

        mockMvc.perform(get("/v8/profile")
                        .with(httpBasic("admin", "admin-password")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].email").value("alice@example.com"));
    }

    @Test
    void createProfile_anonymous_returnsForbidden() throws Exception {
        ProfileDTO request = new ProfileDTO();
        request.setEmail("new@example.com");

        mockMvc.perform(post("/v8/profile")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void getProfileById_adminRole_andFound_returnsOk() throws Exception {
        when(profileService.getProfileById(1L)).thenReturn(Optional.of(new ProfileDTO(1L, "alice@example.com")));

        mockMvc.perform(get("/v8/profile/1")
                        .with(httpBasic("admin", "admin-password")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.email").value("alice@example.com"));
    }

    @Test
    void getProfileById_adminRole_andMissing_returnsNotFound() throws Exception {
        when(profileService.getProfileById(anyLong())).thenReturn(Optional.empty());

        mockMvc.perform(get("/v8/profile/999")
                        .with(httpBasic("admin", "admin-password")))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateProfile_userRole_returnsOk() throws Exception {
        ProfileDTO request = new ProfileDTO();
        request.setEmail("updated@example.com");

        when(profileService.updateProfile(1L, "updated@example.com"))
                .thenReturn(new ProfileDTO(1L, "updated@example.com"));

        mockMvc.perform(put("/v8/profile/1")
                        .with(httpBasic("user", "user-password"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.email").value("updated@example.com"));
    }

    @Test
    void deleteProfile_userRole_returnsNoContent() throws Exception {
        mockMvc.perform(delete("/v8/profile/1")
                        .with(httpBasic("user", "user-password"))
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteProfile_adminRole_returnsNoContent() throws Exception {
        doNothing().when(profileService).deleteProfile(1L);

        mockMvc.perform(delete("/v8/profile/1")
                        .with(httpBasic("admin", "admin-password"))
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }
}
