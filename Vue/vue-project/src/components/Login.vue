<template>
  <div class="login-page">
    <div class="left-section">
      <img src="https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=1200&q=80" alt="Background">
    </div>

    <div class="right-section" style="width: 30%">
      <div class="login-container">
        <div class="logo-section">
          <div class="logo">
            <svg viewBox="0 0 24 24">
              <path d="M19.27 5.33C17.94 4.71 16.5 4.26 15 4a.09.09 0 0 0-.07.03c-.18.33-.39.76-.53 1.09a16.09 16.09 0 0 0-4.8 0c-.14-.34-.35-.76-.54-1.09c-.01-.02-.04-.03-.07-.03c-1.5.26-2.93.71-4.27 1.33c-.01 0-.02.01-.03.02c-2.72 4.07-3.47 8.03-3.1 11.95c0 .02.01.04.03.05c1.8 1.32 3.53 2.12 5.24 2.65c.03.01.06 0 .07-.02c.4-.55.76-1.13 1.07-1.74c.02-.04 0-.08-.04-.09c-.57-.22-1.11-.48-1.64-.78c-.04-.02-.04-.08-.01-.11c.11-.08.22-.17.33-.25c.02-.02.05-.02.07-.01c3.44 1.57 7.15 1.57 10.55 0c.02-.01.05-.01.07.01c.11.09.22.17.33.26c.04.03.04.09-.01.11c-.52.31-1.07.56-1.64.78c-.04.01-.05.06-.04.09c.32.61.68 1.19 1.07 1.74c.03.01.06.02.09.01c1.72-.53 3.45-1.33 5.25-2.65c.02-.01.03-.03.03-.05c.44-4.53-.73-8.46-3.1-11.95c-.01-.01-.02-.02-.04-.02zM8.52 14.91c-1.03 0-1.89-.95-1.89-2.12s.84-2.12 1.89-2.12c1.06 0 1.9.96 1.89 2.12c0 1.17-.84 2.12-1.89 2.12zm6.97 0c-1.03 0-1.89-.95-1.89-2.12s.84-2.12 1.89-2.12c1.06 0 1.9.96 1.89 2.12c0 1.17-.83 2.12-1.89 2.12z"/>
            </svg>
          </div>
          <h1 class="welcome-title" style="font-size: 30px">管理系统</h1>
          <p class="welcome-subtitle" style="font-size: 18px">欢迎回来！</p>
        </div>

        <div class="form-item">
          <label class="input-label" style="font-size: 18px;">账号 <span class="required">*</span></label>
          <el-input v-model="data.form.username" placeholder="" size="large" @keyup.enter="login"/>
        </div>

        <div class="form-item">
          <label class="input-label" style="font-size: 18px;" >密码 <span class="required">*</span></label>
          <el-input
            v-model="data.form.password"
            type="password"
            placeholder=""
            show-password
            size="large"
            @keyup.enter="login"
          />
          <div class="form-item" style="margin-top: 15px">
            <label class="input-label" style="font-size: 18px;">用户类型 <span class="required">*</span></label>
            <el-select v-model="data.form.role" placeholder="请选择用户类型" size="large" style="width: 100%">
              <el-option style="margin-left: 10px" label="管理员" value="ADMIN"></el-option>
              <el-option style="margin-left: 10px" label="员工" value="EMP"></el-option>
            </el-select>
          </div>
          <a class="forgot-password" style="font-size: 16px">忘记密码？</a>
        </div>

        <el-button class="login-button" @click="login">登录</el-button>

        <div class="register-text" style="font-size: 15px">
          需要一个账号？
          <router-link to="/register" class="register-link">注册</router-link>
        </div>

        <div class="divider">
          <button class="qr-button">
            <svg class="qr-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v1m6 11h2m-6 0h-2v4m0-11v3m0 0h.01M12 12h4.01M16 20h4M4 12h4m12 0h.01M5 8h2a1 1 0 001-1V5a1 1 0 00-1-1H5a1 1 0 00-1 1v2a1 1 0 001 1zm12 0h2a1 1 0 001-1V5a1 1 0 00-1-1h-2a1 1 0 00-1 1v2a1 1 0 001 1zM5 20h2a1 1 0 001-1v-2a1 1 0 00-1-1H5a1 1 0 00-1 1v2a1 1 0 001 1z" />
            </svg>
            使用二维码登录
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive, ref} from 'vue'
import {ElMessage} from "element-plus";
import request from "@/utils/request.js";


