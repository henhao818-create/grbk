<template>
  <div class="home">
    <!-- Hero区域 -->
    <section class="hero">
      <div class="container">
        <div class="hero-content">
          <div class="hero-badge">可实习 &gt; 6个月 · 立即到岗</div>
          <h1>你好，我是<span class="highlight">郭仁豪</span></h1>
          <p>27届统招本科 · Java后端开发实习生<br>专注 Spring Boot 生态 & 大数据技术栈</p>
        </div>
      </div>
    </section>

    <!-- 主体内容 -->
    <section class="content-section container">
      <div class="content-grid">
        <!-- 文章列表 -->
        <div class="article-list">
          <div class="section-title">
            <h2>最新文章</h2>
          </div>
          <div v-if="articles.length === 0" class="empty-tip">
            <el-empty description="暂无文章" />
          </div>
          <div v-for="article in articles" :key="article.id" class="article-item card" @click="goDetail(article.id)">
            <div class="article-cover" v-if="article.coverImage">
              <img :src="article.coverImage" :alt="article.title">
            </div>
            <div class="article-body">
              <div class="article-meta">
                <span class="article-category" v-if="article.categoryName">{{ article.categoryName }}</span>
                <span class="article-date">{{ formatDate(article.createTime) }}</span>
              </div>
              <h3 class="article-title">{{ article.title }}</h3>
              <p class="article-summary">{{ article.summary }}</p>
              <div class="article-footer">
                <div class="article-tags">
                  <span v-for="tag in (article.tags || []).slice(0, 3)" :key="tag.id" class="tag">{{ tag.name }}</span>
                </div>
                <span class="article-views">
                  <el-icon><View /></el-icon> {{ article.viewCount }}
                </span>
              </div>
            </div>
          </div>
          <!-- 分页 -->
          <div class="pagination-wrap" v-if="total > pageSize">
            <el-pagination
              background
              layout="prev, pager, next"
              :total="total"
              :page-size="pageSize"
              :current-page="currentPage"
              @current-change="handlePageChange"
            />
          </div>
        </div>

        <!-- 侧边栏 -->
        <aside class="sidebar">
          <!-- 分类 -->
          <div class="sidebar-card card">
            <h3 class="sidebar-title">分类</h3>
            <div class="category-list">
              <div v-for="cat in categories" :key="cat.id" class="category-item" @click="goCategory(cat.id)">
                <span class="category-name">{{ cat.name }}</span>
                <span class="category-count">{{ cat.articleCount || 0 }}</span>
              </div>
            </div>
          </div>

          <!-- 标签云 -->
          <div class="sidebar-card card">
            <h3 class="sidebar-title">标签</h3>
            <div class="tag-cloud">
              <span v-for="tag in tags" :key="tag.id" class="tag" @click="goTag(tag.id)">
                {{ tag.name }}
              </span>
            </div>
          </div>

          <!-- 热门文章 -->
          <div class="sidebar-card card">
            <h3 class="sidebar-title">热门文章</h3>
            <div class="hot-list">
              <div v-for="(article, index) in hotArticles" :key="article.id" class="hot-item" @click="goDetail(article.id)">
                <span class="hot-index" :class="{ top: index < 3 }">{{ index + 1 }}</span>
                <span class="hot-title">{{ article.title }}</span>
              </div>
            </div>
          </div>
        </aside>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { View } from '@element-plus/icons-vue'
import { getArticles, getCategories, getTags, getHotArticles } from '../../api'

