[English](<./106 - Container Management System (CMS) - Real-time container visibility, exception management, and operational workflow platform.md>) | **中文** | [README](./README_zh.md)

# 106 - 集装箱管理系统（CMS）- 实时集装箱可见性、异常管理与操作工作流平台

* [cite_start]**客户：** 主要联系人：Kye Phillips - 创新部负责人 [cite: 134]
* [cite_start]**次要联系人：** Kai Pham - 软件工程师 [cite: 134]
* [cite_start]**允许的团队数：** 4个团队 [cite: 134]

## [cite_start]项目背景与目标 [cite: 135]

[cite_start]Whale Logistics 管理着海量的海运集装箱，依赖准确的集装箱里程碑和状态可见性来规划提货/送货、避免滞期费（detention costs），并主动管理异常情况 [cite: 136][cite_start]。在内部，我们目前的集装箱管理流程与传统的 ERP 系统绑定，并且严重依赖手动电子邮件沟通 [cite: 137]。

* [cite_start]**目标：** 设计并构建一个现代集装箱管理系统的可用软件原型（Web 应用程序），该系统整合集装箱生命周期可见性，支持操作工作流，并为运输团队提供仪表盘和异常处理功能 [cite: 138]。
* [cite_start]这是一个软件/系统设计与开发项目 [cite: 139]。

## [cite_start]项目范围 [cite: 140]

[cite_start]本项目旨在从零开始设计并构建一个全新的端到端运输/集装箱工作流 [cite: 141][cite_start]。学生将设计并实现一个可用的软件原型，用一个涵盖从集装箱注册到交付、滞期费管理和退空箱确认的综合工作流，取代大部分手动的协调流程 。

[cite_start]该系统将包含两个相互关联的体验模块 [cite: 143]：
1. [cite_start]供内部运输协调员管理集装箱生命周期和异常的内部工作流系统 [cite: 144]
2. [cite_start]客户门户/应用程序体验（Web端即可），实现状态可见性和双向决策点（例如：选择首选交货日期）的自动化 [cite: 145]。

[cite_start]范围包括构建工作流阶段和自动化，包括 [cite: 146]：
* [cite_start]导入新注册的集装箱并创建集装箱记录 [cite: 147]
* [cite_start]自动生成并分发交货通知（外加门户可见性） [cite: 148]
* [cite_start]获取免堆期（free-day）数据并计算滞期费起算日期 [cite: 149]
* [cite_start]处理交货日期的协商循环（请求日期 -> 供应商回复 -> 如果需要，客户重新选择） [cite: 150]
* [cite_start]在暂定交货日期前两天的确认工作流 
* [cite_start]交货证明（POD）通知处理及延误通知 [cite: 152]
* [cite_start]“空箱可提”确认及提货工作流 [cite: 153]
* [cite_start]贯穿始终的异常处理和结构化通知 [cite: 154]。

## [cite_start]项目需求 [cite: 155]

[cite_start]学生将设计并构建一个支持以下功能需求的原型 [cite: 156]：

[cite_start]**A) 核心工作流引擎（端到端） [cite: 157]**
* [cite_start]反映未来流程（To-Be process）的集装箱记录生命周期状态（例如：新注册 -> 海上 -> 接近/在码头 -> 交货已安排/已确认 -> 在现场 -> 准备提取 -> 空箱已提取 -> 已退空箱） 。
* [cite_start]每个集装箱的工作流时间线，显示当前状态、下一个所需操作及相关支持说明/文件 [cite: 159]。

[cite_start]**B) 数据导入 + 记录创建 [cite: 160]**
* [cite_start]导入“新注册集装箱报告”并自动生成集装箱记录及相关通知 [cite: 161]。
* [cite_start]存储关键里程碑/事件，如卸货/码头可用及退空箱确认 [cite: 162]。
* [cite_start]收件人路由逻辑：通过在参考数据源（例如映射表）中查找客户代码来通知收件人 [cite: 163]。

[cite_start]**C) 客户沟通 + 门户体验 [cite: 164]**
* [cite_start]显示集装箱状态+通知并支持双向输入的客户门户/Web UI [cite: 165]：
    * [cite_start]客户可以选择首选交货日期（或选择“为我安排”） [cite: 165]。
    * [cite_start]如果供应商拒绝，客户会收到自动的“日期不可用”提示和重新选择的选项 [cite: 166]。
* [cite_start]能够捕获站点配置文件约束，例如开放时间/容量（以限制选择范围） [cite: 167]。

