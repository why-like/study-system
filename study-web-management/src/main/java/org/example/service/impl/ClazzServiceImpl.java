package org.example.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.annotation.OperateLog;
import org.example.mapper.ClazzMapper;
import org.example.mapper.EmpMapper;
import org.example.pojo.*;
import org.example.service.ClazzService;
import org.example.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private LogService logService;

    @Override
    public PageResult<Clazz> getAllClazz(EmpQueryParams params) {
        // 分页
        PageHelper.startPage(params.getPage(), params.getPageSize());
        // 查询
        List<Clazz> list = clazzMapper.getAllClazz(params);
        // 获取分页结果对象
        Page<Clazz> page = (Page<Clazz>) list;
        return new PageResult(page.getTotal(), page.getResult());
    }

    /**
     * 删除班级信息
     *
     * @param id 班级ID
     */
    @Override
    public void deleteClazz(Integer id) {
        clazzMapper.deleteClazz(id);
    }

    /**
     * 添加班级信息
     *
     * @param clazz 班级对象
     */
       /**
     * 添加班级信息
     * 根据班级负责人ID查询负责人姓名并设置到班级对象中，然后保存班级信息
     * @param clazz 班级对象，包含班级的基本信息和负责人ID
     */
    @Override
    public void addClazz(Clazz clazz) {
        // 根据负责人ID查询负责人信息
        Emp emp = empMapper.findById(clazz.getMasterId());
        // 设置负责人姓名
        clazz.setMasterName(emp.getName());
        // 保存班级信息
        clazzMapper.addClazz(clazz);
    }

    /**
     * 根据ID查询班级信息
     * @param id 班级ID
     * @return 班级对象
     */
    @Override
    public Clazz getClazzById(Integer id) {
        return clazzMapper.getClazzById(id);
    }

    /**
     * 更新班级信息
     * @param clazz 班级对象，包含需要更新的班级信息
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateClazz(Clazz clazz) {

        clazzMapper.updateClazz(clazz);

    }

    /**
     * 查询班级列表
     * @param clazz 查询条件对象，可包含班级名称等筛选条件
     * @return 班级列表
     */
    @Override
    public List<Clazz> getClazzList(Clazz clazz) {
        return clazzMapper.getClazzList(clazz);
    }



}

