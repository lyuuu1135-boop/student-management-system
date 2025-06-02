<template>
  <div>
    <el-container style="height: 500px;">
      <!--      侧边栏-->
      <el-aside  class="m-aside">
        <!--        logo和系统名称-->
        <div class="m-sysName" >
          <img src="@/assets/logo.png" alt="" width="10%">
          <span class="m-nameText">学生管理系统</span>
        </div>
        <!--        侧边菜单栏-->
        <el-menu class="el-menu" :default-active="$route.path" router >
          <el-submenu index="1">
            <template slot="title"><i class="el-icon-user"></i>系统首页</template>
            <el-menu-item index="/manager/home">系统首页</el-menu-item>
          </el-submenu>
          <el-submenu index="2" v-if="user.role === 1">
            <template slot="title"><i class="el-icon-user"></i>用户管理</template>
            <el-menu-item index="/manager/admin">管理员管理</el-menu-item>
            <el-menu-item index="/manager/user">用户管理</el-menu-item>
          </el-submenu>
          <el-submenu index="3">
            <template slot="title"><i class="el-icon-news"></i>信息管理</template>
            <el-menu-item index="/manager/grade">班级管理</el-menu-item>
            <el-menu-item index="/manager/activity">活动管理</el-menu-item>
            <el-menu-item index="/manager/record">预约管理</el-menu-item>
            <el-menu-item index="/manager/news">新闻管理</el-menu-item>
            <el-menu-item index="/manager/takeoff">请假管理</el-menu-item>
            <el-menu-item index="/manager/comment">评论管理</el-menu-item>
            <el-menu-item index="/manager/message">留言管理</el-menu-item>

          </el-submenu>
          <el-submenu index="4">
            <template slot="title"><i class="el-icon-set-up"></i>系统设置</template>
            <el-menu-item index="/manager/password">修改密码</el-menu-item>
          </el-submenu>
        </el-menu>
      </el-aside>
      <!--      右侧-->
      <el-container class="right-container">
        <!--        顶部菜单栏-->
        <el-header class="top-header">
          <img :src="user.avatar" alt="" style="width: 40px; height:40px;border-radius: 50%;margin-right: 10px;">
          <span style="color: #4c5a73;font-weight: bold;font-size: 14px;margin-right: 20px">欢迎您，{{ user.userName }}</span>
          <el-dropdown>
            <i class="el-icon-setting" style="margin-right: 15px"></i>
            <el-dropdown-menu slot="dropdown">
              <div @click="goToPerson"><el-dropdown-item>个人中心</el-dropdown-item></div>
              <div @click="goToPerson"><el-dropdown-item>退出登录</el-dropdown-item></div>
            </el-dropdown-menu>
          </el-dropdown>

        </el-header>
        <!--表单-->
        <el-main >
          <div>
            <router-view/>
          </div>
        </el-main>

      </el-container>
    </el-container>

  </div>
</template>

<!--<script lang="ts">-->
<!--import user from "./manager/User.vue";-->
<!--import {defineComponent} from "vue";-->

<!--export default defineComponent({-->
<!--  computed: {-->
<!--    user() {-->
<!--      return user-->
<!--    }-->
<!--  }-->
<!--})-->



<!--</script>-->

<script>
import request from "@/utils/request";

export default {
  name: "ManagerLayout",

  data () {
    return {
      // 定义User对象，从缓存里取值
      user: JSON.parse(localStorage.getItem("user") || {}),
    }
  },


  methods: {
// 退出登录方法
    logout() {
      //主动清除缓存
      localStorage.removeItem("user");
      this.$router.push("/login");
    },
    goToPerson() {
      if (this.user.role === 1) {
        this.$router.push("/end/pAdmin")
      }
      if (this.user.role === 2) {
        this.$router.push("/end/pUser")
      }

    },
  }

}
</script>