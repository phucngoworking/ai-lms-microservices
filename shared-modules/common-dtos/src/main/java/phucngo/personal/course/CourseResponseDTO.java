package phucngo.personal.course;

import jakarta.persistence.Convert;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import phucngo.personal.datetime_custom.SimpleDateTime;
import phucngo.personal.datetime_custom.SimpleDateTimeConverter;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseResponseDTO {
    private String id;
    private String title;
    private String description;
    private Instant startDate;
    private Instant endDate;
    private int duration;
    private String status;
    private String instructorId;
    private List<String> studentIds;
    private String categoryId;
    private String thumbnailUrl;
    private Date createdAt;
    private Date updatedAt;
}
