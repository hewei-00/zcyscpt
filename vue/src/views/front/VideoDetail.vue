<template>
  <div class="front-container news-detail-container">
    <!-- 加载中 -->
    <div v-if="loading" class="loading-wrapper">
      <el-skeleton :rows="10" animated />
    </div>

    <!-- 新闻内容 -->
    <div v-else-if="news.id" class="card news-main" style="text-align: center;">
      <!-- 顶部图片和摘要 -->
      <div class="news-header" >

        <div class="news-meta" >
          <h1 class="news-title">{{ video.title }}</h1>

          <div style="text-align: center;"> <span >发布人：{{ news.editor || '系统' }}</span></div>
          <div style="text-align: right;"> <span>发布时间：{{ formatDate(news.posttime) }}</span></div>


          <div class="news-cover"  style="padding-left: 230px" >
            <img :src="news.newsimg" :alt="news.title" />
          </div>

        </div>
      </div>

      <!-- 详情内容（富文本） -->
      <div class="news-content">
        <div class="tab-bar">
          <span class="active">新闻详情</span>
        </div>
        <div class="content-body" v-html="news.content"></div>
      </div>
    </div>

    <!-- 新闻不存在或加载失败 -->
    <div v-else class="error-card">
      <el-empty description="新闻不存在或已被删除" />
      <el-button type="primary" @click="goBack">返回首页</el-button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import request from '@/utils/request'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()

const news = ref({})
const loading = ref(true)

// 格式化日期
const formatDate = (dateStr) => {
  if (!dateStr) return '未知'
  const date = new Date(dateStr)
  return `${date.getFullYear()}-${date.getMonth()+1}-${date.getDate()} ${date.getHours()}:${date.getMinutes()}`
}

// 加载新闻详情
const loadNews = async () => {
  const id = route.query.id
  if (!id) {
    ElMessage.error('缺少新闻ID')
    loading.value = false
    return
  }
  try {
    const res = await request.get(`/news/selectById/${id}`)
    if (res.code === '200') {
      news.value = res.data
    } else {
      ElMessage.error(res.msg || '加载新闻失败')
    }
  } catch (error) {
    console.error('加载新闻出错', error)
    ElMessage.error('网络错误')
  } finally {
    loading.value = false
  }
}

const goBack = () => {
  router.push('/front/home')
}

onMounted(() => {
  loadNews()
})
</script>

<style scoped>
.news-detail-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.loading-wrapper {
  padding: 40px;
  background: #fff;
  border-radius: 8px;
}

.news-main {
  overflow: hidden;
}

.news-header {
  display: flex;
  gap: 30px;
  padding: 20px;
  background: #f9f9f9;
  border-radius: 8px;
  margin-bottom: 20px;
  flex-wrap: wrap;
}

.news-cover {
  flex-shrink: 0;
  width: 800px;
  height: 300px;
  border-radius: 8px;
  overflow: hidden;
  background: #eee;
}
.news-cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.news-meta {
  flex: 1;
}
.news-title {
  font-size: 24px;
  font-weight: bold;
  margin-top: 0;
  margin-bottom: 15px;
}
.info-line {
  display: flex;
  gap: 20px;
  color: #666;
  font-size: 14px;
  margin-bottom: 20px;
  flex-wrap: wrap;
}
.news-summary {
  background: #f0f0f0;
  padding: 12px;
  border-radius: 6px;
  line-height: 1.6;
  color: #555;
}

.tab-bar {
  border-bottom: 2px solid #efefef;
  padding-bottom: 8px;
  margin-bottom: 20px;
}
.tab-bar span {
  font-size: 16px;
  font-weight: bold;
  color: #409eff;
  border-bottom: 2px solid #409eff;
  padding-bottom: 8px;
}

.content-body {
  min-height: 200px;
  line-height: 1.8;
  font-size: 15px;
}

.error-card {
  text-align: center;
  padding: 50px;
}
</style>
