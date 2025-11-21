<template>
  <div>
<!--    查询页面    -->
    <el-card style="width: auto; height: auto; margin-bottom:10px; " >
      <el-input style="width: 300px; margin-right: 10px" v-model="data.name" placeholder="请输入内容" prefix-icon="Search"/>
      <el-button type="primary">查询</el-button>
    </el-card>

<!--    新增按钮   -->
    <el-card >
      <el-button type="primary">新增</el-button>
      <el-button type="success" >导入</el-button>
      <el-button type="success">导出</el-button>
      <el-button type="danger">批量删除</el-button>

      <el-table stripe :data="data.list" style="margin-top: 15px">
        <el-table-column prop="id" label="ID" />
        <el-table-column prop="name" label="姓名" />
        <el-table-column prop="sex" label="性别" />
        <el-table-column prop="no" label="编号" />
        <el-table-column prop="age" label="年龄" />
        <el-table-column prop="description" label="描述" />
        <el-table-column label="操作">
          <template #default="scope">
            <el-button type="primary" :icon="Edit" circle />
            <el-button type="danger" :icon="Delete" circle />
          </template>
        </el-table-column>
      </el-table>
      <el-pagination style="margin-top: 25px"
        v-model:current-page="data.pageNum"
        v-model:page-size="data.pageSize"
        :page-sizes="[5, 10, 20, 50]"
        background
        layout="total, sizes, prev, pager, next, jumper"
        :total="data.total"
      />

    </el-card>
  </div>
</template>


<script setup>
import {reactive} from "vue";
import {
  Check,
  Delete,
  Edit,
  Message,
  Search,
  Star,
} from '@element-plus/icons-vue'
import request from "@/utils/request.js";
const data = reactive({
  name:"",
  list:[],
  pageNum:1,
  pageSize:10,
  total:50
})

request.get('employee/selectAll').then(res=>{
  console.log(res)
  data.list = res.data
})
</script>


<style scoped>

</style>
