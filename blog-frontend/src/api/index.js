import request from '../utils/request'

// ============ 管理员 ============
export const login = (data) => request.post('/admin/login', data)
export const getDashboard = () => request.get('/admin/dashboard')

// ============ 文章(后台) ============
export const getAdminArticles = (params) => request.get('/admin/articles', { params })
export const getAdminArticle = (id) => request.get('/admin/articles/' + id)
export const createArticle = (data) => request.post('/admin/articles', data)
export const updateArticle = (data) => request.put('/admin/articles', data)
export const deleteArticle = (id) => request.delete('/admin/articles/' + id)
export const uploadFile = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  return request.post('/admin/upload', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

// ============ 文章(前台) ============
export const getArticles = (params) => request.get('/articles', { params })
export const getArticleDetail = (id) => request.get('/articles/' + id)
export const getHotArticles = (limit = 5) => request.get('/articles/hot', { params: { limit } })

// ============ 分类 ============
export const getCategories = () => request.get('/categories')
export const createCategory = (data) => request.post('/admin/categories', data)
export const updateCategory = (data) => request.put('/admin/categories', data)
export const deleteCategory = (id) => request.delete('/admin/categories/' + id)

// ============ 标签 ============
export const getTags = () => request.get('/tags')
export const createTag = (data) => request.post('/admin/tags', data)
export const updateTag = (data) => request.put('/admin/tags', data)
export const deleteTag = (id) => request.delete('/admin/tags/' + id)
