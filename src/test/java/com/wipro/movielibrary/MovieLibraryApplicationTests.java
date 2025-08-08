package com.wipro.movielibrary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.wipro.movielibrary.controller.MovieController;



@SpringBootTest
class MovieLibraryApplicationTests {

		@Autowired
	private MovieController movie;

	@Test
	void contextLoads() {
	}

	@Test
	void greetingShouldReturnDefaultMessage() throws Exception {
		assertEquals("Hello World",movie.homePage());
	}

}
