package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.JobOption;
import org.example.pojo.Result;
import org.example.pojo.StudentOption;
import org.example.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
public class ReportController {
    @Autowired
    ReportService reportService;
    /**
     * 获取员工职位数据报表
     * @return Result 包含职位数据的响应结果
     */
    @GetMapping("/report/empJobData")
    public Result getEmpJobData() {
        log.info("开始生成报表");
        // 获取员工职位统计数据
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    /**
     * 获取员工性别占比数据报表
     * @return Result 包含性别占比数据的响应结果
     */
    //统计性别占比
    @GetMapping("/report/empGenderData")
    public Result getEmpGenderData() {
        log.info("开始生成报表");
        // 获取员工性别统计数据
        List<Map<String, Object>> genderData = reportService.getEmpGenderData();
        return Result.success(genderData);
    }

    //学生学历统计
    @GetMapping("/report/studentDegreeData")
    public Result getStudentDegreeData() {
        log.info("开始生成报表");
        // 获取员工性别统计数据
        List<Map<String, Object>> degreeData = reportService.getStudentDegreeData();
        return Result.success(degreeData);
    }

    //统计班级人数
    @GetMapping("/report/studentCountData")
    public Result getStudentCountData() {
        log.info("开始生成报表");
        // 获取员工性别统计数据
        StudentOption studentOption = reportService.getStudentCountData();
        return Result.success(studentOption);
    }

}
