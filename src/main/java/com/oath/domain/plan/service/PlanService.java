package com.oath.domain.plan.service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.oath.common.exception.Exception404;
import com.oath.domain.groups.Group;
import com.oath.domain.groups.repository.GroupRepository;
import com.oath.domain.members.domain.Member;
import com.oath.domain.members.repository.MemberRepository;
import com.oath.domain.plan.Status;
import com.oath.domain.plan.domain.Participant;
import com.oath.domain.plan.domain.Plan;
import com.oath.domain.plan.repository.ParticipantRepository;
import com.oath.domain.plan.repository.PlanJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PlanService {
    private final PlanJpaRepository planRepository;
    private final GroupRepository groupRepository;
    private final MemberRepository memberRepository;
    private final ParticipantRepository participantRepository;

    /**
     * 약속 생성
     */
    public Plan createPlan(Long groupId, Long creatorId, String title, LocalDateTime planDatetime,
            String placeName) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new Exception404("그룹을 찾을 수 없습니다."));

        Member creator = memberRepository.findById(creatorId)
                .orElseThrow(() -> new Exception404("회원을 찾을 수 없습니다."));

        Plan plan = Plan.builder().group(group).creatorMember(creator).title(title)
                .planDatetime(planDatetime).status(Status.PLANNING).placeName(placeName).build();

        return planRepository.save(plan);
    }

    /**
     * 그룹의 약속 목록 조회
     */
    @Transactional(readOnly = true)
    public List<Plan> getPlansByGroup(Long groupId) {
        return planRepository.findByGroupId(groupId);
    }

    /**
     * 약속 상세 조회
     */
    @Transactional(readOnly = true)
    public Plan getPlan(Long planId) {
        return planRepository.findById(planId)
                .orElseThrow(() -> new Exception404("약속을 찾을 수 없습니다."));
    }

    /**
     * 약속 참가자 목록 조회
     */
    @Transactional(readOnly = true)
    public List<Participant> getParticipants(Long planId) {
        return participantRepository.findByPlanId(planId);
    }

    /**
     * 약속 수정
     */
    public Plan updatePlan(Long planId, String title, LocalDateTime planDatetime) {
        Plan plan = getPlan(planId);
        plan.update(title, planDatetime, null);
        return plan;
    }

    /**
     * 약속 삭제
     */
    public void deletePlan(Long planId) {
        Plan plan = getPlan(planId);
        planRepository.delete(plan);
    }
}
