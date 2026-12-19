package com.example.dealership_api;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class DealershipApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(DealershipApiApplication.class, args);
	}

	/* @Bean
    CommandLineRunner verifyDatabase(JdbcTemplate jdbcTemplate) {
		return args -> {
			String database = jdbcTemplate.queryForObject(
					"SELECT DATABASE()", String.class);

			System.out.println("Connected database: " + database);
		};
	}*/
}
