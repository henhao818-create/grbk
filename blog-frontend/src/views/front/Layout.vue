<template>
  <div class="front-layout">
    <!-- 顶部导航 -->
    <header class="header">
      <div class="header-inner container">
        <router-link to="/" class="logo">
          <span class="logo-text">GRH</span>
          <span class="logo-dot">.dev</span>
        </router-link>
        <nav class="nav-links" :class="{ active: menuOpen }">
          <router-link to="/" @click="menuOpen = false">首页</router-link>
          <router-link to="/about" @click="menuOpen = false">关于</router-link>
          <router-link to="/contact" @click="menuOpen = false">联系</router-link>
          <router-link to="/admin/login" @click="menuOpen = false" class="admin-link">管理</router-link>
        </nav>
        <button class="menu-btn" @click="menuOpen = !menuOpen">
          <el-icon :size="24"><Menu /></el-icon>
        </button>
      </div>
    </header>

    <!-- 主内容 -->
    <main class="main-content">
      <router-view />
    </main>

    <!-- 页脚 -->
    <footer class="footer">
      <div class="container">
        <div class="footer-links">
          <a href="https://gitee.com/henhao666" target="_blank">Gitee</a>
          <a href="https://blog.csdn.net/qq_58423995" target="_blank">CSDN</a>
          <a href="mailto:18234173801@168.com">Email</a>
        </div>
        <p class="footer-copy">&copy; 2026 郭仁豪 · Built with ❤ and Java</p>
      </div>
    </footer>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { Menu } from '@element-plus/icons-vue'

const menuOpen = ref(false)
</script>

<style scoped>
.front-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.header {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 100;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(20px);
  border-bottom: 1px solid var(--border);
  height: 64px;
}

.header-inner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 100%;
}

.logo {
  font-size: 1.25rem;
  font-weight: 700;
  text-decoration: none;
}

.logo-text {
  color: var(--primary);
}

.logo-dot {
  color: var(--text-tertiary);
  font-weight: 400;
}

.nav-links {
  display: flex;
  gap: 8px;
}

.nav-links a {
  padding: 8px 16px;
  border-radius: 8px;
  font-size: 0.875rem;
  font-weight: 500;
  color: var(--text-secondary);
  transition: all 0.2s;
}

.nav-links a:hover,
.nav-links a.router-link-exact-active {
  color: var(--primary);
  background: rgba(22, 93, 255, 0.08);
}

.admin-link {
  color: var(--primary) !important;
}

.menu-btn {
  display: none;
  background: none;
  border: 1px solid var(--border);
  border-radius: 8px;
  padding: 6px;
  cursor: pointer;
  color: var(--text-secondary);
}

.main-content {
  flex: 1;
  margin-top: 64px;
}

.footer {
  background: #1D2129;
  padding: 40px 20px;
  text-align: center;
}

.footer-links {
  display: flex;
  justify-content: center;
  gap: 24px;
  margin-bottom: 16px;
}

.footer-links a {
  color: #C9CDD4;
  font-size: 0.875rem;
}

.footer-links a:hover {
  color: var(--primary-light);
}

.footer-copy {
  color: #86909C;
  font-size: 0.8125rem;
}

@media (max-width: 768px) {
  .menu-btn {
    display: flex;
    align-items: center;
    justify-content: center;
  }

  .nav-links {
    display: none;
    position: absolute;
    top: 64px;
    left: 0;
    right: 0;
    background: rgba(255, 255, 255, 0.98);
    flex-direction: column;
    padding: 16px;
    border-bottom: 1px solid var(--border);
  }

  .nav-links.active {
    display: flex;
  }
}
</style>
