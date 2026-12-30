package com.example.CRUDSpringBootDemo;

import com.example.CRUDSpringBootDemo.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:crud-test;DB_CLOSE_DELAY=-1")
@AutoConfigureMockMvc
@WithMockUser
class CrudSpringBootDemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private UserRepository userRepository;

	@BeforeEach
	void clearUsers() {
		userRepository.deleteAll();
	}

	@Test
	void contextLoads() {
	}

	@Test
	void supportsUserCrudAndSoftDelete() throws Exception {
		MvcResult createResult = mockMvc.perform(post("/api/users")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"firstName":"Ada","lastName":"Lovelace","email":"ada@example.com"}
						"""))
				.andExpect(status().isCreated())
				.andReturn();

		JsonNode created = objectMapper.readTree(createResult.getResponse().getContentAsString());
		UUID id = UUID.fromString(created.get("id").asText());

		mockMvc.perform(get("/api/users/{id}", id))
				.andExpect(status().isOk());

		mockMvc.perform(put("/api/users/{id}", id)
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"firstName":"Ada","lastName":"Byron","email":"ada@example.com"}
						"""))
				.andExpect(status().isOk());

		mockMvc.perform(delete("/api/users/{id}", id))
				.andExpect(status().isNoContent());

		mockMvc.perform(get("/api/users/{id}", id))
				.andExpect(status().isNotFound());
	}

	@Test
	void validatesEmailAndPreservesClientErrorStatus() throws Exception {
		mockMvc.perform(post("/api/users")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"firstName":"Ada","lastName":"Lovelace","email":"not-an-email"}
						"""))
				.andExpect(status().isBadRequest());

		mockMvc.perform(get("/api/users/{id}", UUID.randomUUID()))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithAnonymousUser
	void rejectsUnauthenticatedRequests() throws Exception {
		mockMvc.perform(get("/api/users"))
				.andExpect(status().isUnauthorized());
	}

}
