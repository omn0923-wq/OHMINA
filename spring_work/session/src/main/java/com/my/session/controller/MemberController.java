package com.my.session.controller;

import com.my.session.dto.MemberDto;
import com.my.session.service.MemberService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @GetMapping("")
    public String main() {
        return "main";
    }

    @GetMapping("/login")
    public String loginFormView() {
        return "loginForm";
    }

    @PostMapping("/login")
    public String login(MemberDto dto, HttpSession session) {
//        HttpSession session: 모델과 똑같다.
        MemberDto loginedDto = memberService.login(dto);
        if (loginedDto == null) {
//            로그인 실패 시
            return "redirect:/member/login";
        } else // 로그인 성공 시
        {
//            전체 보내도 됨.
            session.setAttribute("loginedDto", loginedDto);
//            1. 세션에 이메일 저장
            session.setAttribute("loginEmail", loginedDto.getMemberEmail());
//            2. 세션에 권한도 저장
            session.setAttribute("role", loginedDto.getRole());
//            3. 세션 유지 시간은?
            session.setMaxInactiveInterval(60 * 30); // 60초 * 30
            return "redirect:/member";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
//        세션을 전체 삭제
        session.invalidate();
//        main으로 이동
        return "redirect:/member";
    }

    @GetMapping("/signup")
    public String signupFormView(Model model) {

        model.addAttribute("dto", new MemberDto());
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@ModelAttribute("dto") MemberDto dto) {
        memberService.signup(dto);
        return "redirect:/member/login";
    }

    @GetMapping("/list")
    public String list(Model model) {
        // ObjectUtils.isEmpty: 객체, 컬렉션 모두 비어있거나, null인 경우를 확인할 때 사용
        List<MemberDto> memberList = memberService.findAll();
        if (ObjectUtils.isEmpty(memberList)) {
            model.addAttribute("message", "리스트가 비었습니다.");
        } else {
            model.addAttribute("memberList", memberList);
        }
        return "list";
    }

    //    update 처리
    @GetMapping("/update")
    public String updateFormView(HttpSession session, Model model) {
//        세션 정보를 갖고 와서 이메일로 사용자를 찾는다.
        String myEmail = (String) session.getAttribute("loginEmail");
//        이상한 접근을 통해 요청한 사용자 -> 로그인 화면으로 강제 이동
        if (myEmail == null) {
            return "redirect:/member/login";
        }
//        사용자 정보를 모델에 담아 뷰를 호출한다.
        MemberDto dto = memberService.findByMemberEmail(myEmail);
        model.addAttribute("dto", dto);
        return "updateForm";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("dto") MemberDto dto, HttpSession session) {
//        세션 정보를 갖고 와서 이메일로 사용자를 찾는다.
        String myEmail = (String) session.getAttribute("loginEmail");
//        이상한 접근을 통해 요청한 사용자 -> 로그인 화면으로 강제 이동
        if (myEmail == null) {
            return "redirect:/member/login";
        }
//        이메일로 DB에서 검색한다.
        MemberDto searchMember = memberService.findByMemberEmail(myEmail);
//        비밀번호가 맞는지 확인한다.
//        비밀번호 검증 서비스를 생성 후 사용합니다.
//        confirmPassword(암호화 비번, 평문 비번)
        if (memberService.confirmPassword(
                searchMember.getMemberPassword(), dto.getMemberPassword())) {
//            비밀번호가 일치하면 이름을 변경한 후 저장한다.
            searchMember.setMemberName(dto.getMemberName());
//            비밀번호도 평문으로 전달해야 암호화해서 저장한다.
            searchMember.setMemberPassword(dto.getMemberPassword());
//            update 서비스에 전달한다.
            System.out.println(searchMember);
            memberService.signup(searchMember);
        } else {
//            다시 update 화면으로 보낸다.
            return "redirect:/member/update";
        }
        return "redirect:/member";
    }

    @GetMapping("/myPage")
    public String mypage() {
        return "myPage";
    }
}
