package com.myspring.project.demospring;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.myspring.project.demospring.model.HelloWord;
import com.myspring.project.demospring.service.BuisinessService;

@SpringBootApplication
public class DemospringApplication implements CommandLineRunner {
	private final BuisinessService bs;

	DemospringApplication(BuisinessService bs) {
		this.bs = bs;
	}

	public static void main(String[] args) {
		SpringApplication.run(DemospringApplication.class, args);
	}

	@Override
    public void run(String... args) throws Exception {
        HelloWord h = bs.getHello();
        System.out.println(h);
    }
}
