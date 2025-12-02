# Oathkeeper SSR - 현재 프로젝트 컨텍스트

**최종 업데이트**: 2025-12-02 10:50

---

## 📌 프로젝트 현황

### 기본 정보

- **프로젝트명**: Oathkeeper SSR
- **버전**: 1.0.0 (데모)
- **목적**: 제출용 Server-Side Rendering 데모
- **상태**: ✅ 개발 완료, 테스트 가능

### 기술 스택

- **Backend**: Spring Boot 3.4.10 + Java 21
- **Template**: Mustache
- **Database**: H2 (in-memory)
- **Build**: Gradle 8.x

---

## 🎯 현재 상태

### ✅ 완료된 작업

#### 1. 빌드 에러 해결 (2025-12-02)

- **문제**: `StompInterceptor` 관련 `BeanDefinitionStoreException`
- **원인**: IDE 및 Gradle 캐시에 이전 클래스 정보 잔존
- **해결**: 모든 캐시 디렉토리 삭제 후 완전 재빌드
- **문서**: `docs/1202_StompInterceptor_빌드에러_해결.md`

#### 2. 초기 데이터 생성 (2025-12-02)

- **파일**: `src/main/resources/data.sql`
- **내용**: 회원 5명, 그룹 3개, 약속 5개, 참가자 13개
- **문서**: `docs/1202_data.sql_설명.md`

#### 3. Enum 값 수정 (2025-12-02)

- **문제**: `OathkeeperRank` Enum 값 불일치
- **해결**: `PLATINUM/GOLD/SILVER/BRONZE` → `NOBLE/SERF`
- **영향**: `data.sql` 수정 완료

#### 4. Mustache 설정 최적화 (2025-12-02)

- **변경**: `check-template-location: false` 설정
- **추가**: `prefix: classpath:/templates/` 명시
- **결과**: 경고 메시지 제거

#### 5. 문서화 완료 (2025-12-02)

- **README.md**: 전체 프로젝트 개요 및 가이드
- **HELP.md**: 빠른 시작 가이드
- **CURRENT_CONTEXT.md**: 이 문서

---

## 🗂️ 프로젝트 구조

### 핵심 디렉토리

```
oathkeeper_ssr/
├── src/main/java/com/oath/
│   ├── OathApplication.java           # ✅ 메인 애플리케이션
│   ├── common/                         # ✅ 공통 유틸리티
│   ├── domain/                         # ✅ 도메인 계층
│   │   ├── members/                    # ✅ 회원 도메인
│   │   ├── groups/                     # ✅ 그룹 도메인
│   │   └── plan/                       # ✅ 약속 도메인
│   └── web/controller/                 # ✅ 웹 컨트롤러
│       ├── MemberViewController.java   # ✅ 회원 관리
│       ├── GroupViewController.java    # ✅ 그룹 관리
│       ├── PlanViewController.java     # ✅ 약속 관리
│       └── AdminViewController.java    # ✅ 관리자 기능
│
├── src/main/resources/
│   ├── application.yml                 # ✅ 설정 파일
│   ├── data.sql                        # ✅ 초기 데이터
│   └── templates/                      # ✅ Mustache 템플릿
│       ├── index.mustache
│       ├── member/
│       ├── group/
│       ├── plan/
│       └── admin/
│
└── docs/                               # ✅ 문서
    ├── CURRENT_CONTEXT.md             # ✅ 이 문서
    ├── 1202_StompInterceptor_빌드에러_해결.md
    ├── 1202_data.sql_설명.md
    ├── ssr_전환_완료보고서.md
    └── 발표자료/
```

---

## 🔑 주요 설정

### application.yml

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb # H2 인메모리 DB
    username: sa
    password:

  jpa:
    hibernate:
      ddl-auto: create # 서버 재시작 시 DB 초기화
    defer-datasource-initialization: true # data.sql 자동 로드

  mustache:
    suffix: .mustache
    cache: false # 개발 시 캐시 비활성화
    check-template-location: false # 경고 메시지 제거
    prefix: classpath:/templates/

server:
  port: 8080
  servlet:
    session:
      timeout: 30m # 세션 타임아웃 30분
