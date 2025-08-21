package phucngo.personal.services;


import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import phucngo.personal.course.CourseRequestDTO;
import phucngo.personal.course.CourseResponseDTO;
import phucngo.personal.models.Course;
import phucngo.personal.service.IMapperService;

@Mapper(componentModel = "spring")
public interface ICourseMapper extends IMapperService<Course, CourseRequestDTO, CourseResponseDTO> {
    @Override
    CourseResponseDTO convertEntityToDto(Course entity);

    @Override
    Course convertDtoToEntity(CourseRequestDTO dto);

    @Override
    Course updateEntityFromDto(CourseRequestDTO newObject, @MappingTarget Course existing);

    @Override
    Iterable<CourseResponseDTO> convertEntityToDtoList(Iterable<Course> entities);

    @Override
    Iterable<Course> convertDtoToEntityList(Iterable<CourseRequestDTO> dtos);
}
