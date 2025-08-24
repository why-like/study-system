package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.pojo.EmpQueryParams;
import org.example.pojo.Log;

import java.util.List;

@Mapper
public interface LogMapper {
    void insertLog(Log log);

    List<Log> getLogPage(EmpQueryParams params);
}
