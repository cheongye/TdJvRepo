package com.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
public class cryptoApp {

    public static void main(String[] args) {
    	System.out.println("Running cryptoApp...");
    	SpringApplication.run(cryptoApp.class, args);
    } 
}

