package com.codingshuttle.nilesh.hw1.hw1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Hw1Application implements CommandLineRunner {

	private final CakeBaker cakeBaker;

	public Hw1Application(CakeBaker cakeBaker){
		this.cakeBaker = cakeBaker;
	}




	public static void main(String[] args) {
		SpringApplication.run(Hw1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		cakeBaker.bakeCake();
		//System.out.println(frosting.getFrostingType()+"  ==="+syrup.getSyrupType());

	}

	}
