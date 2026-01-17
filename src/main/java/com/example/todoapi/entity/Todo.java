package com.example.todoapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Todo 엔티티 클래스
 * 데이터베이스의 todo 테이블과 매핑됩니다.
 */
@Entity
@Table(name = "todos")
@Data  // Lombok: getter, setter, toString 등 자동 생성
@NoArgsConstructor  // 기본 생성자
@AllArgsConstructor  // 모든 필드를 포함하는 생성자
public class Todo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 200)
    private String title;  // 할 일 제목
    
    @Column(length = 1000)
    private String description;  // 할 일 상세 설명
    
    @Column(nullable = false)
    private Boolean completed = false;  // 완료 여부
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;  // 생성 시간
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;  // 수정 시간
    
    /**
     * 엔티티가 저장되기 전에 자동으로 생성 시간을 설정합니다.
     */
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    /**
     * 엔티티가 수정되기 전에 자동으로 수정 시간을 업데이트합니다.
     */
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
