package org.example.service;

import org.example.pojo.EmpQueryParams;
import org.example.pojo.Log;
import org.example.pojo.PageResult;

public interface LogService {
    void insertLog(Log log);

    PageResult<Log> getLogPage(EmpQueryParams params);
}
