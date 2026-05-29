package com.my.form.controller;

import com.my.form.dto.Country;
import com.my.form.dto.FormDto;
import com.my.form.dto.Language;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.Map;

@Controller
// @Slf4j: 출력 결과를 로그로 보내기
@Slf4j
public class FormController {
    //    DTO를 갖고 폼 데이터를 주고받을 때 절차
//    1. GetMapping: 빈 껍데기 Dto를 보낸다.
//    2. form에서는 th:field=${dto.name}으로 연결한다.
//    3. PostMapping 또는 GetMapping에서는 @ModelAttribute("dto")로 받는다.
    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("dto", new FormDto());
        return "form";
    }

    @PostMapping("/form")
    public String post(@ModelAttribute("dto") FormDto dto) {
        log.info("dto.name = " + dto.getName() + ", dto.age" + dto.getAge());
        log.warn("dto.name = " + dto.getName() + ", dto.age" + dto.getAge());
        log.error("dto.name = " + dto.getName() + ", dto.age" + dto.getAge());
        log.info("dto.trueOrFalse = " + dto.getTrueOrFalse());
//        취미 받은 것 출력해 보기
        for (String hobby : dto.getHobbies()) {
            log.info("취미: " + hobby);
        }
//        언어 선택 결과
        log.info("Language = " + dto.getLanguage());
//        국가 선택 결과
        log.info("Country = " + dto.getCountry());
//        model.addAttribute(dto);
        return "result";
    }

    @PostMapping("/postForm")
    public String postForm(@RequestParam("myName") String name) {
        System.out.println("myName: " + name);
        return null;
    }

    @GetMapping("/getForm")
    public String getForm(@RequestParam("myName") String name) {
        System.out.println("myName: " + name);
        return null;
    }

    //    클래스 단에 ModelAttribute를 붙이면
//    클래스 내의 모든 메서드의 리턴이 호출될 때마다
//    모델에 붙여서 자동으로 보낸다.
    @ModelAttribute("hobbies")
    private Map<String, String> favorite() {
        Map<String, String> map = new HashMap<>();
        map.put("movie", "영화 보기");
        map.put("music", "음악 듣기");
        map.put("running", "러닝 하기");
        map.put("game", "게임하기");
        return map;
    }

    @ModelAttribute("language")
    private Language[] languages() {
        return Language.values();
    }

    @ModelAttribute("country")
    private Country[] countries() {
//        name과 description 모두 가져감.
        return Country.values();
    }
}
