<template>
  <div class="admin-layout">
    <aside class="sidebar" :class="{ collapsed }">
      <div class="sidebar-header">
        <span class="logo" v-if="!collapsed">GRH<span class="logo-dot">.admin</span></span>
        <span class="logo" v-else>GRH</span>
      </div>
      <el-menu
        :default-active="activeMenu"
        router
        :collapse="collapsed"
        background-color="#1D2129"
        text-color="#C9CDD4"
        active-text-color="#4080FF"
      >
        <el-menu-item index="/admin">
          <el-icon><DataBoard /></el-icon>
          <span>仪表盘</span>
        </el-menu-item>
        <el-menu-item index="/admin/articles">
          <el-icon><Document /></el-icon>
          <span>文章管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/categories">
          <el-icon><Folder /></el-icon>
          <span>分类管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/tags">
          <el-icon><PriceTag /></el-icon>
          <span>标签管理</span>
        </el-menu-item>
        <el-menu-item index="/" >
          <el-icon><Back /></el-icon>
          <span>返回前台</span>
        </el-menu-item>
      </el-menu>
    </aside>

    <div class="main-area" :class="{ collapsed }">
      <header class="topbar">
        <div class="topbar-left">
          <el-icon class="collapse-btn" @click="collapsed = !collapsed"><Fold v-if="!collapsed" /><Expand v-else /></el-icon>
          <span class="page-title">{{ pageTitle }}</span>
        </div>
        <div class="topbar-right">
          <span class="user-name">{{ userStore.userInfo.nickname || '管理员' }}</span>
          <el-button type="danger" text @click="handleLogout">退出</el-button>
        </div>
      </header>
      <main class="main-content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { DataBoard, Document, Folder, PriceTag, Back, Fold, Expand } from '@element-plus/icons-vue'
import { useUserStore } from '../../store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const collapsed = ref(false)

const activeMenu = computed(() => {
  if (route.path.includes('/admin/articles')) return '/admin/articles'
  if (route.path.includes('/admin/categories')) return '/admin/categories'
  if (route.path.includes('/admin/tags')) return '/admin/tags'
  return '/admin'
})

const pageTitle = computed(() => {
  const map = {
    '/admin': '仪表盘',
    '/admin/articles': '文章管理',
    '/admin/articles/add': '新增文章',
    '/admin/categories': '分类管理',
    '/admin/tags': '标签管理'
  }
  if (route.path.includes('/admin/articles/edit')) return '编辑文章'
  return map[route.path] || '管理后台'
})

const handleLogout = () => {
  userStore.logout()
  router.push('/admin/login')
}
</script>

<style scoped>
.admin-layout {
  display: flex;
  min-height: 100vh;
}

.sidebar {
  width: 220px;
  background: #1D2129;
  transition: width 0.3s;
  flex-shrink: 0;
  position: fixed;
  top: 0;
  left: 0;
  bottom: 0;
  z-index: 100;
  overflow-y: auto;
}

.sidebar.collapsed {
  width: 64px;
}

.sidebar-header {
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.logo {
  font-size: 1.25rem;
  font-weight: 700;
  color: #4080FF;
}

.logo-dot {
  color: #86909C;
  font-weight: 400;
}

.sidebar .el-menu {
  border-right: none;
}

.main-area {
  flex: 1;
  margin-left: 220px;
  transition: margin-left 0.3s;
  display: flex;
  flex-direction: column;
}

.main-area.collapsed {
  margin-left: 64px;
}

.topbar {
  height: 64px;
  background: #fff;
  border-bottom: 1px solid var(--border);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  position: sticky;
  top: 0;
  z-index: 50;
}

.topbar-left {
  display: flex;
  align-items: center;
  gap: 16px;
}

.collapse-btn {
  font-size: 1.25rem;
  cursor: pointer;
  color: var(--text-secondary);
}

.page-title {
  font-size: 1rem;
  font-weight: 600;
}

.topbar-right {
  display: flex;
  align-items: center;
  gap: 16px;
}

.user-name {
  font-size: 0.875rem;
  color: var(--text-secondary);
}

.main-content {
  flex: 1;
  padding: 24px;
  background: var(--bg);
}

@media (max-width: 768px) {
  .sidebar {
    transform: translateX(-100%);
  }

  .sidebar.collapsed {
    transform: translateX(0);
    width: 220px;
  }

  .main-area {
    margin-left: 0;
  }

  .main-area.collapsed {
    margin-left: 0;
  }
}
</style>
