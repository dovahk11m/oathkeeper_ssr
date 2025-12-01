# Phase 1 작업 진행 기록

## 완료된 작업

### 1. Git 백업 ✅

- Git 저장소 초기화
- 초기 커밋 생성
- ssr-migration 브랜치 생성

### 2. 도메인 폴더 삭제 ✅

삭제된 폴더 (14개):

- `domain/metrics/` - AI 서버 연동
- `domain/tracking/` - 실시간 위치 추적
- `domain/locationevents/` - 위치 이벤트
- `domain/map/` - 지도 API
- `recommend_domain/` - 추천 시스템
- `domain/proposals/` - 약속 제안
- `domain/visitors/` - 방문자 추적
- `domain/latefines/` - 지각 벌금
- `domain/chats/` - 채팅
- `domain/alarms/` - 알림
- `domain/review/` - 리뷰
- `domain/reply/` - 댓글
- `domain/place_tag_plan/` - 장소/태그
- `domain/terms/` - 약관
- `initializer/` - 데이터 초기화
- `document/` - Swagger 문서

### 3. 이벤트 리스너 삭제 ✅

- `domain/plan/event/` 전체
- `domain/groups/event/` 전체

### 4. 소셜 로그인 파일 삭제 ✅

- `KakaoService.java`
- `FacebookService.java`
- `KakaoProfileDto.java`
- `FacebookProfileDto.java`
- `members/memberEvent/` 폴더

### 5. JWT 관련 파일 삭제 ✅

- `JwtTokenProvider.java`
- `AuthInterceptor.java`
- `WebSocketConfig.java`
- `WebClientConfig.java`

### 6. build.gradle 의존성 정리 ✅

제거된 의존성:

- Spring Retry, AOP
- Swagger/OpenAPI
- PostgreSQL, pgvector
- MySQL
- Caffeine (캐시)
- Webflux
- QueryDSL
- JWT
- Spring Security Crypto
- Mail
- WebSocket

유지된 의존성:

- Spring Boot Starter (Web, JPA, Validation)
- Mustache
- Lombok
- H2
- DevTools

---

## 현재 상황

### 빌드 테스트 결과

- **상태**: 실패 (100개 컴파일 에러)
- **주요 에러 원인**:
  1. Swagger import 에러 (io.swagger.v3.oas.annotations)
  2. JWT 관련 import 에러 (JwtTokenProvider)
  3. 소셜 로그인 import 에러 (KakaoService, FacebookService)
  4. 삭제된 도메인 import 에러 (alarms, document, memberEvent)
  5. Spring Security Crypto 에러 (PasswordEncoder)

### 수정이 필요한 파일

1. `MemberController.java` - Swagger, JWT, 소셜 로그인 제거 필요
2. `MemberService.java` - PasswordEncoder, memberEvent 제거 필요
3. `GroupController.java` - Swagger 제거 필요
4. `PlanRestController.java` - Swagger 제거 필요
5. `WebMvcConfig.java` - AuthInterceptor 제거 필요

---

## 다음 작업

### 전략 결정

두 가지 선택지:

1. **기존 파일 수정**: Swagger, JWT 관련 코드 제거
2. **새로 작성**: SSR용 간단한 컨트롤러로 재작성

**선택**: 2번 (새로 작성)

- 이유: 기존 파일이 너무 복잡함 (REST API + Swagger)
- SSR은 뷰를 반환하므로 완전히 다른 구조 필요

### 작업 순서

1. 기존 REST 컨트롤러 삭제
2. 간단한 임시 컨트롤러 생성 (빌드 통과용)
3. 빌드 테스트
4. Phase 2에서 제대로 된 뷰 컨트롤러 작성
