package com.aws.pr.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = { "com.aws.pr" })
public class AwsSdkApplication {
	public static void main(String [] args) {
		try {
			SpringApplication.run(AwsSdkApplication.class, args);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
