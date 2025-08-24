package org.example.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.mapper.EmpExprMapper;
import org.example.mapper.EmpMapper;
import org.example.pojo.*;
import org.example.service.EmpLogService;
import org.example.service.EmpService;
import org.example.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

    @Autowired
    private EmpLogService empLogService;

    /**
     * 根据查询参数获取员工分页数据
     * @param params 员工查询参数对象，包含页码、每页大小等分页信息
     * @return PageResult<Emp> 分页结果对象，包含总记录数和当前页的员工数据列表
     */
    @Override
    public PageResult<Emp> getPage(EmpQueryParams params) {
        // 开启分页插件，设置当前页码和每页大小
        PageHelper.startPage(params.getPage(), params.getPageSize());
        // 执行查询，获取员工数据列表
        List<Emp> list = empMapper.list(params);
        // 将查询结果转换为Page对象，以便获取分页信息
        Page<Emp> page = (Page<Emp>) list;

        // 构造并返回分页结果对象
        return new PageResult(page.getTotal(), page.getResult());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addEmp(Emp emp) {
        try {
            //保存员工信息
            empMapper.saveEmp(emp);
            //保存员工工作经验信息
            List<EmpExpr> exprList = emp.getExprList();
            if (exprList != null && !emp.getExprList().isEmpty()) {
                for (EmpExpr empExpr : emp.getExprList()) {
                    empExpr.setEmpId(emp.getId());
                }
                empExprMapper.saveEmpExpr(emp.getExprList());
            }
        } finally {
            // 记录员工操作日志
            empLogService.insertLog(new EmpLog(emp.getId(), emp.getUpdateTime(), "添加员工"));
        }

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteByIds(List<Integer> ids) {
        //删除批量员工基本信息
        empMapper.deleteByIds(ids);

        //批量删除员工工作经验信息
        empExprMapper.deleteEmpByIds(ids);
    }

    //查询回显员工基本信息
    @Override
    public Emp findById(Integer id) {
        return empMapper.findById(id);
    }

    //更新员工信息
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateEmp(Emp emp) {
        //更新员工基本信息
        empMapper.updateEmp(emp);
        //批量删除员工工作经验信息
        empExprMapper.deleteEmpByIds(Arrays.asList(emp.getId()));
        //批量保存员工工作经验信息
        if (emp.getExprList() != null  && !emp.getExprList().isEmpty()){
            emp.getExprList().forEach(expr -> expr.setEmpId(emp.getId()));
            empExprMapper.saveEmpExpr(emp.getExprList());
        }
    }

    /**
     * 获取所有员工姓名信息
     * @param emp 员工查询条件对象，用于筛选员工信息
     * @return 返回符合条件的员工列表
     */
    @Override
    public List<Emp> getAllEmpNames(Emp emp) {
        return empMapper.getAllEmpNames(emp);
    }

    /**
     * 用户登录方法
     * @param emp 包含用户名和密码的员工对象
     * @return 登录成功返回包含用户信息和token的LoginInfo对象，登录失败返回null
     */
    @Override
    public LoginInfo login(Emp emp) {
        // 验证用户登录信息
        Emp loginemp = empMapper.login(emp);

        if (loginemp != null) {
            // 创建JWT token载荷信息
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", loginemp.getId());
            claims.put("username", loginemp.getUsername());
            claims.put("name", loginemp.getName());
            String token = JwtUtils.generateJwt( claims);
            // 返回登录信息对象
            return new LoginInfo(loginemp.getId(), loginemp.getUsername(), loginemp.getName(),token);
        }
        return null;
    }


}

