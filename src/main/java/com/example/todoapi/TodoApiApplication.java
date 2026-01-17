package com.example.todoapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TodoApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TodoApiApplication.class, args);
        System.out.println("========================================");
        System.out.println("Todo API 서버가 시작되었습니다!");
        System.out.println("API 주소: http://localhost:8080");
        System.out.println("H2 콘솔: http://localhost:8080/h2-console");
        System.out.println("========================================");
    }
}
