# 非结构化数据应用平台 (UDP)

企业级非结构化数据采集、加工、管理一站式解决方案。

## 🛠 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| JDK | 17 | Java运行环境 |
| Spring Boot | 3.2.4 | 后端基础框架 |
| Spring Cloud | 2023.0.1 | 微服务框架 |
| Spring Cloud Alibaba | 2023.0.1.0 | 阿里巴巴微服务组件 |
| MyBatis | 3.0.3 | ORM框架 |
| Hutool | 5.8.16 | Java工具类库 |
| MySQL | 8.0.25 | 关系型数据库 |
| Vue | 3.x | 前端框架 |
| Element Plus | 最新版 | UI组件库 |
| Vite | 最新版 | 前端构建工具 |

## 🚀 快速启动

### 本地常规启动

**1. 准备数据库：**
```bash
mysql -uroot -p < database/init.sql
```

**2. 启动后端：**
```bash
cd backend
export DB_HOST=localhost
export DB_PORT=3306
export DB_NAME=udp_db
export DB_USER=root
export DB_PASSWORD=root123456
mvn spring-boot:run
```

**3. 启动前端：**
```bash
cd frontend
npm install
npm run dev
```

启动完成后访问 http://localhost:3000。

## 🔗 服务地址

| 服务 | 地址 | 说明 |
|------|------|------|
| 前端页面 | http://localhost:3000 | Vue3前端应用 |
| 后端API | http://localhost:8080/api | Spring Boot RESTful API |
| MySQL数据库 | localhost:3306 | 数据库服务 |

## 🧪 测试账号

| 用户名 | 密码 | 角色 |
|--------|------|------|
| admin | 123456 | 管理员 |
| user01 | 123456 | 普通用户 |

## 📦 项目结构

```
repo/
├── README.md                       # 项目说明文档
├── pom.xml                         # Maven聚合配置
├── database/
│   └── init.sql                    # 数据库初始化脚本（UTF-8编码）
├── backend/                        # 后端Spring Boot项目
│   ├── pom.xml                     # Maven依赖配置
│   ├── settings.xml                # Maven仓库配置
│   └── src/main/java/com/sunyard/szyy/udp/
│       ├── UdpApplication.java     # 应用启动类
│       ├── common/                 # 公共组件
│       │   ├── Result.java         # 统一响应封装
│       │   └── PageResult.java     # 分页结果封装
│       ├── config/                 # 配置类
│       │   ├── CorsConfig.java     # CORS跨域配置
│       │   └── GlobalExceptionHandler.java  # 全局异常处理
│       ├── datafetch/              # 数据采集模块
│       ├── datadeal/               # 数据加工模块
│       ├── paramconf/              # 参数配置模块
│       ├── filemage/               # 文件管理模块
│       └── dataapply/              # 数据应用模块
└── frontend/                       # 前端Vue3项目
    ├── nginx.conf                  # Nginx配置（含UTF-8编码）
    ├── index.html                  # 前端入口页面
    ├── package.json                # 前端依赖配置
    ├── package-lock.json           # npm锁定文件
    ├── vite.config.js              # Vite配置
    └── src/
        ├── api/                    # API请求封装
        ├── views/                  # 页面组件
        ├── layouts/                # 布局组件
        ├── router/                 # 路由配置
        └── styles/                 # 全局样式
```

## 📋 功能模块

| 模块 | 路由 | 功能说明 |
|------|------|----------|
| 首页看板 | /dashboard | 数据统计概览、快捷操作入口 |
| 数据采集 | /datafetch | 配置多源数据采集任务（数据库/文件/API/FTP） |
| 数据加工 | /datadeal | 定义数据清洗、转换、聚合、过滤规则 |
| 参数配置 | /paramconf | 系统参数统一配置管理 |
| 文件管理 | /filemage | 文件上传、下载、存储管理 |
| 数据应用 | /dataapply | 数据报表、看板、API服务配置 |

## 🔧 环境变量

| 变量 | 默认值 | 说明 |
|------|--------|------|
| DB_HOST | localhost | 数据库地址 |
| DB_PORT | 3306 | 数据库端口 |
| DB_NAME | udp_db | 数据库名称 |
| DB_USER | root | 数据库用户 |
| DB_PASSWORD | root123456 | 数据库密码 |
| TZ | Asia/Shanghai | 时区设置 |

## 🔍 API接口规范

**统一响应格式：**
```json
{
  "code": 200,
  "message": "操作成功",
  "data": { ... },
  "timestamp": 1234567890123
}
```

**分页请求参数：**
- `pageNum`: 页码（从1开始）
- `pageSize`: 每页条数

## ⚠️ 注意事项

1. **首次启动**：需要先创建并初始化 MySQL 数据库，再启动后端服务
2. **端口冲突**：确保3000、8080、3306端口未被占用
3. **字符编码**：所有文件均使用UTF-8编码，避免中文乱码
4. **密码安全**：测试密码采用BCrypt加密存储

## 📄 许可证

MIT License
