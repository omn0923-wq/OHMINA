package com.my.session.service;

import com.my.session.dto.MemberDto;
import com.my.session.entity.Member;
import com.my.session.repository.MemberRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class MemberServiceTest {
    @Autowired
    MemberService memberService;

    @Autowired
    MemberRepository memberRepository;

    @Test
    @DisplayName("회원 가입 테스트")
    void signup() {
        // Given
        // 가상의 회원 정보 Dto를 생성
        MemberDto dto = new MemberDto();
        dto.setMemberEmail("hong@naver.com");
        dto.setMemberPassword("1111");
        dto.setMemberName("홍길동");
        memberService.signup(dto);
        // When
        Member member = memberRepository.findById("hong@naver.com").orElse(null);
        // Then
        // 이름 확인
        assertThat(member.getMemberName()).isEqualTo("홍길동");
    }

    @Test
    @DisplayName("전체 자료 가져오기 테스트")
//    샘플을 넣고 전체 읽어온 후 개수 비교한다.
    void finaAll() {
//        given
//        기존 DB 자료 활용 - admin@naver.com 한 개 있음.
//        when
        List<Member> memberList = memberRepository.findAll();
//        then: 개수가 한 개인지 센다.
        assertThat(memberList.size()).isEqualTo(1);
    }

    @Test
    @DisplayName("[성공]이메일로 멤버 찾기 테스트")
    void findByMemberEmail() {
//        Given
        // 가상의 회원 정보 Dto를 생성
        MemberDto dto = new MemberDto();
        dto.setMemberEmail("hong@naver.com");
        dto.setMemberPassword("1111");
        dto.setMemberName("홍길동");
        memberService.signup(dto);
//        When - hong@naver.com로 찾기
        MemberDto member = memberService
                .findByMemberEmail("hong@naver.com");
//        Then - dto가 널인지 비교한다.
        assertThat(member).isNotNull();
    }

    @Test
    @DisplayName("[실패]이메일로 멤버 찾기 테스트")
    void findByMemberEmail_Fail() {
//        Given
        // 가상의 회원 정보 Dto를 생성
        MemberDto dto = new MemberDto();
        dto.setMemberEmail("hong@naver.com");
        dto.setMemberPassword("1111");
        dto.setMemberName("홍길동");
        memberService.signup(dto);
//        When - hong@naver.com로 찾기
        MemberDto member = memberService
                .findByMemberEmail("jang@naver.com");
//        Then - dto가 널인지 비교한다.
        assertThat(member).isNull();
    }

    @Test
    @DisplayName("로그인 성공 테스트")
    void login_success() {
        // Given
        // 가상의 회원 정보 Dto 생성
        MemberDto dto = new MemberDto();
        dto.setMemberEmail("hong@naver.com");
        dto.setMemberPassword("1111");
        dto.setMemberName("홍길동");
        memberService.signup(dto);

        // When - 로그인을 했을 때
        // 로그인용 Dto 생성
        MemberDto loginDto = new MemberDto();
        loginDto.setMemberEmail("hong@naver.com");
        loginDto.setMemberPassword("1111");
        MemberDto resultDto = memberService.login(loginDto);

        // Then - 성공 확인
        assertThat(resultDto).isNotNull();
    }

    @Test
    @DisplayName("[이메일오류]로그인 실패 테스트")
    void login_fail_email() {
        // Given
        // 가상의 회원 정보 Dto 생성
        MemberDto dto = new MemberDto();
        dto.setMemberEmail("hong@naver.com");
        dto.setMemberPassword("1111");
        dto.setMemberName("홍길동");
        memberService.signup(dto);

        // When - 로그인을 했을 때
        // 로그인용 Dto 생성
        MemberDto loginDto = new MemberDto();
        loginDto.setMemberEmail("hong@kakao.com");
        loginDto.setMemberPassword("1111");
        MemberDto resultDto = memberService.login(loginDto);

        // Then - 성공 확인
        assertThat(resultDto).isNull();
    }

    @Test
    @DisplayName("[비번오류]로그인 실패 테스트")
    void login_fail_password() {
        // Given
        // 가상의 회원 정보 Dto 생성
        MemberDto dto = new MemberDto();
        dto.setMemberEmail("hong@naver.com");
        dto.setMemberPassword("1111");
        dto.setMemberName("홍길동");
        memberService.signup(dto);

        // When - 로그인을 했을 때
        // 로그인용 Dto 생성
        MemberDto loginDto = new MemberDto();
        loginDto.setMemberEmail("hong@naver.com");
        loginDto.setMemberPassword("2222");
        MemberDto resultDto = memberService.login(loginDto);

        // Then - 성공 확인
        assertThat(resultDto).isNull();
    }
}