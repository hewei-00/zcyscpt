import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import ElementPlus from 'element-plus'
import zhCn from 'element-plus/dist/locale/zh-cn.mjs'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'

import '@/assets/css/global.css'
import './assets/css/pure/theme.scss'       // CSS 变量（必须先定义）
import './assets/css/pure/reset.scss'       // 重置样式
import './assets/css/pure/element-plus.scss'// 覆盖 Element Plus 主题
// import './assets/css/pure/tailwind.css'    // 工具类（可选）
import './assets/css/pure/transition.scss'  // 过渡动画（可选）

// 引入 Element Plus 基础样式（必须）
import 'element-plus/dist/index.css'
// 引入自定义样式（按顺序）




const app = createApp(App)

app.use(router)
app.use(ElementPlus, {
    locale: zhCn,
})
app.mount('#app')

for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
}
