package phucngo.personal.course;

import jakarta.persistence.Convert;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;
import phucngo.personal.datetime_custom.SimpleDateTime;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseRequestDTO {
    @NotBlank
    private String title;

    private String description;

    @NotNull
    private Instant startDate;

    @NotNull
    private Instant endDate;

    private int duration;

    private String status; // Default status

    @NotBlank
    private String instructorId;

    private List<String> studentIds;

    private String categoryId;

    private String thumbnailUrl;
}
