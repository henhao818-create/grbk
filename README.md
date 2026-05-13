# 郭仁豪个人技术博客系统

> 前后端分离的个人技术博客，集博客展示与简历官网于一体

---

## 一、项目概述

### 1.1 项目简介

本项目是一个基于 SpringBoot 3 + Vue 3 的前后端分离个人技术博客系统，包含前台博客展示和后台管理两部分。前台用于展示文章、个人简历和技术能力，后台用于管理文章、分类和标签。

### 1.2 技术栈

| 层级 | 技术 | 版本 |
|------|------|------|
| **后端框架** | Spring Boot | 3.2.5 |
| **ORM** | MyBatis-Plus | 3.5.5 |
| **数据库** | MySQL | 5.7+ |
| **缓存** | Redis | 3.2+ |
| **认证** | JWT (JJWT) | 0.12.5 |
| **接口文档** | Knife4j (Swagger) | 4.4.0 |
| **前端框架** | Vue | 3.4.21 |
| **构建工具** | Vite | 5.2.8 |
| **UI组件库** | Element Plus | 2.6.3 |
| **状态管理** | Pinia | 2.1.7 |
| **路由** | Vue Router | 4.3.0 |
| **HTTP客户端** | Axios | 1.6.8 |
| **Markdown编辑器** | md-editor-v3 | 4.12.2 |

### 1.3 功能特性

**前台博客：**
- 文章列表（分页、分类筛选、标签筛选）
- 文章详情（Markdown渲染、浏览量统计）
- 分类文章列表
- 标签文章列表
- 热门文章排行
- 关于我（个人简历展示）
- 联系我（一键复制联系方式）

**后台管理：**
- 管理员登录（JWT认证）
- 仪表盘（文章/分类/标签/浏览量统计）
- 文章管理（增删改查、Markdown编辑、封面上传）
- 分类管理（增删改查、文章计数）
- 标签管理（增删改查、文章计数）

### 1.4 项目结构

```
grbk/
├── blog-backend/                     # 后端项目
│   ├── pom.xml                       # Maven配置
│   ├── sql/blog.sql                  # 数据库建表脚本
│   └── src/main/java/com/renhao/blog/
│       ├── RenhaoBlogApplication.java
│       ├── common/                   # 统一返回Result、分页PageResult
│       ├── config/                   # CORS、Redis、MyBatis-Plus、Knife4j、WebMvc配置
│       ├── controller/               # 4个控制器
│       ├── dto/                      # 请求参数对象
│       ├── entity/                   # 数据库实体类
│       ├── exception/                # 全局异常处理
│       ├── interceptor/              # JWT拦截器
│       ├── mapper/                   # MyBatis-Plus Mapper接口
│       ├── service/                  # 业务逻辑层
│       ├── utils/                    # JWT工具类
│       └── vo/                       # 响应视图对象
│
├── blog-frontend/                    # 前端项目
│   ├── package.json
│   ├── vite.config.js
│   └── src/
│       ├── api/index.js              # 接口封装
│       ├── router/index.js           # 路由配置
│       ├── store/user.js             # 用户状态管理
│       ├── utils/request.js          # Axios封装
│       ├── assets/style.css          # 全局样式
│       └── views/
│           ├── front/                # 前台页面（6个）
│           └── admin/                # 后台页面（7个）
│
└── README.md                         # 本文档
```

---

## 二、环境准备

### 2.1 必需环境

| 环境 | 版本要求 | 说明 |
|------|----------|------|
| **JDK** | 17+ | SpringBoot 3.x 要求 JDK 17 |
| **Maven** | 3.8+ | 项目构建工具 |
| **MySQL** | 5.7+ | 数据库 |
| **Redis** | 3.2+ | 缓存服务 |
| **Node.js** | 18+ | 前端构建（Vite 5 要求） |
| **npm** | 8+ | 前端包管理 |

### 2.2 环境检查命令

```bash
java -version        # 检查JDK版本
mvn -version         # 检查Maven版本
mysql --version      # 检查MySQL版本
redis-cli --version  # 检查Redis版本
node -v              # 检查Node.js版本
npm -v               # 检查npm版本
```

### 2.3 JDK 17 配置

如果系统默认JDK不是17，需要设置 `JAVA_HOME`：

```bash
# Windows (Git Bash)
export JAVA_HOME="C:/Users/你的用户名/.jdks/ms-17.0.18"  # 改为你的JDK17路径
export PATH="$JAVA_HOME/bin:$PATH"

# 验证
java -version
```

---

## 三、启动步骤

### 3.1 数据库初始化

```bash
# 1. 启动MySQL服务
# 2. 创建数据库并导入数据
mysql -u root -p < blog-backend/sql/blog.sql
```

执行后会自动创建 `renhao_blog` 数据库，包含5张表和初始数据（管理员账号、6个分类、20个标签）。

