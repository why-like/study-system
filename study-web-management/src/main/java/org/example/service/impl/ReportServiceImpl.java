package org.example.service.impl;

import org.example.mapper.EmpMapper;
import org.example.mapper.StudentMapper;
import org.example.pojo.JobOption;
import org.example.pojo.StudentOption;
import org.example.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;
    //统计职位
    /**
     * 获取员工职位统计数据
     *
     * @return JobOption 包含职位名称列表和对应人数列表的封装对象
     */
    @Override
    public JobOption getEmpJobData() {
        // 查询员工职位统计数据
        List<Map<String, Object>> jobData = empMapper.getEmpJobData();

        // 提取职位名称列表，处理空值情况
        List<String> jobList = jobData.stream()
                .map(item -> {
                    Object job = item.get("pos");
                    return job != null ? job.toString() : "未知职位";
                })
                .toList();

        // 提取职位人数列表，处理空值和格式转换
        List<Integer> dataList = jobData.stream()
                .map(item -> {
                    Object count = item.get("total");
                    if (count != null) {
                        try {
                            return Integer.parseInt(count.toString());
                        } catch (NumberFormatException e) {
                            return 0;
                        }
                    }
                    return 0;
                })
                .toList();

        return new JobOption(jobList, dataList);
    }

    /**
     * 获取员工性别统计数据
     *
     * @return List<Map<String, Object>> 性别统计数据列表，每个元素包含性别和对应人数
     */
    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        try {
            List<Map<String, Object>> genderData = empMapper.getEmpGenderData();
            if (genderData == null) {
                return new ArrayList<>();
            }
            return genderData;
        } catch (Exception e) {
            // 记录异常日志，便于问题追踪
            throw new RuntimeException("获取员工性别数据失败", e);
        }
    }

        /**
     * 获取学生学位数据
     *
     * @return 学生学位数据列表，每个元素为包含学位信息的Map
     */
    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        List<Map<String, Object>> degreeData = studentMapper.getStudentDegreeData();
        return degreeData;
    }

    /**
     * 获取学生统计数据并封装为图表选项对象
     * 该方法通过事务管理确保数据一致性，将数据库查询结果转换为前端图表所需格式
     *
     * @return StudentOption 包含班级名称列表和对应学生数量列表的图表数据对象
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public StudentOption getStudentCountData() {
        // 查询学生统计数据
        List<Map<String, Object>> countData = studentMapper.getStudentCountData();

        // 提取班级名称列表
        List<String> clazzList = countData.stream()
                .map(item -> item.get("name").toString())
                .toList();

        // 提取学生数量列表，并处理可能的空值情况
        List<Integer> dataList = countData.stream()
                .map(item -> {
                    Object count = item.get("value");
                    return count != null ? Integer.parseInt(count.toString()) : 0;
                })
                .toList();

        return new StudentOption(clazzList, dataList);
    }



}
