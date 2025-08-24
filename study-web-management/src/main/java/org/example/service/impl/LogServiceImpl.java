package org.example.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.mapper.LogMapper;
import org.example.pojo.EmpQueryParams;
import org.example.pojo.Log;
import org.example.pojo.PageResult;
import org.example.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LogServiceImpl implements LogService {
    @Autowired
    private LogMapper logMapper;

    @Override
    public void insertLog(Log log) {
        logMapper.insertLog(log);
    }

    @Override
    public PageResult<Log> getLogPage(EmpQueryParams params) {
        PageHelper.startPage(params.getPage(), params.getPageSize());
        List<Log> list = logMapper.getLogPage(params);
        Page<Log> page = (Page<Log>) list;
        return new PageResult(page.getTotal(), page.getResult());
    }
}
