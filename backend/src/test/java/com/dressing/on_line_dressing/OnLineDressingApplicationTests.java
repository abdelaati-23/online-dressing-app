package com.dressing.on_line_dressing;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class OnLineDressingApplicationTests {

	@Test
	void contextLoads() {
	}

}
