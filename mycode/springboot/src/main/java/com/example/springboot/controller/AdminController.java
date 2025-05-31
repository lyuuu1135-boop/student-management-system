package com.example.springboot.controller;

import com.example.springboot.common.Result;
import com.example.springboot.common.ResultCode;
import com.example.springboot.entity.Admin;
import com.example.springboot.exception.CustomException;
import com.example.springboot.service.AdminService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@CrossOrigin
@RestController
@RequestMapping("/admin")
public class AdminController {
    @Resource
    AdminService adminService;

    //    查询所有数据
    @GetMapping("/alldata")
    public Result getData(){

        List<Admin> admins = adminService.getAll();
        if (admins.size() < 1){
            throw new CustomException(ResultCode.DATA_LESS);
        }
        return Result.success(admins);

    }

    /**
     * 管理员登录接口
     */

    @PostMapping("/login")
    public Result adminLogin(@RequestBody Admin admin){

        return Result.success(adminService.adminLogin(admin));

    }


    /**
     * 编辑管理员信息接口
     */
    @PostMapping("/edit")
    public Result adminEdit(@RequestBody Admin admin){

        return Result.success(adminService.adminEdit(admin));

    }


}