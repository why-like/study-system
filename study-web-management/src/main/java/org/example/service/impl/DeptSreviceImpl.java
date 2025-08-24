package org.example.service.impl;

import org.example.mapper.DeptMapper;
import org.example.pojo.Dept;
import org.example.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;


@Service
public class DeptSreviceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    /**
     * 查询所有部门信息
     * @return 部门列表
     */
    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    /**
     * 根据ID删除部门
     * @param id 部门ID
     */
    @Override
    public void deleteById(Integer id) {
         deptMapper.deleteById(id);
    }

    /**
     * 添加部门名称
     * @param name 部门对象
     */
    @Override
    public void addName(Dept name) {
        deptMapper.addName(name);
    }

    /**
     * 根据ID查询部门信息
     * @param id 部门ID
     * @return 部门对象
     */
    @Override
    public Dept findById(Integer id) {
        return deptMapper.findById(id);
    }

    /**
     * 更新部门信息
     * @param dept 部门对象
     */
    @Override
    public void updateDept(Dept dept) {
        deptMapper.updateDept(dept);
    }
}

