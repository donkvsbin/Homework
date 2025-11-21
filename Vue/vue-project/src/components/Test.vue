<template>
  <div>
    <div style="margin-bottom: 20px">
      <router-link to="/manager/test2">Go Test2.vue</router-link>
      <el-button type="primary" @click="router.push({path: '/manager/test2', query:{id:2,name:'mello'}})">Click to Test2.vue</el-button>
    </div>

    <div style="font-size: 20px; font-weight: bold; color: #5f4343;">
      <h1> Test!!</h1>
    </div>

    <div style="margin-bottom: 20px;">
      <input v-model="data.b" />
    </div>

    <div style="margin-bottom: 20px;">
      <span style="color:#2c3e50" v-if="data.b === 'hello'">{{ data.b}}</span>
      <span style="color: #7f8c8d" v-else>{{data.c}}</span>
    </div>

    <div style="display: flex">
      <div @click="show(item.name)" style="margin-right: 20px;height: 300px;width: 300px;background-color: #2c3e50;text-align: center;line-height: 300px;font-size: 40px;color: white;" v-for="item in data.fruit">{{item.name}}</div>
    </div>

    <div style="margin-bottom: 20px;">
      <select style="width: 100px">
        <option v-for="item in data.fruit">{{item.name}}</option>
      </select>
      <button @click="click">click</button>
    </div>

    <div style="margin-bottom: 20px">
      <div :style="data.box"></div>
      <img :src="data.img1" alt=" " >
    </div>

    <div style="margin-bottom: 20px;">
      <el-button type="primary" plain size="small">Primary</el-button>
      <el-button type="primary" loading size="large">Primary</el-button>
      <el-button type="primary" dark   size="default">Primary</el-button>
    </div>
  </div>
</template>
<script setup>
import { reactive,ref } from 'vue'
import router from "@/router/index.js";

const a = ref(1)
const data = reactive({
  a:12,
  b:"hello",
  c:"world",
  arr:[1,2,3],
  fruit:[
    {name:"apple",color:"red"},
    {name:"banana",color:"yellow"},
    {name:"grape",color:"purple"}
  ],
  box:{
    width:"100px",
    height:"100px",
    backgroundColor:"#2c3e50"
  },
  img1:"https://www.runoob.com/wp-content/uploads/2017/01/vue.png",

})


const click = () => {
  console.log(data.a)
}
const show = (value) => {
  alert( value )
}
</script>
