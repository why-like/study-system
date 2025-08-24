package org.example.service;

import org.example.pojo.Clazz;
import org.example.pojo.EmpQueryParams;
import org.example.pojo.PageResult;


public interface ClazzService {
    PageResult<Clazz> getAllClazz(EmpQueryParams params);

    void deleteClazz(Integer id);


    void addClazz(Clazz clazz);


    Clazz getClazzById(Integer id);

    void updateClazz(Clazz clazz);

    Object getClazzList(Clazz clazz);
}
