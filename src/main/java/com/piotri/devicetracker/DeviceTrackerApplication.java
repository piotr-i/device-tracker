package com.piotri.devicetracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class DeviceTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DeviceTrackerApplication.class, args);
	}

}
