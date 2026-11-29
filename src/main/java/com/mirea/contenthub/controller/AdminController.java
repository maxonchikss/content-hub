package com.mirea.contenthub.controller;

import com.mirea.contenthub.model.Course;
import com.mirea.contenthub.model.CourseModule;
import com.mirea.contenthub.repository.CourseModuleRepository;
import com.mirea.contenthub.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final CourseRepository courseRepository;
    private final CourseModuleRepository moduleRepository;

    @GetMapping("/courses")
    public String listCourses(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        return "admin/courses";
    }

    @GetMapping("/courses/new")
    public String newCourseForm(Model model) {
        model.addAttribute("goals", Course.Goal.values());
        return "admin/course-form";
    }

    @PostMapping("/courses")
    public String createCourse(@RequestParam String title,
                               @RequestParam String description,
                               @RequestParam Course.Goal goal) {
        Course c = Course.builder()
                .title(title)
                .description(description)
                .goal(goal)
                .isPublished(true)
                .build();
        courseRepository.save(c);
        return "redirect:/admin/courses";
    }

    @GetMapping("/courses/{id}/modules")
    public String modulesOfCourse(@PathVariable Long id, Model model) {
        Course c = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Курс не найден"));
        model.addAttribute("course", c);
        model.addAttribute("modules", moduleRepository.findAllByCourseOrderByOrderIndexAsc(c));
        model.addAttribute("contentTypes", CourseModule.ContentType.values());
        return "admin/modules";
    }

    @PostMapping("/courses/{id}/modules")
    public String addModule(@PathVariable Long id,
                            @RequestParam String title,
                            @RequestParam String description,
                            @RequestParam CourseModule.ContentType contentType,
                            @RequestParam String contentUrl,
                            @RequestParam Integer orderIndex,
                            @RequestParam Integer requiredTier) {
        Course c = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Курс не найден"));
        CourseModule m = CourseModule.builder()
                .course(c)
                .title(title)
                .description(description)
                .contentType(contentType)
                .contentUrl(contentUrl)
                .orderIndex(orderIndex)
                .requiredTier(requiredTier)
                .build();
        moduleRepository.save(m);
        return "redirect:/admin/courses/" + id + "/modules";
    }
}