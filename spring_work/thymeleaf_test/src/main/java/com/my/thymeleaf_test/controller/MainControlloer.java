package com.my.thymeleaf_test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

// Controlloer는 http의 요청을 받는 역할
// localhost:8080/hello
@Controller
public class MainControlloer {
    @GetMapping("/hello")
    // localhost:8080/hello을 GetMapping으로 받겠다.
    // 리턴 타입이 String인 이유는 생성한 HTML을 요청한
    // 클라이언트로 보내야 하기 때문.
    public String hello(Model model) {
        System.out.println("localhost:8080/hello 경로로 요청 들어옴.");
        model.addAttribute("name", "안유진");
        // resources -> template 폴더 안의 first.html을 리턴.
        // model을 갖고 first.html로 요청을 보낸다.
        return "first.html";
    }
}
