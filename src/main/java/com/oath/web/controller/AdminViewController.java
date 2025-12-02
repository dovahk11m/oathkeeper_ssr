package com.oath.web.controller;

import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.oath.common.SessionUser;
import com.oath.domain.groups.Group;
import com.oath.domain.groups.service.GroupService;
import com.oath.domain.members.domain.Member;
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
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null || !sessionUser.isAdmin()) {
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
        model.addAttribute("memberName", sessionUser.getName());

        return "admin/dashboard";
    }

    /**
     * 회원 목록
     */
    @GetMapping("/members")
    public String memberList(HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null || !sessionUser.isAdmin()) {
            return "redirect:/login";
        }

        List<Member> members = memberRepository.findAll();
        model.addAttribute("members", members);
        model.addAttribute("memberName", sessionUser.getName());

        return "admin/members";
    }
}
