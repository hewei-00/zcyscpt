<template>
  <div class="chat-container">
    <div class="chat-main">
      <div class="chat-header">
        <span>AI助手</span>
        <el-button size="small" @click="clearHistory">清空会话</el-button>
      </div>
      <div class="chat-messages" ref="messagesRef">
        <div v-for="msg in data.messages" :key="msg.id" class="message" :class="msg.role">
          <div class="message-avatar">{{ msg.role === 'user' ? '🙋‍♀️' : '🤖' }}</div>
          <div class="message-content">
            <div class="message-text" v-html="getMessageContent(msg)"></div>
            <div class="message-time">{{ msg.time }}</div>
          </div>
        </div>
      </div>
      <div class="chat-input">
        <el-input
            v-model="data.inputText"
            type="textarea"
            :rows="2"
            placeholder="请输入你的问题，按 Enter 发送..."
            @keyup.enter="sendMessage"
            :disabled="data.loading"
        />
        <el-button
            type="primary"
            @click="sendMessage"
            :loading="data.loading"
            :disabled="!data.inputText.trim()"
        >发送</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref, nextTick } from 'vue'
import { marked } from 'marked'

const baseUrl = import.meta.env.VITE_BASE_URL
const messagesRef = ref(null)

marked.use({ gfm: true, breaks: true })

const data = reactive({
  inputText: '',
  messages: [],
  loading: false,
  sessionId: crypto.randomUUID(),
})

const getMessageContent = (msg) => {
  if (msg.role === 'user') return msg.content
  if (data.loading && !msg.content) return '正在思考中……'
  if (data.loading) return msg.content
  // 完成的消息，异步渲染 Markdown
  if (msg.htmlContent) return msg.htmlContent
  return msg.content // fallback
}

const scrollToBottom = () => {
  nextTick(() => {
    if (messagesRef.value) {
      messagesRef.value.scrollTop = messagesRef.value.scrollHeight
    }
  })
}

const sendMessage = async () => {
  const message = data.inputText.trim()
  if (!message || data.loading) return

  // 添加用户消息
  data.messages.push({
    id: Date.now(),
    role: 'user',
    content: message,
    time: new Date().toLocaleTimeString(),
  })
  data.inputText = ''
  data.loading = true
  scrollToBottom()

  // 添加 AI 占位消息
  const aiMsgIndex = data.messages.length
  data.messages.push({
    id: Date.now() + 1,
    role: 'assistant',
    content: '',
    time: new Date().toLocaleTimeString(),
    htmlContent: '',
  })
  scrollToBottom()

  let eventSource = null
  try {
    const url = `${baseUrl}/chat/send?message=${encodeURIComponent(message)}`
    eventSource = new EventSource(url)
    let firstData = true

    eventSource.onmessage = (event) => {
      if (firstData) {
        data.messages[aiMsgIndex].content = ''
        firstData = false
      }
      data.messages[aiMsgIndex].content += event.data
      // 可选：实时渲染 Markdown（如果性能允许）
      marked.parse(data.messages[aiMsgIndex].content).then(html => {
        data.messages[aiMsgIndex].htmlContent = html
      })
      scrollToBottom()
    }

    eventSource.onerror = () => {
      eventSource?.close()
      data.loading = false
      if (data.messages[aiMsgIndex].content === '') {
        data.messages[aiMsgIndex].content = '抱歉，连接出错，请稍后重试。'
      }
      scrollToBottom()
    }
  } catch (err) {
    console.error(err)
    data.messages[aiMsgIndex].content = '请求失败，请检查网络或后端服务。'
    data.loading = false
    eventSource?.close()
  }
}

const clearHistory = () => {
  data.messages = []
  data.sessionId = crypto.randomUUID()
}
</script>

<style scoped>
.chat-container {
  display: flex;
  height: calc(100vh - 120px);
  background: #f5f7fa;
  width: 60%;
  margin: 20px auto;
  border: 1px solid #eae9e9;
  border-radius: 12px;
  overflow: hidden;
}
.chat-main {
  flex: 1;
  display: flex;
  flex-direction: column;
  background: #fff;
}
.chat-header {
  padding: 15px 20px;
  border-bottom: 1px solid #e8ecf1;
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
  font-size: 16px;
}
.chat-messages {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
}
.message {
  display: flex;
  margin-bottom: 20px;
  align-items: flex-start;
}
.message.user {
  flex-direction: row-reverse;
}
.message.user .message-content {
  background-color: #e1ffc7;
  border-radius: 12px 12px 4px 12px;
}
.message.assistant .message-content {
  background-color: #f0f2f5;
  border-radius: 12px 12px 12px 4px;
}
.message-avatar {
  width: 36px;
  height: 36px;
  background: #e8ecf1;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  margin-right: 10px;
  flex-shrink: 0;
}
.message.user .message-avatar {
  margin-right: 0;
  margin-left: 10px;
}
.message-content {
  max-width: 70%;
  padding: 10px 14px;
  background: #f0f2f5;
  border-radius: 12px;
}
.message-text {
  word-break: break-word;
}
.message-time {
  font-size: 11px;
  color: #999;
  margin-top: 4px;
}
.chat-input {
  display: flex;
  gap: 10px;
  padding: 15px;
  border-top: 1px solid #e8ecf1;
  background: #fff;
}
.chat-input .el-textarea {
  flex: 1;
}
</style>
