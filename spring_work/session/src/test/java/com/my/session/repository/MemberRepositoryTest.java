package com.my.session.repository;

import com.my.session.entity.Member;
import com.my.session.entity.RoleType;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest // 통합 테스트
@Transactional
class MemberRepositoryTest {
    @Autowired
    MemberRepository memberRepository;

    @Autowired
    BCryptPasswordEncoder passwordEncoder;

    @Test()
    @DisplayName("처음 테스트")
    void testEx() {
        System.out.println("처음 테스트하는 거예요.");
    }

    //    어드민 생성 확인, 비밀번호 변경 확인
    @Test
    @DisplayName("어드민 만들고 확인")
    void createAdmin() {
//        빈 멤버 만들기
        Member member = new Member();
        member.setMemberEmail("admin@naver.com");
//        비밀번호를 암호화해서 세팅
        member.setMemberPassword(passwordEncoder.encode("1111"));
        member.setMemberName("관리자");
//        롤 부여
        member.setRole(RoleType.ADMIN);
//        저장
        memberRepository.save(member);
        System.out.println("관리자 생성 완료.");
    }

    @Test
    @DisplayName("일반 사용자 저장하고 찾아보기 테스트")
    void findByIdTest() {
//        given: 테스트 데이터 준비
        Member member = new Member();
        member.setMemberEmail("test@naver.com");
        member.setMemberPassword(passwordEncoder.encode("1111"));
        member.setMemberName("홍길동");
        member.setRole(RoleType.USER);
        memberRepository.save(member);
//        when: 이메일로 회원 조회를 했을 때
//        Optional이라 없으면 null 반환
        Member result = memberRepository.findById("test@naver.com").orElse(null);
//        then: 검증(이름이 맞는지 등)
//        assertThat() 입력하고 static 찾는다. 그러면 import
//        조회 결과가 null이 아니어야 하고,
        assertThat(result).isNotNull();
//        이메일이 맞는지(test@navr.com)
        assertThat(result.getMemberEmail()).isEqualTo("test@naver.com");
//        비밀번호 맞는지
        assertThat(passwordEncoder.matches("1111", result.getMemberPassword())).isTrue();
//        이름 맞는지
        assertThat(result.getMemberName()).isEqualTo("홍길동");
    }
}