package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.annotation.OperateLog;
import org.example.pojo.EmpQueryParams;
import org.example.pojo.PageResult;
import org.example.pojo.Result;
import org.example.pojo.Student;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
public class StudentController {

    @Autowired
   private StudentService studentService;


        /**
     * 查询所有学生信息
     * @param params 查询参数对象，包含分页和搜索条件
     * @return 返回分页查询结果，包含学生列表和分页信息
     */
    @GetMapping("/students")
    public Result getAllStudent(EmpQueryParams params) {
        log.info("根据查询条件查询学生信息,条件:{}", params);
        PageResult<Student> pageResult = studentService.getAllStudent(params);
        return Result.success(pageResult);
    }

    /**
     * 根据ID删除学生信息
     * @param ids 学生ID列表，支持批量删除
     * @return 操作结果，成功返回成功状态
     */
    //删除学生
    @OperateLog("删除学生信息成功")
    @DeleteMapping("/students/{ids}")
    public Result deleteStudent(@PathVariable List<Integer> ids) {
        log.info("根据id删除学生信息,id:{}", ids);
        studentService.deleteStudent(ids);
        return Result.success();
    }

    /**
     * 添加学生信息
     * @param student 学生对象，包含学生的基本信息
     * @return 操作结果，成功返回成功状态
     */
    //添加学生
    @OperateLog("添加学生成功")
    @PostMapping("/students")
    public Result addStudent(@RequestBody Student student) {
        log.info("添加学生信息,参数:{}", student);
        studentService.addStudent(student);
        return Result.success();
    }

    /**
     * 根据ID查询学生信息用于回显
     * @param id 学生ID
     * @return 返回指定ID的学生信息
     */
    //根据id查询回显学生信息
    @GetMapping("/students/{id}")
    public Result getStudentById(@PathVariable Integer id) {
        log.info("根据id查询回显学生信息,id:{}", id);
        Student student = studentService.getStudentById(id);
        return Result.success(student);
    }

    /**
     * 修改学生信息
     * @param student 学生对象，包含更新后的学生信息
     * @return 操作结果，成功返回成功状态
     */
    //修改学生信息
    @OperateLog("修改学生信息成功")
    @PutMapping("/students")
    public Result updateStudent(@RequestBody Student student) {
        log.info("修改学生信息,参数:{}", student);
        studentService.updateStudent(student);
        return Result.success();
    }

    /**
     * 处理学生违纪情况，扣除相应分数
     * @param id 学生ID
     * @param score 扣除的分数
     * @return 操作结果，成功返回成功状态
     */
    //违纪处理
    @OperateLog("处理学生违纪情况成功")
    @PutMapping("/students/violation/{id}/{score}")
    public Result handleViolation(@PathVariable  Integer id, @PathVariable Short score) {
        log.info("处理学生违纪,id:{},score:{}", id, score);
        studentService.handleViolation(id, score);
        return Result.success();
    }

}
