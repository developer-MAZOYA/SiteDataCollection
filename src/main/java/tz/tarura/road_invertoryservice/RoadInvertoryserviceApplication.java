package tz.tarura.road_invertoryservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class RoadInvertoryserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(RoadInvertoryserviceApplication.class, args);
	}

}
