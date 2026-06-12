package com.free996;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * free996 服务启动类
 */
@SpringBootApplication
@MapperScan("com.free996.infrastructure.persistence.mapper")
public class Free996ServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(Free996ServiceApplication.class, args);
    }
}
