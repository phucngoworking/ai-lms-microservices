package phucngo.personal.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import phucngo.personal.course.CourseRequestDTO;
import phucngo.personal.course.CourseResponseDTO;
import phucngo.personal.services.ICourseService;

import java.util.Optional;

@RestController
@RequestMapping("/api/courses")
public class CourseRestController {
    private final ICourseService courseService;

    @Autowired
    public CourseRestController(ICourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping()
    public ResponseEntity<?> getAllCourses() {
        return ResponseEntity.ok(courseService.findAll());
    }

    @PostMapping()
    public ResponseEntity<?> createCourse(@Valid @RequestBody CourseRequestDTO courseRequest) {
        Optional<CourseResponseDTO> createdCourse = Optional.ofNullable(courseService.save(courseRequest)); //Nếu có vân đề trong quá trình lưu, sẽ ném ra lỗi và class GlobalExceptionHandler sẽ auto bắt và xử lý lỗi đó.

        return new ResponseEntity<>(createdCourse, HttpStatus.CREATED);
    }
}
