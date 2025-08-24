package org.example.controller;


import lombok.extern.slf4j.Slf4j;
import org.example.pojo.Emp;
import org.example.pojo.LoginInfo;
import org.example.pojo.Result;
import org.example.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RestController
public class LoginController {
    @Autowired
    private EmpService empService;

    /**
     * 用户登录接口
     * @param emp 包含用户名和密码的员工对象
     * @return 登录成功返回包含登录信息的结果对象，失败返回错误信息
     */
    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("登录: emp={}", emp);
        // 执行用户登录验证
        LoginInfo login = empService.login(emp);
        // 根据登录结果返回相应信息
        return login == null ? Result.error("用户名或密码错误") : Result.success(login);
    }

}
