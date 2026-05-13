<template>
  <div class="article-detail" v-if="article">
    <div class="container-sm">
      <!-- 文章头部 -->
      <div class="article-header">
        <div class="article-meta">
          <span class="article-category" v-if="article.categoryName">{{ article.categoryName }}</span>
          <span class="article-date">{{ formatDate(article.createTime) }}</span>
          <span class="article-views"><el-icon><View /></el-icon> {{ article.viewCount }}</span>
        </div>
        <h1 class="article-title">{{ article.title }}</h1>
        <div class="article-tags" v-if="article.tags && article.tags.length">
          <span v-for="tag in article.tags" :key="tag.id" class="tag">{{ tag.name }}</span>
        </div>
      </div>

      <!-- 文章内容 -->
      <div class="article-content card">
        <MdPreview :modelValue="article.content || ''" previewTheme="github" />
      </div>

      <!-- 返回按钮 -->
      <div class="article-actions">
        <el-button @click="router.back()">
          <el-icon><ArrowLeft /></el-icon> 返回列表
        </el-button>
      </div>
    </div>
  </div>
  <div v-else class="loading-wrap">
    <el-skeleton :rows="10" animated />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { View, ArrowLeft } from '@element-plus/icons-vue'
import { MdPreview } from 'md-editor-v3'
import 'md-editor-v3/lib/preview.css'
import { getArticleDetail } from '../../api'

const route = useRoute()
const router = useRouter()
const article = ref(null)

const formatDate = (dateStr) => {
  if (!dateStr) return ''
  return dateStr.substring(0, 10)
}

onMounted(async () => {
  try {
    const res = await getArticleDetail(route.params.id)
    article.value = res.data
  } catch (e) {
    console.error('加载文章失败', e)
  }
})
</script>

<style scoped>
.article-detail {
  padding: 40px 0 60px;
}

.article-header {
  margin-bottom: 32px;
}

.article-meta {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 16px;
}

.article-category {
  padding: 4px 12px;
  background: rgba(22, 93, 255, 0.08);
  color: var(--primary);
  border-radius: 6px;
  font-size: 0.8125rem;
  font-weight: 500;
}

.article-date,
.article-views {
  font-size: 0.875rem;
  color: var(--text-tertiary);
  display: flex;
  align-items: center;
  gap: 4px;
}

.article-title {
  font-size: 2rem;
  font-weight: 700;
  line-height: 1.4;
  margin-bottom: 16px;
}

.article-tags {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.article-content {
  padding: 32px;
  margin-bottom: 32px;
  line-height: 1.8;
}

.article-actions {
  display: flex;
  justify-content: center;
}

.loading-wrap {
  max-width: 800px;
  margin: 60px auto;
  padding: 0 20px;
}

@media (max-width: 768px) {
  .article-title {
    font-size: 1.5rem;
  }

  .article-content {
    padding: 20px;
  }
}
</style>
