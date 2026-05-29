package com.my.basic.controller;

import com.my.basic.dto.Member;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Controller
public class IndexController {
    @GetMapping({"", "/"})
    public String index(Model model) {
        // Member 생성 후에 Model 담아서 전달
        Member member = new Member("장원영", 20);
        model.addAttribute("jang", member);

        int path = 2;
        model.addAttribute("path", path);
        return "index";
    }
    //    /members?name=장원영&age=20

    @GetMapping("members")
    public String members(@RequestParam("name") String name,
                          @RequestParam(required = false, name = "age") Integer age,
                          Model model) {
        // 파라미터를 required=false 줄 경우 받는 타입은 Object 타입이어야 한다.
        System.out.println("name = " + name + ", age = " + age);
        model.addAttribute("name", name);
        model.addAttribute("age", age);
        return "info";
    }

    //   /members/2
    @GetMapping("/members/{id}")
    public String pathVariable(@PathVariable("id") int id, Model model) {
        String path = "/members/" + id;
        System.out.println(path);
        model.addAttribute("path", path);
        return "info";
    }

    @GetMapping("/memberInfo/{path}")
    public String info(@RequestParam("name") String name,
                       @PathVariable("path") String path,
                       Model model) {
        Map<String, String> data = new HashMap<>();
        data.put("name2", name);
        data.put("path2", path);
        model.addAttribute("data", data);
        return "info";
    }

    @GetMapping("/date")
    public String date(Model model) {
        model.addAttribute("localDate", LocalDateTime.now());
        return "date";
    }
}
