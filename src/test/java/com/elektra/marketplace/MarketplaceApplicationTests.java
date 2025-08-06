package com.elektra.marketplace;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
class MarketplaceApplicationTests {

	@Test
	void contextLoads() {
		assertTrue(true, "El contexto de Spring se cargó correctamente");
	}

}
