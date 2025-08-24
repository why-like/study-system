package org.example.service;

import org.example.pojo.Emp;
import org.example.pojo.EmpQueryParams;
import org.example.pojo.LoginInfo;
import org.example.pojo.PageResult;

import java.util.List;


public interface EmpService {

    // 分页查询员工列表
    PageResult<Emp> getPage(EmpQueryParams params);

    // 新增员工
    void addEmp(Emp emp);


    void deleteByIds(List<Integer> ids);

    // 查询回显员工详情
    Emp findById(Integer id);

    // 更新员工
    void updateEmp(Emp emp);

    // 查询员工列表
    Object getAllEmpNames(Emp emp);

    // 员工登录
    LoginInfo login(Emp emp);
}
