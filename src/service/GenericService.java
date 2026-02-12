package service;

public interface GenericService<T> {
    String add(Long hospitalID, T t);
    void removeById(Long id);
    String updateById(Long id,T t);
}
