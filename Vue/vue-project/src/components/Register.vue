<template>
  <div class="login-page">
    <div class="left-section">
      <img src="https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=1200&q=80" alt="Background">
    </div>

    <div class="right-section" style="width: 30%">
      <div class="login-container">
        <el-form
          :model="data.form"
          ref="ruleForm"
          label-width="120px"
          label-position="left"
          @submit.prevent="register"
          :rules="data.rules"
        >
        <div class="logo-section">
          <div class="logo">
            <svg viewBox="0 0 24 24">
              <path d="M19.27 5.33C17.94 4.71 16.5 4.26 15 4a.09.09 0 0 0-.07.03c-.18.33-.39.76-.53 1.09a16.09 16.09 0 0 0-4.8 0c-.14-.34-.35-.76-.54-1.09c-.01-.02-.04-.03-.07-.03c-1.5.26-2.93.71-4.27 1.33c-.01 0-.02.01-.03.02c-2.72 4.07-3.47 8.03-3.1 11.95c0 .02.01.04.03.05c1.8 1.32 3.53 2.12 5.24 2.65c.03.01.06 0 .07-.02c.4-.55.76-1.13 1.07-1.74c.02-.04 0-.08-.04-.09c-.57-.22-1.11-.48-1.64-.78c-.04-.02-.04-.08-.01-.11c.11-.08.22-.17.33-.25c.02-.02.05-.02.07-.01c3.44 1.57 7.15 1.57 10.55 0c.02-.01.05-.01.07.01c.11.09.22.17.33.26c.04.03.04.09-.01.11c-.52.31-1.07.56-1.64.78c-.04.01-.05.06-.04.09c.32.61.68 1.19 1.07 1.74c.03.01.06.02.09.01c1.72-.53 3.45-1.33 5.25-2.65c.02-.01.03-.03.03-.05c.44-4.53-.73-8.46-3.1-11.95c-.01-.01-.02-.02-.04-.02zM8.52 14.91c-1.03 0-1.89-.95-1.89-2.12s.84-2.12 1.89-2.12c1.06 0 1.9.96 1.89 2.12c0 1.17-.84 2.12-1.89 2.12zm6.97 0c-1.03 0-1.89-.95-1.89-2.12s.84-2.12 1.89-2.12c1.06 0 1.9.96 1.89 2.12c0 1.17-.83 2.12-1.89 2.12z"/>
            </svg>
          </div>
          <h1 class="welcome-title" style="font-size: 30px">注册页面</h1>
        </div>
          <div class="form-item">
            <label class="input-label" style="font-size: 18px;">请输入账号 <span class="required">*</span></label>
            <el-input v-model="data.form.username"  placeholder="" size="large" @keyup.enter="register"/>
          </div>

        <div class="form-item">
          <label class="input-label" style="font-size: 18px;">请输入用户名 <span class="required">*</span></label>
          <el-input v-model="data.form.name" placeholder="" size="large" @keyup.enter="register"/>
        </div>

        <div class="form-item">
          <label class="input-label" style="font-size: 18px;" >请输入密码 <span class="required">*</span></label>
          <el-input
            v-model="data.form.password"
            type="password"
            placeholder=""
            show-password
            size="large"
            @keyup.enter="register"
          />
          <label class="input-label" style="font-size: 18px; margin-top: 15px" >请确认密码 <span class="required">*</span></label>
          <el-input
            v-model="data.form.password"
            type="password"
            placeholder=""
            show-password
            size="large"
            @keyup.enter="register"
          />
        </div>

        <el-button class="login-button" @click="register">注册</el-button>

        <div class="register-text" style="font-size: 15px">
          已有账号？
          <router-link to="/login" class="register-link">去登录</router-link>
        </div>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup lang="js">
import {reactive, ref} from 'vue'
import {ElMessage} from "element-plus";
import request from "@/utils/request.js";

const validatePass = (rule, value, callback) => {
  if (!value) {
    callback(new Error('Please input the password'))
  } else if (value !== data.form.password) {
    callback(new Error('Two passwords are inconsistent'))
  } else {
    callback()
  }
}

const data = reactive({
  form: {
    username: '',
    password: '',
  },
  rules: {
    username: [
      {required: true, message: 'Please input the username', trigger: 'blur'},
    ],
    password: [
      {required: true, message: 'Please input the password', trigger: 'blur'},
    ],
    comfirmPassword: [
      {validator: validatePass, trigger: 'blur'},
    ],
  },
})

const ruleForm = reactive({
  pass: '',
  checkPass: '',
  age: '',
})

const register = () => {
  // 登录逻辑
  request.post("/register",data.form ).then(res => {
    if(res.code == 200){
      ElMessage.success("注册成功")
      setTimeout(()=>{
        location.href = '/login'
      },500)

    }else{
      ElMessage.error("注册失败")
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

:deep(.el-input__inner) {
  color: #F2F3F5 !important;
  font-size: 14px !important;
}

:deep(.el-input__wrapper:hover),
:deep(.el-input__wrapper.is-focus) {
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
