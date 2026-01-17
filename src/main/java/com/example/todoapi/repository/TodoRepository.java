package com.example.todoapi.repository;

import com.example.todoapi.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Todo Repository 인터페이스
 * JpaRepository를 상속받아 기본 CRUD 메서드를 자동으로 사용할 수 있습니다.
 * 
 * 제공되는 기본 메서드:
 * - save(entity): 저장 및 수정
 * - findById(id): ID로 조회
 * - findAll(): 전체 조회
 * - deleteById(id): 삭제
 * - count(): 개수 세기
 * 등등...
 */
@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    
    /**
     * 완료 여부로 Todo 목록을 조회합니다.
     * Spring Data JPA가 메서드 이름을 분석하여 자동으로 쿼리를 생성합니다.
     * 
     * @param completed 완료 여부
     * @return 완료 여부에 해당하는 Todo 목록
     */
    List<Todo> findByCompleted(Boolean completed);
    
    /**
     * 제목에 특정 키워드가 포함된 Todo 목록을 조회합니다.
     * 
     * @param keyword 검색할 키워드
     * @return 제목에 키워드가 포함된 Todo 목록
     */
    List<Todo> findByTitleContaining(String keyword);
}
