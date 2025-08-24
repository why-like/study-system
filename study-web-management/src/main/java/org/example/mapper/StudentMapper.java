package org.example.mapper;

import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.pojo.EmpQueryParams;
import org.example.pojo.Student;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
      /**
     * 获取所有学生信息
     * @param params 查询参数对象，包含分页、排序、筛选条件等信息
     * @return 学生信息列表
     */
    List<Student> getAllStudent(EmpQueryParams params);

    /**
     * 根据ID列表删除学生信息
     * @param ids 要删除的学生ID列表
     */
    void deleteStudent(@Param("ids") List<Integer> ids);

    /**
     * 添加学生信息
     * @param student 学生对象，包含要添加的学生信息
     */
    void addStudent(Student student);

    /**
     * 根据ID获取学生信息
     * @param id 学生ID
     * @return 学生对象
     */
    Student getStudentById(Integer id);

    /**
     * 更新学生信息
     * @param student 学生对象，包含要更新的学生信息
     */
    void updateStudent(Student student);

    /**
     * 处理学生违规记录并更新分数
     * @param id 学生ID
     * @param score 要扣除的分数
     */
    void handleViolation(@Param("id") Integer id, @Param("score") Short score);

    /**
     * 获取学生学位数据统计信息
     * @return 以学位名称为键的统计数据列表，每个Map包含学位相关信息
     */
    @MapKey("name")
    List<Map<String, Object>> getStudentDegreeData();

    /**
     * 获取学生数量统计信息
     * @return 以名称为键的学生数量统计数据列表
     */
    @MapKey("name")
    List<Map<String, Object>> getStudentCountData();

}
