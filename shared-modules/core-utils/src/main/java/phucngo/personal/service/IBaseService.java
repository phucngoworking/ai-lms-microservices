package phucngo.personal.service;

import java.util.Optional;

public interface IBaseService <RequestClass, ResponseClass> {

    ResponseClass save(RequestClass model);

    Optional<ResponseClass> findById(String id);

    void deleteById(String id);

    ResponseClass update(String id, RequestClass model);

    Iterable<ResponseClass> findAll();

    boolean existsById(String id);
}
