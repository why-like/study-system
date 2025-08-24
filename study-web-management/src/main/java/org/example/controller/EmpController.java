package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.annotation.OperateLog;
import org.example.pojo.Emp;
import org.example.pojo.EmpQueryParams;
import org.example.pojo.PageResult;
import org.example.pojo.Result;
import org.example.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
public class EmpController {
    @Autowired
    private EmpService empService;

        /**
     * 分页查询员工信息
     * @param params 查询参数对象，包含分页和搜索条件
     * @return 返回分页查询结果，包含员工列表和分页信息
     */
    //分页查询
    @GetMapping("/emps")
    public Result getPage(EmpQueryParams params) {
        log.info("分页查询: params={}", params);
        PageResult<Emp> pageResult = empService.getPage(params);
        return Result.success(pageResult);
    }

    /**
     * 添加员工信息
     * @param emp 员工对象，包含员工的基本信息
     * @return 返回操作结果，成功则返回成功状态
     */
    @OperateLog("添加员工成功")
    @PostMapping("/emps")
    public Result addEmp(@RequestBody Emp emp) {
        log.info("添加员工: emp={}", emp);
        empService.addEmp(emp);
        return Result.success();

    }

    //删除员工
    @OperateLog("删除员工成功")
    @DeleteMapping("/emps")
    public Result deleteEmp(@RequestParam List<Integer> ids) {
        empService.deleteByIds(ids);
        return Result.success();
    }


    //修改员工信，查询回显
    @GetMapping("/emps/{id}")
    public Result getEmpById(@PathVariable Integer id) {
        Emp emp = empService.findById(id);
        return Result.success(emp);
    }
    //更新员工信息
    @OperateLog("修改员工信息成功")
    @PutMapping("/emps")
    public Result updateEmp(@RequestBody Emp emp) {
        empService.updateEmp(emp);
        return Result.success();
    }

    //查询全部
    @GetMapping("/emps/list")
    public Result getEmpList(Emp emp) {

        return Result.success(empService.getAllEmpNames(emp));
    }
}
