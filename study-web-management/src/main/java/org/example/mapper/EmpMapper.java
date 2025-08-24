package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.pojo.Emp;
import org.example.pojo.EmpQueryParams;

import java.util.List;
import java.util.Map;

// 员工管理
@Mapper
public interface EmpMapper {
    /**
     * 根据查询参数获取员工列表
     * @param params 员工查询参数对象，包含各种查询条件
     * @return 员工列表，如果无匹配数据则返回空列表
     */
    List<Emp> list(EmpQueryParams params);

/**
 * 保存员工信息到数据库
 * @param emp 员工对象，包含员工的基本信息、职位信息等
 */
// 返回员工id
@Options(useGeneratedKeys = true, keyProperty = "id")
@Insert("insert into emp(username,name,gender,phone,job,salary,image,entry_date,dept_id,create_time,update_time) values(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},LOCALTIME,LOCALTIME)")
void saveEmp(Emp emp);

    // 批量删除员工
    void deleteByIds(@Param("ids") List<Integer> ids);

    // 查询回显员工详情
    Emp findById(Integer id);

    // 更新员工信息
    void updateEmp( Emp emp);

    /**
     * 获取员工职位数据
     *
     * @return 包含员工职位信息的Map列表，每个Map以"pos"为键存储职位信息
     */
    @MapKey("pos")
    List<Map<String, Object>> getEmpJobData();

    /**
     * 获取员工性别数据
     *
     * @return 包含员工性别信息的Map列表，每个Map以"name"为键存储性别信息
     */
    @MapKey("name")
    List<Map<String, Object>> getEmpGenderData();

       /**
     * 查询所有职位为1的员工姓名
     * @param emp 员工查询条件对象
     * @return 返回符合条件的员工列表，包含员工姓名信息
     */
    @Select("SELECT  id, username, password, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time FROM emp WHERE job = 1;")
    List<Emp> getAllEmpNames(Emp emp);


    @Select("SELECT id,username,name FROM emp WHERE username = #{username} AND password = #{password}")
    Emp login(Emp emp);
}

