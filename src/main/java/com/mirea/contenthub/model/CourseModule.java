package com.mirea.contenthub.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "course_modules")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CourseModule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id")
    private Course course;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "content_type", nullable = false, length = 20)
    private ContentType contentType;

    @Column(name = "content_url", length = 500)
    private String contentUrl;

    @Column(name = "order_index", nullable = false)
    private Integer orderIndex;

    /** 0 = бесплатно; 1 = Basic; 2 = Standard; 3 = Premium */
    @Column(name = "required_tier", nullable = false)
    private Integer requiredTier = 0;

    public enum ContentType {
        VIDEO, TEXT, PDF
    }
}