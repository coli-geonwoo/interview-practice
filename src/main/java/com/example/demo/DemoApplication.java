package com.example.demo;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.ResourceLoader;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@RestController
	public static class ServerController {

		private final ObjectMapper objectMapper = new ObjectMapper();

		@GetMapping("/data")
		public List<Map<String, Object>> data() throws IOException {
			ResourceLoader resourceLoader = new DefaultResourceLoader();
			List<Map<String, Object>> initialData = objectMapper.readValue(
					resourceLoader.getResource("classpath:reservation.json").getInputStream(),
					new TypeReference<>() {
					}
			);
			System.out.println(initialData);
			return initialData;
		}
	}
}
