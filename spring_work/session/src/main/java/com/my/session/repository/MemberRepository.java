package com.my.session.repository;

import com.my.session.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, String> {
// 특정 테스트할 곳의 테스트 코드로 진입하는 단축키는 Ctrl + Shift + T
}
