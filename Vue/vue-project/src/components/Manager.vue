<template>
  <div>
<!--    头部开始    -->
    <div style="height: 60px; background-color: #3f9cfb; display: flex; align-items: center; justify-content: flex-start; padding-left: 25px;">
      <div style="display: flex; align-items: center;"><img src="@/assets/icon/discord.png" alt="" style="width: 40px; height: auto; max-height: 30px; padding-right: 10px"></div>
      <div style="color: white; font-family: Arial, sans-serif; font-size: 24px; font-weight: bold;">后台管理系统</div>

      <!--      头像和ID       -->
    <div style="margin-left: auto; margin-right: 100px; display: flex; align-items: center;">
      <img :src="data.user.avatar || 'https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png'" alt="Avatar" style="width: 40px; height: 40px; border-radius: 50%; margin-right: 10px;">
      <span style="color: white; font-family: Arial, sans-serif; font-size: 16px; font-weight: bold;">{{ data.user.name }}</span>
    </div>

    </div>

<!--    主题部分     -->
    <div style="display: flex; ">

      <!--      左侧导航菜单     -->
      <div style="width: 200px; border-right: 1px solid #ddd; min-height: calc(100vh - 60px);">
        <el-menu router :default-active="router.currentRoute.value.path" >
          <el-menu-item index="/manager">
            <el-icon><House /></el-icon>
            <span>系统首页</span>
          </el-menu-item>
<!--          用户管理         -->
          <el-sub-menu >
            <template #title>
              <el-icon><User /></el-icon>
              <span>用户管理</span>
            </template>
            <el-menu-item index="/manager/Employee">
              <el-icon><User /></el-icon>
              <span>用户列表</span>
            </el-menu-item>
            <el-menu-item index="/manager/admin">
              <el-icon><Management /></el-icon>
              <span>管理员列表</span>
            </el-menu-item>
          </el-sub-menu>

          <el-menu-item index="/manager/person">
            <el-icon><UserFilled /></el-icon>
            <span>个人信息</span>
          </el-menu-item>

          <el-menu-item index="2">
            <el-icon><Goods /></el-icon>
            <span>商品管理</span>
          </el-menu-item>
          <el-menu-item index="3">
            <el-icon><Document /></el-icon>
            <span>订单管理</span>
          </el-menu-item>
          <el-menu-item index="/manager/password">
            <el-icon><Lock /></el-icon>
            <span>修改密码</span>
          </el-menu-item>
          <el-menu-item  @click="logout">
            <el-icon><SwitchButton /></el-icon>
            <span>登出系统</span>
          </el-menu-item>
        </el-menu>
      </div>
       <!--      左侧导航栏结束       -->

      <!--     右侧菜单      -->
      <div style="flex: 1;width: 0; padding: 20px; background-color: #ffffff">
        <router-view @updateUser="updateUser"/>
      </div>
    </div>
  </div>
</template>

<script setup>
import router from "@/router/index.js";
import {reactive} from "vue";
import {Lock} from "@element-plus/icons-vue";

const data = reactive( {
  user:JSON.parse(localStorage.getItem('system-user'))
})

const logout = ()=>{
  localStorage.removeItem('system-user')
  location.href='/login'
}

const updateUser = ()=>{
  data.user = JSON.parse(localStorage.getItem('system-user'))
}

</script>

<style scoped>
.el-menu .is-active {
  background-color: #f5f5f5 !important;
}
</style>
