# Oathkeeper SSR

> **약속 관리 시스템의 Server-Side Rendering 데모 버전**

## 🎯 프로젝트 개요

Oathkeeper SSR은 복잡한 REST API 기반 Spring Boot 프로젝트를 **Server-Side Rendering (SSR)** 아키텍처로 전환한 **제출용 데모 버전**입니다.

### 핵심 특징

- ✅ **단순화**: 273개 → 70개 파일 (74% 감소)
- ✅ **SSR**: Mustache 템플릿 엔진 기반
- ✅ **세션 인증**: JWT 대신 세션 기반 인증
- ✅ **H2 DB**: 인메모리 데이터베이스 (테스트 데이터 자동 로드)
- ✅ **핵심 기능**: 회원/그룹/약속/관리자 관리

---

## 🚀 빠른 시작

### 1. 요구사항

- **Java**: 21 이상
- **Gradle**: 8.x (wrapper 포함)

### 2. 실행

```powershell
# Windows
./gradlew bootRun

# 또는 IDE에서 OathApplication.java 실행
```

### 3. 접속

| 서비스      | URL                              | 설명                   |
| ----------- | -------------------------------- | ---------------------- |
| **메인**    | http://localhost:8080            | 홈페이지 (로그인 필요) |
| **로그인**  | http://localhost:8080/login      | 로그인 페이지          |
| **H2 콘솔** | http://localhost:8080/h2-console | 데이터베이스 관리      |

### 4. 테스트 계정

| 역할   | 이메일         | 비밀번호 | 설명                      |
| ------ | -------------- | -------- | ------------------------- |
| 관리자 | admin@oath.com | 1234     | 관리자 대시보드 접근 가능 |
| 사용자 | user1@oath.com | 1234     | 일반 사용자 (김철수)      |
| 사용자 | user2@oath.com | 1234     | 일반 사용자 (이영희)      |
| 사용자 | user3@oath.com | 1234     | 일반 사용자 (박민수)      |
| 사용자 | user4@oath.com | 1234     | 일반 사용자 (정수진)      |

---

## 🏗️ 기술 스택

### Backend

- **Framework**: Spring Boot 3.4.10
- **Language**: Java 21
- **Template Engine**: Mustache
- **Database**: H2 (in-memory)
- **ORM**: Spring Data JPA (Hibernate)
- **Build Tool**: Gradle 8.x

### Frontend

- **Template**: Mustache
- **CSS**: Vanilla CSS (글래스모피즘 디자인)
- **JavaScript**: Vanilla JS (최소한의 사용)

---

## ✨ 주요 기능

### 1. 회원 관리 (`/login`, `/signup`)

- 회원가입 (이메일 중복 체크)
- 로그인/로그아웃 (세션 기반)
- 비밀번호 평문 저장 (데모용)

### 2. 그룹 관리 (`/groups`)

- 그룹 생성
- 그룹 목록 조회
- 그룹 상세 (약속 목록 포함)
- 그룹 멤버 관리

### 3. 약속 관리 (`/plans`)

- 약속 생성 (제목, 일시, 장소)
- 약속 조회
- 약속 삭제
- 참가자 관리

### 4. 관리자 기능 (`/admin`)

- 관리자 대시보드
- 전체 회원 목록 조회
- 회원 상태 관리

---

## 📂 프로젝트 구조

```
oathkeeper_ssr/
├── src/main/java/com/oath/
│   ├── OathApplication.java           # 메인 애플리케이션
│   ├── common/                         # 공통 유틸리티
│   │   ├── CommonResponse.java
│   │   ├── exception/                  # 예외 처리
│   │   └── util/
│   ├── domain/                         # 도메인 계층
│   │   ├── members/                    # 회원 도메인
│   │   │   ├── domain/Member.java
│   │   │   ├── repository/
│   │   │   └── service/
│   │   ├── groups/                     # 그룹 도메인
│   │   │   ├── Group.java
│   │   │   ├── GroupMember.java
│   │   │   ├── repository/
│   │   │   └── service/
│   │   └── plan/                       # 약속 도메인
│   │       ├── domain/Plan.java
│   │       ├── domain/Participant.java
│   │       ├── repository/
│   │       └── service/
│   └── web/                            # 웹 계층 (Controller)
│       ├── HomeController.java
│       └── controller/
│           ├── MemberViewController.java
│           ├── GroupViewController.java
│           ├── PlanViewController.java
│           └── AdminViewController.java
│
├── src/main/resources/
│   ├── application.yml                 # 설정 파일
│   ├── data.sql                        # 초기 데이터 (자동 로드)
│   └── templates/                      # Mustache 템플릿
│       ├── index.mustache              # 홈페이지
│       ├── member/                     # 회원 관련 페이지
│       │   ├── login.mustache
│       │   └── signup.mustache
│       ├── group/                      # 그룹 관련 페이지
│       │   ├── list.mustache
│       │   ├── detail.mustache
│       │   └── create.mustache
│       ├── plan/                       # 약속 관련 페이지
│       │   ├── create.mustache
│       │   └── detail.mustache
│       └── admin/                      # 관리자 페이지
│           ├── dashboard.mustache
│           └── members.mustache
│
├── docs/                               # 문서
│   ├── 1202_StompInterceptor_빌드에러_해결.md
│   ├── 1202_data.sql_설명.md
│   ├── CURRENT_CONTEXT.md             # 현재 프로젝트 컨텍스트
│   ├── ssr_전환_완료보고서.md
│   └── 발표자료/
│       ├── 프레젠테이션.md
│       └── ERD_dbdiagram.txt
│
├── build.gradle                        # Gradle 빌드 설정
├── README.md                           # 이 파일
└── HELP.md                             # Spring Boot 참고 문서
```

