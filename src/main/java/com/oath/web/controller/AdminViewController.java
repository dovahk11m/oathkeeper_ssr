package com.oath.web.controller;

import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.oath.domain.groups.Group;
import com.oath.domain.groups.service.GroupService;
import com.oath.domain.members.domain.Member;
import com.oath.domain.members.domain.Role;
import com.oath.domain.members.repository.MemberRepository;
import com.oath.domain.plan.service.PlanService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
@Slf4j
public class AdminViewController {
    private final MemberRepository memberRepository;
    private final GroupService groupService;
    private final PlanService planService;

    /**
     * 관리자 대시보드
     */
    @GetMapping
    public String adminDashboard(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        long totalMembers = memberRepository.count();
        List<Group> groups = groupService.getAllGroups();
        long totalGroups = groups.size();

        // 전체 약속 수 계산
        long totalPlans = groups.stream()
                .mapToLong(group -> planService.getPlansByGroup(group.getId()).size()).sum();

        model.addAttribute("totalMembers", totalMembers);
        model.addAttribute("totalGroups", totalGroups);
        model.addAttribute("totalPlans", totalPlans);
        model.addAttribute("memberName", session.getAttribute("memberName"));

        return "admin/dashboard";
    }

    /**
     * 회원 목록
     */
    @GetMapping("/members")
    public String memberList(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        List<Member> members = memberRepository.findAll();
        model.addAttribute("members", members);
        model.addAttribute("memberName", session.getAttribute("memberName"));

        return "admin/members";
    }

    /**
     * 관리자 권한 체크
     */
    private boolean isAdmin(HttpSession session) {
        Long memberId = (Long) session.getAttribute("memberId");
        if (memberId == null) {
            return false;
        }

        Member member = memberRepository.findById(memberId).orElse(null);
        return member != null && member.getRole() == Role.ADMIN;
    }
}
