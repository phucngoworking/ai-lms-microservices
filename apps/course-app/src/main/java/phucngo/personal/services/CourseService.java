package phucngo.personal.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import phucngo.personal.course.CourseRequestDTO;
import phucngo.personal.course.CourseResponseDTO;
import phucngo.personal.logger.LogUtil;
import phucngo.personal.models.Course;
import phucngo.personal.repositories.ICourseRepository;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService implements ICourseService{
    private final ICourseRepository courseRepository;
    private final ICourseMapper mapperService;

    @Autowired
    public CourseService(ICourseRepository courseRepository, ICourseMapper mapperService) {
        this.courseRepository = courseRepository;
        this.mapperService = mapperService;
    }

    @Override
    public CourseResponseDTO save(CourseRequestDTO model) {
        try{
            //Convert the course request DTO to a Course entity
            Course newEntity = mapperService.convertDtoToEntity(model);
            //Save the entity to the repository
            this.courseRepository.save(newEntity);
            //Convert the saved entity back to a CourseResponseDTO and return it
            return mapperService.convertEntityToDto(newEntity);
        } catch (DataAccessException dataAccessException) {
            LogUtil.error(CourseService.class, "findById", "Error during save a new course",  dataAccessException);
            throw dataAccessException;
        }
    }

    @Override
    public Optional<CourseResponseDTO> findById(String id) {
        //Save the entity to the repository
        try{
            Optional<Course> foundEntity = courseRepository.findById(id);
            //Convert the saved entity back to a CourseResponseDTO and return it
            return Optional.ofNullable(mapperService.convertEntityToDto(foundEntity.orElse(null)));
        } catch (DataAccessException dataAccessException) {
            LogUtil.error(CourseService.class, "findById", "Error during find course with id: " + id, dataAccessException);
            return Optional.empty();
        }
    }

    @Override
    public void deleteById(String id) {
        try{
            courseRepository.deleteById(id);
        } catch (DataAccessException e) {
            LogUtil.error(CourseService.class, "deleteById", "Error checking existence of course with id: " + id, e);
        }
    }

    @Override
    public CourseResponseDTO update(String id, CourseRequestDTO model) {
        try{
            //Find the existing course by id
            Optional<Course> oldCourse = courseRepository.findById(id);//May return null if not found

            //Mapping the new data from old data
            Course newCourse = mapperService.updateEntityFromDto(model, oldCourse.orElse(null));

            //Save the updated course entity
            this.courseRepository.saveAndFlush(newCourse);

            return mapperService.convertEntityToDto(newCourse);//return the updated course as a DTO Response
        }catch (DataAccessException e){
            LogUtil.error(CourseService.class, "update Course function", "Error during update course in the database", e);
            return null;
        }
    }

    @Override
    public Iterable<CourseResponseDTO> findAll() {
        try{
            Optional<List<Course>> courses = Optional.of(courseRepository.findAll());
            return mapperService.convertEntityToDtoList(courses.orElse(null));
        }catch (DataAccessException e){
            LogUtil.error(CourseService.class, "findAll function", "Error find all course in the database", e);
        }
        return null;
    }

    @Override
    public boolean existsById(String id) {
        try{
            Optional<Course> course = courseRepository.findById(id);
            return course.isPresent();
        } catch (Exception e) {
            LogUtil.error(CourseService.class, "existsById", "Error checking existence of course with id: " + id, e);
            return false;
        }
    }
}









































