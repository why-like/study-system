package org.example.service;

import org.example.pojo.Dept;

import java.util.List;

public interface DeptService {
       /**
     * 查询所有部门信息
     * @return 部门列表
     */
    List<Dept> findAll();

    /**
     * 根据ID删除部门
     * @param id 部门ID
     */
    void deleteById(Integer id);

    /**
     * 添加部门名称
     * @param name 部门对象
     */
    void addName(Dept name);

    /**
     * 根据ID查询部门信息
     * @param id 部门ID
     * @return 部门对象
     */
    Dept findById(Integer id);

    /**
     * 更新部门信息
     * @param dept 部门对象
     */
    void updateDept(Dept dept);

}
