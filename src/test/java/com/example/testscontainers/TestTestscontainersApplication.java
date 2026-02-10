package com.example.testscontainers;

import org.springframework.boot.SpringApplication;

public class TestTestscontainersApplication {

	public static void main(String[] args) {
		SpringApplication.from(TestscontainersApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
