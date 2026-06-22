# Whale Logistics - Container Management System (CMS)

> 海运集装箱全生命周期管理平台 —— 实时可视化、异常管理与运营工作流自动化

[English](./README.md) | **中文** | [项目需求文档](<./106 - Container Management System (CMS) - Real-time container visibility, exception management, and operational workflow platform _zh.md>)

## 项目概述

Whale Logistics CMS 是一个面向海运物流行业的集装箱管理系统，旨在替代传统依赖 ERP + 手动邮件协调的流程，提供从集装箱注册到空箱归还 (Dehire) 的端到端数字化工作流。

系统包含两个核心体验：
1. **内部工作流系统 (Internal Workflow)** —— 供运输调度员 (Transport Coordinator) 管理集装箱生命周期、处理异常
2. **客户门户 (Customer Portal)** —— 供客户查看集装箱状态、选择交货日期、接收自动通知

## 系统架构

```
                                    ┌─────────────┐
                                    │   Nginx      │
                                    │  (前端静态)   │
                                    └──────┬───────┘
                                           │
                                    ┌──────▼───────┐
                                    │  API Gateway  │
                                    │ (Spring Cloud │
                                    │   Gateway)    │
                                    └──────┬───────┘
                                           │
                    ┌──────────────────────┼──────────────────────┐
                    │                      │                      │
             ┌──────▼──────┐       ┌──────▼──────┐       ┌──────▼──────┐
             │  Container   │       │  Customer    │       │  Notification│
             │  Service     │       │  Service     │       │  Service     │
             │ (核心工作流)  │       │ (客户/门户)   │       │ (通知/邮件)   │
             └──────┬───────┘       └──────┬───────┘       └──────┬───────┘
                    │                      │                      │
                    │               ┌──────▼──────┐       ┌──────▼──────┐
                    │               │  Delivery    │       │  AI Parser   │
                    │               │  Service     │       │  Service     │
                    │               │ (调度/谈判)   │       │ (Python/     │
                    │               └──────┬───────┘       │  FastAPI)    │
                    │                      │               └──────┬───────┘
                    │                      │                      │
        ┌───────────┴──────────────────────┴──────────────────────┘
        │
   ┌────▼─────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐
   │  MySQL    │  │  Redis   │  │ RabbitMQ │  │   ES     │  │  Nacos   │
   │ (主数据库) │  │ (缓存/锁) │  │ (消息队列) │  │ (全文检索) │  │ (注册/配置)│
   └──────────┘  └──────────┘  └──────────┘  └──────────┘  └──────────┘
```

## 技术栈

### 后端 - 微服务集群 (Java)

| 技术 | 版本 | 用途 |
|------|------|------|
| **Java** | 17 | 开发语言 |
| **Spring Boot** | 3.x | 微服务基础框架 |
| **Spring Cloud** | 2022.x | 微服务全家桶 |
| **Spring Cloud Gateway** | — | API 网关，统一路由、鉴权、限流入口 |
| **Nacos** | 2.x | 服务注册发现 + 配置中心，多环境配置集中管理 |
| **Sentinel** | 1.8.x | 流量控制与服务熔断，保护船舶集中到港时的流量洪峰 |
| **MyBatis Plus** | 3.5.x | ORM 框架，简化 CRUD + 分页 + 代码生成 |
| **MySQL** | 8.0 | 关系型数据库，主数据存储 |
| **Spring Security + JWT** | — | 认证鉴权，RBAC 角色权限控制 (内部用户 vs 客户) |
| **Seata** | 1.7.x (AT 模式) | 分布式事务，保证跨库操作一致性 |
| **Swagger/Knife4j** | — | API 文档自动生成 |

### AI 辅助服务 (Python)

| 技术 | 用途 |
|------|------|
| **FastAPI** | 轻量级 AI 微服务框架 |
| **Python 3.11+** | AI 邮件解析服务开发语言 |
| **规则引擎 / 简单分类器** | 解析确认邮件、提取关键字段 (prototype 级别) |

### 中间件

| 技术 | 业务场景映射 |
|------|-------------|
| **RabbitMQ** | ① 异步处理集装箱状态更新事件 ② 自动化邮件通知分配系统，确保运单延误通知可靠投递 ③ 邮件任务轮询分配与均衡调度 |
| **Redis** | ① 缓存热点数据 (承运商信息、客户代码映射) ② 分布式锁：多客户同时抢占交货日期时防止超卖 ③ 热搜词与状态统计缓存 |
| **ElasticSearch** | 集装箱数据达十万级时，按客户代码、集装箱号、滞期费风险状态等多条件复合筛选，替代慢 SQL |
| **Seata (AT 模式)** | 集装箱状态更新为 "Dehired" 时，需同时更新核心工作流库 + 滞期费计费库，保证分布式一致性 |

