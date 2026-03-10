package com.ajaramillo.systemdomain;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ajaramillo.systemdomain.persistance.TicketRepository;

@SpringBootApplication
@RestController
public class SystemdomainApplication {

	@Autowired
	TicketRepository tr;

	public static void main(String[] args) {
		System.out.println("ENV VAR DB_HOST:" + System.getenv("DB_HOST").toString());
		SpringApplication.run(SystemdomainApplication.class, args);
	}

	@GetMapping("/hello")
	public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
		String result = String.format("Hello %s!", name);
		return result;
	}

}
