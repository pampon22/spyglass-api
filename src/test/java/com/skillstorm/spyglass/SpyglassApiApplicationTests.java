package com.skillstorm.spyglass;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
	"spring.datasource.url=jdbc:h2:mem:spyglass_test;MODE=MySQL;DB_CLOSE_DELAY=-1",
	"spring.datasource.username=sa",
	"spring.datasource.password=",
	"spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureMockMvc
class SpyglassApiApplicationTests {

	@Autowired
	private MockMvc mvc;

	@Test
	void existingUiPathsAreAvailable() throws Exception {
		mvc.perform(get("/goal")).andExpect(status().isOk());
		mvc.perform(get("/goal/")).andExpect(status().isOk());
	}

}