### 3.2 修改后端配置

编辑 `blog-backend/src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    username: root          # 改为你的MySQL用户名
    password: 123456        # 改为你的MySQL密码
  data:
    redis:
      host: localhost       # Redis地址
      port: 6379            # Redis端口
      password:             # Redis密码（无密码留空）
```

### 3.3 启动Redis

```bash
# Windows
D:/Redis/Redis-x64-3.2.100/redis-server.exe --service-start

# 或直接运行
redis-server

# 验证
redis-cli ping  # 返回 PONG 表示成功
```

### 3.4 启动后端

```bash
cd blog-backend

# 设置JDK17（如果不是默认JDK）
export JAVA_HOME="C:/Users/你的用户名/.jdks/ms-17.0.18"

# 编译打包
mvn clean package -DskipTests

# 启动
$JAVA_HOME/bin/java -jar target/blog-backend-1.0.0.jar
```

启动成功标志：
```
>>> 后端启动成功! API文档: http://localhost:8080/doc.html
```

### 3.5 启动前端

```bash
cd blog-frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

启动成功标志：
```
VITE v5.x.x  ready in xxx ms

➜  Local:   http://localhost:5173/
```

### 3.6 访问地址

| 地址 | 说明 |
|------|------|
| http://localhost:5173 | 博客首页 |
| http://localhost:5173/admin/login | 管理后台登录 |
| http://localhost:8080/doc.html | API接口文档（Knife4j） |

### 3.7 管理员账号

| 项目 | 值 |
|------|------|
| 用户名 | `admin` |
| 密码 | `admin123` |

---

## 四、接口文档

### 4.1 统一响应格式

所有接口返回统一的 `Result` 对象：

```json
{
  "code": 200,        // 状态码：200成功，400参数错误，401未登录，500服务器错误
  "message": "success", // 提示信息
  "data": {}           // 响应数据
}
```

分页接口返回 `PageResult`：

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "records": [],   // 数据列表
    "total": 100,    // 总记录数
    "current": 1,    // 当前页码
    "size": 10       // 每页大小
  }
}
```

### 4.2 认证方式

后台接口需要在请求头中携带 JWT Token：

```
Authorization: Bearer <token>
```

Token 通过登录接口获取，有效期 24 小时。

---

### 4.3 管理员接口

#### 4.3.1 管理员登录

- **URL**: `POST /api/admin/login`
- **认证**: 不需要

**请求参数**：
```json
{
  "username": "admin",    // 用户名，必填
  "password": "admin123"  // 密码，必填
}
```

**响应示例**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "token": "eyJhbGciOiJIUzM4NCJ9...",
    "nickname": "郭仁豪",
    "avatar": null
  }
}
```

#### 4.3.2 仪表盘数据

- **URL**: `GET /api/admin/dashboard`
- **认证**: 需要

**响应示例**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "articleCount": 5,
    "categoryCount": 6,
    "tagCount": 20,
    "totalViews": 128
  }
}
```

---

### 4.4 文章接口

#### 4.4.1 文章列表（前台）

- **URL**: `GET /api/articles`
- **认证**: 不需要

**请求参数**（Query）：

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| categoryId | Long | 否 | 按分类筛选 |
| tagId | Long | 否 | 按标签筛选 |
| keyword | String | 否 | 标题关键词搜索 |
| current | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页大小，默认10 |

**响应示例**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "records": [
      {
        "id": 1,
        "title": "文章标题",
        "content": "Markdown内容",
        "contentHtml": null,
        "summary": "文章摘要",
        "coverImage": "/uploads/xxx.jpg",
        "categoryId": 1,
        "categoryName": "Java后端",
        "viewCount": 50,
        "likeCount": 5,
        "isTop": 0,
        "isPublished": 1,
        "createTime": "2026-05-13T10:00:00",
        "updateTime": "2026-05-13T10:00:00",
        "tags": [
          {"id": 1, "name": "Java"},
          {"id": 2, "name": "Spring Boot"}
        ]
      }
    ],
    "total": 10,
    "current": 1,
    "size": 10
  }
}
```

#### 4.4.2 文章详情（前台）

- **URL**: `GET /api/articles/{id}`
- **认证**: 不需要
- **说明**: 访问时自动增加浏览量

**路径参数**：

| 参数 | 类型 | 说明 |
|------|------|------|
| id | Long | 文章ID |

**响应示例**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "title": "文章标题",
    "content": "# Markdown内容\n\n正文...",
    "contentHtml": null,
    "summary": "文章摘要",
    "coverImage": "/uploads/xxx.jpg",
    "categoryId": 1,
    "categoryName": "Java后端",
    "viewCount": 51,
    "likeCount": 5,
    "isTop": 0,
    "isPublished": 1,
    "createTime": "2026-05-13T10:00:00",
    "tags": [{"id": 1, "name": "Java"}]
  }
}
```

