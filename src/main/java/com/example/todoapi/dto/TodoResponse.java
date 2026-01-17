package com.example.todoapi.dto;

import com.example.todoapi.entity.Todo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Todo 응답 DTO
 * 클라이언트에게 보내는 데이터 형식을 정의합니다.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoResponse {
    private Long id;
    private String title;
    private String description;
    private Boolean completed;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    /**
     * Entity를 DTO로 변환하는 정적 메서드
     */
    public static TodoResponse fromEntity(Todo todo) {
        return new TodoResponse(
            todo.getId(),
            todo.getTitle(),
            todo.getDescription(),
            todo.getCompleted(),
            todo.getCreatedAt(),
            todo.getUpdatedAt()
        );
    }
}
