package com.mirea.contenthub.repository;

import com.mirea.contenthub.model.Course;
import com.mirea.contenthub.model.CourseModule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CourseModuleRepository extends JpaRepository<CourseModule, Long> {

    List<CourseModule> findAllByCourseOrderByOrderIndexAsc(Course course);

    Optional<CourseModule> findByIdAndCourse(Long id, Course course);
}