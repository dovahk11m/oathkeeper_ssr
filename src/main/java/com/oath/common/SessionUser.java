package com.oath.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 세션에 저장되는 사용자 정보를 담는 DTO
 */
@Getter
@AllArgsConstructor
public class SessionUser {

    private Long id;
    private String name;
    private String email;
    private String role;

    /**
     * 관리자 여부 확인
     * 
     * @return ADMIN 역할이면 true, 아니면 false
     */
    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }

    /**
     * 일반 사용자 여부 확인
     * 
     * @return USER 역할이면 true, 아니면 false
     */
    public boolean isUser() {
        return "USER".equals(role);
    }
}
