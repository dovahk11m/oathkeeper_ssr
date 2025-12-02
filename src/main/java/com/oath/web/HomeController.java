package com.oath.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.oath.common.SessionUser;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(HttpSession session, Model model) {
        SessionUser sessionUser = (SessionUser) session.getAttribute("sessionUser");

        if (sessionUser == null) {
            return "redirect:/login";
        }

        model.addAttribute("memberName", sessionUser.getName());
        model.addAttribute("isAdmin", sessionUser.isAdmin());

        return "index";
    }
}
