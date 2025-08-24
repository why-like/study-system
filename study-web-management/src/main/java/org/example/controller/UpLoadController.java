package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.Result;
import org.example.utils.AliyunOSSOperator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.swing.plaf.multi.MultiMenuItemUI;

@Slf4j
@RestController
public class UpLoadController {
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    /**
     * 上传文件接口
     * @param file 待上传的文件
     * @return 上传成功后的文件访问URL
     * @throws Exception 文件上传过程中可能抛出的异常
     */
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        // 调用阿里云OSS操作器上传文件，获取文件访问URL
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传成功，返回url：{}", url);
        return Result.success(url);
    }



}
