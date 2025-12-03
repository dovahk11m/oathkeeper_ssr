# Oathkeeper SSR - 프로젝트 가이드

**최종 업데이트**: 2025-12-03 14:48

---

## 📌 프로젝트 개요

- **프로젝트명**: Oathkeeper SSR
- **목적**: Server-Side Rendering 방식의 약속 관리 웹 애플리케이션 데모
- **상태**: ✅ 개발 완료, 테스트 가능

### 기술 스택

- **Backend**: Spring Boot 3.4.10 + Java 21
- **Template**: Mustache (SSR)
- **Database**: H2 (in-memory)
- **Build**: Gradle 8.x
- **인증**: HttpSession + SessionUser DTO

---

## 🗂️ 프로젝트 구조

```
oathkeeper_ssr/
├── src/main/java/com/oath/
│   ├── OathApplication.java              # 메인 애플리케이션
│   │
│   ├── common/
│   │   ├── SessionUser.java              # 세션 사용자 DTO (isAdmin() 메서드 제공)
│   │   └── exception/                    # 커스텀 예외
│   │
│   ├── domain/
│   │   ├── members/                      # 회원 도메인
│   │   │   ├── domain/Member.java        # 회원 엔티티 (NOBLE/SERF 등급)
│   │   │   ├── repository/               # JPA Repository
│   │   │   └── service/MemberService.java
│   │   │
│   │   ├── groups/                       # 그룹 도메인
│   │   │   ├── Group.java                # 그룹 엔티티
│   │   │   ├── GroupMember.java          # 그룹-멤버 관계
│   │   │   ├── repository/
│   │   │   │   ├── GroupRepository.java
│   │   │   │   └── GroupMemberRepository.java
│   │   │   └── service/GroupService.java # getGroupMembers() 제공
│   │   │
│   │   └── plan/                         # 약속 도메인
│   │       ├── domain/
│   │       │   ├── Plan.java             # 약속 엔티티 (PLANNING/PROGRESS/COMPLETED 등)
│   │       │   └── Participant.java      # 약속 참가자
│   │       ├── repository/
│   │       │   ├── PlanJpaRepository.java
│   │       │   └── ParticipantRepository.java
│   │       └── service/PlanService.java  # getParticipants() 제공
│   │
│   └── web/controller/
│       ├── HomeController.java           # 홈 (관리자 패널 조건부 표시)
│       ├── MemberViewController.java     # 회원가입/로그인 (SessionUser 생성)
│       ├── GroupViewController.java      # 그룹 CRUD + 멤버 표시
│       ├── PlanViewController.java       # 약속 CRUD + 참가자 표시
│       └── AdminViewController.java      # 관리자 대시보드 (권한 체크)
│
├── src/main/resources/
│   ├── application.yml                   # 설정 (H2, Mustache, Session)
│   ├── data.sql                          # 초기 데이터 (10명, 3그룹, 5약속)
│   │                                     # ⚠️ 마지막에 시퀀스 리셋 SQL 포함
│   └── templates/                        # Mustache 템플릿
│       ├── README.md                     # 템플릿 구조 설명
│       ├── index.mustache                # 홈 ({{#isAdmin}} 조건부)
│       ├── member/
│       │   ├── login.mustache            # 로그인
│       │   └── signup.mustache           # 회원가입
│       ├── group/
│       │   ├── list.mustache             # 그룹 목록
│       │   ├── create.mustache           # 그룹 생성
│       │   └── detail.mustache           # 그룹 상세 + 멤버 목록
│       ├── plan/
│       │   ├── create.mustache           # 약속 생성
│       │   └── detail.mustache           # 약속 상세 + 참가자 목록
│       └── admin/
│           ├── dashboard.mustache        # 관리자 대시보드
│           └── members.mustache          # 회원 목록
│
└── docs/
    ├── CURRENT_CONTEXT.md                # 이 문서
    ├── README.md                         # 프로젝트 개요
    ├── HELP.md                           # 빠른 시작 가이드
    └── 발표자료/
        ├── 기획안.md                     # 전체 비전 + SSR 데모 구현 현황
        ├── ERD_dbdiagram.txt             # 데이터베이스 ERD
        └── 프레젠테이션.md
```

---

## 🎯 핵심 기능

### 1. 회원 관리 (`MemberViewController`)

| 기능          | URL            | 설명                          |
| ------------- | -------------- | ----------------------------- |
| 로그인        | `GET /login`   | 로그인 페이지                 |
| 로그인 처리   | `POST /login`  | SessionUser 생성 및 세션 저장 |
| 회원가입      | `GET /signup`  | 회원가입 페이지               |
| 회원가입 처리 | `POST /signup` | 신규 회원 등록                |
| 로그아웃      | `GET /logout`  | 세션 무효화                   |

### 2. 그룹 관리 (`GroupViewController`)

| 기능             | URL                | 설명                                  |
| ---------------- | ------------------ | ------------------------------------- |
| 그룹 목록        | `GET /groups`      | 전체 그룹 목록                        |
| 그룹 생성 페이지 | `GET /groups/new`  | 그룹 생성 폼                          |
| 그룹 생성        | `POST /groups`     | 신규 그룹 등록                        |
| 그룹 상세        | `GET /groups/{id}` | 그룹 정보 + **멤버 목록** + 약속 목록 |

