package com.tecsup.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
		"spring.datasource.url=jdbc:h2:mem:testdb;MODE=MySQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=false",
		"spring.datasource.username=sa",
		"spring.datasource.password=sa",
		"spring.datasource.driver-class-name=org.h2.Driver"
})
public class PetClinicApplicationTests {

	@Test
	public void contextLoads() {
	}

}
