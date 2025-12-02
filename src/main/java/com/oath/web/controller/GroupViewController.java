package com.oath.web.controller;

import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.oath.common.SessionUser;
import com.oath.domain.groups.Group;
import com.oath.domain.groups.GroupMember;
import com.oath.domain.groups.service.GroupService;
import com.oath.domain.plan.domain.Plan;
import com.oath.domain.plan.service.PlanService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequiredArgsConstructor
@Slf4j
public class GroupViewController {
    private final GroupService groupService;
    private final PlanService planService;

    /**
     * 그룹 목록 페이지
     */
    @GetMapping("/groups")
    public String groupList(HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        List<Group> groups = groupService.getAllGroups();
        model.addAttribute("groups", groups);
        model.addAttribute("memberName", sessionUser.getName());

        return "group/list";
    }

    /**
     * 그룹 생성 페이지
     */
    @GetMapping("/groups/new")
    public String groupCreatePage(HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        model.addAttribute("memberName", sessionUser.getName());
        return "group/create";
    }

    /**
     * 그룹 생성 처리
     */
    @PostMapping("/groups")
    public String createGroup(@RequestParam String name,
            @RequestParam(required = false) String description, HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        try {
            Group group = groupService.createGroup(name, description);
            log.info("그룹 생성 성공: {}", group.getName());
            return "redirect:/groups/" + group.getId();
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "group/create";
        }
    }

    /**
     * 그룹 상세 페이지 (약속 목록 포함)
     */
    @GetMapping("/groups/{groupId}")
    public String groupDetail(@PathVariable Long groupId, HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        Group group = groupService.getGroup(groupId);
        List<Plan> plans = planService.getPlansByGroup(groupId);
        List<GroupMember> groupMembers = groupService.getGroupMembers(groupId);

        model.addAttribute("group", group);
        model.addAttribute("plans", plans);
        model.addAttribute("groupMembers", groupMembers);
        model.addAttribute("memberName", sessionUser.getName());

        return "group/detail";
    }
}
