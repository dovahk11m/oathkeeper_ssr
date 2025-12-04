package com.oath.domain.place;

import java.time.LocalDateTime;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "place_tb")
@EntityListeners(AuditingEntityListener.class)
public class Place {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name; // 장소명

    @Column(length = 500)
    private String address; // 주소

    private Double latitude; // 위도

    private Double longitude; // 경도

    @Column(length = 50)
    private String category; // 카테고리 (카페, 음식점, 영화관 등)

    @Column(length = 20)
    private String phone; // 전화번호

    @Column(columnDefinition = "TEXT")
    private String description; // 설명

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    // 비즈니스 메서드
    public void update(String name, String address, String category, String phone,
            String description) {
        if (name != null)
            this.name = name;
        if (address != null)
            this.address = address;
        if (category != null)
            this.category = category;
        if (phone != null)
            this.phone = phone;
        if (description != null)
            this.description = description;
    }
}
