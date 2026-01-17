package com.example.todoapi.service;

import com.example.todoapi.dto.TodoRequest;
import com.example.todoapi.dto.TodoResponse;
import com.example.todoapi.entity.Todo;
import com.example.todoapi.exception.ResourceNotFoundException;
import com.example.todoapi.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Todo 비즈니스 로직을 처리하는 서비스 클래스
 */
@Service
@RequiredArgsConstructor  // final 필드에 대한 생성자를 자동 생성 (의존성 주입)
@Transactional(readOnly = true)  // 읽기 전용 트랜잭션 (성능 최적화)
public class TodoService {
    
    private final TodoRepository todoRepository;
    
    /**
     * 모든 Todo 목록을 조회합니다.
     */
    public List<TodoResponse> getAllTodos() {
        return todoRepository.findAll()
                .stream()
                .map(TodoResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    /**
     * ID로 특정 Todo를 조회합니다.
     */
    public TodoResponse getTodoById(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo를 찾을 수 없습니다. ID: " + id));
        return TodoResponse.fromEntity(todo);
    }
    
    /**
     * 완료 여부로 Todo 목록을 조회합니다.
     */
    public List<TodoResponse> getTodosByCompleted(Boolean completed) {
        return todoRepository.findByCompleted(completed)
                .stream()
                .map(TodoResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    /**
     * 제목으로 Todo를 검색합니다.
     */
    public List<TodoResponse> searchTodosByTitle(String keyword) {
        return todoRepository.findByTitleContaining(keyword)
                .stream()
                .map(TodoResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    /**
     * 새로운 Todo를 생성합니다.
     */
    @Transactional  // 쓰기 작업이므로 readOnly = false
    public TodoResponse createTodo(TodoRequest request) {
        Todo todo = new Todo();
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setCompleted(false);
        
        Todo savedTodo = todoRepository.save(todo);
        return TodoResponse.fromEntity(savedTodo);
    }
    
    /**
     * Todo를 수정합니다.
     */
    @Transactional
    public TodoResponse updateTodo(Long id, TodoRequest request) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo를 찾을 수 없습니다. ID: " + id));
        
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        
        Todo updatedTodo = todoRepository.save(todo);
        return TodoResponse.fromEntity(updatedTodo);
    }
    
    /**
     * Todo의 완료 상태를 토글합니다.
     */
    @Transactional
    public TodoResponse toggleTodoComplete(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo를 찾을 수 없습니다. ID: " + id));
        
        todo.setCompleted(!todo.getCompleted());
        
        Todo updatedTodo = todoRepository.save(todo);
        return TodoResponse.fromEntity(updatedTodo);
    }
    
    /**
     * Todo를 삭제합니다.
     */
    @Transactional
    public void deleteTodo(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Todo를 찾을 수 없습니다. ID: " + id);
        }
        todoRepository.deleteById(id);
    }
    
    /**
     * 모든 Todo를 삭제합니다.
     */
    @Transactional
    public void deleteAllTodos() {
        todoRepository.deleteAll();
    }
}
