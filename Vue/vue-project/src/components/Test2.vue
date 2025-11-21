<template>
  <div>
    <div style="margin-bottom: 20px">
      <el-button type="primary" @click="router.back()">返回</el-button>
    </div>
    <div style="margin-bottom: 20px">
      <el-input v-model="data.input" style="width: 240px" placeholder="Please input" prefix-icon="Search" clearable/>{{data.input}}
      <el-input suffix-icon="Calendar" style="width: 240px" placeholder="   日历"/>
    </div>


    <div style="margin-bottom: 20px">
      <el-select v-model="data.value" placeholder="Select" style="width: 240px" clearable>
        <el-option
          v-for="item in data.options"
          :key="item.id"
          :label="item.label"
          :value="item.value"
        />
      </el-select>{{data.value}}
    </div>

    <div style="margin-bottom: 20px">
      <el-radio-group v-model="data.sex">
        <el-radio value="Man">男</el-radio>
        <el-radio value="Woman">女</el-radio>
      </el-radio-group>{{data.sex}}
    </div>

    <div style="margin-bottom: 20px">
      <el-radio-group v-model="data.place" size="large" fill="#6cf">
        <el-radio-button label="New York" value="New York" />
        <el-radio-button label="Washington" value="Washington" />
        <el-radio-button label="Los Angeles" value="Los Angeles" />
        <el-radio-button label="Chicago" value="Chicago" />
      </el-radio-group>{{data.place}}
    </div>

    <div style="margin-bottom: 20px">
      <el-checkbox-group v-model="data.checklist">
        <el-checkbox v-for="item in data.options" :key="item.id" :value="item.name" :label="item.label"/>
      </el-checkbox-group>{{data.checklist}}
    </div>

    <div class="demo-image__preview">
      <el-image
        style="width: 100px; height: 100px"
        :src="'https://www.runoob.com/wp-content/uploads/2017/01/vue.png'"
        :zoom-rate="1.2"
        :max-scale="7"
        :min-scale="0.2"
        :preview-src-list="srcList"
        show-progress
        :initial-index="0"
        fit="cover"
      />
    </div>
  </div>
</template>

<script setup>
import {reactive, ref} from "vue";
import router from "@/router/index.js";

const data = reactive({
  input:"",
  value: '',
  options: [
    {id:0 ,label: 'Option A', name: '苹果'},
    {id:1 ,label: 'Option B', name: '香蕉'},
    {id:2 ,label: 'Option C', name: '橘子'},
    {id:3 ,label: 'Option D', name: '橘子2'},
  ],
  sex: 'Man',
  place:'New York',
  checklist: [],
  id:router.currentRoute.value.query.id,
  name:router.currentRoute.value.query.name,
})
const srcList = [
  'https://www.runoob.com/wp-content/uploads/2017/01/vue.png',
  'https://fuss10.elemecdn.com/1/34/19aa98b1fcb2781c4fba33d850549jpeg.jpeg',
  'https://fuss10.elemecdn.com/0/6f/e35ff375812e6b0020b6b4e8f9583jpeg.jpeg',
  'https://fuss10.elemecdn.com/9/bb/e27858e973f5d7d3904835f46abbdjpeg.jpeg',
  'https://fuss10.elemecdn.com/d/e6/c4d93a3805b3ce3f323f7974e6f78jpeg.jpeg',
  'https://fuss10.elemecdn.com/3/28/bbf893f792f03a54408b3b7a7ebf0jpeg.jpeg',
  'https://fuss10.elemecdn.com/2/11/6535bcfb26e4c79b48ddde44f4b6fjpeg.jpeg',
];
  console.log('传递的id是'+data.id + '  传递的name是'+data.name)
</script>


<style scoped>

</style>
