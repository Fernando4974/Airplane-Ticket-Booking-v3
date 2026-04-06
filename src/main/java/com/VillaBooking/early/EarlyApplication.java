package com.VillaBooking.early;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class EarlyApplication {
	private static final Logger logger = LoggerFactory.getLogger(EarlyApplication.class);



	public static void main(String[] args) {

		SpringApplication.run(EarlyApplication.class, args);


	}

}