```

---

## 👥 테스트 계정

### 관리자

- **이메일**: admin@oath.com
- **비밀번호**: 1234
- **등급**: NOBLE
- **권한**: 관리자 대시보드 접근

### 일반 사용자

| 이름   | 이메일         | 비밀번호 | 등급  | 프리미엄 |
| ------ | -------------- | -------- | ----- | -------- |
| 김철수 | user1@oath.com | 1234     | NOBLE | ❌       |
| 이영희 | user2@oath.com | 1234     | SERF  | ❌       |
| 박민수 | user3@oath.com | 1234     | SERF  | ❌       |
| 정수진 | user4@oath.com | 1234     | NOBLE | ✅       |

---

## 📊 초기 데이터

### 그룹 (3개)

1. **회사 동료들**: 김철수, 이영희, 박민수
2. **대학 친구들**: 김철수, 정수진
3. **운동 모임**: 이영희, 박민수, 정수진

### 약속 (5개)

- **완료**: 팀 회식, 동창회, 주말 등산
- **진행중**: 프로젝트 회의
- **예정**: 송년회

---

## 🚀 실행 방법

### 1. 서버 시작

```powershell
./gradlew bootRun
```

### 2. 접속

| 서비스    | URL                              |
| --------- | -------------------------------- |
| 홈페이지  | http://localhost:8080            |
| 로그인    | http://localhost:8080/login      |
| 그룹 목록 | http://localhost:8080/groups     |
| 관리자    | http://localhost:8080/admin      |
| H2 콘솔   | http://localhost:8080/h2-console |

---

## ⚠️ 알려진 이슈

### 1. 빌드 캐시 문제

**증상**: `BeanDefinitionStoreException` 발생
**해결**:

```powershell
Remove-Item -Recurse -Force .gradle, .idea, bin, out, build
./gradlew clean build --refresh-dependencies
```

### 2. Enum 값 불일치

**증상**: `Value not permitted for column` 에러
**해결**: `data.sql`에서 Enum 값을 `NOBLE` 또는 `SERF`로 수정

### 3. 템플릿 경로 경고

**증상**: `Cannot find template location` 경고
**해결**: `application.yml`에서 `check-template-location: false` 설정

---

## 📝 작업 이력

### 2025-12-02

- ✅ StompInterceptor 빌드 에러 해결
- ✅ data.sql 초기 데이터 생성
- ✅ OathkeeperRank Enum 값 수정
- ✅ Mustache 설정 최적화
- ✅ README, HELP, CURRENT_CONTEXT 문서화

### 2025-12-01

- ✅ SSR 전환 작업 완료
- ✅ 핵심 기능 구현 (회원/그룹/약속/관리자)
- ✅ Mustache 템플릿 작성
- ✅ 글래스모피즘 UI 디자인 적용

---

## 🔮 다음 단계

### 개선 사항 (우선순위 순)

1. [ ] 비밀번호 암호화 (BCrypt)
2. [ ] 약속 수정 기능
3. [ ] 그룹 멤버 초대 기능
4. [ ] 프로필 이미지 업로드
5. [ ] 실시간 알림 (WebSocket)

### 테스트 시나리오

- [x] 회원가입/로그인
- [x] 그룹 생성/조회
- [x] 약속 생성/조회/삭제
- [x] 관리자 대시보드
- [ ] 통합 테스트 작성

---

## 📚 참고 문서

### 프로젝트 문서

- **README.md**: 전체 프로젝트 개요
- **HELP.md**: 빠른 시작 가이드
- **docs/ssr*전환*완료보고서.md**: SSR 전환 완료 보고서
- **docs/발표자료/프레젠테이션.md**: 발표 자료

### 기술 문서

- **docs/1202*StompInterceptor*빌드에러\_해결.md**: 빌드 에러 해결 가이드
- **docs/1202*data.sql*설명.md**: 초기 데이터 설명
- **docs/발표자료/ERD_dbdiagram.txt**: 데이터베이스 ERD

---

## 🎯 프로젝트 목표

### 달성 완료 ✅

- [x] REST API → SSR 전환
- [x] 파일 수 74% 감소 (273개 → 70개)
- [x] 의존성 65% 감소
- [x] 핵심 기능 구현 (회원/그룹/약속/관리자)
- [x] 글래스모피즘 UI 디자인
- [x] 세션 기반 인증
- [x] H2 인메모리 DB
- [x] 초기 데이터 자동 로드
- [x] 포괄적인 문서화

---

## 💡 개발 팁

### 빠른 재시작

```powershell
# Ctrl+C로 서버 중지 후
./gradlew bootRun
```

### 데이터 확인

```
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password: (비어있음)
```

### 로그 확인

서버 콘솔에서 실시간 로그 확인 가능

---

**이 문서는 프로젝트의 현재 상태를 반영합니다. 변경 사항이 있을 때마다 업데이트됩니다.**