**특징**: 그룹 상세 페이지에서 `GroupService.getGroupMembers()`로 멤버 목록 조회 및 표시

### 3. 약속 관리 (`PlanViewController`)

| 기능             | URL                               | 설명                        |
| ---------------- | --------------------------------- | --------------------------- |
| 약속 생성 페이지 | `GET /groups/{groupId}/plans/new` | 약속 생성 폼                |
| 약속 생성        | `POST /groups/{groupId}/plans`    | 신규 약속 등록              |
| 약속 상세        | `GET /plans/{id}`                 | 약속 정보 + **참가자 목록** |
| 약속 삭제        | `POST /plans/{id}/delete`         | 약속 삭제                   |

**특징**: 약속 상세 페이지에서 `PlanService.getParticipants()`로 참가자 목록 조회 및 표시

### 4. 관리자 기능 (`AdminViewController`)

| 기능            | URL                  | 설명                                   |
| --------------- | -------------------- | -------------------------------------- |
| 관리자 대시보드 | `GET /admin`         | 통계 정보 (SessionUser.isAdmin() 체크) |
| 회원 목록       | `GET /admin/members` | 전체 회원 목록                         |

**특징**: 홈 페이지(`index.mustache`)에서 `{{#isAdmin}}` 조건부로 관리자 패널 표시

---

## 🔑 주요 설계

### SessionUser DTO (`com.oath.common.SessionUser`)

```java
public class SessionUser {
    private Long id;
    private String name;
    private String email;
    private String role;  // "ADMIN" or "USER"

    public boolean isAdmin() { return "ADMIN".equals(role); }
    public boolean isUser() { return "USER".equals(role); }
}
```

**사용 위치**: 모든 컨트롤러에서 세션 사용자 정보 조회 시 사용

### 데이터베이스 테이블

| 테이블                 | 설명           | 주요 필드                                                                 |
| ---------------------- | -------------- | ------------------------------------------------------------------------- |
| `members_tb`           | 회원           | id, username, email, role(USER/ADMIN), oathkeeperRank(NOBLE/SERF)         |
| `group_tb`             | 그룹           | id, name, description                                                     |
| `group_member_tb`      | 그룹-멤버 관계 | id, group_id, member_id, joined_at                                        |
| `plan_tb`              | 약속           | id, title, plan_datetime, status(PLANNING/PROGRESS/COMPLETED), place_name |
| `plan_participants_tb` | 약속 참가자    | id, plan_id, member_id, participant_status, movement_status               |
| `plan_status_logs_tb`  | 약속 상태 로그 | id, plan_id, previous_status, new_status, changed_at                      |

---

## 👥 테스트 계정

### 관리자

- **이메일**: admin@oath.com
- **비밀번호**: 1234
- **권한**: 관리자 대시보드 접근, 관리자 패널 표시

### 일반 사용자 (10명)

| 이메일          | 이름   | 등급  | 프리미엄 |
| --------------- | ------ | ----- | -------- |
| user1@oath.com  | 김철수 | NOBLE | ❌       |
| user2@oath.com  | 이영희 | SERF  | ❌       |
| user3@oath.com  | 박민수 | SERF  | ❌       |
| user4@oath.com  | 정수진 | NOBLE | ✅       |
| user6@oath.com  | 강민지 | SERF  | ❌       |
| user7@oath.com  | 최지훈 | NOBLE | ❌       |
| user8@oath.com  | 윤서연 | SERF  | ❌       |
| user9@oath.com  | 장동건 | NOBLE | ✅       |
| user10@oath.com | 한소희 | SERF  | ❌       |

**비밀번호**: 모두 `1234`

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

**H2 콘솔 접속 정보**:

- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (비어있음)

---

## ⚠️ 중요 사항

### 1. data.sql 시퀀스 리셋

`data.sql` 마지막에 시퀀스 리셋 SQL이 포함되어 있어 **Primary Key 중복 오류**가 발생하지 않습니다:

```sql
ALTER TABLE members_tb ALTER COLUMN id RESTART WITH 11;
ALTER TABLE group_tb ALTER COLUMN id RESTART WITH 4;
ALTER TABLE group_member_tb ALTER COLUMN id RESTART WITH 14;
ALTER TABLE plan_tb ALTER COLUMN id RESTART WITH 6;
ALTER TABLE plan_participants_tb ALTER COLUMN id RESTART WITH 14;
```

### 2. Enum 값

- **OathkeeperRank**: `NOBLE`, `SERF`
- **Plan.Status**: `PLANNING`, `CONFIRMED`, `PROGRESS`, `COMPLETED`, `CANCELED`
- **Role**: `USER`, `ADMIN`

### 3. 세션 타임아웃

- 기본 30분 (`application.yml`에서 설정)

---

## 📚 참고 문서

- **README.md**: 전체 프로젝트 개요
- **HELP.md**: 빠른 시작 가이드
- **templates/README.md**: 템플릿 구조 상세 설명
- **docs/발표자료/기획안.md**: 전체 비전 + SSR 데모 구현 현황
- **docs/발표자료/ERD_dbdiagram.txt**: 데이터베이스 ERD

---

**이 문서는 프로젝트의 구조와 기능을 빠르게 파악할 수 있도록 작성되었습니다.**
