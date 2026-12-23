package company;

import org.junit.Test;
import org.junit.runner.RunWith;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@WebMvcTest(controllers = CompanyController.class)
@Import(SecurityConfiguration.class)
@ActiveProfiles("development")
public class SecurityConfigurationCharacterizationTest {

	@Autowired
	private MockMvc mvc;

	@Test
	public void metadata() {
		assertThat(SecurityConfiguration.class.isAnnotationPresent(Configuration.class)).isTrue();
		assertThat(SecurityConfiguration.class.getAnnotation(Profile.class).value()).containsExactly("development");
		assertThat(WebSecurityConfigurerAdapter.class).isAssignableFrom(SecurityConfiguration.class);
	}

	@Test
	public void anonymousGetIsPermitted() throws Exception {
		this.mvc.perform(get("/available")).andExpect(status().isOk());
	}

	@Test
	public void anonymousPostWithoutCsrfIsNotRejectedAsForbiddenOrUnauthorized() throws Exception {
		int s = this.mvc.perform(post("/available")).andReturn().getResponse().getStatus();
		assertThat(s).isNotIn(401, 403);
	}
}
