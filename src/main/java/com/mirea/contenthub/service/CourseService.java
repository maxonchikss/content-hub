package com.mirea.contenthub.service;

import com.mirea.contenthub.model.Course;
import com.mirea.contenthub.model.CourseModule;
import com.mirea.contenthub.repository.CourseModuleRepository;
import com.mirea.contenthub.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final CourseModuleRepository moduleRepository;

    public List<Course> listPublished(Course.Goal goal) {
        if (goal == null) {
            return courseRepository.findAllByIsPublishedTrueOrderByCreatedAtDesc();
        }
        return courseRepository.findAllByIsPublishedTrueAndGoalOrderByCreatedAtDesc(goal);
    }

    public Course getById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Курс не найден: " + id));
    }

    public List<CourseModule> modulesOf(Course course) {
        return moduleRepository.findAllByCourseOrderByOrderIndexAsc(course);
    }

    public CourseModule getModule(Long courseId, Long moduleId) {
        Course course = getById(courseId);
        return moduleRepository.findByIdAndCourse(moduleId, course)
                .orElseThrow(() -> new IllegalArgumentException("Модуль не найден"));
    }
}