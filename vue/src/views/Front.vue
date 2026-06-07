<template>
  <div>
  <div style="height: 80px; background-color: #2e3143; display: flex; align-items: center; ">
    <div style="width:12%">
      <div style="padding-left: 20px; display: flex; align-items: center">
        <img src="@/assets/imgs/ico_favicon.png" alt="" style="width: 40px">
        <div style="font-weight: bold; font-size: 24px; margin-left: 5px; color: #fff">中草药商城</div>
      </div>
    </div>
    <div style="width:80%; height: 90px; display: flex; align-items: center ">
      <div style="flex:1">
        <el-menu router :default-active="router.currentRoute.value.path" style="background-color:#2e3143;" ellipsis mode="horizontal">
          <el-menu-item index="/front/home">首页</el-menu-item>
          <el-menu-item index="/front/news">常识资讯</el-menu-item>
          <el-menu-item index="/front/goods">精选商品</el-menu-item>
          <el-menu-item index="/front/cart">购物车</el-menu-item>
          <el-menu-item index="/front/userOrders">商品订单</el-menu-item>
        </el-menu>
      </div>
      <div style="width: fit-content" v-if="router.currentRoute.value.path !== '/front/goods'">
<!--        @keyup.enter:回车动作-->
        <el-input @keyup.enter="search" prefix-icon="Search" style="width:300px; height:40px" v-model="data.goodsName" placeholder="请输入商品名称查询"></el-input>
      </div>
    </div>
    <div style="width:20%; text-align: right; padding-right: 10px">
      <el-dropdown>
        <div style="display: flex; align-items: center;">
        <img style="width: 40px; height: 40px; border-radius: 50%" :src="data.user.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'" alt="">
        <span style="color: #fff; margin-left: 5px">{{ data.user.name || '用户123' }}</span>
        </div>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item @click.native="router.push('/front/userRecharge')">我的充值</el-dropdown-item>
            <el-dropdown-item @click.native="router.push('/front/userCollect')">我的收藏</el-dropdown-item>
            <el-dropdown-item @click.native="router.push('/front/userComment')">我的评价</el-dropdown-item>
            <el-dropdown-item @click.native="router.push('/front/person')">个人信息</el-dropdown-item>
            <el-dropdown-item @click.native="router.push('/front/password')">修改密码</el-dropdown-item>
            <el-dropdown-item @click.native="logout">退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>

    </div>
  </div>

    <div style="background-color:#dde5d5">
      <router-view @updateUser="updateUser" />
    </div>

  </div>

  <Footer />
</template>


<script setup>
import { reactive } from "vue";
import router from "@/router";
import {ElMessage} from "element-plus";
import Footer from "@/components/Footer.vue";

const data = reactive({
  user: JSON.parse(localStorage.getItem('system-user') || '{}'),
  goodsName:null,
})

const search = () => {
  if (data.goodsName) {
    router.push('/front/goods?name=' + data.goodsName)
    data.goodsName = null
  }
}

if (!data.user?.id){
  ElMessage.error('请登录！')
  router.push('/login')
}

const logout = () => {
  localStorage.removeItem('system-user')
  router.push('/login')
  ElMessage.success('退出成功')
}

//更新front里面的user对象为最新值
const updateUser = () => {
  data.user = JSON.parse(localStorage.getItem('system-user') || '{}')
}
</script>

<style>
.el-tooltip__trigger{
  /*鼠标移入样式*/
  cursor: pointer;
/*!important:强制执行*/
  outline: none !important;
}

body {
  margin: 0;
  padding: 0;
  background-color:#dde5d5
}

.el-menu--horizontal .el-menu-item{
  color: white;
  font-size:20px;
  border:none;
  height:70px;
}

.el-menu--horizontal {
border: none !important;
}

.el-menu--horizontal .el-menu-item.is-active {
  border:none;
  color:white !important;
  background-color: #79a656 !important;
}

.el-menu--horizontal .el-menu-item:not(.is-active):hover{
  color:white;
  background-color: #5bb00b !important;
}
</style>
