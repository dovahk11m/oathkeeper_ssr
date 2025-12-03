-- ========================================
-- 초기 테스트 데이터 (data.sql)
-- ========================================
-- 작성일: 2025-12-02
-- 설명: Oathkeeper SSR 프로젝트의 초기 테스트 데이터
-- ========================================

-- ========================================
-- 1. 회원 데이터 (members_tb)
-- ========================================
INSERT INTO members_tb (
    id, username, profile_image_url, email, password, role, social_type, status,
    social_id, default_address, default_lat, default_lng, oathkeeper_rank,
    total_late_minutes, total_early_minutes, is_premium, created_at, updated_at,
    last_login, banned_until, email_verification_token, email_verification_token_expiry
) VALUES
-- 관리자 계정
(1, '관리자', NULL, 'admin@oath.com', '1234', 'ADMIN', NULL, 'ACTIVE',
 NULL, '서울특별시 강남구', 37.4979, 127.0276, 'NOBLE', 0, 0, true,
 '2025-01-01 00:00:00', '2025-01-01 00:00:00', '2025-12-02 09:00:00', NULL, NULL, NULL),

-- 일반 사용자들
(2, '김철수', NULL, 'user1@oath.com', '1234', 'USER', NULL, 'ACTIVE',
 NULL, '서울특별시 서초구', 37.4833, 127.0322, 'NOBLE', 15, 30, false,
 '2025-01-15 10:00:00', '2025-01-15 10:00:00', '2025-12-01 14:00:00', NULL, NULL, NULL),

(3, '이영희', NULL, 'user2@oath.com', '1234', 'USER', NULL, 'ACTIVE',
 NULL, '서울특별시 송파구', 37.5145, 127.1060, 'SERF', 5, 20, false,
 '2025-01-20 11:00:00', '2025-01-20 11:00:00', '2025-12-01 16:00:00', NULL, NULL, NULL),

(4, '박민수', NULL, 'user3@oath.com', '1234', 'USER', NULL, 'ACTIVE',
 NULL, '서울특별시 마포구', 37.5663, 126.9779, 'SERF', 30, 10, false,
 '2025-02-01 09:00:00', '2025-02-01 09:00:00', '2025-12-01 18:00:00', NULL, NULL, NULL),

(5, '정수진', NULL, 'user4@oath.com', '1234', 'USER', NULL, 'ACTIVE',
 NULL, '서울특별시 용산구', 37.5326, 126.9900, 'NOBLE', 10, 25, true,
 '2025-02-10 13:00:00', '2025-02-10 13:00:00', '2025-12-02 08:00:00', NULL, NULL, NULL),

(6, '강민지', NULL, 'user6@oath.com', '1234', 'USER', NULL, 'ACTIVE',
 NULL, '서울특별시 강남구', 37.5172, 127.0473, 'SERF', 0, 15, false,
 '2025-02-15 14:00:00', '2025-02-15 14:00:00', '2025-12-02 07:00:00', NULL, NULL, NULL),

(7, '최지훈', NULL, 'user7@oath.com', '1234', 'USER', NULL, 'ACTIVE',
 NULL, '서울특별시 서초구', 37.4959, 127.0289, 'NOBLE', 5, 35, false,
 '2025-02-20 15:00:00', '2025-02-20 15:00:00', '2025-12-02 06:00:00', NULL, NULL, NULL),

(8, '윤서연', NULL, 'user8@oath.com', '1234', 'USER', NULL, 'ACTIVE',
 NULL, '서울특별시 송파구', 37.5048, 127.1144, 'SERF', 8, 18, false,
 '2025-02-25 16:00:00', '2025-02-25 16:00:00', '2025-12-02 05:00:00', NULL, NULL, NULL),

(9, '장동건', NULL, 'user9@oath.com', '1234', 'USER', NULL, 'ACTIVE',
 NULL, '서울특별시 마포구', 37.5511, 126.9882, 'NOBLE', 12, 22, true,
 '2025-03-01 17:00:00', '2025-03-01 17:00:00', '2025-12-02 04:00:00', NULL, NULL, NULL),

(10, '한소희', NULL, 'user10@oath.com', '1234', 'USER', NULL, 'ACTIVE',
 NULL, '서울특별시 용산구', 37.5219, 126.9946, 'SERF', 3, 28, false,
 '2025-03-05 18:00:00', '2025-03-05 18:00:00', '2025-12-02 03:00:00', NULL, NULL, NULL);

