<template>
  <div class="article-edit">
    <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
      <el-form-item label="标题" prop="title">
        <el-input v-model="form.title" placeholder="请输入文章标题" maxlength="200" show-word-limit />
      </el-form-item>

      <el-form-item label="分类" prop="categoryId">
        <el-select v-model="form.categoryId" placeholder="选择分类">
          <el-option v-for="cat in categories" :key="cat.id" :label="cat.name" :value="cat.id" />
        </el-select>
      </el-form-item>

      <el-form-item label="标签">
        <el-select v-model="form.tagIds" multiple placeholder="选择标签">
          <el-option v-for="tag in tags" :key="tag.id" :label="tag.name" :value="tag.id" />
        </el-select>
      </el-form-item>

      <el-form-item label="摘要">
        <el-input v-model="form.summary" type="textarea" :rows="3" placeholder="文章摘要" maxlength="500" show-word-limit />
      </el-form-item>

      <el-form-item label="封面">
        <div class="cover-upload">
          <el-upload
            :action="''"
            :http-request="handleUpload"
            :show-file-list="false"
            accept="image/*"
          >
            <img v-if="form.coverImage" :src="form.coverImage" class="cover-preview" />
            <div v-else class="cover-placeholder">
              <el-icon><Plus /></el-icon>
              <span>上传封面</span>
            </div>
          </el-upload>
        </div>
      </el-form-item>

      <el-form-item label="内容" prop="content">
        <div class="editor-wrap">
          <MdEditor v-model="form.content" previewTheme="github" style="height: 500px" />
        </div>
      </el-form-item>

      <el-form-item label="状态">
        <el-switch v-model="form.isPublished" :active-value="1" :inactive-value="0" active-text="发布" inactive-text="草稿" />
        <el-checkbox v-model="form.isTop" :true-value="1" :false-value="0" style="margin-left: 24px">置顶</el-checkbox>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" :loading="saving" @click="handleSave">{{ isEdit ? '保存修改' : '发布文章' }}</el-button>
        <el-button @click="router.back()">取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Plus } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { MdEditor } from 'md-editor-v3'
import 'md-editor-v3/lib/style.css'
import { getAdminArticle, createArticle, updateArticle, uploadFile, getCategories, getTags } from '../../api'

const route = useRoute()
const router = useRouter()
const formRef = ref()
const saving = ref(false)
const categories = ref([])
const tags = ref([])

const isEdit = computed(() => !!route.params.id)

const form = reactive({
  id: undefined,
  title: '',
  content: '',
  contentHtml: '',
  summary: '',
  coverImage: '',
  categoryId: undefined,
  tagIds: [],
  isTop: 0,
  isPublished: 1
})

const rules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  categoryId: [{ required: true, message: '请选择分类', trigger: 'change' }],
  content: [{ required: true, message: '请输入内容', trigger: 'blur' }]
}

const handleUpload = async (options) => {
  try {
    const res = await uploadFile(options.file)
    form.coverImage = res.data
    ElMessage.success('上传成功')
  } catch (e) {
    ElMessage.error('上传失败')
  }
}

const handleSave = async () => {
  await formRef.value.validate()
  saving.value = true
  try {
    if (isEdit.value) {
      await updateArticle(form)
      ElMessage.success('修改成功')
    } else {
      await createArticle(form)
      ElMessage.success('发布成功')
    }
    router.push('/admin/articles')
  } catch (e) {
    console.error(e)
  } finally {
    saving.value = false
  }
}

onMounted(async () => {
  const [catRes, tagRes] = await Promise.all([getCategories(), getTags()])
  categories.value = catRes.data
  tags.value = tagRes.data

  if (isEdit.value) {
    const res = await getAdminArticle(route.params.id)
    Object.assign(form, res.data)
    form.tagIds = (res.data.tags || []).map(t => t.id)
  }
})
</script>

<style scoped>
.article-edit {
  max-width: 900px;
  background: #fff;
  padding: 24px;
  border-radius: 12px;
}

.editor-wrap {
  width: 100%;
}

.cover-upload {
  width: 200px;
}

.cover-preview {
  width: 200px;
  height: 120px;
  object-fit: cover;
  border-radius: 8px;
}

.cover-placeholder {
  width: 200px;
  height: 120px;
  border: 1px dashed var(--border);
  border-radius: 8px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 8px;
  color: var(--text-tertiary);
  cursor: pointer;
}

.cover-placeholder:hover {
  border-color: var(--primary);
  color: var(--primary);
}
</style>
