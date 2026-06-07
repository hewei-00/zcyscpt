<template>
  <div class="front-container">
    <div class="card" style="padding: 20px">
      <h2>商品溯源信息</h2>
      <div v-if="loading">加载中...</div>
      <div v-else>
        <p>商品名称：{{ goodsInfo.goodsName }}</p>
        <p>产地：{{ goodsInfo.place }}</p>
        <p>生产日期：{{ goodsInfo.time }}</p>
        <p>检测质量：{{ goodsInfo.quality }}</p>
        <!-- 可扩展更多字段 -->
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import request from '@/utils/request'

const route = useRoute()
const loading = ref(true)
const goodsInfo = ref({})

onMounted(() => {
  const goodsId = route.query.goodsId
  if (goodsId) {
    request.get('/goods/trace/detail', { params: { goodsId } }).then(res => {
      if (res.code === '200') {
        goodsInfo.value = res.data
      } else {
        ElMessage.error(res.msg)
      }
      loading.value = false
    })
  } else {
    loading.value = false
    ElMessage.error('缺少商品标识')
  }
})
</script>