[cite_start]**D) 交货调度循环（供应商协商） [cite: 168]**
* [cite_start]向运输供应商请求交货日期并捕获响应的工作流步骤 [cite: 169]：
    * [cite_start]可能 -> 暂定（pencilled） [cite: 170]
    * [cite_start]不可能 -> 通知客户 + 建议备选方案 [cite: 171]
* [cite_start]提前两天：自动请求确认并更新确认状态 [cite: 172]。

[cite_start]**E) 滞期费 / 免堆期逻辑 [cite: 173]**
* [cite_start]能够存储源自合同逻辑（或后备规则）的免堆期数据，并生成滞期起算日期 [cite: 174]。
* [cite_start]向客户发送通知，解释可用窗口和滞期起算日期，并附有选择日期的行动号召（call-to-action） [cite: 175]。

[cite_start]**F) 自动化触点（原型级别） [cite: 176]**
* [cite_start]为以下功能提供存根（Stubbed）或模拟的自动化钩子 [cite: 177]：
    * [cite_start]自动邮件通知（发送 + 接收） [cite: 178]
    * [cite_start]用于确认消息的 AI 电子邮件解析（原型可接受：基于规则的解析或简单的分类器） [cite: 179]
    * [cite_start]RPA（机器人流程自动化）流程占位符（例如，超过 5 万美元的关税录入费用支付审批）——这可以作为“工作流模拟”来实现，而无需直接访问真实的财务系统 [cite: 179]。

[cite_start]**G) 审计能力 + 操作控制 [cite: 180]**
* [cite_start]基于角色的访问控制（内部 vs 客户） [cite: 181]
* [cite_start]关键工作流操作的审计日志（日期请求、确认、发送的通知、状态更改） [cite: 182]
* [cite_start]供协调员使用的导出/报表视图（集装箱列表、状态、滞期费风险、即将到来的交货） [cite: 183]。

## [cite_start]所需知识和技能 [cite: 184]

* [cite_start]全栈软件开发 [cite: 185]
* [cite_start]工作流/状态机设计（对生命周期转换和异常循环进行建模） [cite: 186]
* [cite_start]系统集成思维（从内部工作注册源等来源摄取事件；可接受模拟集成） [cite: 187]
* [cite_start]通知系统（电子邮件 + 门户通知模式） [cite: 188]
* [cite_start]操作工作流的 UX 设计（快速过滤、清晰的“下一步操作”、异常优先视图） [cite: 189]
* [cite_start]安全基础知识（访问控制、审计日志、操作数据的安全处理） [cite: 190]

## [cite_start]预期成果与交付物 [cite: 191]

[cite_start]学生将交付 [cite: 192]：
1. [cite_start]实现端到端 To-Be 工作流的可用软件原型（内部工作流工具 + 客户门户体验） [cite: 193]
2. [cite_start]包含设置说明和文档的源代码仓库 [cite: 194]
3. [cite_start]架构文档包（数据模型、工作流状态图、集成方法、通知设计） [cite: 195]
4. [cite_start]演示关键工作流旅程（包括“日期不可用”循环和滞期通知）的测试计划 + 样本数据集 [cite: 196]
5. [cite_start]用户指南，包括 [cite: 197]：
    * [cite_start]运输协调员工作流使用说明 [cite: 198]
    * [cite_start]客户门户使用说明（交货日期选择/“为我安排”选项） [cite: 199]
6. [cite_start]最终演示 + 交接，包括用于生产环境加固和下一阶段实施的按优先级排序的待办事项列表（backlog） 。

## [cite_start]与项目相关的学科 [cite: 201]

* [cite_start]软件开发；Web 应用程序开发；移动应用程序开发；人机交互 (HCI)；大数据分析与可视化；云计算 [cite: 202]

## [cite_start]提供的资源 [cite: 203]

* [cite_start]提议的系统工作流模型，作为系统蓝图和构成“完整工作流”验收标准的依据 [cite: 204]。
* [cite_start]来自内部运输协调员的详尽的“手动 As-Is 现状概述”，突出当前的流程、痛点以及需要重新设计的原因 [cite: 205]。
* [cite_start]脱敏的集装箱列表样本和通知模板示例，用于端到端测试工作流 [cite: 206]。
* [cite_start]每周/每两周与创新团队沟通，以澄清需求和迭代，符合 Capstone 参与模式 [cite: 207]。
* [cite_start]核心工作流运行后的“扩展增强功能”待办列表（例如，高级异常处理、更丰富的审计跟踪、改进的通知解析） [cite: 208]。