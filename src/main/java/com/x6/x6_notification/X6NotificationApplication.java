package com.x6.x6_notification;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRabbit
public class X6NotificationApplication {

	public static void main(String[] args) {
		SpringApplication.run(X6NotificationApplication.class, args);
	}

}
