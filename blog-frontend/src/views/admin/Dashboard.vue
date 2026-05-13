<template>
  <div class="dashboard">
    <div class="stats-grid">
      <div class="stat-card" v-for="stat in stats" :key="stat.label">
        <div class="stat-icon" :style="{ background: stat.bg }">{{ stat.icon }}</div>
        <div class="stat-info">
          <div class="stat-number">{{ stat.value }}</div>
          <div class="stat-label">{{ stat.label }}</div>
        </div>
      </div>
    </div>

    <div class="quick-actions">
      <h3>快捷操作</h3>
      <div class="actions-grid">
        <el-button type="primary" size="large" @click="router.push('/admin/articles/add')">
          <el-icon><Plus /></el-icon> 写文章
        </el-button>
        <el-button size="large" @click="router.push('/admin/articles')">
          <el-icon><Document /></el-icon> 文章管理
        </el-button>
        <el-button size="large" @click="router.push('/admin/categories')">
          <el-icon><Folder /></el-icon> 分类管理
        </el-button>
        <el-button size="large" @click="router.push('/admin/tags')">
          <el-icon><PriceTag /></el-icon> 标签管理
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Plus, Document, Folder, PriceTag } from '@element-plus/icons-vue'
import { getDashboard } from '../../api'

const router = useRouter()
const stats = ref([
  { icon: '📄', label: '文章总数', value: 0, bg: 'rgba(22,93,255,0.1)' },
  { icon: '📁', label: '分类数量', value: 0, bg: 'rgba(0,214,143,0.1)' },
  { icon: '🏷️', label: '标签数量', value: 0, bg: 'rgba(255,170,0,0.1)' },
  { icon: '👁️', label: '总浏览量', value: 0, bg: 'rgba(114,46,209,0.1)' }
])

onMounted(async () => {
  try {
    const res = await getDashboard()
    stats.value[0].value = res.data.articleCount
    stats.value[1].value = res.data.categoryCount
    stats.value[2].value = res.data.tagCount
    stats.value[3].value = res.data.totalViews
  } catch (e) {
    console.error(e)
  }
})
</script>

<style scoped>
.dashboard { max-width: 900px; }

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 32px;
}

.stat-card {
  background: #fff;
  border-radius: 12px;
  padding: 24px;
  display: flex;
  align-items: center;
  gap: 16px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.04);
}

.stat-icon {
  width: 56px;
  height: 56px;
  border-radius: 14px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 1.5rem;
  flex-shrink: 0;
}

.stat-number {
  font-size: 1.75rem;
  font-weight: 700;
  font-family: 'JetBrains Mono', monospace;
}

.stat-label {
  font-size: 0.8125rem;
  color: var(--text-tertiary);
}

.quick-actions {
  background: #fff;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.04);
}

.quick-actions h3 {
  font-size: 1rem;
  font-weight: 600;
  margin-bottom: 16px;
}

.actions-grid {
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
}

@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: 1fr 1fr;
  }
}
</style>
