<template>

  <div class="front-container" style="width:70%">
<!--第一行-->


    <div style="display: flex; grid-gap: 20px; margin-bottom:20px;">





    </div>

<!--    第二行-->

    <div class="card"  style="padding:20px;margin-bottom:15px;">
      <div >
      <div style=" display: flex; align-items: flex-end; padding-bottom:5px; border-bottom: 1px solid red; margin-bottom:10px">
       <div style="flex:1; display: flex; align-items: center">
         <img src="@/assets/imgs/xwzx.png" style="width: 40px"/>
         <div style="color:red; font-weight: bold; font-size:20px; margin-left:2px">常识资讯</div>
       </div>

        </div>
    </div>
    <div>
<!--      <el-row :gutter="20">-->
<!--        <el-col :span="6" v-for="item in data.hotGoods" :key="item.id">-->
<!--          <div @click="router.push('/front/goodsDetail?id=' + item.id )" class="item" style="width: 100%; border-radius: 5px; height: 300px; " >-->
<!--            <img :src="item.img" style="width:100%; height:220px; border-radius: 5px 5px 0 0">-->
<!--            <div style="padding: 5px">-->
<!--              <div class="line1" style="font-size:16px">{{ item.name }}</div>-->
<!--              <div>-->
<!--                <span style="color: red;">¥</span>-->
<!--                <b style="color: red; font-size: 20px">{{ item.price }}</b>-->
<!--                <span style="margin-left:10px; color: #666">销量： {{ item.saleCount }} </span>-->
<!--              </div>-->
<!--            </div>-->
<!--          </div>-->
<!--        </el-col>-->
<!--      </el-row>-->

      <el-carousel :interval="4000" type="card" width="400px" height="400px">
        <el-carousel-item v-for="item in data.news" :key="item.id">
          <img @click="router.push('/front/newsDetail?id=' + item.id)" :src="item.newsimg" style="width: 100%; height: 450px; cursor: pointer">
        </el-carousel-item>
<!--        <el-carousel-item v-for="item in 6" :key="item">-->
<!--          <h3 text="2xl" justify="center">{{ item }}</h3>-->
<!--        </el-carousel-item>-->
      </el-carousel>

    </div>


    <!--    第三行-->
      <div >
        <div style=" display: flex; align-items: flex-end; padding-bottom:5px; border-bottom: 1px solid red; margin-bottom:10px">
          <div style="flex:1; display: flex; align-items: center">
            <img src="@/assets/imgs/xwzx.png" style="width: 40px"/>
            <div style="color:red; font-weight: bold; font-size:20px; margin-left:2px">科普课堂</div>
          </div>

        </div>
      </div>
      <div>
<!--        <el-row :gutter="20">-->
<!--          <el-col :span="6" v-for="item in data.newGoods" :key="item.id">-->
<!--            <div  @click="router.push('/front/goodsDetail?id=' + item.id )" class="item" style="width: 100%; border-radius: 5px; height: 300px; " >-->
<!--              <img :src="item.img" style="width:100%; height:220px; border-radius: 5px 5px 0 0">-->
<!--              <div style="padding: 5px">-->
<!--                <div class="line1" style="font-size:16px">{{ item.name }}</div>-->
<!--                <div>-->
<!--                  <span style="color: red;">¥</span>-->
<!--                  <b style="color: red; font-size: 20px">{{ item.price }}</b>-->
<!--                  <span style="margin-left:10px; color: #666">销量： {{ item.saleCount }} </span>-->
<!--                </div>-->
<!--              </div>-->
<!--            </div>-->
<!--          </el-col>-->
<!--        </el-row>-->

        <el-carousel :interval="4000" type="card" width="400px" height="400px">
          <el-carousel-item v-for="item in data.video" :key="item.id">
            <img @click="openLink(item.link)" :src="item.videoimg" style="width: 100%; height: 450px; cursor: pointer">
          </el-carousel-item>
          <!--        <el-carousel-item v-for="item in 6" :key="item">-->
          <!--          <h3 text="2xl" justify="center">{{ item }}</h3>-->
          <!--        </el-carousel-item>-->
        </el-carousel>
      </div>

    </div>


  </div>
</template>

<script setup>
import { reactive } from "vue";
import request  from "@/utils/request";
import router from "@/router";

const data = reactive({
  carouselList: [],
  hotGoods: [],
  newGoods: [],
  news: [],
  video: [],
  recommendGoods: [],
})

const openLink = (url) => {
  if (url.startsWith('https://') || url.startsWith('https://')) {
    window.open(url, '_blank')  // 或者 location.href = url 在当前页面打开
  } else {
    router.push(url)
  }
}

request.get('carousel/selectAll').then(res => {
  data.carouselList = res.data
})

request.get('news/selectAll').then(res => {
  data.news = res.data
})

request.get('video/selectAll').then(res => {
  data.video = res.data
})

request.get('/goods/selectAll',{
  params:{
    status:'上架'
  }
}).then(res => {
  data.hotGoods = res.data.sort((v1, v2) => v2.saleCount - v1.saleCount).splice(0,4)
})
// sort((v1,v2) => v2.saleCount - v1.saleCount):排序方法

request.get('/goods/selectAll',{
  params:{
    status:'上架'
  }
}).then(res => {
  data.newGoods = res.data.splice(0,4)
})

request.get('/goods/selectAll',{
  params:{
    status:'上架'
  }
}).then(res => {
  data.recommendGoods = res.data.filter(v =>v.recommend =='是').splice(0,5)
})
</script>

<style>
.item {
  cursor: pointer;
}

.item:hover{
  border: 1px solid red;
}

.test {
  margin-bottom: 0 !important;
  background-color: red; /* 临时加红色背景，看白条是否变成红色，便于定位 */
}

.top-item:hover {
  color: red;
}

.el-carousel__item h3 {
  color: #475669;
  opacity: 0.75;
  line-height: 200px;
  margin: 0;
  text-align: center;
}

.el-carousel__item:nth-child(2n) {
  background-color: #dde5d5;
}

.el-carousel__item:nth-child(2n + 1) {
  background-color: #a4af9c;
}

</style>
