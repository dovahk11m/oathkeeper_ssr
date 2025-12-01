# Oathkeeper SSR 프로젝트 README

## 📌 프로젝트 소개

**Oathkeeper SSR**은 복잡한 REST API 기반 Spring Boot 프로젝트를 Server-Side Rendering 아키텍처로 전환한 데모 버전입니다.

### 주요 특징

- ✅ **단순화**: 273개 → 70개 파일 (74% 감소)
- ✅ **SSR**: Mustache 템플릿 엔진 사용
- ✅ **세션 인증**: JWT 대신 세션 기반 인증
- ✅ **H2 DB**: 인메모리 데이터베이스
- ✅ **핵심 기능**: 회원/그룹/약속 관리

---

## 🚀 빠른 시작

### 요구사항

- Java 21
- Gradle

### 실행 방법

```bash
./gradlew bootRun
```

### 접속

- **URL**: http://localhost:8080
- **H2 Console**: http://localhost:8080/h2-console

---

## 🏗️ 기술 스택

- **Framework**: Spring Boot 3.4.10
- **Language**: Java 21
- **Template**: Mustache
- **Database**: H2 (in-memory)
- **Build**: Gradle

---

## ✨ 주요 기능

### 1. 회원 관리

- 회원가입 (이메일 중복 체크)
- 로그인/로그아웃 (세션 기반)

### 2. 그룹 관리

- 그룹 생성
- 그룹 목록 조회
- 그룹 상세 (약속 목록 포함)

### 3. 약속 관리

- 약속 생성 (제목, 일시, 장소)
- 약속 조회
- 약속 삭제

---

## 📂 프로젝트 구조

```
src/main/java/com/oath/
├── OathApplication.java
├── domain/
│   ├── members/
│   ├── groups/
│   └── plan/
└── web/controller/
    ├── MemberViewController.java
    ├── GroupViewController.java
    └── PlanViewController.java

src/main/resources/templates/
├── index.mustache
├── member/
├── group/
└── plan/
```

---

## 📊 데이터베이스

### 핵심 테이블

- `members_tb` - 회원 정보
- `group_tb` - 그룹 정보
- `plan_tb` - 약속 정보
- `plan_participants_tb` - 참가자 정보
- `group_member_tb` - 그룹 멤버 정보

ERD는 `docs/발표자료/ERD_dbdiagram.txt` 참고

---

## 🎨 UI/UX

- **디자인**: 보라색 그라데이션
- **효과**: 글래스모피즘
- **레이아웃**: 카드 기반
- **반응형**: 모바일/데스크톱 대응

---

## 📝 문서

- **프레젠테이션**: `docs/발표자료/프레젠테이션.md`
- **완료 보고서**: `docs/ssr_전환_완료보고서.md`
- **ERD**: `docs/발표자료/ERD_dbdiagram.txt`

---

## 🧪 테스트

### 테스트 계정

- **이메일**: test@test.com
- **비밀번호**: 1234

### 테스트 시나리오

1. 회원가입
2. 로그인
3. 그룹 생성
4. 약속 생성
5. 약속 조회/삭제

---

## 📈 성과

### 코드 단순화

- 파일 수: 74% 감소
- 의존성: 65% 감소
- 복잡도: 대폭 감소

### 개발 효율

- 작업 시간: 1일 완성
- 빌드 시간: 단축
- 유지보수: 용이

---

## 🔮 향후 계획

- 프로필 이미지 업로드
- 약속 수정 기능
- 그룹 멤버 관리
- 참가자 초대 기능

---

## 📄 라이선스

이 프로젝트는 제출용 데모 버전입니다.

---

## 👥 개발자

- **프로젝트**: Oathkeeper SSR
- **기간**: 2025.12.01 (1일)
- **목적**: 제출용 데모

---

**Oathkeeper SSR - 간단하고 명확한 약속 관리 시스템** 🎉
