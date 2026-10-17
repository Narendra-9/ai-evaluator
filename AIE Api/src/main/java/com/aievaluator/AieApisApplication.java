package com.aievaluator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AieApisApplication {
	
	private static final Logger logger = LogManager.getLogger(AieApisApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(AieApisApplication.class, args);
		logger.info("******************************************************************************************");
		logger.info("******************************* AIE STARTED SUCCESSFULLY *********************************");
		logger.info("******************************************************************************************");
	}

}
