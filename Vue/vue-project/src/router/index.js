import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', redirect: '/Login' },
    { path: '/home', name: 'home', component: () => import('@/components/Home.vue') },
    { path:'/manager',name:'manager',component:()=>import('@/components/Manager.vue'),children:[
        { path: 'test', name: 'test',meta:{ title:'测试1' },  component: () => import('@/components/Test.vue') },
        { path: 'test2', name: 'test2', meta:{ title:'测试2' }, component: () => import('@/components/test2.vue') },
        { path: 'employee', name: 'employee', meta:{title:'员工数据'}, component: () => import('@/components/Employee.vue')},
        { path: 'admin', name: 'admin', meta:{title:'管理员数据'}, component: () => import('@/components/Admin.vue')},
        { path: 'person', name: 'person', meta:{title:'个人信息'}, component: () => import('@/components/Person.vue')},
        { path: 'password', name: 'password', meta:{title:'修改密码'}, component: () => import('@/components/Password.vue')},
      ]},
    { path:'/404',name:'NotFound', meta:{title:'404'} ,component:()=>import('@/components/404.vue')},
    { path:'/login',name:'login', meta:{title:'登录'} ,component:()=>import('@/components/Login.vue')},
    { path:'/register',name:'register', meta:{title:'注册'} ,component:()=>import('@/components/Register.vue')},


    { path:'/:pathMatch(.*)',redirect:'/404' },
  ],
})

router.beforeEach((to, from, next) => {
  document.title = to.meta.title
  next()
})

export default router
