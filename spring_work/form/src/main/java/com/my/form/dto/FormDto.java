package com.my.form.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FormDto {
    private String name;
    private int age;
    private Boolean trueOrFalse;
    private List<String> hobbies; // 멀티 체크 박스
    private String language; // 라디오 단추 선택용
    private String country;
}
