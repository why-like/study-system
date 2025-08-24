package org.example.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.mapper.StudentMapper;
import org.example.pojo.EmpQueryParams;
import org.example.pojo.PageResult;
import org.example.pojo.Student;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public PageResult<Student> getAllStudent(EmpQueryParams params) {
        // 分页
        PageHelper.startPage(params.getPage(), params.getPageSize());
        // 查询
        List<Student> list = studentMapper.getAllStudent(params);
        // 获取分页结果对象
        Page<Student> page = (Page<Student>) list;

        return new PageResult(page.getTotal(), page.getResult());
    }
    /**
     * 删除指定ID的学生记录
     * @param ids 学生ID列表
     */
    @Override
    public void deleteStudent(List<Integer> ids) {
        studentMapper.deleteStudent(ids);
    }

    /**
     * 添加新学生记录
     * @param student 学生对象
     */
    @Override
    public void addStudent(Student student) {
        // 初始化违规次数和违规分数为0
        student.setViolationCount((short) 0);
        student.setViolationScore((short) 0);
        studentMapper.addStudent(student);
    }

    /**
     * 根据ID获取学生信息
     * @param id 学生ID
     * @return 学生对象
     */
    @Override
    public Student getStudentById(Integer id) {
        return studentMapper.getStudentById(id);
    }

    /**
     * 更新学生信息
     * @param student 学生对象
     */
    @Override
    public void updateStudent(Student student) {
        studentMapper.updateStudent( student);

    }

    /**
     * 处理学生违规记录
     * @param id 学生ID
     * @param score 违规分数
     */
    @Override
    public void handleViolation(Integer id, Short score) {

        studentMapper.handleViolation(id, score);
    }

}
