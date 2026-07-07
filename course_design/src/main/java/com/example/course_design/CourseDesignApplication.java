package com.example.course_design;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

// 强制扫描整个项目下所有子包（controller会被正常识别）
@ComponentScan("com.example.course_design")
@SpringBootApplication
public class CourseDesignApplication {
    public static void main(String[] args) {
        SpringApplication.run(CourseDesignApplication.class, args);
    }
}