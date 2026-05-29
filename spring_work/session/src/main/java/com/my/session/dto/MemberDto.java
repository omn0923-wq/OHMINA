package com.my.session.dto;

import com.my.session.entity.Member;
import com.my.session.entity.RoleType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemberDto {
    private String memberEmail;
    private String memberPassword;
    private String memberName;
    //    회원 권한(Role)
    private RoleType role;
    //    생성일
    private LocalDateTime createdAt;
    //    수정일
    private LocalDateTime updatedAt;

    //    Dto -> Entity
    public static Member toEntity(MemberDto dto) {
        Member member = new Member();
        member.setMemberEmail(dto.getMemberEmail());
        member.setMemberName(dto.getMemberName());
        member.setMemberPassword(dto.getMemberPassword());
        member.setRole(dto.getRole());
        // 생성일과 수정일은 Entity에 전달할 이유가 없음.
        return member;
    }

    //    Entity -> Data
    public static MemberDto toDto(Member member) {
        return new MemberDto(
                member.getMemberEmail(),
                member.getMemberPassword(),
                member.getMemberName(),
                member.getRole(),
                member.getCreatedAt(),
                member.getUpdatedAt()
        );
    }
}
