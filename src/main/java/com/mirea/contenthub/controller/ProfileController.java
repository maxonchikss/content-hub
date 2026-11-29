package com.mirea.contenthub.controller;

import com.mirea.contenthub.model.Subscription;
import com.mirea.contenthub.model.User;
import com.mirea.contenthub.service.ConsultationService;
import com.mirea.contenthub.service.SubscriptionService;
import com.mirea.contenthub.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class ProfileController {

    private final UserService userService;
    private final SubscriptionService subscriptionService;
    private final ConsultationService consultationService;

    @GetMapping("/profile")
    public String profile(Authentication auth, Model model) {
        User user = userService.getCurrent(auth);
        Optional<Subscription> active = subscriptionService.findActiveSubscription(user);

        model.addAttribute("user", user);
        model.addAttribute("activeSubscription", active.orElse(null));
        model.addAttribute("history", subscriptionService.history(user));
        model.addAttribute("consultations", consultationService.history(user));
        model.addAttribute("isPremium",
                active.map(s -> s.getPlan().getTierLevel() >= 3).orElse(false));
        return "profile/index";
    }

    @PostMapping("/profile/consultation")
    public String requestConsultation(@RequestParam String message,
                                      Authentication auth,
                                      RedirectAttributes ra) {
        User user = userService.getCurrent(auth);
        Optional<Subscription> active = subscriptionService.findActiveSubscription(user);
        if (active.isEmpty()) {
            ra.addFlashAttribute("error", "Нет активной подписки");
            return "redirect:/profile";
        }
        try {
            consultationService.request(user, active.get(), message);
            ra.addFlashAttribute("message", "Заявка на консультацию отправлена");
        } catch (IllegalStateException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/profile";
    }
    @PostMapping("/profile/subscriptions/{id}/cancel")
    public String cancelSubscription(@PathVariable Long id,
                                     Authentication auth,
                                     RedirectAttributes ra) {
        User user = userService.getCurrent(auth);
        try {
            subscriptionService.cancel(user, id);
            ra.addFlashAttribute("message", "Подписка отменена");
        } catch (IllegalArgumentException | IllegalStateException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/profile";
    }
    @PostMapping("/profile/consultations/{id}/delete")
    public String deleteConsultation(@PathVariable Long id,
                                     Authentication auth,
                                     RedirectAttributes ra) {
        User user = userService.getCurrent(auth);
        try {
            consultationService.delete(user, id);
            ra.addFlashAttribute("message", "Заявка удалена");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/profile";
    }
}