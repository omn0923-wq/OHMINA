package com.my.basic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class SubController {
    //    @GetMapping("subpage")
    @RequestMapping(value = "/subpage", method = RequestMethod.GET)
    public String subpage() {
        return "page/subpage";
    }
}
