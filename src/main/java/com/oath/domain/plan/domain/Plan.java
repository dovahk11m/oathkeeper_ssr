package com.oath.domain.plan.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.geo.Point;
import com.oath.domain.groups.Group;
import com.oath.domain.members.domain.Member;
import com.oath.domain.place.Place;
import com.oath.domain.plan.Status;
import com.oath.domain.plan.SummaryStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "plan_tb")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_member_id", nullable = false)
    private Member creatorMember;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private Group group;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "plan_datetime", nullable = false)
    private LocalDateTime planDatetime;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status;

    // 장소 정보 (Place 엔티티 연결)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "place_id")
    private Place place;

    // 기존 장소 정보 필드 (호환성 유지)
    @Column(name = "place_name")
    private String placeName;

    @Column(name = "place_latitude")
    private Double placeLatitude;

    @Column(name = "place_longitude")
    private Double placeLongitude;

    @Column(name = "late_fine_amount")
    private Long lateFineAmount;

    // --- 개별 약속 통계 필드 추가 ---
    @ColumnDefault("0")
    @Column(nullable = false)
    private Integer totalLateMinutes = 0;

    @ColumnDefault("0")
    @Column(nullable = false)
    private Integer totalOnTimeArrivals = 0;

    @ColumnDefault("0.0")
    @Column(nullable = false)
    private Double totalTravelDistance = 0.0;

    @ColumnDefault("0")
    @Column(nullable = false)
    private Integer totalTravelTime = 0; // 분 단위

    // --- AI 요약 보고서 필드 추가 ---
    @Column(columnDefinition = "TEXT")
    private String summary;

    @Enumerated(EnumType.STRING)
    @Column(name = "summary_status", nullable = false)
    private SummaryStatus summaryStatus = SummaryStatus.NONE;

    // 참가자 목록
    @OneToMany(mappedBy = "plan", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Participant> participants = new ArrayList<>();

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Builder
    public Plan(Member creatorMember, Group group, String title, LocalDateTime planDatetime,
            Status status, Long lateFineAmount, Place place, String placeName, Double placeLatitude,
            Double placeLongitude) {
        this.creatorMember = creatorMember;
        this.group = group;
        this.title = title;
        this.planDatetime = planDatetime;
        this.status = status;
        this.lateFineAmount = lateFineAmount;
        this.place = place;
        this.placeName = placeName;
        this.placeLatitude = placeLatitude;
        this.placeLongitude = placeLongitude;
    }

    public void update(String title, LocalDateTime planDatetime, Status status) {
        if (title != null)
            this.title = title;
        if (planDatetime != null)
            this.planDatetime = planDatetime;
        if (status != null)
            this.status = status;
    }

    public void confirmPlace(String placeName, Point location) {
        this.placeName = placeName;
        if (location == null) {
            this.placeLatitude = null;
            this.placeLongitude = null;
        } else {
            // x=위도 y=경도
            this.placeLatitude = location.getY();
            this.placeLongitude = location.getX();
        }
    }

    // 약속 완료 처리
    public void complete() {
        this.status = Status.COMPLETED;
        this.completedAt = LocalDateTime.now();
    }

    // 약속 완료 여부 확인
    public boolean isCompleted() {
        return this.status == Status.COMPLETED && this.completedAt != null;
    }

    public void updateStatistics(Integer totalLateMinutes, Integer totalOnTimeArrivals,
            Double totalTravelDistance, Integer totalTravelTime) {
        this.totalLateMinutes = totalLateMinutes;
        this.totalOnTimeArrivals = totalOnTimeArrivals;
        this.totalTravelDistance = totalTravelDistance;
        this.totalTravelTime = totalTravelTime;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setSummaryStatus(SummaryStatus summaryStatus) {
        this.summaryStatus = summaryStatus;
    }

    // 계산/조회 편의용: DB의 위도/경도를 Spring Data Point로 변환
    @Transient
    public Point getPlaceLocation() {
        if (placeLatitude == null || placeLongitude == null)
            return null;
        return new Point(placeLongitude, placeLatitude);
    }

    public enum Polarity {
        POSITIVE, NEGATIVE
    }

    public enum Option {
        TOTAL, // 한명이 희생
        EQUAL // 동등
    }

}
