package com.myspring.project.demospring.service;

import org.springframework.stereotype.Component;

import com.myspring.project.demospring.model.HelloWord;

@Component
public class BuisinessService {

    public HelloWord getHello() {
        HelloWord hello = new HelloWord();
        hello.setValue("Hello spring test");
        return hello;
    }
}
