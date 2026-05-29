package com.my.session.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Member extends BaseEntity {
    @Id
    private String memberEmail;
    private String memberPassword;
    private String memberName;
    //    회원 권한(Role)
    @Enumerated(EnumType.STRING)
    private RoleType role;
}
