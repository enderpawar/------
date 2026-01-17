package com.example.todoapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Todo 생성 요청 DTO (Data Transfer Object)
 * 클라이언트로부터 받는 데이터 형식을 정의합니다.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoRequest {
    private String title;
    private String description;
}
