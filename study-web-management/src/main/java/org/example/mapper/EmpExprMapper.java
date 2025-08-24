package org.example.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.pojo.EmpExpr;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    /**
     * 保存员工表达式列表
     * 将一组员工表达式数据持久化到数据库中
     *
     * @param exprList 员工表达式列表，包含多个员工表达式对象
     */
    void saveEmpExpr(@Param("exprList") List<EmpExpr> exprList);

    // 批量删除员工工作经验信息
    void deleteEmpByIds(@Param("empIds") List<Integer> empIds);

    // 根据员工ID查询员工工作经验信息
    List<EmpExpr> findEmpById(Integer id);
}
