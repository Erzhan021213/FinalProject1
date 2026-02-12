package dao;

import models.Department;

import java.util.List;

public interface GenericDao <T>{
    String add(Long hospitalID, T t);
    void removeById(Long id);
    String updateById(Long id,T t);
}
