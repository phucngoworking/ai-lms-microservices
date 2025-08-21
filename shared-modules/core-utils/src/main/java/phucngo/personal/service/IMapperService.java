package phucngo.personal.service;

public interface IMapperService <EntityClass, RequestClass, ResponseClass> {
    ResponseClass convertEntityToDto(EntityClass entity);

    EntityClass convertDtoToEntity(RequestClass dto);

    //Dùng cho update service
    EntityClass updateEntityFromDto(RequestClass newObject, EntityClass existing);

    Iterable<ResponseClass> convertEntityToDtoList(Iterable<EntityClass> entities);

    Iterable<EntityClass> convertDtoToEntityList(Iterable<RequestClass> dtos);
}
