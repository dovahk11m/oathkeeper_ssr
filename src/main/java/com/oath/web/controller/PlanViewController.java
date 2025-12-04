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
import com.oath.domain.members.domain.Member;
import com.oath.domain.place.Place;
import com.oath.domain.place.service.PlaceService;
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
    private final PlaceService placeService;

    /**
     * 약속 생성 페이지
     */
    @GetMapping("/groups/{groupId}/plans/new")
    public String planCreatePage(@PathVariable Long groupId, HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        // 장소 목록 조회
        List<Place> places = placeService.getAllPlaces();

        model.addAttribute("groupId", groupId);
        model.addAttribute("places", places);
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
            @RequestParam(required = false) Long placeId, HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        try {
            Plan plan = planService.createPlan(groupId, sessionUser.getId(), title, planDatetime,
                    placeId);
            log.info("약속 생성 성공: {}", plan.getTitle());
            return "redirect:/plans/" + plan.getId();
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("groupId", groupId);
            // 에러 발생 시 장소 목록 다시 전달
            List<Place> places = placeService.getAllPlaces();
            model.addAttribute("places", places);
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
        model.addAttribute("isCreator",
                plan.getCreatorMember().getId().equals(sessionUser.getId()));

        return "plan/detail";
    }

    /**
     * 멤버 초대 페이지
     */
    @GetMapping("/plans/{planId}/invite")
    public String invitePage(@PathVariable Long planId, HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        Plan plan = planService.getPlan(planId);
        List<Member> availableMembers = planService.getAvailableMembers(planId);

        model.addAttribute("plan", plan);
        model.addAttribute("availableMembers", availableMembers);
        model.addAttribute("memberName", sessionUser.getName());

        return "plan/invite";
    }

    /**
     * 멤버 초대 처리
     */
    @PostMapping("/plans/{planId}/invite")
    public String inviteMembers(@PathVariable Long planId,
            @RequestParam(required = false) List<Long> memberIds, HttpSession session,
            Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        if (memberIds != null && !memberIds.isEmpty()) {
            for (Long memberId : memberIds) {
                try {
                    planService.addParticipant(planId, memberId);
                    log.info("멤버 초대 성공: planId={}, memberId={}", planId, memberId);
                } catch (Exception e) {
                    log.error("멤버 초대 실패: {}", e.getMessage());
                }
            }
        }

        return "redirect:/plans/" + planId;
    }

    /**
     * 참가자 제거
     */
    @PostMapping("/plans/{planId}/participants/{participantId}/remove")
    public String removeParticipant(@PathVariable Long planId, @PathVariable Long participantId,
            HttpSession session) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        try {
            planService.removeParticipant(planId, participantId);
            log.info("참가자 제거 성공: planId={}, participantId={}", planId, participantId);
        } catch (Exception e) {
            log.error("참가자 제거 실패: {}", e.getMessage());
        }

        return "redirect:/plans/" + planId;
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
