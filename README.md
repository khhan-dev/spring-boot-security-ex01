# JWT Auth Server

Maven 기반 Spring Boot JWT 인증 서버입니다.

## Package

`com.example.jwt`

## APIs

- `POST /api/auth/signup` - JSON `{ "username": "alice", "password": "password123" }`, JWT 발급
- `POST /api/auth/login` - JSON `{ "username": "alice", "password": "password123" }`, JWT 발급
- `GET /api/protected/me` - `Authorization: Bearer <token>` 필요, 인증 사용자 반환

## Run tests

```bash
mvn test
```

이 작업 환경에는 시스템 `java`/`mvn`이 없어 `.tools/` 아래에 검증용 JDK/Maven을 내려받아 테스트를 실행했습니다.
