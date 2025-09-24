package com.edureka.dev_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


@SpringBootApplication
@RestController
public class DevProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(DevProjectApplication.class, args);
	}
	@GetMapping("/")
    public String hello() {
		return "<h1>Welcome to Edureka DEVOPS course </h1 ";
	}
	@GetMapping("/about")
    public String aboutUS() {
		return "<h1> This is MY COMPANY INTRODUCTION </h1>";
	}
}