package com.sean.erpsystem.java_erpsystem;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.session.SessionAutoConfiguration;


@SpringBootApplication(exclude = SessionAutoConfiguration.class)
@OpenAPIDefinition(info = @Info(title = "Rwanda ERP System API", version = "1.0", description = "API documentation for the Rwanda ERP System"))
public class JavaErpsystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavaErpsystemApplication.class, args);
	}

}
