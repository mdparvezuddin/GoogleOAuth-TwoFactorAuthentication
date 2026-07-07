package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/")
    public String home() {
        return "login";
    }

    @GetMapping("/two-step")
    public String twoStepPage(HttpSession session) {
        session.setAttribute("otp", "123456");
        return "two-step";
    }

    @GetMapping("/verify")
    public String verifyOtp(String code, HttpSession session) {
        String otp = (String) session.getAttribute("otp");

        if (otp != null && otp.equals(code)) {
            session.setAttribute("twoStepVerified", true);
            return "redirect:/welcome";
        }

        return "redirect:/two-step?error";
    }

    @GetMapping("/welcome")
    public String welcome(HttpSession session) {
        Boolean verified = (Boolean) session.getAttribute("twoStepVerified");

        if (verified == null || !verified) {
            return "redirect:/two-step";
        }

        return "welcome";
    }
}