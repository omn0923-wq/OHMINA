package com.my.basic.controller;

import com.my.basic.dto.Member;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
// localhost:8080/main/hello
// localhost:8080/main/text
// localhost:8080/main/variable
// 해당 요청이 들어올 때 기본으로 사용할 url을 기록
@RequestMapping("/main")
public class MainController {
    // 각 요청에 대한 메서드를 기록(GET, POST)
    @GetMapping({"", "/"})
    public String main() {
        return "main";
    }

    @GetMapping("members")
    public String members(Model model) {
        List<Member> members = List.of(
                new Member("장원영", 21),
                new Member("안유진", 22),
                new Member("이서", 19),
                new Member("가을", 23),
                new Member("리즈", 21),
                new Member("레이", 22),
                new Member("홍길동", 30)
        );
        model.addAttribute("members", members);
        return "members";
    }

    @GetMapping("/member")
    public String member(Model model) {
        Member hong = new Member("홍길동", 30);
        model.addAttribute("hong", hong);


        // ive 멤버를 생성
        Member jang = new Member();
        jang.setName("장원영");
        jang.setAge(21);

        List<Member> members = List.of(
                jang,
                new Member("안유진", 22),
                new Member("이서", 19)
        );
        members.forEach(x -> System.out.println(x));

        // member.html에 전송하기
        model.addAttribute("ive", members);

        return "member";
    }

    @GetMapping("/hello")
    public String hello(Model model) {
        System.out.println("/main/hello");
        model.addAttribute("name", "장원영");
//        특정 데이터를 html page로 전송할 때 사용하는 모듈
//        Model 클래스
//        리턴: 해당 url로 요청을 했을 경우, 되돌려줄 html 페이지
//        resources -> templates 폴더 밑에 생성
        return "hello.html";
    }
}
