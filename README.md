# 🚀 Todo List API - Spring Boot 입문 프로젝트

Spring Boot를 사용하여 만든 간단한 TODO List RESTful API입니다. 백엔드 개발의 기본 개념(CRUD, REST API, JPA)을 학습할 수 있습니다.

## 📚 학습 내용

이 프로젝트를 통해 다음을 배울 수 있습니다:

- **Spring Boot 기본 구조**: 프로젝트 설정 및 구조
- **계층형 아키텍처**: Controller → Service → Repository
- **JPA/Hibernate**: 데이터베이스 ORM
- **RESTful API 설계**: HTTP 메서드와 엔드포인트
- **예외 처리**: 전역 예외 핸들러
- **DTO 패턴**: 데이터 전송 객체

## 🛠️ 기술 스택

- **Java 17**
- **Spring Boot 3.2.1**
- **Spring Data JPA**
- **H2 Database** (인메모리 데이터베이스)
- **Lombok**
- **Maven**

## 📁 프로젝트 구조

```
src/main/java/com/example/todoapi/
├── TodoApiApplication.java        # 메인 애플리케이션 클래스
├── controller/
│   └── TodoController.java        # REST API 엔드포인트
├── service/
│   └── TodoService.java           # 비즈니스 로직
├── repository/
│   └── TodoRepository.java        # 데이터베이스 접근
├── entity/
│   └── Todo.java                  # JPA 엔티티
├── dto/
│   ├── TodoRequest.java           # 요청 DTO
│   └── TodoResponse.java          # 응답 DTO
└── exception/
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java
```

## 🚀 시작하기

### 1. 필수 요구사항
- Java 17 이상
- Maven 3.6 이상

### 2. 프로젝트 실행

```bash
# Maven으로 빌드 및 실행
mvn spring-boot:run
```

또는

```bash
# JAR 파일 생성 후 실행
mvn clean package
java -jar target/todo-api-0.0.1-SNAPSHOT.jar
```

### 3. 서버 확인

서버가 시작되면 다음 주소에서 접근 가능합니다:
- API 서버: http://localhost:8080
- H2 콘솔: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:tododb`
  - Username: `sa`
  - Password: (비워두기)

## 📡 API 엔드포인트

### 1. 전체 Todo 목록 조회
```http
GET /api/todos
```

### 2. 특정 Todo 조회
```http
GET /api/todos/{id}
```

### 3. 완료 여부로 조회
```http
GET /api/todos/status?completed=true
```

### 4. 제목으로 검색
```http
GET /api/todos/search?keyword=회의
```

### 5. Todo 생성
```http
POST /api/todos
Content-Type: application/json

{
  "title": "Spring Boot 공부하기",
  "description": "REST API 만들기 연습"
}
```

### 6. Todo 수정
```http
PUT /api/todos/{id}
Content-Type: application/json

{
  "title": "수정된 제목",
  "description": "수정된 설명"
}
```

### 7. Todo 완료 상태 토글
```http
PATCH /api/todos/{id}/toggle
```

### 8. Todo 삭제
```http
DELETE /api/todos/{id}
```

### 9. 전체 Todo 삭제
```http
DELETE /api/todos
```

## 🧪 API 테스트 방법

### 1. cURL 사용
```bash
# Todo 생성
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"첫 번째 할 일","description":"Spring Boot 학습하기"}'

# 전체 조회
curl http://localhost:8080/api/todos

# 특정 Todo 조회
curl http://localhost:8080/api/todos/1

# Todo 완료 토글
curl -X PATCH http://localhost:8080/api/todos/1/toggle
```

### 2. Postman 사용
1. Postman 다운로드: https://www.postman.com/
2. 위의 API 엔드포인트를 참고하여 요청 테스트

### 3. VS Code REST Client 확장 사용
- `REST Client` 확장 프로그램 설치
- `test.http` 파일을 생성하여 테스트

## 💡 학습 팁

### 1. 코드 분석 순서
1. **Entity (Todo.java)**: 데이터 구조 이해
2. **Repository**: 데이터베이스 접근 방법
3. **Service**: 비즈니스 로직 처리
4. **Controller**: API 엔드포인트 설계
5. **Exception Handler**: 예외 처리 방법

### 2. 실습 아이디어
- [ ] 우선순위 필드 추가하기
- [ ] 마감일(deadline) 기능 추가하기
- [ ] 카테고리/태그 기능 구현하기
- [ ] 페이지네이션 추가하기
- [ ] 정렬 기능 구현하기
- [ ] MySQL로 데이터베이스 변경하기
- [ ] 사용자 인증 기능 추가하기 (Spring Security)

### 3. 다음 단계 학습
1. **MySQL 연동**: H2 대신 실제 데이터베이스 사용
2. **Validation**: `@Valid`를 사용한 입력 검증
3. **Swagger/OpenAPI**: API 문서화
4. **Spring Security**: 인증/인가 구현
5. **테스트 코드**: JUnit과 Mockito로 테스트 작성

## 🐛 트러블슈팅

### 포트가 이미 사용 중인 경우
`application.properties`에서 포트 변경:
```properties
server.port=8081
```

### H2 콘솔에 접속되지 않는 경우
`application.properties` 확인:
```properties
spring.h2.console.enabled=true
```

## 📖 참고 자료

- [Spring Boot 공식 문서](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [RESTful API 설계 가이드](https://restfulapi.net/)

## 📝 라이센스

이 프로젝트는 학습 목적으로 자유롭게 사용할 수 있습니다.

---

**Happy Coding! 🎉**
