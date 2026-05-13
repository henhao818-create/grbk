import { createRouter, createWebHistory } from 'vue-router'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'

const routes = [
  // 前台路由
  {
    path: '/',
    component: () => import('../views/front/Layout.vue'),
    children: [
      { path: '', name: 'Home', component: () => import('../views/front/Home.vue') },
      { path: 'article/:id', name: 'ArticleDetail', component: () => import('../views/front/ArticleDetail.vue') },
      { path: 'category/:id', name: 'CategoryArticles', component: () => import('../views/front/CategoryArticles.vue') },
      { path: 'tag/:id', name: 'TagArticles', component: () => import('../views/front/TagArticles.vue') },
      { path: 'about', name: 'About', component: () => import('../views/front/About.vue') },
      { path: 'contact', name: 'Contact', component: () => import('../views/front/Contact.vue') }
    ]
  },
  // 后台路由
  { path: '/admin/login', name: 'AdminLogin', component: () => import('../views/admin/Login.vue') },
  {
    path: '/admin',
    component: () => import('../views/admin/Layout.vue'),
    meta: { requiresAuth: true },
    children: [
      { path: '', name: 'AdminDashboard', component: () => import('../views/admin/Dashboard.vue') },
      { path: 'articles', name: 'AdminArticles', component: () => import('../views/admin/ArticleList.vue') },
      { path: 'articles/add', name: 'AdminArticleAdd', component: () => import('../views/admin/ArticleEdit.vue') },
      { path: 'articles/edit/:id', name: 'AdminArticleEdit', component: () => import('../views/admin/ArticleEdit.vue') },
      { path: 'categories', name: 'AdminCategories', component: () => import('../views/admin/CategoryManage.vue') },
      { path: 'tags', name: 'AdminTags', component: () => import('../views/admin/TagManage.vue') }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior() {
    return { top: 0 }
  }
})

// 路由守卫
router.beforeEach((to, from, next) => {
  NProgress.start()
  if (to.matched.some(record => record.meta.requiresAuth)) {
    const token = localStorage.getItem('token')
    if (!token) {
      next({ name: 'AdminLogin', query: { redirect: to.fullPath } })
    } else {
      next()
    }
  } else {
    next()
  }
})

router.afterEach(() => {
  NProgress.done()
})

export default router
