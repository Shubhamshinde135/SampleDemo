package com.sample.demo;

import org.apache.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class DemoApplication {
	
	private static final Logger LOGGER = Logger.getLogger(DemoApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
	
    @GetMapping("/")
    public String message() {
    	LOGGER.debug(" Get Method Successfully Invoked : ");
        return "<h1>Welcome to the world Internet</h1>";
    }
	

}
