package phucngo.personal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import phucngo.personal.models.Course;

@Repository
public interface ICourseRepository extends JpaRepository<Course, String> {
}
