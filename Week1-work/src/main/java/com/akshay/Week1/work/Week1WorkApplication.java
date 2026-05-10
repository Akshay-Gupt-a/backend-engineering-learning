package com.akshay.Week1.work;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Week1WorkApplication implements CommandLineRunner {

    private final CakeBaker cakeBaker;

    public Week1WorkApplication(CakeBaker cakeBaker) {
        this.cakeBaker = cakeBaker;
    }


    public static void main(String[] args) {
		SpringApplication.run(Week1WorkApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        cakeBaker.bakeCake();
    }
}
