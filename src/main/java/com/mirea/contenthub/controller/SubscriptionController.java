package com.mirea.contenthub.controller;

import com.mirea.contenthub.model.User;
import com.mirea.contenthub.repository.SubscriptionPlanRepository;
import com.mirea.contenthub.service.SubscriptionService;
import com.mirea.contenthub.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionPlanRepository planRepository;
    private final SubscriptionService subscriptionService;
    private final UserService userService;

    @GetMapping("/plans")
    public String plans(Model model, Authentication auth) {
        model.addAttribute("plans", planRepository.findAllByIsActiveTrueOrderByTierLevelAsc());
        if (auth != null) {
            User user = userService.getCurrent(auth);
            model.addAttribute("activeTier", subscriptionService.getActiveTier(user));
        } else {
            model.addAttribute("activeTier", 0);
        }
        return "plans/list";
    }

    @PostMapping("/subscribe/{planId}")
    public String subscribe(@PathVariable Long planId,
                            Authentication auth,
                            RedirectAttributes ra) {
        User user = userService.getCurrent(auth);
        try {
            subscriptionService.subscribe(user, planId);
            ra.addFlashAttribute("message", "Подписка успешно оформлена");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/profile";
    }
}