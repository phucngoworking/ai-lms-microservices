package phucngo.personal.models;

import jakarta.persistence.*;
import lombok.*;
import phucngo.personal.model.BaseModel;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "courses")
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Course extends BaseModel {
    public enum CourseStatus {
        DRAFT, PUBLISHED, ARCHIVED
    }

    @Column(name = "title", nullable = true, unique = true)
    private String title;

    @Column(name = "description", nullable = true)
    private String description;

    @Column(name = "start_date", nullable = false)
    private Instant startDate;

    @Column(name = "end_date", nullable = false)
    private Instant endDate;

    @Column(name = "duration", nullable = false)
    private int duration;

    @Column(name = "status", nullable = true)
    @Enumerated(EnumType.STRING)
    private CourseStatus status = CourseStatus.DRAFT;

    @Column(name = "instructor_id", nullable = false)
    private String instructorId;

    @ElementCollection
    @Column(name = "chapter_ids", nullable = true)
    private List<String> chapterIds;

    @ElementCollection
    @CollectionTable(name = "course_students", joinColumns = @JoinColumn(name = "course_id"))
    @Column(name = "student_ids")
    private List<String> studentIds;

    @Column(name = "category_id", nullable = false)
    private String categoryId;

    @Column(name = "thumbnail_url", nullable = true)
    private String thumbnailUrl;

    public Course(String title, String description, Instant startDate, Instant endDate, int duration, CourseStatus status, String instructorId, List<String> chapterIds, List<String> studentIds, String categoryId, String thumbnailUrl) {
        this.title = title;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.duration = duration;
        this.status = status;
        this.instructorId = instructorId;
        this.chapterIds = chapterIds;
        this.studentIds = studentIds;
        this.categoryId = categoryId;
        this.thumbnailUrl = thumbnailUrl;
    }
}
