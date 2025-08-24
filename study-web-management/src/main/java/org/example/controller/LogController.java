package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.EmpQueryParams;
import org.example.pojo.Log;
import org.example.pojo.PageResult;
import org.example.pojo.Result;
import org.example.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class LogController {
    @Autowired
    private LogService logService;
    @GetMapping("/log/page")
    public Result getLogPage( EmpQueryParams params){
        log.info("分页查询: params={}", params);
        PageResult<Log> pageResult = logService.getLogPage(params);
        return Result.success(pageResult);
    }
}
