package com.my.session.service;

import com.my.session.dto.MemberDto;
import com.my.session.entity.Member;
import com.my.session.entity.RoleType;
import com.my.session.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    // 회원 가입
    public void signup(MemberDto dto) {
        // 1. 멤버 껍데기 생성
        Member member = new Member();
        // 2. Dto -> Entity 변환(비밀번호 변환)
        member.setMemberEmail(dto.getMemberEmail());
        member.setMemberPassword(passwordEncoder.encode(dto.getMemberPassword()));
        member.setMemberName(dto.getMemberName());
        // 모든 가입자는 무조건 USER role 갖는다.
        member.setRole(RoleType.USER);
        // save
        memberRepository.save(member);
    }

    //    전체 멤버 조회
    public List<MemberDto> findAll() {
//        출력할 때는 비밀번호를 사용하지 않으므로 그냥 Entity -> Dto 변환
        return memberRepository.findAll()
                .stream()
                .map(x -> MemberDto.toDto(x))
                .toList();
    }

    //    이메일로 조회
    public MemberDto findByMemberEmail(String email) {
        Member member = memberRepository
                .findById(email).orElse(null);
        if (member == null) {
            return null;
        }
        return MemberDto.toDto(member);
    }

    //    로그인
    public MemberDto login(MemberDto dto) {
        MemberDto loginDto = findByMemberEmail(dto.getMemberEmail());
//        널이거나 찾아오거나
//        회원 없으면 그냥 null  리턴
        if (loginDto == null) return null;
//        비밀번호를 암호 해제 후 비교
        boolean matches = passwordEncoder.matches(
//                폼에서 받아온 비번
                dto.getMemberPassword(),
//                저장되어 있는 암호화된 비번
                loginDto.getMemberPassword()
        );
//        비밀번호 틀리면 null 리턴
        if (matches) {
            // 비번 맞음
            return loginDto;
        } else {
            // 비번 틀림
            return null;
        }
    }

    public boolean confirmPassword(String memberPassword, String strPassword) {
        return passwordEncoder.matches(strPassword, memberPassword);
    }
}
