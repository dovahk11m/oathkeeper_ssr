package com.oath.domain.members.domain;

import java.time.LocalDateTime;
import java.util.UUID;
import com.oath.domain.members.OathkeeperRank;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "members_tb")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Lob
    private String profileImageUrl;

    @Column(unique = true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Role role = Role.USER;

    @Enumerated(EnumType.STRING)
    private SocialType socialType;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Status status = Status.ACTIVE;

    private String socialId;

    private String defaultAddress; // 기본 주소
    private Double defaultLat; // 기본 위도
    private Double defaultLng; // 기본 경도

    @Enumerated(EnumType.STRING)
    private OathkeeperRank oathkeeperRank;

    private Integer totalLateMinutes;

    private Integer totalEarlyMinutes;

    private boolean isPremium;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private LocalDateTime lastLogin;

    private LocalDateTime bannedUntil;

    private String emailVerificationToken;
    private LocalDateTime emailVerificationTokenExpiry;

    public void updateInfo(String username, String profileImageUrl, String defaultAddress) {
        if (username != null)
            this.username = username;
        if (profileImageUrl != null)
            this.profileImageUrl = profileImageUrl;
        if (defaultAddress != null)
            this.defaultAddress = defaultAddress;
    }

    public void updatePassword(String encodedPassword) {
        this.password = encodedPassword;
    }

    public void deactivate() {
        this.status = Status.DEACTIVATED;
    }

    public void inactive() {
        this.status = Status.INACTIVE;
    }

    public void activate() {
        this.status = Status.ACTIVE;
        this.emailVerificationToken = null; // 인증 완료 후 토큰은 제거
        this.emailVerificationTokenExpiry = null;
    }

    public void suspend() {
        this.status = Status.SUSPENDED;
    }

    public boolean isActive() {
        return this.status == Status.ACTIVE;
    }

    public void generateEmailVerificationToken() {
        this.emailVerificationToken = UUID.randomUUID().toString();
        this.emailVerificationTokenExpiry = LocalDateTime.now().plusHours(24); // 토큰 유효기간 24시간
    }
}
