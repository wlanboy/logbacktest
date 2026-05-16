package com.wlanboy.logbacktester;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.shell.interactive.enabled=false")
class LogbacktesterApplicationTests {

	@Test
	void contextLoads() {
	}

}
