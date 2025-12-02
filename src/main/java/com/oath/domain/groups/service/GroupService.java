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
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class GroupService {
    private final GroupRepository groupRepository;
    private final GroupMemberRepository groupMemberRepository;

    /**
     * 그룹 생성
     */
    public Group createGroup(String name, String description) {
        Group group = Group.builder().name(name).description(description)
                .createdAt(LocalDateTime.now()).build();

        return groupRepository.save(group);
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
}
