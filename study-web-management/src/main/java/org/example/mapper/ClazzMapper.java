package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.pojo.Clazz;
import org.example.pojo.EmpQueryParams;

import java.util.List;

@Mapper
public interface ClazzMapper {

        /**
     * 根据查询参数获取所有班级信息
     * @param params 查询参数对象，包含班级查询条件
     * @return 班级列表
     */
    List<Clazz> getAllClazz(EmpQueryParams params);

    /**
     * 根据ID删除班级信息
     * @param id 班级ID
     */
    void deleteClazz(Integer id);

    /**
     * 添加班级信息
     * @param clazz 班级对象，包含班级的基本信息
     */
    void addClazz(Clazz clazz);


    /**
     * 根据ID获取班级详细信息
     * @param id 班级ID
     * @return 班级对象
     */
    Clazz getClazzById(Integer id);

    /**
     * 更新班级信息
     * @param clazz 班级对象，包含更新后的班级信息
     */
    void updateClazz(Clazz clazz);

    /**
     * 根据班级条件查询班级列表
     * @param clazz 查询条件对象，包含班级的筛选条件
     * @return 符合条件的班级列表
     */
    List<Clazz> getClazzList(Clazz clazz);

}
