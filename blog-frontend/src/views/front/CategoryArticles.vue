<template>
  <div class="category-articles">
    <div class="container">
      <div class="page-header">
        <h1>分类：<span class="highlight">{{ categoryName }}</span></h1>
        <p>共 {{ total }} 篇文章</p>
      </div>
      <div class="article-list">
        <div v-for="article in articles" :key="article.id" class="article-item card" @click="goDetail(article.id)">
          <div class="article-body">
            <h3>{{ article.title }}</h3>
            <p class="summary">{{ article.summary }}</p>
            <div class="meta">
              <span>{{ formatDate(article.createTime) }}</span>
              <span><el-icon><View /></el-icon> {{ article.viewCount }}</span>
            </div>
          </div>
        </div>
        <el-empty v-if="articles.length === 0" description="暂无文章" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { View } from '@element-plus/icons-vue'
import { getArticles, getCategories } from '../../api'

const route = useRoute()
const router = useRouter()
const articles = ref([])
const categoryName = ref('')
const total = ref(0)

const formatDate = (d) => d ? d.substring(0, 10) : ''
const goDetail = (id) => router.push('/article/' + id)

const loadData = async () => {
  const catId = route.params.id
  const [artRes, catRes] = await Promise.all([
    getArticles({ categoryId: catId, current: 1, size: 50 }),
    getCategories()
  ])
  articles.value = artRes.data.records
  total.value = artRes.data.total
  const cat = catRes.data.find(c => c.id == catId)
  categoryName.value = cat ? cat.name : '未知'
}

onMounted(loadData)
watch(() => route.params.id, loadData)
</script>

<style scoped>
.category-articles { padding: 40px 0 60px; }
.page-header { margin-bottom: 32px; }
.page-header h1 { font-size: 1.75rem; font-weight: 700; margin-bottom: 8px; }
.page-header .highlight { color: var(--primary); }
.page-header p { color: var(--text-tertiary); }
.article-item { padding: 20px; margin-bottom: 16px; cursor: pointer; }
.article-item h3 { font-size: 1.125rem; font-weight: 600; margin-bottom: 8px; }
.article-item .summary { font-size: 0.875rem; color: var(--text-secondary); margin-bottom: 8px; }
.article-item .meta { display: flex; gap: 16px; font-size: 0.8125rem; color: var(--text-tertiary); }
</style>