### 前端 - React SPA

| 技术 | 版本 | 用途 |
|------|------|------|
| **React** | 18.x | 前端框架 |
| **React Router** | v6 | SPA 路由管理 |
| **Redux** | — | 全局状态管理 (登录用户信息、异常集装箱统计等) |
| **Ant Design** | 5.x | 企业级 UI 组件库，构建集装箱列表/状态过滤/分页展示 |
| **Axios** | — | HTTP 请求封装，统一拦截、Token 注入、错误处理 |
| **Fetch API** | — | 大文件上传 (批量导入集装箱报告)，支持文件拆分 + 断点续传 |
| **React.lazy + Suspense** | — | 路由级懒加载，优化首屏性能 |
| **Vite** | 5.x | 前端构建工具 |
| **TypeScript** | 6.x | 静态类型安全与编译时验证 |
| **Vitest & RTL** | — | 单元与组件测试框架，集成 JSDOM 环境 |

### 部署运维

| 技术 | 用途 |
|------|------|
| **Docker** | 容器化部署所有微服务、数据库、中间件 |
| **Docker Compose** | 统一的全栈微服务与基础设施服务编排与管理 |
| **Nginx** | 前端静态资源服务 + 反向代理 |
| **GitHub Actions** | 自动化 CI 流水线 (包含类型检查、代码规范、单元测试与 Docker 镜像构建校验) |

## 微服务划分

```
whale-logistics-cms/
├── whale-gateway/              # API 网关服务
├── whale-auth/                 # 认证鉴权服务 (JWT + RBAC)
├── whale-container/            # 核心集装箱工作流服务
├── whale-customer/             # 客户管理 + 门户服务
├── whale-delivery/             # 交货调度 + 承运商谈判服务
├── whale-notification/         # 通知服务 (邮件 + 站内通知)
├── whale-detention/            # 滞期费计算 + Free Day 管理
├── whale-ai-parser/            # AI 邮件解析服务 (Python/FastAPI)
├── whale-common/               # 公共模块 (工具类、DTO、异常定义)
├── whale-frontend/             # React 前端项目
└── docker/                     # Docker Compose 编排文件
```

## 后端分层架构

每个微服务遵循经典的 **Controller → Service → Mapper → Entity** 四层架构：

```
┌─────────────────────────────────────────────────────────────────┐
│  Controller    接收 HTTP 请求、参数校验、调用 Service 层          │
│                                  ↓                              │
│  Service       核心业务逻辑、事务管理，                           │
│  (接口 + Impl)  通过 Feign 调用其他微服务                        │
│                                  ↓                              │
│  Mapper        MyBatis Plus 数据访问接口                         │
│                (继承 BaseMapper<T>)                              │
│                                  ↓                              │
│  Entity        数据库表映射实体类 (一张表对应一个类)               │
└─────────────────────────────────────────────────────────────────┘
```

同时使用 **DTO** (数据传输对象) 和 **VO** (视图对象) 实现 API 层与持久化层的解耦。

以 `whale-container` 为例，完整的包结构如下：

```
whale-container/src/main/java/com/whale/container/
├── WhaleContainerApplication.java        # Spring Boot 启动类
├── controller/
│   └── ContainerController.java          # REST 接口
├── service/
│   ├── ContainerService.java             # Service 接口定义
│   └── impl/
│       └── ContainerServiceImpl.java     # 业务逻辑实现
├── mapper/
│   └── ContainerMapper.java              # MyBatis Plus BaseMapper<Container>
├── entity/
│   └── Container.java                    # 对应 t_container 表
└── dto/
    ├── ContainerQueryDTO.java            # 入参查询对象
    └── ContainerVO.java                  # 出参视图对象 (返回给前端)
```

所有微服务共享相同的分层结构。`whale-common` 模块承载横切关注点：统一响应封装 `Result<T>`、状态码枚举 `ResultCode`、业务异常 `BusinessException`、全局异常处理器 `GlobalExceptionHandler`。

## 核心业务模块

### 1. 集装箱生命周期工作流 (Core Workflow Engine)

集装箱状态流转：

```
Newly Registered → On Water → Near/At Wharf → Delivery Scheduled
    → Delivery Confirmed → At Site → Ready for Collection
    → Empty Collected → Dehired
```

每个集装箱维护一条工作流时间线 (Timeline)，记录当前状态、下一步所需操作、关联文档与备注。

### 2. 数据导入与记录创建 (Data Ingestion)

- 批量导入"新注册集装箱报告"，自动生成集装箱记录
- 存储关键里程碑事件 (码头卸货/可用、空箱确认等)
- 收件人路由：根据客户代码查映射表，自动派发通知

### 3. 客户门户与通信 (Customer Portal)