#### 4.4.3 热门文章

- **URL**: `GET /api/articles/hot`
- **认证**: 不需要

**请求参数**（Query）：

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| limit | Integer | 否 | 返回数量，默认5 |

#### 4.4.4 文章分页（后台）

- **URL**: `GET /api/admin/articles`
- **认证**: 需要

**请求参数**（Query）：

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| categoryId | Long | 否 | 按分类筛选 |
| isPublished | Integer | 否 | 发布状态：0草稿，1已发布 |
| keyword | String | 否 | 标题关键词 |
| current | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页大小，默认10 |

#### 4.4.5 文章详情（后台）

- **URL**: `GET /api/admin/articles/{id}`
- **认证**: 需要

#### 4.4.6 新增文章

- **URL**: `POST /api/admin/articles`
- **认证**: 需要

**请求参数**（JSON Body）：

```json
{
  "title": "文章标题",           // 必填
  "content": "Markdown内容",     // 必填
  "contentHtml": "HTML内容",     // 可选
  "summary": "文章摘要",         // 可选
  "coverImage": "/uploads/xxx.jpg", // 可选，通过上传接口获取
  "categoryId": 1,               // 分类ID
  "tagIds": [1, 2, 3],           // 标签ID数组
  "isTop": 0,                    // 是否置顶：0否，1是
  "isPublished": 1               // 是否发布：0草稿，1发布
}
```

#### 4.4.7 修改文章

- **URL**: `PUT /api/admin/articles`
- **认证**: 需要
- **请求参数**: 同新增，需额外包含 `id` 字段

#### 4.4.8 删除文章

- **URL**: `DELETE /api/admin/articles/{id}`
- **认证**: 需要

#### 4.4.9 上传封面图片

- **URL**: `POST /api/admin/upload`
- **认证**: 需要
- **Content-Type**: `multipart/form-data`

**请求参数**：

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| file | File | 是 | 图片文件（最大10MB） |

**响应示例**：
```json
{
  "code": 200,
  "message": "success",
  "data": "/uploads/abc123.jpg"
}
```

---

### 4.5 分类接口

#### 4.5.1 分类列表（前台）

- **URL**: `GET /api/categories`
- **认证**: 不需要

**响应示例**：
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "name": "Java后端",
      "description": "Java后端开发技术",
      "sort": 1,
      "createTime": "2026-05-13T08:00:00",
      "articleCount": 5
    }
  ]
}
```

#### 4.5.2 新增分类

- **URL**: `POST /api/admin/categories`
- **认证**: 需要

**请求参数**：
```json
{
  "name": "分类名称",       // 必填
  "description": "分类描述", // 可选
  "sort": 1                 // 排序，可选，默认0
}
```

#### 4.5.3 修改分类

- **URL**: `PUT /api/admin/categories`
- **认证**: 需要
- **请求参数**: 同新增，需额外包含 `id` 字段

#### 4.5.4 删除分类

- **URL**: `DELETE /api/admin/categories/{id}`
- **认证**: 需要
- **说明**: 分类下有文章时无法删除

---

### 4.6 标签接口

#### 4.6.1 标签列表（前台）

- **URL**: `GET /api/tags`
- **认证**: 不需要

**响应示例**：
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "name": "Java",
      "createTime": "2026-05-13T08:00:00",
      "articleCount": 3
    }
  ]
}
```

#### 4.6.2 新增标签

- **URL**: `POST /api/admin/tags`
- **认证**: 需要

**请求参数**：
```json
{
  "name": "标签名称"  // 必填
}
```

#### 4.6.3 修改标签

- **URL**: `PUT /api/admin/tags`
- **认证**: 需要
- **请求参数**: 同新增，需额外包含 `id` 字段

#### 4.6.4 删除标签

- **URL**: `DELETE /api/admin/tags/{id}`
- **认证**: 需要

---

### 4.7 接口汇总表

| # | 方法 | 路径 | 说明 | 认证 |
|---|------|------|------|------|
| 1 | POST | /api/admin/login | 管理员登录 | 否 |
| 2 | GET | /api/admin/dashboard | 仪表盘数据 | 是 |
| 3 | GET | /api/articles | 文章列表(前台) | 否 |
| 4 | GET | /api/articles/{id} | 文章详情(前台) | 否 |
| 5 | GET | /api/articles/hot | 热门文章 | 否 |
| 6 | GET | /api/admin/articles | 文章列表(后台) | 是 |
| 7 | GET | /api/admin/articles/{id} | 文章详情(后台) | 是 |
| 8 | POST | /api/admin/articles | 新增文章 | 是 |
| 9 | PUT | /api/admin/articles | 修改文章 | 是 |
| 10 | DELETE | /api/admin/articles/{id} | 删除文章 | 是 |
| 11 | POST | /api/admin/upload | 上传图片 | 是 |
| 12 | GET | /api/categories | 分类列表 | 否 |
| 13 | POST | /api/admin/categories | 新增分类 | 是 |
| 14 | PUT | /api/admin/categories | 修改分类 | 是 |
| 15 | DELETE | /api/admin/categories/{id} | 删除分类 | 是 |
| 16 | GET | /api/tags | 标签列表 | 否 |
| 17 | POST | /api/admin/tags | 新增标签 | 是 |
| 18 | PUT | /api/admin/tags | 修改标签 | 是 |
| 19 | DELETE | /api/admin/tags/{id} | 删除标签 | 是 |

