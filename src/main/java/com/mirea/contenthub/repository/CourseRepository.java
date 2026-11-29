package com.mirea.contenthub.repository;

import com.mirea.contenthub.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findAllByIsPublishedTrueOrderByCreatedAtDesc();

    List<Course> findAllByIsPublishedTrueAndGoalOrderByCreatedAtDesc(Course.Goal goal);
}