<template>
  <div class="contact-page">
    <div class="container-sm">
      <div class="page-header">
        <h1>联系我</h1>
        <p>期待与你的交流，点击卡片即可复制联系方式</p>
      </div>
      <div class="contact-grid">
        <div class="contact-card card" v-for="item in contacts" :key="item.label" @click="copy(item)">
          <div class="contact-icon">{{ item.icon }}</div>
          <div class="contact-info">
            <div class="contact-label">{{ item.label }}</div>
            <div class="contact-value">{{ item.value }}</div>
          </div>
          <el-button size="small" :type="item.copied ? 'success' : 'primary'" plain>
            {{ item.copied ? '已复制' : '复制' }}
          </el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { ElMessage } from 'element-plus'

const contacts = reactive([
  { icon: '📱', label: '手机号码', value: '18234173801', copied: false },
  { icon: '📧', label: '电子邮箱', value: '18234173801@168.com', copied: false },
  { icon: '💻', label: 'Gitee', value: 'https://gitee.com/henhao666', copied: false },
  { icon: '✍️', label: 'CSDN博客', value: 'https://blog.csdn.net/qq_58423995', copied: false }
])

const copy = async (item) => {
  try {
    await navigator.clipboard.writeText(item.value)
    item.copied = true
    ElMessage.success('已复制到剪贴板')
    setTimeout(() => { item.copied = false }, 2000)
  } catch {
    ElMessage.error('复制失败，请手动复制')
  }
}
</script>

<style scoped>
.contact-page { padding: 40px 0 60px; }
.page-header { text-align: center; margin-bottom: 40px; }
.page-header h1 { font-size: 2rem; font-weight: 700; margin-bottom: 8px; }
.page-header p { color: var(--text-tertiary); }
.contact-grid { display: flex; flex-direction: column; gap: 16px; }
.contact-card { display: flex; align-items: center; gap: 20px; padding: 24px; cursor: pointer; }
.contact-icon { font-size: 2rem; width: 56px; height: 56px; display: flex; align-items: center; justify-content: center; background: rgba(22,93,255,0.08); border-radius: 14px; flex-shrink: 0; }
.contact-info { flex: 1; }
.contact-label { font-size: 0.75rem; color: var(--text-tertiary); margin-bottom: 2px; }
.contact-value { font-size: 0.9375rem; font-weight: 500; }
</style>
