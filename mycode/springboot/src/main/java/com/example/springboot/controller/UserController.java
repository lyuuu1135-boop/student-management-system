package com.example.springboot.controller;

import com.example.springboot.common.Result;
import com.example.springboot.entity.User;
import com.example.springboot.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    UserService userService;



    //    查询所有数据
    @GetMapping("/alldata")
    public Result getData(){

        return Result.success(userService.GetAll());

    }

    /**
     * 新增用户接口
     */
    @PostMapping
    public Result userRegister(@RequestBody User user){

        return Result.success(userService.userRegister(user));


    }


    /**
     * 描述：根据ID删除
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        userService.delete(id);
        return Result.success();
    }

    /**
     * 描述：分页查询
     */
    @PostMapping("/page")
    public Result page(@RequestBody User search,
                       @RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "5") Integer pageSize) {
        return Result.success(userService.findPage(search, pageNum, pageSize));
    }


    /**
     * 编辑用户信息接口
     */
    @PostMapping("/edit")
    public Result userEdit(@RequestBody User user){

        return Result.success(userService.userEdit(user));

    }
    /**
     * 修改角色信息
     */
    @PostMapping("/changeRole")
    public Result userRole(@RequestBody User  user){

        return Result.success(userService.userRole(user));

    }


    /**
     * 描述：批量删除
     */
    @PostMapping("/delBatch")
    public Result delBatch(@RequestBody List<User> list){
//        后端拿到前端传过来的集合，执行循环删除操作
        for (User user : list) {
//            调用Service层已经写好的删除方法
            userService.delete(user.getId());
        }
        return Result.success();
    }





}