package com.oath.web.controller;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.oath.common.SessionUser;
import com.oath.domain.plan.domain.Participant;
import com.oath.domain.plan.domain.Plan;
import com.oath.domain.plan.service.PlanService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequiredArgsConstructor
@Slf4j
public class PlanViewController {
    private final PlanService planService;

    /**
     * 약속 생성 페이지
     */
    @GetMapping("/groups/{groupId}/plans/new")
    public String planCreatePage(@PathVariable Long groupId, HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        model.addAttribute("groupId", groupId);
        model.addAttribute("memberName", sessionUser.getName());
        return "plan/create";
    }

    /**
     * 약속 생성 처리
     */
    @PostMapping("/groups/{groupId}/plans")
    public String createPlan(@PathVariable Long groupId, @RequestParam String title,
            @RequestParam @DateTimeFormat(
                    pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime planDatetime,
            @RequestParam(required = false) String placeName, HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        try {
            Plan plan = planService.createPlan(groupId, sessionUser.getId(), title, planDatetime,
                    placeName);
            log.info("약속 생성 성공: {}", plan.getTitle());
            return "redirect:/plans/" + plan.getId();
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("groupId", groupId);
            return "plan/create";
        }
    }

    /**
     * 약속 상세 페이지
     */
    @GetMapping("/plans/{planId}")
    public String planDetail(@PathVariable Long planId, HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        Plan plan = planService.getPlan(planId);
        List<Participant> participants = planService.getParticipants(planId);

        model.addAttribute("plan", plan);
        model.addAttribute("participants", participants);
        model.addAttribute("memberName", sessionUser.getName());

        return "plan/detail";
    }

    /**
     * 약속 삭제
     */
    @PostMapping("/plans/{planId}/delete")
    public String deletePlan(@PathVariable Long planId, HttpSession session) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        Plan plan = planService.getPlan(planId);
        Long groupId = plan.getGroup().getId();

        planService.deletePlan(planId);
        log.info("약속 삭제 성공: {}", planId);

        return "redirect:/groups/" + groupId;
    }
}
