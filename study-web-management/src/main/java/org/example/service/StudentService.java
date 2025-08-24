package org.example.service;

import org.example.pojo.EmpQueryParams;
import org.example.pojo.PageResult;
import org.example.pojo.Student;

import java.util.List;

public interface StudentService {
    PageResult<Student> getAllStudent(EmpQueryParams params);

    void deleteStudent(List<Integer> ids);

    void addStudent(Student student);

    Student getStudentById(Integer id);

    void updateStudent(Student student);

    void handleViolation(Integer id, Short score);
}