- 客户查看集装箱状态 + 通知
- 选择期望交货日期 / "替我安排" 选项
- 日期不可用时自动提示并支持重选
- 支持配置站点约束 (营业时间/容量) 限制可选范围

### 4. 交货调度循环 (Delivery Scheduling Loop)

- 向承运商请求交货日期并获取响应
  - Possible → 标记为 Pencilled
  - Not Possible → 通知客户 + 提供备选日期
- 交货前两天：自动发送确认请求，更新确认状态

### 5. 滞期费与免费天数 (Detention / Free Day)

- 从合同逻辑获取免费天数，计算滞期费起始日期
- 通知客户可用窗口期与滞期费开始日期，引导尽快选择交货日期

### 6. 自动化触点 (Automation - Prototype Level)

- 自动邮件通知 (发送 + 接收)
- AI 邮件解析：确认消息的规则/分类器解析 (FastAPI 服务)
- RPA 占位流程：如关税费用审批 (>$50k 阈值模拟)

### 7. 审计与操作控制 (Audit & Access Control)

- RBAC 角色权限：内部调度员 vs 客户
- 审计日志：记录所有关键操作 (日期请求、确认、通知发送、状态变更)
- 导出报表：集装箱列表、状态、滞期风险、即将交货

## 数据库设计 (核心表)

```
┌─────────────────────┐     ┌─────────────────────┐
│    t_container       │     │  t_container_event   │
│─────────────────────│     │─────────────────────│
│ id                   │     │ id                   │
│ container_no         │◄────│ container_id         │
│ customer_code        │     │ event_type           │
│ current_status       │     │ event_time           │
│ shipping_line        │     │ description          │
│ vessel_name          │     │ operator_id          │
│ eta                  │     └─────────────────────┘
│ free_days            │
│ detention_start_date │     ┌─────────────────────┐
│ delivery_date        │     │  t_notification      │
│ created_at           │     │─────────────────────│
│ updated_at           │     │ id                   │
└─────────────────────┘     │ container_id         │
                             │ recipient_id         │
┌─────────────────────┐     │ type                 │
│    t_user            │     │ channel (email/portal)│
│─────────────────────│     │ status               │
│ id                   │     │ sent_at              │
│ username             │     └─────────────────────┘
│ password_hash        │
│ role (COORDINATOR/   │     ┌─────────────────────┐
│       CUSTOMER)      │     │  t_delivery_schedule │
│ customer_code        │     │─────────────────────│
│ email                │     │ id                   │
│ phone                │     │ container_id         │
│ created_at           │     │ requested_date       │
└─────────────────────┘     │ provider_response    │
                             │ customer_preference  │
┌─────────────────────┐     │ status (PENCILLED/   │
│  t_audit_log         │     │   CONFIRMED/REJECTED)│
│─────────────────────│     │ confirmed_at         │
│ id                   │     └─────────────────────┘
│ user_id              │
│ action               │     ┌─────────────────────┐
│ target_type          │     │  t_site_profile      │
│ target_id            │     │─────────────────────│
│ detail (JSON)        │     │ id                   │
│ ip_address           │     │ customer_code        │
│ created_at           │     │ opening_hours        │
└─────────────────────┘     │ capacity             │
                             │ address              │
                             │ contact_info         │
                             └─────────────────────┘
```

## 开发环境搭建

### 前置要求

- JDK 17+
- Node.js 18+ & npm/pnpm
- Docker & Docker Compose
- Python 3.11+ (AI 服务)
- Maven 3.8+
- IDE: IntelliJ IDEA (后端) / VS Code (前端)

### 一键启动 (Docker Compose 全栈编排)

你可以使用根目录下的 `docker-compose.yml` 配置文件一键启动整个系统的所有服务（包括数据库、中间件、所有 Java 微服务、Python 邮件解析器以及经由 Nginx 托管的前端静态资源）：

```bash
# 1. 克隆仓库
git clone <repo-url>
cd whale-logistics-cms

# 2. 构建并后台运行所有服务
docker-compose up -d --build

# 3. 检查容器状态
docker-compose ps
```

*注意：使用 Docker Compose 启动时，前端的访问端口为 Nginx 默认的 http://localhost (80 端口)。*

### 备选方案：本地开发启动 (手动模式)

如果你需要在本地单独运行并调试各服务：

1. **仅启动底层基础设施** (MySQL, Redis, RabbitMQ, ES, Nacos, Seata)：
   ```bash
   docker-compose -f docker/docker-compose-infra.yml up -d
   ```

