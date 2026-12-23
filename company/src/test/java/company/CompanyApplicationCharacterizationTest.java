package company;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import org.junit.Test;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import static org.assertj.core.api.Assertions.assertThat;

public class CompanyApplicationCharacterizationTest {

	@Test
	public void annotations() {
		assertThat(CompanyApplication.class.isAnnotationPresent(SpringBootApplication.class)).isTrue();
		assertThat(CompanyApplication.class.isAnnotationPresent(EnableDiscoveryClient.class)).isTrue();
	}

	@Test
	public void mainSignature() throws Exception {
		Method m = CompanyApplication.class.getMethod("main", String[].class);
		assertThat(Modifier.isStatic(m.getModifiers())).isTrue();
		assertThat(m.getReturnType()).isEqualTo(void.class);
	}

	@Test
	public void canBeInstantiated() {
		assertThat(new CompanyApplication()).isNotNull();
	}
}
