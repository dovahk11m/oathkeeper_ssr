# Templates 디렉토리 구조

```
templates/
│
├── index.mustache                      // 홈페이지 (로그인 후 메인 화면)
│
├── member/
│   ├── login.mustache                  // 로그인 페이지
│   └── signup.mustache                 // 회원가입 페이지
│
├── group/
│   ├── list.mustache                   // 그룹 목록 페이지
│   ├── create.mustache                 // 그룹 생성 페이지
│   └── detail.mustache                 // 그룹 상세 페이지 (약속 목록 포함)
│
├── plan/
│   ├── create.mustache                 // 약속 생성 페이지
│   └── detail.mustache                 // 약속 상세 페이지
│
└── admin/
    ├── dashboard.mustache              // 관리자 대시보드
    └── members.mustache                // 전체 회원 목록 관리 페이지
```

---

## 📄 페이지별 상세 설명

### 🏠 메인

- **index.mustache** (`/`)
  - 로그인 후 표시되는 홈페이지
  - 그룹 관리, 관리자 페이지 링크 제공

### 👤 회원 (member/)

- **login.mustache** (`/login`)

  - 로그인 페이지
  - 이메일/비밀번호 입력 폼

- **signup.mustache** (`/signup`)
  - 회원가입 페이지
  - 이름, 이메일, 비밀번호 입력 폼

### 👥 그룹 (group/)

- **list.mustache** (`/groups`)

  - 내가 속한 그룹 목록
  - 그룹 생성 버튼

- **create.mustache** (`/groups/new`)

  - 새 그룹 생성 페이지
  - 그룹명, 설명 입력 폼

- **detail.mustache** (`/groups/{groupId}`)
  - 그룹 상세 정보
  - 그룹 내 약속 목록
  - 약속 생성 버튼

### 📅 약속 (plan/)

- **create.mustache** (`/groups/{groupId}/plans/new`)

  - 새 약속 생성 페이지
  - 제목, 일시, 장소 입력 폼

- **detail.mustache** (`/plans/{planId}`)
  - 약속 상세 정보
  - 참가자 목록
  - 약속 삭제 버튼

### ⚙️ 관리자 (admin/)

- **dashboard.mustache** (`/admin`)

  - 관리자 대시보드
  - 전체 통계 및 관리 메뉴

- **members.mustache** (`/admin/members`)
  - 전체 회원 목록
  - 회원 상태 관리

---

## 🔗 페이지 흐름

```
로그인 (/login)
    ↓
홈페이지 (/)
    ↓
┌───────────────┬──────────────┐
│               │              │
그룹 목록      관리자         로그아웃
(/groups)      (/admin)       (/logout)
    ↓              ↓
그룹 상세      회원 목록
    ↓
약속 생성/상세
```

---

## 📝 URL 매핑

| 템플릿 파일              | URL                           | 설명            |
| ------------------------ | ----------------------------- | --------------- |
| index.mustache           | `/`                           | 홈페이지        |
| member/login.mustache    | `/login`                      | 로그인          |
| member/signup.mustache   | `/signup`                     | 회원가입        |
| group/list.mustache      | `/groups`                     | 그룹 목록       |
| group/create.mustache    | `/groups/new`                 | 그룹 생성       |
| group/detail.mustache    | `/groups/{groupId}`           | 그룹 상세       |
| plan/create.mustache     | `/groups/{groupId}/plans/new` | 약속 생성       |
| plan/detail.mustache     | `/plans/{planId}`             | 약속 상세       |
| admin/dashboard.mustache | `/admin`                      | 관리자 대시보드 |
| admin/members.mustache   | `/admin/members`              | 회원 관리       |
