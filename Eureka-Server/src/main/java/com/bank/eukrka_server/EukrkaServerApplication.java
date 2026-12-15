package com.bank.eukrka_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EukrkaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EukrkaServerApplication.class, args);
    }

}