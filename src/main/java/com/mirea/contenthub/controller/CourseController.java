package com.mirea.contenthub.controller;

import com.mirea.contenthub.model.Course;
import com.mirea.contenthub.model.CourseModule;
import com.mirea.contenthub.model.User;
import com.mirea.contenthub.service.ContentAccessService;
import com.mirea.contenthub.service.CourseService;
import com.mirea.contenthub.service.SubscriptionService;
import com.mirea.contenthub.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;
    private final ContentAccessService accessService;
    private final SubscriptionService subscriptionService;
    private final UserService userService;

    @GetMapping
    public String list(@RequestParam(required = false) Course.Goal goal,
                       Model model,
                       Authentication auth) {
        User user = userService.getCurrent(auth);
        model.addAttribute("courses", courseService.listPublished(goal));
        model.addAttribute("goals", Course.Goal.values());
        model.addAttribute("selectedGoal", goal);
        model.addAttribute("activeTier", subscriptionService.getActiveTier(user));
        return "courses/list";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id,
                       Model model,
                       Authentication auth) {
        User user = userService.getCurrent(auth);
        Course course = courseService.getById(id);
        List<CourseModule> modules = courseService.modulesOf(course);

        Map<Long, Boolean> accessMap = new HashMap<>();
        for (CourseModule m : modules) {
            accessMap.put(m.getId(), accessService.canAccess(user, m));
        }

        model.addAttribute("course", course);
        model.addAttribute("modules", modules);
        model.addAttribute("accessMap", accessMap);
        model.addAttribute("activeTier", subscriptionService.getActiveTier(user));
        return "courses/view";
    }

    @GetMapping("/{courseId}/modules/{moduleId}")
    public String module(@PathVariable Long courseId,
                         @PathVariable Long moduleId,
                         Model model,
                         Authentication auth,
                         RedirectAttributes ra) {
        User user = userService.getCurrent(auth);
        CourseModule module = courseService.getModule(courseId, moduleId);

        if (!accessService.canAccess(user, module)) {
            ra.addFlashAttribute("error",
                    "Для доступа к этому модулю требуется более высокий тариф");
            return "redirect:/plans";
        }

        model.addAttribute("module", module);
        model.addAttribute("course", module.getCourse());
        return "courses/module";
    }
}