---

## 五、数据库表结构

### 5.1 blog_user（管理员表）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键，自增 |
| username | VARCHAR(50) | 用户名，唯一 |
| password | VARCHAR(100) | 密码（BCrypt加密） |
| nickname | VARCHAR(50) | 昵称 |
| avatar | VARCHAR(500) | 头像URL |
| email | VARCHAR(100) | 邮箱 |
| phone | VARCHAR(20) | 手机号 |
| role | VARCHAR(20) | 角色 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |
| deleted | TINYINT | 逻辑删除 |

### 5.2 blog_article（文章表）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键，自增 |
| title | VARCHAR(200) | 文章标题 |
| content | LONGTEXT | 文章内容（Markdown） |
| content_html | LONGTEXT | 文章内容（HTML） |
| summary | VARCHAR(500) | 文章摘要 |
| cover_image | VARCHAR(500) | 封面图片URL |
| category_id | BIGINT | 分类ID |
| view_count | INT | 浏览量 |
| like_count | INT | 点赞数 |
| is_top | TINYINT | 是否置顶 |
| is_published | TINYINT | 是否发布 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |
| deleted | TINYINT | 逻辑删除 |

### 5.3 blog_category（分类表）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键，自增 |
| name | VARCHAR(50) | 分类名称，唯一 |
| description | VARCHAR(200) | 分类描述 |
| sort | INT | 排序 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |
| deleted | TINYINT | 逻辑删除 |

### 5.4 blog_tag（标签表）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键，自增 |
| name | VARCHAR(50) | 标签名称，唯一 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |
| deleted | TINYINT | 逻辑删除 |

### 5.5 blog_article_tag（文章标签关联表）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键，自增 |
| article_id | BIGINT | 文章ID |
| tag_id | BIGINT | 标签ID |

---

## 六、前端页面路由

### 6.1 前台路由（公开访问）

| 路径 | 页面 | 说明 |
|------|------|------|
| `/` | 首页 | 文章列表、分类、标签、热门文章 |
| `/article/:id` | 文章详情 | Markdown渲染、浏览量 |
| `/category/:id` | 分类文章 | 按分类筛选文章 |
| `/tag/:id` | 标签文章 | 按标签筛选文章 |
| `/about` | 关于我 | 个人简历展示 |
| `/contact` | 联系我 | 联系方式、一键复制 |

### 6.2 后台路由（需要登录）

| 路径 | 页面 | 说明 |
|------|------|------|
| `/admin/login` | 登录页 | 管理员登录 |
| `/admin` | 仪表盘 | 数据统计面板 |
| `/admin/articles` | 文章管理 | 文章列表、删除 |
| `/admin/articles/add` | 新增文章 | Markdown编辑器 |
| `/admin/articles/edit/:id` | 编辑文章 | 修改已有文章 |
| `/admin/categories` | 分类管理 | 增删改查 |
| `/admin/tags` | 标签管理 | 增删改查 |

---

## 七、常见问题

### Q1: 启动后端报错 "Unable to access jarfile"
A: 需要先执行 `mvn clean package -DskipTests` 打包。

### Q2: 前端 npm install 失败
A: 确保 Node.js 版本 >= 18，使用 `node -v` 检查。

### Q3: 登录接口返回 401
A: 检查用户名密码是否正确，默认账号 `admin` / `admin123`。

### Q4: 数据库连接失败
A: 检查 `application.yml` 中的数据库配置，确保 MySQL 服务已启动。

### Q5: Redis 连接失败
A: 确保 Redis 服务已启动，执行 `redis-cli ping` 测试。

### Q6: 文章中文标题创建失败（通过curl测试）
A: 这是 curl 编码问题，通过前端页面操作即可正常创建。

---

## 八、开发者信息

- **开发者**: 郭仁豪
- **身份**: 27届统招本科 · Java后端开发实习生
- **可实习时长**: > 6个月
- **联系方式**: 18234173801 / 18234173801@168.com
- **Gitee**: https://gitee.com/henhao666
- **CSDN**: https://blog.csdn.net/qq_58423995
