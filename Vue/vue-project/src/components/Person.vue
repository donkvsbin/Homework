<template>
  <div>
    <el-card style="width: 45%">
      <template #header>
        <div class="card-header" style="font-size: 30px; margin-left: 20px; display: flex; align-items: center;">
          <el-icon style="margin-right: 10px;"><UserFilled /></el-icon>
          <span>个人信息编辑</span>
        </div>
      </template>
      <el-form ref="formRef" :rules="data.rules" :model="data.form" >
        <el-form-item label="头像" :label-width="80" style="margin-bottom: 20px;">
          <el-upload
            class="avatar-uploader"
            action="http://localhost:8081/files/upload"
            :show-file-list="false"
            :on-success="handleAvatarSuccess"
          >
            <img v-if="data.form.avatar" :src="data.form.avatar" class="avatar" />
            <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
          </el-upload>
        </el-form-item>
        <!--账号 -->
        <el-form-item label="账号" prop="username" :label-width="80" style="">
          <el-input v-model="data.form.username" disabled autocomplete="off" placeholder="请输入账号" style="width: 85%;"/>
        </el-form-item>
        <!--名称-->
        <el-form-item label="名称" prop="name" :label-width="80"  style="padding-top: 15px;">
          <el-input v-model="data.form.name"  autocomplete="off" placeholder="请输入姓名" style="width: 85%;"/>
        </el-form-item>
        <div v-if="data.user.role === 'EMP'">
          <!--性别 -->
          <el-form-item label="性别" :label-width="80" style="">
            <el-radio-group v-model="data.form.sex" style="width: 85%;">
              <el-radio label="男" >男</el-radio>
              <el-radio label="女">女</el-radio></el-radio-group>
          </el-form-item>
          <!--编号 -->
          <el-form-item label="编号" :label-width="80" style="">
            <el-input type="number" v-model="data.form.no" autocomplete="off" placeholder="请输入编号" style="width: 85%;"/>
          </el-form-item>
          <!--年龄 -->
          <el-form-item label="年龄" :label-width="80" style="">
            <el-input-number v-model="data.form.age" :min="18" autocomplete="off" style="width: 40%;"/>
          </el-form-item>
          <!--描述 -->
          <el-form-item label="描述" :label-width="80" style="">
            <el-input type="textarea" placeholder="请输入描述" v-model="data.form.description" autocomplete="off" style="width: 85%;"/>
          </el-form-item>

        </div>

        <el-button type="primary" @click="updateUser"  style="display: flex; justify-content: center; margin: 0 auto;" size="large">保存</el-button>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive , ref} from 'vue'
import request from "@/utils/request.js";
import { ElMessage } from "element-plus";

const data = reactive({
  user:JSON.parse(localStorage.getItem('system-user')),
  form: {},
  rules:{

  }
})

if(data.user.role === 'EMP'){
  request.get('/employee/selectById/' + data.user.id).then(res=>{
    data.form = res.data
  })
}else if(data.user.role === 'ADMIN'){
  request.get('/admin/selectById/' + data.user.id).then(res=>{
    data.form = res.data
  })
}

const emit = defineEmits(['updateUser'])

const updateUser = () => {
  if(data.user.role === 'EMP'){
    request.put('/employee/update', data.form).then(res=>{
      if(res.code == 200){
        ElMessage.success("更新成功")
        //更新缓存
        localStorage.setItem('system-user', JSON.stringify(data.form))
        //触发父组件更新用户信息
        emit('updateUser')
      }
    })
  }else if(data.user.role === 'ADMIN'){
    request.put('/admin/update', data.form).then(res=>{
      if(res.code == 200){
        ElMessage.success("更新成功")
        //更新缓存
        localStorage.setItem('system-user', JSON.stringify(data.form))
        //触发父组件更新用户信息
        emit('updateUser')
      }
    })
  }
}

const handleAvatarSuccess = (res) => {
  console.log(res.data)
  data.form.avatar = res.data
}
</script>


<style scoped>
.avatar-uploader .avatar {
  width: 178px;
  height: 178px;
  display: block;
}
</style>

<style>
.avatar-uploader .el-upload {
  border: 2px dashed var(--el-border-color);
  border-radius: 50%;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 15px;
  color: #8c939d;
  width: 75px;
  height: 75px;
  text-align: center;
}
</style>
