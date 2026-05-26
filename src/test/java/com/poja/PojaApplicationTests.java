package com.poja;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.poja.service.AddService;

@SpringBootTest
class PojaApplicationTests {
	AddService addService = new AddService();

	@Test
	void add () {
		assertEquals(4, addService.add(1, 3));
	}

}