---

## 📊 데이터베이스

### ERD 개요

```
members_tb (회원)
    ↓
group_member_tb (그룹-회원 관계)
    ↓
group_tb (그룹) ← plan_tb (약속)
                      ↓
              plan_participants_tb (참가자)
```

### 핵심 테이블

| 테이블                 | 설명           | 주요 컬럼                                    |
| ---------------------- | -------------- | -------------------------------------------- |
| `members_tb`           | 회원 정보      | id, email, password, role, oathkeeper_rank   |
| `group_tb`             | 그룹 정보      | id, name, description, created_at            |
| `group_member_tb`      | 그룹-회원 관계 | id, group_id, member_id, joined_at           |
| `plan_tb`              | 약속 정보      | id, title, plan_datetime, status, place_name |
| `plan_participants_tb` | 참가자 정보    | id, plan_id, member_id, participant_status   |

**상세 ERD**: `docs/발표자료/ERD_dbdiagram.txt` 참고

---

## 🎨 UI/UX 디자인

### 디자인 컨셉

- **컬러**: 보라색 그라데이션 (`#667eea` → `#764ba2`)
- **효과**: 글래스모피즘 (Glassmorphism)
- **레이아웃**: 카드 기반 레이아웃
- **반응형**: 모바일/태블릿/데스크톱 대응

### 주요 UI 컴포넌트

- 반투명 카드 (`backdrop-filter: blur(10px)`)
- 호버 효과 (`transform: translateY(-5px)`)
- 부드러운 그림자 (`box-shadow`)
- 그라데이션 버튼

---

## 🧪 테스트 시나리오

### 1. 회원 기능 테스트

```
1. 회원가입: /signup → 새 계정 생성
2. 로그인: /login → user1@oath.com / 1234
3. 로그아웃: /logout → 세션 종료
```

### 2. 그룹 기능 테스트

```
1. 그룹 목록: /groups
2. 그룹 생성: /groups/new → "테스트 그룹" 생성
3. 그룹 상세: /groups/{groupId} → 약속 목록 확인
```

### 3. 약속 기능 테스트

```
1. 약속 생성: /groups/{groupId}/plans/new
2. 약속 조회: /plans/{planId}
3. 약속 삭제: DELETE 버튼 클릭
```

### 4. 관리자 기능 테스트

```
1. 관리자 로그인: admin@oath.com / 1234
2. 대시보드: /admin
3. 회원 목록: /admin/members
```

---

## 📝 주요 문서

| 문서              | 경로                              | 설명                       |
| ----------------- | --------------------------------- | -------------------------- |
| **현재 컨텍스트** | `docs/CURRENT_CONTEXT.md`         | 프로젝트 현황 및 작업 내역 |
| **완료 보고서**   | `docs/ssr_전환_완료보고서.md`     | SSR 전환 작업 완료 보고서  |
| **프레젠테이션**  | `docs/발표자료/프레젠테이션.md`   | 발표 자료                  |
| **ERD**           | `docs/발표자료/ERD_dbdiagram.txt` | 데이터베이스 ERD           |
| **data.sql 설명** | `docs/1202_data.sql_설명.md`      | 초기 데이터 설명           |

---

## 🔧 개발 가이드

### 서버 재시작

```powershell
# Ctrl+C로 서버 중지 후
./gradlew bootRun
```

### H2 콘솔 접속

```
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password: (비어있음)
```

### 데이터 초기화

서버 재시작 시 `ddl-auto: create` 설정으로 인해 데이터가 자동으로 초기화되고 `data.sql`이 실행됩니다.

---

## ⚠️ 알려진 이슈 및 해결

### 1. StompInterceptor 빌드 에러

**해결**: 모든 캐시 디렉토리 삭제 후 재빌드

```powershell
Remove-Item -Recurse -Force .gradle, .idea, bin, out, build
./gradlew clean build --refresh-dependencies
```

### 2. OathkeeperRank Enum 값 오류

**해결**: `data.sql`에서 `PLATINUM/GOLD/SILVER/BRONZE` → `NOBLE/SERF`로 변경

**상세**: `docs/1202_StompInterceptor_빌드에러_해결.md` 참고

---

## 📈 성과

### 코드 단순화

- **파일 수**: 273개 → 70개 (74% 감소)
- **의존성**: 65% 감소
- **복잡도**: 대폭 감소

### 개발 효율

- **작업 시간**: 1일 완성
- **빌드 시간**: 단축
- **유지보수**: 용이

---

## 🔮 향후 개선 사항

- [ ] 비밀번호 암호화 (BCrypt)
- [ ] 프로필 이미지 업로드
- [ ] 약속 수정 기능
- [ ] 그룹 멤버 초대 기능
- [ ] 실시간 알림 (WebSocket)

---

## 📄 라이선스

이 프로젝트는 **제출용 데모 버전**입니다.

---

## 👥 개발 정보

- **프로젝트**: Oathkeeper SSR
- **버전**: 1.0.0 (데모)
- **개발 기간**: 2025.12.01 - 2025.12.02
- **목적**: 제출용 데모

---

## 🆘 문제 해결

문제 발생 시:

1. `docs/CURRENT_CONTEXT.md` 확인
2. `docs/1202_StompInterceptor_빌드에러_해결.md` 참고
3. 서버 재시작 및 캐시 정리

---

**Oathkeeper SSR - 간단하고 명확한 약속 관리 시스템** 🎉
