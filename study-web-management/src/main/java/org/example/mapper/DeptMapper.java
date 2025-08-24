package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.pojo.Dept;

import java.util.List;

@Mapper
public interface DeptMapper {

       /**
     * 查询所有部门信息
     * @return 部门列表，按更新时间降序排列
     */
    @Select("select id, name, create_time, update_time from dept order by update_time desc ")
    List<Dept> findAll();

    /**
     * 根据ID删除部门
     * @param id 部门ID
     */
    @Delete("delete from dept where id=#{id}")
    void deleteById(Integer id);

    /**
     * 添加部门
     * @param name 部门对象，包含部门名称
     */
    @Insert("insert into dept(name,create_time,update_time) values(#{name},LOCALTIME,LOCALTIME)")
    void addName(Dept name);

    /**
     * 根据ID查询部门信息
     * @param id 部门ID
     * @return 部门对象
     */
    @Select("select id, name, create_time, update_time from dept where id=#{id}")
    Dept findById(Integer id);

    /**
     * 更新部门信息
     * @param dept 部门对象，包含部门ID和名称
     */
    @Update("update dept set name=#{name},update_time=LOCALTIME where id=#{id}")
    void updateDept(Dept dept);
}

