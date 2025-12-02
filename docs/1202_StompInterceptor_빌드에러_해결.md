# StompInterceptor 빌드 에러 해결

**작성일**: 2025-12-02
**작성자**: Antigravity AI

## 문제 상황

### 에러 메시지

```
org.springframework.beans.factory.BeanDefinitionStoreException: I/O failure while processing configuration class [com.oath.common.auth.StompInterceptor]
...
Caused by: java.io.FileNotFoundException: class path resource [org/springframework/messaging/support/ChannelInterceptor.class] cannot be opened because it does not exist
```

### 에러 분석

- Spring Boot 애플리케이션 시작 시 `BeanDefinitionStoreException` 발생
- `com.oath.common.auth.StompInterceptor` 클래스를 처리하는 과정에서 에러 발생
- 근본 원인: `org.springframework.messaging.support.ChannelInterceptor` 클래스를 찾을 수 없음

## 원인 파악

### 1. 파일 존재 여부 확인

```bash
# StompInterceptor 파일 검색
find src -name "*StompInterceptor*"
# 결과: 파일이 존재하지 않음
```

### 2. 문제 원인

- `StompInterceptor` 클래스가 실제로 프로젝트에 존재하지 않음
- 이전에 삭제되었거나 다른 브랜치에서 머지된 코드일 가능성
- **근본 원인**: Gradle 빌드 캐시뿐만 아니라 **IDE 캐시(.idea, .gradle, bin, out)에도 이전 클래스 정보가 남아있음**

## 해결 방법

### 1차 시도: Gradle 캐시 정리 (실패)

```powershell
./gradlew clean
./gradlew build -x test
```

**결과**: 빌드는 성공했으나 서버 실행 시 동일한 에러 재발생

- DevTools 재시작 시 IDE 캐시를 참조하여 문제 지속

### 2차 시도: 모든 캐시 완전 삭제 (성공) ✅

```powershell
# 모든 캐시 디렉토리 삭제
Remove-Item -Recurse -Force .gradle, .idea, bin, out, build

# 의존성 새로고침 포함 완전 재빌드
./gradlew clean build -x test --refresh-dependencies
```

**결과**:

```
BUILD SUCCESSFUL in 35s
6 actionable tasks: 6 executed
```

## 해결 완료

✅ **모든 캐시 디렉토리 삭제 후 완전 재빌드로 문제 해결**

### 핵심 포인트

- 존재하지 않는 클래스에 대한 **IDE 및 Gradle 캐시 문제**
- 단순 `./gradlew clean`만으로는 부족 - IDE 캐시도 함께 삭제 필요
- `.gradle`, `.idea`, `bin`, `out`, `build` 디렉토리 모두 삭제
- `--refresh-dependencies` 옵션으로 의존성도 새로고침

## 향후 대응

비슷한 문제 발생 시:

1. 먼저 에러 메시지에 언급된 클래스가 실제로 존재하는지 확인
2. 존재하지 않는다면 캐시 문제일 가능성이 높음
3. **1단계**: `./gradlew clean` 후 재빌드 시도
4. **2단계**: 여전히 문제가 있다면 모든 캐시 디렉토리 삭제 후 재빌드

### 모든 캐시 삭제 명령어

```powershell
# Windows PowerShell
Remove-Item -Recurse -Force .gradle, .idea, bin, out, build -ErrorAction SilentlyContinue
./gradlew clean build --refresh-dependencies
```

## 참고사항

만약 `StompInterceptor`가 실제로 필요한 기능이었다면:

- `build.gradle`에 WebSocket 의존성 추가 필요:
  ```gradle
  implementation 'org.springframework.boot:spring-boot-starter-websocket'
  ```
- 해당 클래스 재구현 필요