const data = reactive({
  form: {
    username: '',
    password: '',
    role:"ADMIN",
  },

})

const login = () => {
  // 登录逻辑
  request.post("/login",data.form ).then(res => {
    if(res.code == 200){
      localStorage.setItem("system-user",JSON.stringify(res.data))//保存用户信息到本地
      ElMessage.success("登录成功")
      setTimeout(()=>{
        location.href = '/manager'
      },500)

    }else{
      ElMessage.error("登录失败")
    }
  })
}
</script>

<style scoped>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

html, body {
  overflow: hidden;
  width: 100%;
  height: 100%;
}

.login-page {
  width: 100vw;
  height: 100vh;
  display: flex;
  background-color: #313338;
  overflow: hidden;
  position: fixed;
  top: 0;
  left: 0;
}

.left-section {
  width: 75%;
  height: 100%;
  position: relative;
  overflow: hidden;
}

.left-section img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.left-section::after {
  content: '';
  position: absolute;
  top: 0;
  right: 0;
  width: 200px;
  height: 100%;
  background: linear-gradient(to right, transparent, rgba(49, 51, 56, 0.3));
}

.right-section {
  width: 25%;
  height: 100vh;
  background-color: #313338;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
  overflow: hidden;
}

.right-section::-webkit-scrollbar {
  width: 0;
  display: none;
}

.login-container {
  width: 100%;
  max-width: 320px;
  transform: scale(0.9);
}

.logo-section {
  text-align: center;
  margin-bottom: 20px;
}

.logo {
  width: 56px;
  height: 56px;
  background-color: #5865F2;
  border-radius: 50%;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 12px;
}

.logo svg {
  width: 36px;
  height: 36px;
  fill: white;
}

.welcome-title {
  font-size: 22px;
  font-weight: 600;
  color: #F2F3F5;
  margin-bottom: 6px;
}

.welcome-subtitle {
  font-size: 13px;
  color: #B5BAC1;
}

:deep(.el-input__wrapper) {
  background-color: #1E1F22 !important;
  box-shadow: none !important;
  border-radius: 8px !important;
  padding: 10px !important;
}

:deep(.el-select__wrapper) {
  background-color: #1E1F22 !important;
  box-shadow: none !important;
  border-radius: 8px !important;
  padding: 10px !important;
}


:deep(.el-select_dropdown__item.selected) {
  background-color: #5865F2 !important;
  color: #FFFFFF !important;
}
:deep(.el-input__inner) {
  color: #F2F3F5 !important;
  font-size: 14px !important;
}

:deep(.el-input__wrapper:hover),
:deep(.el-input__wrapper.is-focus) {
  box-shadow: none !important;
  background-color: #1E1F22 !important;
}

:deep(.el-select__wrapper:hover),
:deep(.el-select__wrapper.is-focus) {
  box-shadow: none !important;
  background-color: #1E1F22 !important;
}

.input-label {
  display: block;
  font-size: 11px;
  font-weight: 600;
  color: #B5BAC1;
  margin-bottom: 6px;
  text-transform: uppercase;
}

.required {
  color: #F23F42;
}

.forgot-password {
  display: inline-block;
  margin-top: 4px;
  font-size: 12px;
  color: #00A8FC;
  text-decoration: none;
  cursor: pointer;
}

.forgot-password:hover {
  text-decoration: underline;
}

.login-button {
  width: 100%;
  height: 40px;
  background-color: #5865F2 !important;
  border: none !important;
  border-radius: 8px !important;
  color: white !important;
  font-size: 18px !important;
  font-weight: 500 !important;
  margin-top: 16px;
  cursor: pointer;
  transition: background-color 0.2s;
}

.login-button:hover {
  background-color: #4752C4 !important;
}

.register-text {
  margin-top: 12px;
  font-size: 12px;
  color: #B5BAC1;
}

.register-link {
  color: #00A8FC;
  text-decoration: none;
  cursor: pointer;
}

.register-link:hover {
  text-decoration: underline;
}

.divider {
  margin-top: 16px;
  padding-top: 16px;
  border-top: 1px solid #3F4147;
}

.qr-button {
  width: 100%;
  height: 36px;
  background-color: transparent;
  border: none;
  border-radius: 8px;
  color: #F2F3F5;
  font-size: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  cursor: pointer;
  transition: background-color 0.2s;
}

.qr-button:hover {
  background-color: #3F4147;
}

.qr-icon {
  width: 20px;
  height: 20px;
}

.form-item {
  margin-bottom: 14px;
}
</style>
