<template>
  <div class="about-page">
    <div class="container-sm">
      <div class="page-header">
        <h1>关于我</h1>
      </div>

      <!-- 个人信息 -->
      <section class="section card">
        <div class="profile">
          <div class="profile-avatar">👨‍💻</div>
          <div class="profile-info">
            <h2>郭仁豪</h2>
            <p class="profile-title">27届统招本科 · Java后端开发实习生</p>
            <p class="profile-desc">热爱技术，追求极致的后端开发者。熟练掌握Spring Boot全家桶，具备独立开发完整后端系统的能力。有企业实习经验，参与大数据平台搭建与数据仓库建模。</p>
          </div>
        </div>
      </section>

      <!-- 联系方式 -->
      <section class="section card">
        <h3 class="section-title">联系方式</h3>
        <div class="contact-grid">
          <div class="contact-item">
            <span class="contact-icon">📱</span>
            <div>
              <div class="contact-label">电话</div>
              <div class="contact-value">18234173801</div>
            </div>
          </div>
          <div class="contact-item">
            <span class="contact-icon">📧</span>
            <div>
              <div class="contact-label">邮箱</div>
              <div class="contact-value">18234173801@168.com</div>
            </div>
          </div>
          <div class="contact-item">
            <span class="contact-icon">💻</span>
            <div>
              <div class="contact-label">Gitee</div>
              <div class="contact-value"><a href="https://gitee.com/henhao666" target="_blank">gitee.com/henhao666</a></div>
            </div>
          </div>
          <div class="contact-item">
            <span class="contact-icon">✍️</span>
            <div>
              <div class="contact-label">CSDN</div>
              <div class="contact-value"><a href="https://blog.csdn.net/qq_58423995" target="_blank">blog.csdn.net/qq_58423995</a></div>
            </div>
          </div>
        </div>
      </section>

      <!-- 核心技能 -->
      <section class="section card">
        <h3 class="section-title">核心技能</h3>
        <div class="skill-group" v-for="group in skills" :key="group.title">
          <h4 class="skill-group-title">{{ group.title }}</h4>
          <div class="skill-tags">
            <span v-for="skill in group.items" :key="skill" class="tag">{{ skill }}</span>
          </div>
        </div>
      </section>

      <!-- 项目经历 -->
      <section class="section card">
        <h3 class="section-title">项目经历</h3>
        <div class="project-item" v-for="project in projects" :key="project.name">
          <h4>{{ project.name }}</h4>
          <p>{{ project.desc }}</p>
          <div class="skill-tags">
            <span v-for="tech in project.techs" :key="tech" class="tag">{{ tech }}</span>
          </div>
        </div>
      </section>

      <!-- 实习经历 -->
      <section class="section card">
        <h3 class="section-title">实习经历</h3>
        <div class="experience-item">
          <div class="exp-header">
            <h4>数据开发实习生</h4>
            <span class="exp-company">山西汇智科技有限公司</span>
          </div>
          <ul class="exp-list">
            <li>参与公司大数据平台搭建，负责ETL数据抽取、转换、加载流程设计与实现</li>
            <li>参与数据仓库建模，设计维度模型与事实表，优化数据分层架构</li>
            <li>负责数据质量监控体系建设，实现数据准确率99%+的稳定保障</li>
            <li>使用Hadoop、Hive、Spark等技术栈进行海量数据处理与分析</li>
          </ul>
          <div class="skill-tags">
            <span class="tag">Hadoop</span>
            <span class="tag">Hive</span>
            <span class="tag">Spark</span>
            <span class="tag">ETL</span>
            <span class="tag">数仓建模</span>
          </div>
        </div>
      </section>

      <!-- 获奖证书 -->
      <section class="section card">
        <h3 class="section-title">荣誉奖项</h3>
        <div class="award-list">
          <div class="award-item" v-for="award in awards" :key="award.name">
            <span class="award-icon">{{ award.icon }}</span>
            <div>
              <div class="award-name">{{ award.name }}</div>
              <div class="award-desc">{{ award.desc }}</div>
            </div>
            <span class="award-level">{{ award.level }}</span>
          </div>
        </div>
      </section>
    </div>
  </div>
</template>

<script setup>
const skills = [
  { title: 'Java后端', items: ['Spring Boot', 'MyBatis-Plus', 'MySQL', 'Redis', 'JWT', 'AOP', '全局异常', 'RESTful'] },
  { title: '数据库', items: ['MySQL索引优化', '事务', 'SQL调优', 'Redis缓存'] },
  { title: '大数据', items: ['Hadoop', 'Hive', 'Spark', 'HBase', 'ETL', '数据仓库建模'] },
  { title: '工程化', items: ['Linux', 'Nginx', '阿里云OSS', 'Swagger', '项目部署', '运维'] },
  { title: 'AI开发', items: ['Claude Code', 'Prompt工程', 'AI辅助开发', '代码生成'] }
]

