package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.annotation.OperateLog;
import org.example.pojo.Dept;
import org.example.pojo.Result;
import org.example.service.DeptService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
public class DeptController {
    //private static final Logger logger = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;

         /**
     * 获取所有部门信息
     * @return Result 包含部门列表的统一返回结果
     */
    @GetMapping("/depts")
    public Result getDept() {
        log.info("获取所有部门信息");
        List<Dept> deptList= deptService.findAll();
        return Result.success(deptList);


    }

    /**
     * 根据ID删除部门信息
     * @param id 部门ID
     * @return Result 统一返回结果
     */
    @OperateLog("删除部门成功")
    @DeleteMapping("/depts")
    public Result deleteDept(Integer id) {
        log.info("删除部门信息");
        deptService.deleteById(id);
        return Result.success();
    }

    /**
     * 添加部门信息
     * @param name 部门对象
     * @return Result 统一返回结果
     */
    @OperateLog("添加部门成功")
    @PostMapping("/depts")
    public Result addDept(@RequestBody Dept name) {
        log.info("添加部门信息");
        deptService.addName(name);
        return Result.success();
    }

    /**
     * 根据ID查询部门信息
     * @param id 部门ID
     * @return Result 包含部门信息的统一返回结果
     */
    @GetMapping("/depts/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据ID查询部门信息");
        Dept dept = deptService.findById(id);
        return Result.success(dept);
    }

    /**
     * 更新部门信息
     * @param dept 部门对象
     * @return Result 统一返回结果
     */
    @OperateLog("修改部门信息成功")
    @PutMapping("/depts")
    public Result updateDept(@RequestBody Dept dept) {
        log.info("修改部门信息");
        deptService.updateDept(dept);
        return Result.success();

    }




}
