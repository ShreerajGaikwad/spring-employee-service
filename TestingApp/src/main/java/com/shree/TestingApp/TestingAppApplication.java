package com.shree.TestingApp;

import com.shree.TestingApp.services.DataService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


// Module 7 -> 1,2,3,4
// https://assertj.github.io/doc/ --> Assertj Documentations
@RequiredArgsConstructor
@SpringBootApplication
public class TestingAppApplication implements CommandLineRunner {

    // SPRING_PROFILES_ACTIVE=prod // Which DataServiceImpl to inject is decide by the SPRING_PROFILES_ACTIVE from
    // the environment variable You can see @ Profile annotation in those two implementation
//	private final DataService dataService;

    @Value("${my.variable}")
    private String myVariable;

    public static void main(String[] args) {
        SpringApplication.run(TestingAppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        System.out.println("my variable: "+myVariable);

//		System.out.println("The data is: "+dataService.getData());
    }
}
