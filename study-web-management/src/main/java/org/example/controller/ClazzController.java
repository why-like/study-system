package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.annotation.OperateLog;
import org.example.pojo.Clazz;
import org.example.pojo.EmpQueryParams;
import org.example.pojo.PageResult;
import org.example.pojo.Result;
import org.example.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
public class ClazzController {
    @Autowired
    private ClazzService clazzService;

    /**
     * 获取所有班级信息列表
     *
     * @param params 查询参数对象，包含分页和搜索条件
     * @return 返回封装了班级分页结果的统一响应对象
     */
    @GetMapping("/clazzs")
    public Result getAllClazz(EmpQueryParams params) {
        PageResult<Clazz> pageResult = clazzService.getAllClazz(params);
        return Result.success(pageResult);

    }

    /**
     * 根据ID删除指定班级
     *
     * @param id 班级ID
     * @return 返回操作成功的统一响应对象
     */
    @OperateLog("删除班级成功")
    @DeleteMapping("/clazzs/{id}")
    public Result deleteClazz(@PathVariable Integer id) {
        clazzService.deleteClazz(id);
        return Result.success();
    }

    /**
     * 添加新的班级信息
     *
     * @param clazz 班级对象，包含班级的基本信息
     * @return 返回操作成功的统一响应对象
     */
    @OperateLog("添加班级成功")
    @PostMapping("/clazzs")
    public Result addClazz(@RequestBody Clazz clazz) {
        clazzService.addClazz(clazz);
        return Result.success();
    }

    //根据id查询班级信息
    @GetMapping("/clazzs/{id}")
    public Result getClazzById(@PathVariable Integer id) {
        Clazz clazz = clazzService.getClazzById(id);
        return Result.success(clazz);
    }

    //修改班级信息
    @OperateLog("修改班级信息成功")
    @PutMapping("/clazzs")
    public Result updateClazz(@RequestBody Clazz clazz) {
        clazzService.updateClazz(clazz);
        return Result.success();
    }

    //查询全部班级信息
    @GetMapping("/clazzs/list")
    public Result getClazzList(Clazz clazz) {
        return Result.success(clazzService.getClazzList(clazz));
    }
}
