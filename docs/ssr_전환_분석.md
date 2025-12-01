# SSR 전환 프로젝트 구조 분석

## 📋 목차

1. [현재 프로젝트 개요](#현재-프로젝트-개요)
2. [전체 파일 트리](#전체-파일-트리)
3. [도메인별 기능 분석](#도메인별-기능-분석)
4. [SSR 전환 전략](#ssr-전환-전략)
5. [파일 분류](#파일-분류)

---

## 현재 프로젝트 개요

### 기술 스택

- **프레임워크**: Spring Boot 3.4.10
- **언어**: Java 21
- **빌드 도구**: Gradle
- **데이터베이스**: PostgreSQL (pgvector), MySQL, H2
- **인증**: JWT (jsonwebtoken)
- **실시간 통신**: WebSocket
- **템플릿 엔진**: Mustache
- **API 문서**: Swagger/OpenAPI
- **외부 연동**: AI 서버 (Python), 카카오/페이스북 소셜 로그인, 네이버/구글 지도 API

### 주요 기능

1. **회원 관리** (members)

   - 일반 회원가입/로그인
   - 소셜 로그인 (카카오, 페이스북)
   - JWT 기반 인증
   - 비밀번호 재설정

2. **그룹/채팅** (groups, chats)

   - 그룹 생성 및 관리
   - 실시간 채팅
   - AI 그룹 요약 기능

3. **약속 관리** (plan)

   - 약속 생성/수정/삭제
   - 참가자 관리
   - 약속 상태 추적 (대기/진행중/완료)
   - AI 약속 요약 기능

4. **실시간 위치 추적** (tracking, locationevents)

   - WebSocket 기반 실시간 위치 공유
   - 도착/출발 이벤트 처리
   - 지각 감지 및 알림

5. **통계 및 메트릭스** (metrics)

   - 참가자별 통계
   - 그룹별 통계
   - AI 기반 자연어 요약

6. **지도 서비스** (map)

   - 네이버 지도 API
   - 구글 지도 API
   - 지오코딩/역지오코딩

7. **장소 및 태그** (place_tag_plan)

   - 장소 관리
   - 태그 시스템
   - 장소-태그 연결

8. **리뷰 시스템** (review, reply)

   - 약속 리뷰 작성
   - 댓글 기능

9. **알림** (alarms)

   - 로컬 알림
   - 이벤트 기반 알림 전략

10. **추천 시스템** (recommend_domain)
    - 벡터 임베딩 기반 약속 추천
    - pgvector 활용

---

## 전체 파일 트리

### 도메인 구조

```
src/main/java/com/oath/
├── common/                    # 공통 유틸리티 및 설정
│   ├── auth/                 # 인증 (JWT, Interceptor)
│   ├── config/               # 설정 (WebSocket, WebMvc, Database)
│   ├── exception/            # 예외 처리
│   ├── paging/               # 페이징 유틸
│   └── util/                 # 유틸리티
│
├── domain/                    # 비즈니스 도메인
│   ├── alarms/               # 알림 시스템
│   ├── chats/                # 채팅
│   ├── groups/               # 그룹 관리 + AI 요약
│   ├── latefines/            # 지각 벌금
│   ├── locationevents/       # 위치 이벤트 (도착/출발)
│   ├── map/                  # 지도 API (네이버/구글)
│   ├── members/              # 회원 관리 + 소셜 로그인
│   ├── metrics/              # 통계 + AI 요약
│   ├── place_tag_plan/       # 장소/태그 관리
│   ├── plan/                 # 약속 관리 (핵심)
│   ├── proposals/            # 약속 제안
│   ├── reply/                # 댓글
│   ├── review/               # 리뷰
│   ├── terms/                # 약관
│   ├── tracking/             # 위치 추적
│   └── visitors/             # 방문자
│
├── initializer/              # 데이터 초기화
│   └── scenario/             # 테스트 시나리오
│
└── recommend_domain/         # 추천 시스템 (벡터 임베딩)
```

---

## 도메인별 기능 분석

### 🔴 복잡도 높음 (SSR에서 제거 고려)

#### 1. **AI 서버 연동** (metrics)

- **파일 수**: 15개
- **기능**:
  - Python AI 서버와 HTTP 통신
  - 약속/그룹 통계 분석
  - 자연어 요약 생성
- **의존성**: WebClient, 이벤트 리스너
- **제거 시 영향**: 그룹/약속 요약 기능 불가

#### 2. **실시간 위치 추적** (tracking, locationevents)

- **파일 수**: 20개
- **기능**:
  - WebSocket 기반 실시간 위치 공유
  - 도착/출발 이벤트 처리
  - 지각 감지
- **의존성**: WebSocket, 이벤트 시스템
- **제거 시 영향**: 실시간 지도 기능 불가

#### 3. **추천 시스템** (recommend_domain)

- **파일 수**: 7개
- **기능**: pgvector 기반 약속 추천
- **의존성**: PostgreSQL pgvector, 임베딩 API
- **제거 시 영향**: 추천 기능 불가

#### 4. **소셜 로그인** (members - 카카오/페이스북)

- **파일 수**: 6개
- **기능**: OAuth 기반 소셜 로그인
- **의존성**: 외부 API
- **제거 시 영향**: 일반 로그인만 가능

#### 5. **지도 API** (map - 네이버/구글)

- **파일 수**: 15개
- **기능**: 지오코딩, 역지오코딩
- **의존성**: 외부 API
- **제거 시 영향**: 주소 검색 불가

---

### 🟡 중간 복잡도 (단순화 가능)

#### 6. **채팅** (chats)

- **파일 수**: 10개
- **기능**: 그룹 채팅
- **단순화 방안**: WebSocket 제거, 폴링 방식으로 변경

#### 7. **알림** (alarms)

- **파일 수**: 8개
- **기능**: 이벤트 기반 알림
- **단순화 방안**: 전략 패턴 제거, 단순 알림만

#### 8. **리뷰/댓글** (review, reply)

- **파일 수**: 12개
- **기능**: 약속 후 리뷰 작성
- **단순화 방안**: 댓글 기능 제거

---

### 🟢 낮은 복잡도 (유지 가능)

#### 9. **회원 관리** (members - 기본)

- **파일 수**: 10개 (소셜 로그인 제외)
- **기능**: 회원가입, 로그인, JWT 인증
- **유지 이유**: 핵심 기능

#### 10. **그룹 관리** (groups - 기본)

- **파일 수**: 8개 (AI 요약 제외)
- **기능**: 그룹 CRUD
- **유지 이유**: 약속의 기본 단위

#### 11. **약속 관리** (plan - 기본)

- **파일 수**: 15개 (실시간 추적 제외)
- **기능**: 약속 CRUD, 참가자 관리
- **유지 이유**: 핵심 기능

#### 12. **장소/태그** (place_tag_plan)

- **파일 수**: 15개
- **기능**: 장소 및 태그 관리
- **유지 이유**: 약속 생성에 필요

---

## SSR 전환 전략

### 목표

기능을 축소하여 **핵심 약속 관리 기능**만 남기고, SSR(Server-Side Rendering)로 전환

### 핵심 질문

1. **SSR의 목적이 무엇인가요?**

   - 제출용 데모? → 최소 기능만
   - 실제 서비스? → 필수 기능 유지

2. **어떤 기능을 남길 것인가?**

   - 최소: 회원가입/로그인 + 약속 CRUD
   - 중간: + 그룹 관리 + 장소/태그
   - 최대: + 리뷰 + 알림

3. **SSR 방식은?**
   - Thymeleaf로 전환? (Spring Boot 표준)
   - Mustache 유지? (현재 사용 중)
   - JSP?

---

## 파일 분류

### ✅ 유지 필수 (핵심 기능)

#### 공통 (common)

- `JwtTokenProvider.java` - JWT 인증
- `AuthInterceptor.java` - 인증 인터셉터
- `WebMvcConfig.java` - MVC 설정
- `GlobalExceptionHandler.java` - 예외 처리
- 기타 유틸리티

#### 회원 (members)

- `Member.java`, `Role.java`, `Status.java`
- `MemberController.java`
- `MemberService.java`
- `MemberRepository.java`
- 일반 로그인 DTO들

#### 그룹 (groups)

- `Group.java`
- `GroupController.java` (AI 요약 제외)
- `GroupService.java`
- `GroupRepository.java`

#### 약속 (plan)

- `Plan.java`, `Participant.java`
- `PlanRestController.java` (기본 CRUD만)
- `PlanService.java`, `PlanCoreService.java`
- `PlanRepository.java`, `ParticipantRepository.java`

#### 장소/태그 (place_tag_plan)

- 전체 유지 (약속 생성에 필요)

---

### ❌ 제거 대상 (복잡한 기능)

#### AI 서버 연동

- `domain/metrics/` 전체 (15개)
- `MetricsPushService.java`
- AI 관련 DTO, 이벤트 리스너

#### 실시간 위치 추적

- `domain/tracking/` 전체
- `domain/locationevents/` 전체
- `WebSocketConfig.java`
- 위치 관련 이벤트/리스너

#### 추천 시스템

- `recommend_domain/` 전체 (7개)
- pgvector 의존성

#### 소셜 로그인

- `KakaoService.java`, `FacebookService.java`
- 소셜 로그인 관련 DTO, 이벤트

#### 지도 API

- `domain/map/` 전체 (15개)

#### 기타

- `domain/proposals/` - 약속 제안
- `domain/visitors/` - 방문자 추적
- `domain/latefines/` - 지각 벌금

---

### 🔄 단순화 대상

#### 채팅 (chats)

- WebSocket 제거
- 단순 메시지 저장/조회만

#### 알림 (alarms)

- 전략 패턴 제거
- 단순 알림 저장/조회만

#### 리뷰 (review)

- 댓글 기능 제거
- 리뷰만 유지

---

### 📝 새로 생성 필요

#### SSR 뷰 템플릿

- `templates/login.html` - 로그인 페이지
- `templates/signup.html` - 회원가입 페이지
- `templates/group/list.html` - 그룹 목록
- `templates/group/detail.html` - 그룹 상세
- `templates/plan/list.html` - 약속 목록
- `templates/plan/create.html` - 약속 생성
- `templates/plan/detail.html` - 약속 상세

#### 뷰 컨트롤러

- `MemberViewController.java` - 회원 관련 뷰
- `GroupViewController.java` - 그룹 관련 뷰
- `PlanViewController.java` - 약속 관련 뷰

---

## 다음 단계

### 1단계: 요구사항 확인 ✅

- [x] 프로젝트 구조 파악
- [ ] **SSR 목적 확인 필요** ⚠️
- [ ] **남길 기능 범위 확정 필요** ⚠️
- [ ] **템플릿 엔진 선택 필요** ⚠️

### 2단계: 파일 정리

- [ ] 제거할 파일 백업
- [ ] 불필요한 의존성 제거 (build.gradle)
- [ ] 도메인별 파일 삭제

### 3단계: SSR 구현

- [ ] 템플릿 엔진 설정
- [ ] 뷰 컨트롤러 작성
- [ ] HTML 템플릿 작성

### 4단계: 검증

- [ ] 빌드 테스트
- [ ] 기능 테스트
- [ ] 문서화

---

## 질문 사항

> **사용자에게 확인이 필요한 사항들**

1. **SSR 전환의 목적은 무엇인가요?**

   - 제출용 데모 프로젝트?
   - 실제 서비스 운영?
   - 학습/포트폴리오?

2. **어떤 기능까지 남길 계획인가요?**

   - 최소: 로그인 + 약속 CRUD만
   - 중간: + 그룹 + 장소/태그
   - 최대: + 리뷰 + 알림

3. **템플릿 엔진은 어떤 것을 사용할까요?**

   - Thymeleaf (Spring Boot 표준, 추천)
   - Mustache (현재 사용 중)
   - JSP
   - 기타

4. **데이터베이스는 어떻게 할까요?**

   - PostgreSQL 유지 (pgvector 제거)
   - MySQL로 변경
   - H2로 단순화

5. **인증 방식은?**
   - JWT 유지
   - 세션 기반으로 변경

---

## 예상 작업량

### 제거 작업

- 파일 삭제: 약 100개
- 의존성 제거: 5-10개
- 예상 시간: 2-3시간

### SSR 구현

- 뷰 컨트롤러: 3개
- HTML 템플릿: 7-10개
- CSS/JS: 필요 시
- 예상 시간: 5-8시간

### 테스트 및 검증

- 빌드 테스트
- 기능 테스트
- 예상 시간: 2-3시간

**총 예상 시간: 9-14시간**
