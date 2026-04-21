package com.btvn.ex1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BtvnSs12Ex1Application {

    public static void main(String[] args) {
        SpringApplication.run(BtvnSs12Ex1Application.class, args);

        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }

}
