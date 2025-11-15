package com.look.ethnic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.look.ethnic.configuration.ScheduleConfiguration;

@SpringBootApplication
@ComponentScan(basePackages = "com.look.ethnic")
@ConfigurationProperties(prefix = "com.look.ethnic")
@Import({ ScheduleConfiguration.class })
@EnableScheduling
public class LookEthnicCronServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(LookEthnicCronServiceApplication.class, args);
	}

}