const projects = [
  { name: '个人博客系统', desc: 'SpringBoot3 + Vue3 前后端分离，Claude Code全流程AI辅助开发', techs: ['Spring Boot', 'Vue3', 'MySQL', 'Redis', 'Claude Code'] },
  { name: '苍穹外卖', desc: '高性能外卖平台后端，Redis缓存加速、JWT无状态认证，15+接口，响应<200ms', techs: ['Spring Boot', 'Redis', 'JWT', 'OSS'] },
  { name: '通用后台管理系统', desc: 'RBAC权限管理、AOP操作日志、MyBatis-Plus、Druid连接池监控', techs: ['RBAC', 'AOP', 'MyBatis-Plus', 'Druid'] }
]

const awards = [
  { icon: '🥇', name: '大数据应用开发赛项', desc: '山西省第十八届技能大赛', level: '省级一等奖' },
  { icon: '🥈', name: 'AI视觉检测', desc: 'iCAN大学生创新创业大赛', level: '省级二等奖' },
  { icon: '🥉', name: '大数据应用开发赛项', desc: '山西省第十七届技能大赛', level: '省级三等奖' },
  { icon: '📜', name: '云计算平台运维与开发', desc: '职业技能等级认证', level: '中级认证' }
]
</script>

<style scoped>
.about-page { padding: 40px 0 60px; }
.page-header { margin-bottom: 32px; }
.page-header h1 { font-size: 2rem; font-weight: 700; }
.section { padding: 28px; margin-bottom: 24px; }
.section-title { font-size: 1.25rem; font-weight: 600; margin-bottom: 20px; padding-bottom: 12px; border-bottom: 2px solid var(--primary); }
.profile { display: flex; gap: 24px; align-items: center; }
.profile-avatar { font-size: 4rem; width: 100px; height: 100px; display: flex; align-items: center; justify-content: center; background: rgba(22,93,255,0.08); border-radius: 20px; flex-shrink: 0; }
.profile-info h2 { font-size: 1.5rem; font-weight: 700; margin-bottom: 4px; }
.profile-title { color: var(--primary); font-weight: 500; margin-bottom: 8px; }
.profile-desc { color: var(--text-secondary); line-height: 1.8; }
.contact-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 16px; }
.contact-item { display: flex; gap: 12px; align-items: center; padding: 12px; border-radius: 10px; background: var(--bg); }
.contact-icon { font-size: 1.5rem; }
.contact-label { font-size: 0.75rem; color: var(--text-tertiary); }
.contact-value { font-size: 0.9375rem; font-weight: 500; }
.skill-group { margin-bottom: 20px; }
.skill-group:last-child { margin-bottom: 0; }
.skill-group-title { font-size: 0.9375rem; font-weight: 600; margin-bottom: 10px; color: var(--text-secondary); }
.skill-tags { display: flex; flex-wrap: wrap; gap: 8px; }
.project-item { margin-bottom: 24px; padding-bottom: 24px; border-bottom: 1px solid var(--border); }
.project-item:last-child { margin-bottom: 0; padding-bottom: 0; border-bottom: none; }
.project-item h4 { font-size: 1.0625rem; font-weight: 600; margin-bottom: 6px; }
.project-item p { font-size: 0.875rem; color: var(--text-secondary); margin-bottom: 12px; }
.exp-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 12px; flex-wrap: wrap; gap: 8px; }
.exp-header h4 { font-size: 1.0625rem; font-weight: 600; }
.exp-company { color: var(--primary); font-weight: 500; font-size: 0.9375rem; }
.exp-list { list-style: none; margin-bottom: 16px; }
.exp-list li { padding: 6px 0 6px 20px; position: relative; color: var(--text-secondary); font-size: 0.9375rem; line-height: 1.7; }
.exp-list li::before { content: '>'; position: absolute; left: 0; color: var(--primary); font-family: monospace; font-weight: 600; }
.award-list { display: flex; flex-direction: column; gap: 16px; }
.award-item { display: flex; align-items: center; gap: 16px; padding: 16px; background: var(--bg); border-radius: 10px; }
.award-icon { font-size: 2rem; }
.award-name { font-weight: 600; font-size: 0.9375rem; }
.award-desc { font-size: 0.8125rem; color: var(--text-tertiary); }
.award-level { margin-left: auto; padding: 4px 12px; background: rgba(22,93,255,0.08); color: var(--primary); border-radius: 6px; font-size: 0.75rem; font-weight: 500; white-space: nowrap; }
@media (max-width: 768px) {
  .profile { flex-direction: column; text-align: center; }
  .contact-grid { grid-template-columns: 1fr; }
  .award-item { flex-wrap: wrap; }
}
</style>
