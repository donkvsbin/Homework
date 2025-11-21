<template>
  <div>
    <el-card style="width: 45%">
      <template #header>
        <div class="card-header" style="font-size: 30px; margin-left: 20px; display: flex; align-items: center;">
          <el-icon style="margin-right: 10px;"><Lock /></el-icon>
          <span>修改密码</span>
        </div>
      </template>
      <el-form ref="formRef" :rules="data.rules" :model="data.form" >
        <!--原密码-->
        <el-form-item label="原密码" prop="password" :label-width="90"  style="padding-top: 15px;">
          <el-input v-model="data.form.password" type="password" autocomplete="off" placeholder="请输入原密码" style="width: 85%;" show-password/>
        </el-form-item>
        <!--密码-->
        <el-form-item label="新密码" prop="password" :label-width="90"  style="padding-top: 15px;">
          <el-input v-model="data.form.newPassword" type="password" autocomplete="off" placeholder="请输入新密码" style="width: 85%; " show-password/>
        </el-form-item>
        <!--确认密码-->
        <el-form-item label="确认新密码" prop="password" :label-width="90"  style="padding-top: 15px;">
          <el-input v-model="data.form.confirmPassword" type="password" autocomplete="off" placeholder="请确认新密码" style="width: 85%;" show-password/>
        </el-form-item>
        <el-button type="primary" @click="updatePassword"  style="display: flex; justify-content: center; margin: 0 auto;" size="large">修改</el-button>
      </el-form>
    </el-card>
  </div>
</template>


<script setup>
import {reactive} from "vue";
import {Lock} from "@element-plus/icons-vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";

const data = reactive({
  user:JSON.parse(localStorage.getItem('system-user')),
  form: {
    password: '',
    newPassword: '',
    confirmPassword: '',
  },
  rules:{},
})


const updatePassword = ()=>{
  data.form.id = data.user.id
  data.form.role = data.user.role
   request.put('/updatePassword',data.form).then(res=>{
     if(res.code == 200){
       ElMessage.success('密码修改成功，请重新登录')
       localStorage.removeItem('system-user')
       setTimeout(()=>{
         window.location.href = '/login'
       },500)
     }
   }).catch(err=>{
     ElMessage.error(err.response.data.message)
   })
}
</script>

<style scoped>

</style>
