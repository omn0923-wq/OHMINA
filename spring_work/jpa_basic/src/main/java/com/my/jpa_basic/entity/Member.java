package com.my.jpa_basic.entity;

import jakarta.persistence.*;

// @Entity는 자바의 클래스와 DB의 테이블을 연결해 주는 역할
// 클래스 이름 = 테이블 이름
// 클래스 구조 = 테이블 구조
// 멤버 변수(CamelCase) = 테이블의 필드명(SnakeCase)
@Entity
// 실제 클래스 이름과 테이블 이름을 다르게 해야 할 경우
//@Table(name = "members")
public class Member {
    //    PK 설정
    @Id
//    IDENTITY: MySQL, MariaDB, H2, PostgreSQL
//    SEQUENCE: Oracle
//    AUTO: 자동으로 번호 테이블을 생성해서 관리
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //    first_name varchar(40) not null
    @Column(name = "firstname", length = 40, nullable = false)
    private String firstName;
    @Column(name = "lastname", length = 100, nullable = false)
    private String lastName;
    private int age;
    @Column(length = 1000)
    private String address;
    @Column(length = 5000)
    private String etc;
}