2. **启动后端 Java 微服务** (在项目根目录下操作)：
   ```bash
   cd whale-gateway && mvn spring-boot:run &
   cd whale-auth && mvn spring-boot:run &
   cd whale-container && mvn spring-boot:run &
   cd whale-customer && mvn spring-boot:run &
   cd whale-delivery && mvn spring-boot:run &
   cd whale-notification && mvn spring-boot:run &
   cd whale-detention && mvn spring-boot:run &
   ```

3. **启动 Python AI 邮件解析服务** (Python 3.11+)：
   ```bash
   cd whale-ai-parser
   pip install -r requirements.txt
   uvicorn main:app --host 0.0.0.0 --port 8090 &
   ```

4. **启动前端开发服务器** (React SPA)：
   ```bash
   cd whale-frontend
   npm install
   npm run dev
   ```
   *注意：手动启动模式下，前端的访问端口为 http://localhost:5173。*

### 服务访问地址

| 服务 | 本地手动启动地址 | Docker Compose 启动地址 |
|------|------------------|-------------------------|
| **前端 (React SPA)** | http://localhost:5173 | http://localhost |
| **API 网关** | http://localhost:8080 | http://localhost:8080 |
| **Nacos 控制台** | http://localhost:8848/nacos | http://localhost:8848/nacos |
| **RabbitMQ 管理台** | http://localhost:15672 | http://localhost:15672 |
| **Kibana (ElasticSearch)** | http://localhost:5601 | http://localhost:5601 |
| **AI Parser 接口文档** | http://localhost:8090/docs | http://localhost:8090/docs |

---

## 测试与 CI/CD

本项目集成了前置质量检查与测试，并配置了 GitHub Actions 自动化 CI 流程。

### 本地运行测试

#### 后端测试 (Java)
在项目根目录下通过 Maven 执行完整后端测试套件：
```bash
mvn clean verify
```

#### 前端测试 (React & TypeScript)
在前端目录中进行 TypeScript 编译器检查与单元/组件测试：
```bash
cd whale-frontend
npm run typecheck    # 执行类型检查 (tsc --noEmit)
npm run test         # 执行一次 Vitest 单元测试 (用于 CI 校验)
npm run test:watch   # 开启监视模式运行 Vitest 测试 (本地开发)
```

#### 使用 Docker 运行测试 (无需本地环境依赖)
如果你的宿主机上没有安装 JDK、Maven 或 Node.js，你可以直接在隔离的 Docker 容器中执行测试套件：

* **后端测试**：
  ```powershell
  # 在项目根目录下执行以运行所有 Java 单元测试
  docker run --rm -v "${PWD}:/workspace" -v "${env:USERPROFILE}\.m2:/root/.m2" -w /workspace maven:3.9-eclipse-temurin-17-alpine mvn clean test
  ```

* **前端测试**：
  ```powershell
  # 在项目根目录下执行以校验 TypeScript 类型并运行 Vitest 测试
  docker run --rm -v "${PWD}/whale-frontend:/app" -w /app node:18-alpine sh -c "npm install && npm run typecheck && npm test"
  ```


### CI/CD 流水线

本项目在根目录的 [.github/workflows/ci.yml](file:///.github/workflows/ci.yml) 中配置了 GitHub Actions 自动化工作流，在推送 (push) 或 PR 提交至 `main` 和 `develop` 分支时自动触发：
1. **Backend Build & Test**：配置 JDK 17 与 Maven 缓存，编译并运行所有的 JUnit 后端测试。
2. **Frontend Quality Gates**：配置 Node 18，进行 TypeScript 类型安全检查、执行 Vitest 单元测试，并打包生产环境静态资源。
3. **Docker Build Verification**：验证所有 Docker 镜像 (前端、Python AI 邮件解析服务、各个微服务) 的 Dockerfile 是否能成功编译。

---

## 分工参考

| 成员 | 负责模块 |
|------|---------|
| **成员 A** | whale-gateway, whale-auth, whale-container, whale-delivery, whale-detention, 数据库设计 |
| **Member B** | whale-customer, whale-notification, whale-ai-parser (Python), whale-frontend, Docker 编排 |

> 具体分工根据实际进度灵活调整，公共模块 (whale-common) 协作开发。

## 开发规范

- **代码风格**：遵循阿里巴巴 Java 开发手册规范
- **分支管理**：Git Flow (main / develop / feature-xxx / hotfix-xxx)
- **提交规范**：`feat:`, `fix:`, `docs:`, `refactor:`, `chore:` 前缀
- **API 规范**：RESTful 风格，统一响应体 `{ code, message, data }`
- **数据库规范**：表名 `t_` 前缀，字段下划线命名，逻辑删除字段 `is_deleted`

## 作者

| 姓名 | 角色 |
|------|------|
| **刘子箴 (Zizhen Liu / Lance)** | 仓库主 |
| **曹泽范 (Zefan Cao / Van)** | 协作开发 |

## License

MIT License
