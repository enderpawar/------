package com.example.todoapi.controller;

import com.example.todoapi.dto.TodoRequest;
import com.example.todoapi.dto.TodoResponse;
import com.example.todoapi.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Todo REST API 컨트롤러
 * HTTP 요청을 받아서 적절한 서비스 메서드를 호출하고 응답을 반환합니다.
 */
@RestController
@RequestMapping("/api/todos")  // 기본 경로 설정
@RequiredArgsConstructor
@CrossOrigin(origins = "*")  // CORS 허용 (개발용, 프로덕션에서는 특정 도메인만 허용)
public class TodoController {
    
    private final TodoService todoService;
    
    /**
     * 모든 Todo 목록 조회
     * GET /api/todos
     */
    @GetMapping
    public ResponseEntity<List<TodoResponse>> getAllTodos() {
        List<TodoResponse> todos = todoService.getAllTodos();
        return ResponseEntity.ok(todos);
    }
    
    /**
     * 특정 Todo 조회
     * GET /api/todos/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<TodoResponse> getTodoById(@PathVariable Long id) {
        TodoResponse todo = todoService.getTodoById(id);
        return ResponseEntity.ok(todo);
    }
    
    /**
     * 완료 여부로 Todo 목록 조회
     * GET /api/todos/status?completed=true
     */
    @GetMapping("/status")
    public ResponseEntity<List<TodoResponse>> getTodosByCompleted(
            @RequestParam Boolean completed) {
        List<TodoResponse> todos = todoService.getTodosByCompleted(completed);
        return ResponseEntity.ok(todos);
    }
    
    /**
     * 제목으로 Todo 검색
     * GET /api/todos/search?keyword=회의
     */
    @GetMapping("/search")
    public ResponseEntity<List<TodoResponse>> searchTodos(
            @RequestParam String keyword) {
        List<TodoResponse> todos = todoService.searchTodosByTitle(keyword);
        return ResponseEntity.ok(todos);
    }
    
    /**
     * 새로운 Todo 생성
     * POST /api/todos
     */
    @PostMapping
    public ResponseEntity<TodoResponse> createTodo(@RequestBody TodoRequest request) {
        TodoResponse todo = todoService.createTodo(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(todo);
    }
    
    /**
     * Todo 수정
     * PUT /api/todos/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<TodoResponse> updateTodo(
            @PathVariable Long id,
            @RequestBody TodoRequest request) {
        TodoResponse todo = todoService.updateTodo(id, request);
        return ResponseEntity.ok(todo);
    }
    
    /**
     * Todo 완료 상태 토글
     * PATCH /api/todos/{id}/toggle
     */
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<TodoResponse> toggleTodoComplete(@PathVariable Long id) {
        TodoResponse todo = todoService.toggleTodoComplete(id);
        return ResponseEntity.ok(todo);
    }
    
    /**
     * Todo 삭제
     * DELETE /api/todos/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Todo가 성공적으로 삭제되었습니다.");
        return ResponseEntity.ok(response);
    }
    
    /**
     * 모든 Todo 삭제
     * DELETE /api/todos
     */
    @DeleteMapping
    public ResponseEntity<Map<String, String>> deleteAllTodos() {
        todoService.deleteAllTodos();
        Map<String, String> response = new HashMap<>();
        response.put("message", "모든 Todo가 삭제되었습니다.");
        return ResponseEntity.ok(response);
    }
}
