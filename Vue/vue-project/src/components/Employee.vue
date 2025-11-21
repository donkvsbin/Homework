<template>
  <div>
    <!--    查询页面    -->
    <el-card style="width: auto; height: auto; margin-bottom:10px; " >
      <el-input style="width: 300px; margin-right: 10px" v-model="data.name" placeholder="请输入内容" prefix-icon="Search" @keyup.enter="load"/>
      <el-button type="primary" @click="load">查询</el-button>
    </el-card>

    <!--    新增按钮   -->
    <el-card >
      <el-button type="primary" @click="handleAdd">新增</el-button>
      <el-button type="success" >导入</el-button>
      <el-button type="success">导出</el-button>
      <el-button type="danger" @click="deleteBatch">批量删除</el-button>

      <el-table stripe :data="data.list" style="margin-top: 15px" @selection-change="handleSelectionChange">
      <!--        设置多选        -->
        <el-table-column type="selection"  width="55" />
        <el-table-column prop="username" label="账号" />
        <el-table-column prop="name" label="姓名" />
        <el-table-column prop="sex" label="性别" />
        <el-table-column prop="role" label="角色" />
        <el-table-column prop="no" label="编号" />
        <el-table-column prop="age" label="年龄" />
        <el-table-column prop="description" label="描述" />
        <el-table-column prop="departmentId" label="部门" />
        <el-table-column label="操作">
          <template #default="scope">
            <el-button @click="handleUpdate(scope.row)" type="primary" :icon="Edit" circle />
            <el-button @click="deleteById(scope.row.id)" type="danger" :icon="Delete" circle />
          </template>
        </el-table-column>
      </el-table>
      <el-pagination style="margin-top: 25px"
                     @current-change="load"
                     @size-change="load"
                     v-model:current-page="data.pageNum"
                     v-model:page-size="data.pageSize"
                     :page-sizes="[5, 10, 20, 50]"
                     background
                     layout="total, sizes, prev, pager, next, jumper"
                     :total="data.total"
      />

      <el-dialog title="新增员工" v-model="data.formvisible"  width="400" destroy-on-close>
        <el-form ref="formRef" :rules="data.rules" :model="data.form">
            <!--名称-->
          <el-form-item label="名称" prop="name" :label-width="80"  style="padding-top: 15px;">
            <el-input v-model="data.form.name"  autocomplete="off" placeholder="请输入姓名" style="width: 85%;"/>
          </el-form-item>
          <!--账号 -->
          <el-form-item label="账号" prop="username" :label-width="80" style="">
            <el-input v-model="data.form.username" autocomplete="off" placeholder="请输入账号" style="width: 85%;"/>
          </el-form-item>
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
        </el-form>
        <template #footer>
          <div class="dialog-footer">
            <el-button @click="data.formvisible = false">取消</el-button>
            <el-button type="primary" @click="save">保存</el-button>
          </div>
        </template>
      </el-dialog>

    </el-card>
  </div>
</template>


<script setup>
import {reactive , ref} from "vue";
import {
  Check,
  Delete,
  Edit,
  Message,
  Search,
  Star,
} from '@element-plus/icons-vue'
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import axios from "axios";
const data = reactive({
  name:"",
  list:[],
  pageNum:1,
  pageSize:10,
  total:0,
  formvisible:false,
  form:{},
  ids:[],
  rules:{
    username: [
      {required: true, message: "请输入员工账号", trigger: "blur"},
    ],
    name: [
      {required: true, message: "请输入员工名称", trigger: "blur"},
    ],
  }
})

const formRef = ref()

const load =()=>{
  request.get('/employee/selectByPage',{params:{
    name:data.name,
    pageNum:data.pageNum,
    pageSize:data.pageSize
    }}).then(res=>{
    data.list = res.data.list
    data.total = res.data.total
    //console.log( res.data.list)
  })
}
load()

const handleAdd =()=>{
  data.formvisible=true
  data.form={}
}

const handleUpdate =(row)=>{
  data.formvisible=true
  data.form = JSON.parse(JSON.stringify(row))  //深拷贝一个行对象
}

const save =()=>{
  formRef.value.validate(valid=>{
    if(valid){
      data.form.id ? update() : add()
    }else {
      ElMessage.error("请填写正确的数据")
    }
  })
}

//新增员工
const add =() =>{
  request.post('/employee/insert',data.form).then(res=>{
    if(res.code==200){
      ElMessage.success("添加成功")
      data.formvisible=false
      load()
    }else {
      ElMessage.error(res.msg)
    }
  })
}

//修改员工
const update =()=>{
  request.put('/employee/update',data.form).then(res=>{
    if(res.code==200){
      ElMessage.success("修改成功")
      data.formvisible=false
      load()
    }else {
      ElMessage.error(res.msg)
    }
  })
}

const deleteById =(id) =>{
  ElMessageBox.confirm("确定要删除吗？", "提示", {type: "warning"}).then(() => {
    request.delete('/employee/delete/'+id).then(res=>{
      if(res.code == 200){
        ElMessage.success("操作成功")
        load()
      }else {
        ElMessage.error(res.msg)
      }
    })
  }).catch()
}

const handleSelectionChange =(rows) =>{
  data.ids = rows.map(row => row.id)
   console.log(data.ids)
}


const deleteBatch =()=>{
  if (data.ids.length === 0){
    ElMessage.warning("请选择要删除的行")
    return
  }
  ElMessageBox.confirm("确定要删除吗？", "提示", {type: "warning"}).then(() => {
    request.delete('/employee/deleteBatch',{
      data: data.ids
    }).then(res=>{
      if(res.code == 200){
        ElMessage.success("操作成功")
        load()
      }else {
        ElMessage.error(res.msg)
      }
    })
  }).catch()
}
</script>


<style scoped>

</style>
