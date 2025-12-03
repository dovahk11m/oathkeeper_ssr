package com.oath.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.oath.common.SessionUser;
import com.oath.domain.members.domain.Member;
import com.oath.domain.members.service.MemberService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequiredArgsConstructor
@Slf4j
public class MemberViewController {
    private final MemberService memberService;

    /**
     * 로그인 페이지
     */
    @GetMapping("/login")
    public String loginPage() {
        return "member/login";
    }

    /**
     * 로그인 처리
     */
    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password,
            HttpSession session, Model model) {
        try {
            Member member = memberService.login(email, password);

            // SessionUser 객체 생성 및 세션에 저장
            SessionUser sessionUser = new SessionUser(member.getId(), member.getUsername(),
                    member.getEmail(), member.getRole().name());
            session.setAttribute("sessionUser", sessionUser);

            log.info("로그인 성공: {}", member.getEmail());

            // 권한에 따라 다른 페이지로 리다이렉트
            if (sessionUser.isAdmin()) {
                return "redirect:/admin"; // 관리자 → 대시보드
            } else {
                return "redirect:/groups"; // 일반 사용자 → 그룹 목록
            }
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "member/login";
        }
    }

    /**
     * 회원가입 페이지
     */
    @GetMapping("/signup")
    public String signupPage() {
        return "member/signup";
    }

    /**
     * 회원가입 처리
     */
    @PostMapping("/signup")
    public String signup(@RequestParam String username, @RequestParam String email,
            @RequestParam String password, Model model) {
        try {
            memberService.signup(username, email, password);
            log.info("회원가입 성공: {}", email);

            return "redirect:/login";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "member/signup";
        }
    }

    /**
     * 로그아웃
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        log.info("로그아웃 성공");
        return "redirect:/login";
    }
}
