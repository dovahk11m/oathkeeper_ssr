package com.oath.domain.plan.service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.oath.common.exception.Exception404;
import com.oath.domain.groups.Group;
import com.oath.domain.groups.repository.GroupRepository;
import com.oath.domain.groups.service.GroupService;
import com.oath.domain.members.domain.Member;
import com.oath.domain.members.domain.Role;
import com.oath.domain.members.repository.MemberRepository;
import com.oath.domain.place.Place;
import com.oath.domain.place.repository.PlaceRepository;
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
    private final PlaceRepository placeRepository;
    private final GroupService groupService;

    /**
     * 약속 생성
     */
    public Plan createPlan(Long groupId, Long creatorId, String title, LocalDateTime planDatetime,
            Long placeId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new Exception404("그룹을 찾을 수 없습니다."));

        Member creator = memberRepository.findById(creatorId)
                .orElseThrow(() -> new Exception404("회원을 찾을 수 없습니다."));

        // Place 조회 (선택 사항)
        Place place = null;
        String placeName = null;
        if (placeId != null) {
            place = placeRepository.findById(placeId)
                    .orElseThrow(() -> new Exception404("장소를 찾을 수 없습니다."));
            placeName = place.getName(); // 호환성을 위해 placeName도 설정
        }

        Plan plan = Plan.builder().group(group).creatorMember(creator).title(title)
                .planDatetime(planDatetime).status(Status.PLANNING).place(place)
                .placeName(placeName).build();

        Plan savedPlan = planRepository.save(plan);

        // 생성자를 자동으로 참가자로 추가
        Participant participant = Participant.builder().plan(savedPlan).member(creator)
                .participantStatus(com.oath.domain.plan.ParticipantStatus.ACCEPTED)
                .movementStatus(com.oath.domain.plan.MovementStatus.HOME).build();

        participantRepository.save(participant);

        return savedPlan;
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

    /**
     * 약속에 참가자 추가 (멤버 초대)
     */
    public Participant addParticipant(Long planId, Long memberId) {
        Plan plan = getPlan(planId);
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new Exception404("회원을 찾을 수 없습니다."));

        // 이미 참가 중인지 확인
        boolean alreadyParticipating = participantRepository.findByPlanId(planId).stream()
                .anyMatch(p -> p.getMember().getId().equals(memberId));

        if (alreadyParticipating) {
            throw new IllegalStateException("이미 참가 중인 멤버입니다.");
        }

        Participant participant = Participant.builder().plan(plan).member(member)
                .participantStatus(com.oath.domain.plan.ParticipantStatus.ACCEPTED)
                .movementStatus(com.oath.domain.plan.MovementStatus.HOME).build();

        return participantRepository.save(participant);
    }

    /**
     * 약속에서 참가자 제거
     */
    public void removeParticipant(Long planId, Long participantId) {
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new Exception404("참가자를 찾을 수 없습니다."));

        if (!participant.getPlan().getId().equals(planId)) {
            throw new IllegalStateException("해당 약속의 참가자가 아닙니다.");
        }

        participantRepository.delete(participant);
    }

    /**
     * 초대 가능한 멤버 목록 조회 (그룹 멤버 중 아직 참가하지 않은 USER 역할 멤버)
     */
    @Transactional(readOnly = true)
    public List<Member> getAvailableMembers(Long planId) {
        Plan plan = getPlan(planId);
        Long groupId = plan.getGroup().getId();

        // 그룹의 모든 멤버 조회 (GroupService 사용)
        List<Member> groupMembers =
                groupService.getGroupMembers(groupId).stream().map(gm -> gm.getMember()).toList();

        // 이미 참가 중인 멤버 ID 목록
        List<Long> participantMemberIds = participantRepository.findByPlanId(planId).stream()
                .map(p -> p.getMember().getId()).toList();

        // 그룹 멤버 중 참가하지 않고 USER 역할인 멤버만 필터링
        return groupMembers.stream()
                .filter(member -> !participantMemberIds.contains(member.getId()))
                .filter(member -> Role.USER.equals(member.getRole())).toList();
    }
}