-- ========================================
-- 2. 그룹 데이터 (group_tb)
-- ========================================
INSERT INTO group_tb (
    id, name, description, created_at,
    total_plans_completed, total_late_minutes, total_on_time_arrivals,
    total_travel_distance, total_travel_time, summary, summary_status, summary_last_updated_at
) VALUES
(1, '회사 동료들', '같은 회사에서 근무하는 동료들의 모임', '2025-01-15 10:00:00',
 3, 45, 12, 25.5, 180, NULL, NULL, NULL),

(2, '대학 친구들', '대학교 동창 모임', '2025-01-20 11:00:00',
 2, 20, 8, 15.3, 120, NULL, NULL, NULL),

(3, '운동 모임', '주말 등산 및 운동 모임', '2025-02-01 09:00:00',
 1, 10, 5, 8.7, 90, NULL, NULL, NULL);

-- ========================================
-- 3. 그룹 멤버 데이터 (group_member_tb)
-- ========================================
INSERT INTO group_member_tb (id, group_id, member_id, joined_at) VALUES
-- 회사 동료들 그룹
(1, 1, 2, '2025-01-15 10:00:00'),  -- 김철수
(2, 1, 3, '2025-01-15 10:05:00'),  -- 이영희
(3, 1, 4, '2025-01-15 10:10:00'),  -- 박민수
(4, 1, 6, '2025-02-15 14:00:00'),  -- 강민지
(5, 1, 7, '2025-02-20 15:00:00'),  -- 최지훈

-- 대학 친구들 그룹
(6, 2, 2, '2025-01-20 11:00:00'),  -- 김철수
(7, 2, 5, '2025-01-20 11:05:00'),  -- 정수진
(8, 2, 8, '2025-02-25 16:00:00'),  -- 윤서연
(9, 2, 9, '2025-03-01 17:00:00'),  -- 장동건

-- 운동 모임 그룹
(10, 3, 3, '2025-02-01 09:00:00'),  -- 이영희
(11, 3, 4, '2025-02-01 09:05:00'),  -- 박민수
(12, 3, 5, '2025-02-01 09:10:00'),  -- 정수진
(13, 3, 10, '2025-03-05 18:00:00'); -- 한소희

-- ========================================
-- 4. 약속 데이터 (plan_tb)
-- ========================================
INSERT INTO plan_tb (
    id, creator_member_id, group_id, title, plan_datetime, status,
    place_name, place_latitude, place_longitude, late_fine_amount,
    total_late_minutes, total_on_time_arrivals, total_travel_distance, total_travel_time,
    summary, summary_status, created_at, updated_at, completed_at
) VALUES
-- 완료된 약속들
(1, 2, 1, '팀 회식', '2025-11-15 19:00:00', 'COMPLETED',
 '강남역 맛집', 37.4979, 127.0276, 5000,
 15, 2, 8.5, 60,
 NULL, 'NONE', '2025-11-10 10:00:00', '2025-11-15 20:00:00', '2025-11-15 20:00:00'),

(2, 3, 2, '동창회', '2025-11-20 18:00:00', 'COMPLETED',
 '홍대 카페', 37.5563, 126.9236, 3000,
 10, 2, 6.8, 45,
 NULL, 'NONE', '2025-11-15 14:00:00', '2025-11-20 19:00:00', '2025-11-20 19:00:00'),

(3, 4, 3, '주말 등산', '2025-11-25 08:00:00', 'COMPLETED',
 '북한산 입구', 37.6586, 126.9772, 0,
 5, 3, 12.3, 90,
 NULL, 'NONE', '2025-11-20 09:00:00', '2025-11-25 12:00:00', '2025-11-25 12:00:00'),

-- 진행 중인 약속
(4, 2, 1, '프로젝트 회의', '2025-12-05 14:00:00', 'PROGRESS',
 '회사 회의실', 37.4979, 127.0276, 0,
 0, 0, 0.0, 0,
 NULL, 'NONE', '2025-12-01 09:00:00', '2025-12-01 09:00:00', NULL),

-- 예정된 약속
(5, 5, 2, '송년회', '2025-12-20 19:00:00', 'PLANNING',
 '강남역 레스토랑', 37.4979, 127.0276, 10000,
 0, 0, 0.0, 0,
 NULL, 'NONE', '2025-12-02 10:00:00', '2025-12-02 10:00:00', NULL);

-- ========================================
-- 5. 참가자 데이터 (plan_participants_tb)
-- ========================================
INSERT INTO plan_participants_tb (
    id, plan_id, member_id, participant_status, movement_status,
    transport_method, start_address, start_latitude, start_longitude,
    expected_travel_time_minutes, expected_departure_time,
    actual_departure_time, actual_arrival_time, arrival_status, arrival_offset_minutes,
    time_burden_minutes, departure_failure_reason, departed, last_live_ts, share_location_consent
) VALUES
-- 약속 1 (팀 회식) - 완료
(1, 1, 2, 'ACCEPTED', 'ARRIVED', 'TRANSIT', '서울특별시 서초구', 37.4833, 127.0322,
 30, '2025-11-15 18:20:00', '2025-11-15 18:25:00', '2025-11-15 18:50:00', 'ON_TIME', -10, 0, NULL, true, '2025-11-15 18:50:00', true),

