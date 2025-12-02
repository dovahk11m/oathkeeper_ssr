# Oathkeeper SSR - 빠른 시작 가이드

## 🚀 5분 안에 시작하기

### 1단계: 서버 실행

```powershell
./gradlew bootRun
```

### 2단계: 브라우저 접속

```
http://localhost:8080
```

### 3단계: 로그인

| 계정   | 이메일         | 비밀번호 |
| ------ | -------------- | -------- |
| 관리자 | admin@oath.com | 1234     |
| 사용자 | user1@oath.com | 1234     |

---

## 📚 주요 링크

### 웹 페이지

- **홈**: http://localhost:8080
- **로그인**: http://localhost:8080/login
- **그룹 목록**: http://localhost:8080/groups
- **관리자**: http://localhost:8080/admin

### 개발 도구

- **H2 콘솔**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: (비어있음)

---

## 🛠️ 기술 스택

- **Java**: 21
- **Spring Boot**: 3.4.10
- **Template**: Mustache
- **Database**: H2 (in-memory)
- **Build**: Gradle

---

## 📖 참고 문서

### Spring Boot 공식 문서

- [Spring Boot Reference](https://docs.spring.io/spring-boot/3.4.10/reference/)
- [Spring Web MVC](https://docs.spring.io/spring-boot/3.4.10/reference/web/servlet.html)
- [Spring Data JPA](https://docs.spring.io/spring-boot/3.4.10/reference/data/sql.html#data.sql.jpa-and-spring-data)
- [Validation](https://docs.spring.io/spring-boot/3.4.10/reference/io/validation.html)

### Gradle

- [Official Gradle Documentation](https://docs.gradle.org)
- [Spring Boot Gradle Plugin](https://docs.spring.io/spring-boot/3.4.10/gradle-plugin)

### 튜토리얼

- [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
- [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
- [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)
- [Validation](https://spring.io/guides/gs/validating-form-input/)

---

## 🔧 개발 도구

### Gradle 명령어

```powershell
# 서버 실행
./gradlew bootRun

# 빌드 (테스트 제외)
./gradlew build -x test

# 클린 빌드
./gradlew clean build

# 캐시 정리 후 재빌드
./gradlew clean build --refresh-dependencies
```

### IDE 설정

#### IntelliJ IDEA

1. `File` → `Open` → `build.gradle` 선택
2. `OathApplication.java` 우클릭 → `Run`

#### VS Code

1. Java Extension Pack 설치
2. `OathApplication.java` 열기
3. `Run` 버튼 클릭

---

## 🐛 문제 해결

### 서버가 시작되지 않을 때

```powershell
# 1. 캐시 정리
Remove-Item -Recurse -Force .gradle, .idea, bin, out, build

# 2. 재빌드
./gradlew clean build --refresh-dependencies

# 3. 서버 실행
./gradlew bootRun
```

### 포트 충돌 (8080)

`application.yml`에서 포트 변경:

```yaml
server:
  port: 8081 # 원하는 포트 번호
```

### 데이터베이스 초기화

서버 재시작 시 자동으로 초기화됩니다 (`ddl-auto: create`).

---

## 📂 프로젝트 구조

```
src/
├── main/
│   ├── java/com/oath/
│   │   ├── OathApplication.java    # 메인 클래스
│   │   ├── domain/                 # 도메인 계층
│   │   └── web/                    # 웹 계층
│   └── resources/
│       ├── application.yml         # 설정
│       ├── data.sql                # 초기 데이터
│       └── templates/              # Mustache 템플릿
└── test/                           # 테스트 코드
```

---

## 📝 추가 문서

- **README.md**: 전체 프로젝트 개요
- **docs/CURRENT_CONTEXT.md**: 현재 작업 컨텍스트
- **docs/ssr*전환*완료보고서.md**: SSR 전환 완료 보고서
- **docs/1202*data.sql*설명.md**: 초기 데이터 설명

---

## 🆘 도움이 필요하신가요?

1. **README.md** 전체 문서 확인
2. **docs/CURRENT_CONTEXT.md** 현재 상태 확인
3. **docs/** 디렉토리의 문제 해결 가이드 참고

---

**Happy Coding! 🎉**