const router = useRouter()
const articles = ref([])
const categories = ref([])
const tags = ref([])
const hotArticles = ref([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)

const loadData = async () => {
  try {
    const [articleRes, catRes, tagRes, hotRes] = await Promise.all([
      getArticles({ current: currentPage.value, size: pageSize.value }),
      getCategories(),
      getTags(),
      getHotArticles(5)
    ])
    articles.value = articleRes.data.records
    total.value = articleRes.data.total
    categories.value = catRes.data
    tags.value = tagRes.data
    hotArticles.value = hotRes.data
  } catch (e) {
    console.error('加载数据失败', e)
  }
}

const handlePageChange = (page) => {
  currentPage.value = page
  loadData()
}

const goDetail = (id) => router.push('/article/' + id)
const goCategory = (id) => router.push('/category/' + id)
const goTag = (id) => router.push('/tag/' + id)

const formatDate = (dateStr) => {
  if (!dateStr) return ''
  return dateStr.substring(0, 10)
}

onMounted(loadData)
</script>

<style scoped>
.hero {
  background: linear-gradient(135deg, #165DFF 0%, #0E42D2 50%, #00D4FF 100%);
  padding: 80px 0 60px;
  color: #fff;
  text-align: center;
}

.hero-content {
  max-width: 600px;
  margin: 0 auto;
}

.hero-badge {
  display: inline-block;
  padding: 6px 16px;
  background: rgba(255, 255, 255, 0.2);
  border-radius: 100px;
  font-size: 0.875rem;
  margin-bottom: 20px;
}

.hero h1 {
  font-size: 2.5rem;
  font-weight: 700;
  margin-bottom: 12px;
}

.hero .highlight {
  display: block;
  font-size: 3rem;
}

.hero p {
  font-size: 1rem;
  opacity: 0.9;
  line-height: 1.8;
}

.content-section {
  padding: 40px 20px 60px;
}

.content-grid {
  display: grid;
  grid-template-columns: 1fr 340px;
  gap: 32px;
}

.section-title {
  margin-bottom: 24px;
}

.section-title h2 {
  font-size: 1.5rem;
  font-weight: 600;
}

/* 文章卡片 */
.article-item {
  padding: 0;
  margin-bottom: 20px;
  cursor: pointer;
  overflow: hidden;
}

.article-cover {
  height: 200px;
  overflow: hidden;
}

.article-cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s;
}

.article-item:hover .article-cover img {
  transform: scale(1.05);
}

.article-body {
  padding: 20px;
}

.article-meta {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.article-category {
  padding: 2px 10px;
  background: rgba(22, 93, 255, 0.08);
  color: var(--primary);
  border-radius: 4px;
  font-size: 0.75rem;
  font-weight: 500;
}

.article-date {
  font-size: 0.8125rem;
  color: var(--text-tertiary);
}

.article-title {
  font-size: 1.125rem;
  font-weight: 600;
  margin-bottom: 8px;
  line-height: 1.5;
}

.article-summary {
  font-size: 0.875rem;
  color: var(--text-secondary);
  margin-bottom: 12px;
  line-height: 1.7;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.article-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.article-tags {
  display: flex;
  gap: 6px;
  flex-wrap: wrap;
}

.article-views {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 0.8125rem;
  color: var(--text-tertiary);
}

.empty-tip {
  padding: 60px 0;
}

.pagination-wrap {
  display: flex;
  justify-content: center;
  margin-top: 32px;
}

/* 侧边栏 */
.sidebar {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.sidebar-card {
  padding: 24px;
}

.sidebar-title {
  font-size: 1rem;
  font-weight: 600;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 2px solid var(--primary);
}

.category-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.category-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 12px;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.2s;
}

.category-item:hover {
  background: rgba(22, 93, 255, 0.08);
}

.category-name {
  font-size: 0.9375rem;
  font-weight: 500;
}

.category-count {
  font-size: 0.75rem;
  color: var(--text-tertiary);
  background: var(--bg);
  padding: 2px 8px;
  border-radius: 4px;
}

.tag-cloud {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tag-cloud .tag {
  cursor: pointer;
}

.hot-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.hot-item {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  cursor: pointer;
  padding: 4px 0;
}

.hot-item:hover .hot-title {
  color: var(--primary);
}

.hot-index {
  width: 24px;
  height: 24px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 6px;
  font-size: 0.75rem;
  font-weight: 600;
  background: var(--bg);
  color: var(--text-tertiary);
  flex-shrink: 0;
}

.hot-index.top {
  background: var(--primary);
  color: #fff;
}

.hot-title {
  font-size: 0.875rem;
  line-height: 1.5;
  transition: color 0.2s;
}

@media (max-width: 768px) {
  .content-grid {
    grid-template-columns: 1fr;
  }

  .hero h1 {
    font-size: 1.75rem;
  }

  .hero .highlight {
    font-size: 2.25rem;
  }

  .article-cover {
    height: 160px;
  }
}
</style>
