package com.oath.domain.groups.service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.oath.common.exception.Exception404;
import com.oath.domain.groups.Group;
import com.oath.domain.groups.GroupMember;
import com.oath.domain.groups.repository.GroupMemberRepository;
import com.oath.domain.groups.repository.GroupRepository;
import com.oath.domain.members.domain.Member;
import com.oath.domain.members.domain.Role;
import com.oath.domain.members.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class GroupService {
    private final GroupRepository groupRepository;
    private final GroupMemberRepository groupMemberRepository;
    private final MemberRepository memberRepository;

    /**
     * 그룹 생성 (생성자를 자동으로 그룹 멤버로 추가)
     */
    public Group createGroup(String name, String description, Long creatorId) {
        Group group = Group.builder().name(name).description(description)
                .createdAt(LocalDateTime.now()).build();

        Group savedGroup = groupRepository.save(group);

        // 생성자를 자동으로 그룹 멤버로 추가
        if (creatorId != null) {
            Member creator = memberRepository.findById(creatorId)
                    .orElseThrow(() -> new Exception404("회원을 찾을 수 없습니다."));

            GroupMember groupMember = GroupMember.builder().group(savedGroup).member(creator)
                    .joinedAt(LocalDateTime.now()).build();

            groupMemberRepository.save(groupMember);
            log.info("그룹 생성자 자동 추가: groupId={}, memberId={}", savedGroup.getId(), creatorId);
        }

        return savedGroup;
    }

    /**
     * 그룹 목록 조회
     */
    @Transactional(readOnly = true)
    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    /**
     * 그룹 상세 조회
     */
    @Transactional(readOnly = true)
    public Group getGroup(Long groupId) {
        return groupRepository.findById(groupId)
                .orElseThrow(() -> new Exception404("그룹을 찾을 수 없습니다."));
    }

    /**
     * 그룹 멤버 목록 조회
     */
    @Transactional(readOnly = true)
    public List<GroupMember> getGroupMembers(Long groupId) {
        return groupMemberRepository.findByGroupId(groupId);
    }

    /**
     * 그룹에 멤버 추가
     */
    public GroupMember addMember(Long groupId, Long memberId) {
        Group group = getGroup(groupId);
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new Exception404("회원을 찾을 수 없습니다."));

        // 이미 그룹 멤버인지 확인
        boolean alreadyMember = groupMemberRepository.findByGroupId(groupId).stream()
                .anyMatch(gm -> gm.getMember().getId().equals(memberId));

        if (alreadyMember) {
            throw new IllegalStateException("이미 그룹 멤버입니다.");
        }

        GroupMember groupMember = GroupMember.builder().group(group).member(member)
                .joinedAt(LocalDateTime.now()).build();

        return groupMemberRepository.save(groupMember);
    }

    /**
     * 그룹에서 멤버 제거
     */
    public void removeMember(Long groupId, Long groupMemberId) {
        GroupMember groupMember = groupMemberRepository.findById(groupMemberId)
                .orElseThrow(() -> new Exception404("그룹 멤버를 찾을 수 없습니다."));

        if (!groupMember.getGroup().getId().equals(groupId)) {
            throw new IllegalStateException("해당 그룹의 멤버가 아닙니다.");
        }

        groupMemberRepository.delete(groupMember);
    }

    /**
     * 초대 가능한 멤버 목록 조회 (현재 그룹에 속하지 않은 USER 역할 멤버) 다른 그룹에 속한 멤버도 초대 가능
     */
    @Transactional(readOnly = true)
    public List<Member> getAvailableMembers(Long groupId) {
        // 이미 현재 그룹에 속한 멤버 ID 목록
        List<Long> groupMemberIds = groupMemberRepository.findByGroupId(groupId).stream()
                .map(gm -> gm.getMember().getId()).toList();

        log.info("그룹 {} 초대 가능 멤버 조회 - 현재 그룹 멤버 IDs: {}", groupId, groupMemberIds);

        // 전체 회원 중 현재 그룹에 속하지 않고 USER 역할인 멤버만 필터링
        List<Member> availableMembers = memberRepository.findAll().stream()
                .filter(member -> Role.USER.equals(member.getRole()))
                .filter(member -> !groupMemberIds.contains(member.getId())).toList();

        log.info("그룹 {} 초대 가능 멤버 수: {}, 멤버 목록: {}", groupId, availableMembers.size(),
                availableMembers.stream().map(Member::getUsername).toList());

        return availableMembers;
    }
}
