package com.chen;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.chen.dao")
public class VrSpingBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(VrSpingBootApplication.class, args);
    }

}