(2, 1, 3, 'ACCEPTED', 'ARRIVED', 'WALK', '서울특별시 송파구', 37.5145, 127.1060,
 40, '2025-11-15 18:10:00', '2025-11-15 18:15:00', '2025-11-15 19:10:00', 'LATE', 10, 0, NULL, true, '2025-11-15 19:10:00', true),

(3, 1, 4, 'ACCEPTED', 'ARRIVED', 'CAR', '서울특별시 마포구', 37.5663, 126.9779,
 25, '2025-11-15 18:25:00', '2025-11-15 18:30:00', '2025-11-15 19:05:00', 'LATE', 5, 0, NULL, true, '2025-11-15 19:05:00', true),

-- 약속 2 (동창회) - 완료
(4, 2, 2, 'ACCEPTED', 'ARRIVED', 'TRANSIT', '서울특별시 서초구', 37.4833, 127.0322,
 35, '2025-11-20 17:15:00', '2025-11-20 17:20:00', '2025-11-20 17:55:00', 'ON_TIME', -5, 0, NULL, true, '2025-11-20 17:55:00', true),

(5, 2, 5, 'ACCEPTED', 'ARRIVED', 'WALK', '서울특별시 용산구', 37.5326, 126.9900,
 30, '2025-11-20 17:20:00', '2025-11-20 17:25:00', '2025-11-20 18:05:00', 'LATE', 5, 0, NULL, true, '2025-11-20 18:05:00', true),

-- 약속 3 (주말 등산) - 완료
(6, 3, 3, 'ACCEPTED', 'ARRIVED', 'TRANSIT', '서울특별시 송파구', 37.5145, 127.1060,
 50, '2025-11-25 07:00:00', '2025-11-25 07:05:00', '2025-11-25 07:55:00', 'ON_TIME', -5, 0, NULL, true, '2025-11-25 07:55:00', true),

(7, 3, 4, 'ACCEPTED', 'ARRIVED', 'CAR', '서울특별시 마포구', 37.5663, 126.9779,
 40, '2025-11-25 07:10:00', '2025-11-25 07:15:00', '2025-11-25 08:00:00', 'ON_TIME', 0, 0, NULL, true, '2025-11-25 08:00:00', true),

(8, 3, 5, 'ACCEPTED', 'ARRIVED', 'TRANSIT', '서울특별시 용산구', 37.5326, 126.9900,
 45, '2025-11-25 07:05:00', '2025-11-25 07:10:00', '2025-11-25 08:05:00', 'LATE', 5, 0, NULL, true, '2025-11-25 08:05:00', true),

-- 약속 4 (프로젝트 회의) - 진행 중
(9, 4, 2, 'ACCEPTED', 'HOME', 'TRANSIT', '서울특별시 서초구', 37.4833, 127.0322,
 30, '2025-12-05 13:20:00', NULL, NULL, NULL, NULL, NULL, NULL, false, NULL, true),

(10, 4, 3, 'ACCEPTED', 'HOME', 'WALK', '서울특별시 송파구', 37.5145, 127.1060,
 40, '2025-12-05 13:10:00', NULL, NULL, NULL, NULL, NULL, NULL, false, NULL, true),

(11, 4, 4, 'PENDING', 'HOME', NULL, NULL, NULL, NULL,
 NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, false, NULL, true),

-- 약속 5 (송년회) - 예정
(12, 5, 2, 'ACCEPTED', 'HOME', NULL, NULL, NULL, NULL,
 NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, false, NULL, true),

(13, 5, 5, 'PENDING', 'HOME', NULL, NULL, NULL, NULL,
 NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, false, NULL, true);

-- ========================================
-- 시퀀스 리셋 (Primary Key 중복 방지)
-- ========================================
-- H2 데이터베이스의 AUTO_INCREMENT 시퀀스를 현재 최대값 + 1로 설정
ALTER TABLE members_tb ALTER COLUMN id RESTART WITH 11;
ALTER TABLE group_tb ALTER COLUMN id RESTART WITH 4;
ALTER TABLE group_member_tb ALTER COLUMN id RESTART WITH 14;
ALTER TABLE plan_tb ALTER COLUMN id RESTART WITH 6;
ALTER TABLE plan_participants_tb ALTER COLUMN id RESTART WITH 14;
