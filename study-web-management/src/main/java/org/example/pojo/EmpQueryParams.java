package org.example.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 员工查询参数类
 * 用于封装员工信息查询的条件参数
 */
@Data
public class EmpQueryParams {
    /**
     * 页码，默认为第1页
     */
    private Integer page = 1;

    /**
     * 每页显示记录数，默认为10条
     */
    private Integer pageSize = 10;

    /**
     * 员工姓名，用于模糊查询
     */
    private String name;

    //学历
    private Integer degree;

    //班级id
    private Integer clazzId;
    /**
     * 员工性别，1表示男，2表示女
     */
    private Integer gender;

    /**
     * 查询起始日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;

    /**
     * 查询结束日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;
}
