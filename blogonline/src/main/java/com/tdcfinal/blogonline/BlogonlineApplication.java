package com.tdcfinal.blogonline;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BlogonlineApplication {

	public static void main(String[] args) {
		System.out.println("SS_PASSWORD = " + System.getenv("SS_PASSWORD"));
		SpringApplication.run(BlogonlineApplication.class, args);
	}

}
