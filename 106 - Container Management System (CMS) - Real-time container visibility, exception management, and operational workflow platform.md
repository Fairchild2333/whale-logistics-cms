**English** | [中文](<./106 - Container Management System (CMS) - Real-time container visibility, exception management, and operational workflow platform _zh.md>) | [README](./README.md)

# [cite_start]106 - Container Management System (CMS) - Real-time container visibility, exception management, and operational workflow platform [cite: 133]

* [cite_start]**Client:** Primary Contact: Kye Phillips - Head of Innovation [cite: 134]
* [cite_start]**Secondary Contact:** Kai Pham - Software Engineer [cite: 134]
* [cite_start]**Allowed groups:** 4 groups [cite: 134]

## [cite_start]Project background & goals [cite: 135]

[cite_start]Whale Logistics manages a high volume of sea freight containers and relies on accurate container milestone and status visibility to plan delivery/collection, avoid detention costs, and proactively manage exceptions. [cite: 136] [cite_start]Internally, our current container management process is tied to our legacy ERP system and is heavily reliant on manual email communications. [cite: 137]

* [cite_start]**Goal:** design and build a working software prototype (web application) for a modern Container Management System that consolidates container lifecycle visibility, supports operational workflows, and provides dashboards and exception handling for transport teams. [cite: 138]
* [cite_start]This is a software/system design & development project. [cite: 139]

## [cite_start]Project scope [cite: 140]

[cite_start]This project is about designing and building a complete new end-to-end transport/container workflow from the ground up. [cite: 141] [cite_start]Students will design and implement a working software prototype that replaces a largely manual coordination process with an integrated workflow spanning container registration through delivery, detention management, and dehire confirmation. [cite: 142]

[cite_start]The system will include two connected experiences: [cite: 143]
1.  [cite_start]an internal workflow system used by transport coordinators to manage container lifecycle and exceptions. [cite: 144]
2.  [cite_start]a customer portal / app experience (web is acceptable) that automates status visibility and two-way decision points (e.g. preferred delivery date selection). [cite: 145]

[cite_start]Scope includes building the workflow stages and automations, including: [cite: 146]
* [cite_start]ingestion of newly registered containers and creation of container records [cite: 147]
* [cite_start]automated generation and distribution of delivery notifications (plus portal visibility) [cite: 148]
* [cite_start]sourcing free-day data and calculating detention start dates [cite: 149]
* [cite_start]handling delivery date negotiation loops (request date -> provider response -> customer re-select if needed) [cite: 150]
* [cite_start]confirmation workflow two days prior to pencilled delivery date [cite: 151]
* [cite_start]POD notification handling and delay notifications [cite: 152]
* [cite_start]"empty ready for collection" confirmation and collection workflow [cite: 153]
* [cite_start]exception handling and structured notifications throughout. [cite: 154]

## [cite_start]Project requirements [cite: 155]

[cite_start]Students will design and build a prototype that supports the following functional requirements: [cite: 156]

[cite_start]**A) Core workflow engine (end-to-end)** [cite: 157]
* [cite_start]Container record lifecycle states that reflect the To-Be process (e.g. newly registered -> on water -> near/at wharf -> delivery scheduled/confirmed -> at site -> ready for collection -> empty collected -> dehired). [cite: 158]
* [cite_start]A workflow timeline per container showing current state, next required action, and supporting notes/documents. [cite: 159]

[cite_start]**B) Data ingestion + record creation** [cite: 160]
* [cite_start]Import a "report of newly registered containers" and automatically generate container records and associated notifications. [cite: 161]
* [cite_start]Store key milestones/events such as discharge/available wharf and dehire confirmations. [cite: 162]
* [cite_start]Recipient routing logic: notify recipients by looking up customer code in a reference source (e.g., mapping table). [cite: 163]

[cite_start]**C) Customer communication + portal experience** [cite: 164]
* [cite_start]Customer portal/web UI that shows container status + notifications and supports two-way inputs: [cite: 165]
    * [cite_start]customers can select preferred delivery date (or choose "schedule for me"). [cite: 165]
    * [cite_start]customers receive automated "date unavailable" prompts and re-select options if provider declines. [cite: 166]
* [cite_start]Ability to capture site profile constraints such as opening hours/capacity (to limit the selection range). [cite: 167]

[cite_start]**D) Delivery scheduling loop (provider negotiation)** [cite: 168]
* [cite_start]Workflow step to request delivery date to transport provider and capture response: [cite: 169]
    * [cite_start]Possible -> pencilled [cite: 170]
    * [cite_start]Not possible -> notify customer + propose alternate selection [cite: 171]
* [cite_start]Two days prior: automated confirmation request and confirmation status update. [cite: 172]

[cite_start]**E) Detention / free day logic** [cite: 173]
* [cite_start]Ability to store free days sourced from contract logic (or fallback rules) and generate detention start dates. [cite: 174]
* [cite_start]Customer notification that explains the availability window and detention start date, with a call-to-action to select a date. [cite: 175]

[cite_start]**F) Automation touchpoints (prototype level)** [cite: 176]
* [cite_start]Stubbed or simulated automation hooks for: [cite: 177]
    * [cite_start]automated email notifications (send + receive) [cite: 178]
    * [cite_start]AI email parsing for confirmation messages (prototype acceptable: rules-based parsing or simple classifier) [cite: 179]
    * [cite_start]RPA flow placeholders (e.g., duty entry charge payment approvals + thresholds such as >$50k) - this can be implemented as a "workflow simulation" rather than direct access to live finance systems. [cite: 179]

[cite_start]**G) Auditability + operational control** [cite: 180]
* [cite_start]Role-based access (internal vs customer) [cite: 181]
* [cite_start]Audit log of key workflow actions (date requests, confirmations, notifications sent, status changes) [cite: 182]
* [cite_start]Export/report view for coordinators (container list, status, detention risk, upcoming deliveries). [cite: 183]

## [cite_start]Required knowledge and skills [cite: 184]

* [cite_start]Full-stack software development [cite: 185]
* [cite_start]Workflow/state machine design (modelling lifecycle transitions and exception loops) [cite: 186]
* [cite_start]Systems integration thinking (event ingestion from sources like internal job registration feeds; mocked integrations acceptable) [cite: 187]
* [cite_start]Notification systems (email + portal notification patterns) [cite: 188]
* [cite_start]UX for operational workflows (fast filtering, clear "next action", exception-first views) [cite: 189]
* [cite_start]Security basics (access control, audit log, safe handling of operational data) [cite: 190]

## [cite_start]Expected outcomes and deliverables [cite: 191]

[cite_start]Students will deliver: [cite: 192]
1.  [cite_start]Working software prototype implementing the end-to-end To-Be workflow (internal workflow tool + customer portal experience) [cite: 193]
2.  [cite_start]Source code repository with setup instructions and documentation [cite: 194]
3.  [cite_start]Architecture pack (data model, workflow state diagram, integration approach, notification design) [cite: 195]
4.  [cite_start]Test plan + sample dataset demonstrating key workflow journeys, including "date unavailable" loops and detention notifications [cite: 196]
5.  [cite_start]User guide for: [cite: 197]
    * [cite_start]Transport Coordinator workflow use [cite: 198]
    * [cite_start]Customer portal use (delivery date selection/schedule-for-me option) [cite: 199]
6.  [cite_start]Final demo + handover including a prioritised backlog for production hardening and next-stage implementation. [cite: 200]

## [cite_start]Disciplines related to the project [cite: 201]

* Software Development; Web Application Development; Mobile Application Development; Human Computer Interaction (HCI); Big data Analytics and Visualization; [cite_start]Cloud Computing [cite: 202]

## [cite_start]Resources provided [cite: 203]

* [cite_start]The prosed system workflow model as the system blueprint and acceptance basis for what "complete workflow" means. [cite: 204]
* [cite_start]A comprehensive "manual As-Is overview" from internal transport coordinators highlighting current processes, their pain points and why the redesign is required [cite: 205]
* [cite_start]Sample de-identified container lists and example notification templates to test the workflow end-to-end. [cite: 206]
* [cite_start]Weekly/Fortnightly access to the Innovation Team for requirement clarification and iteration, matching the capstone engagement model. [cite: 207]
* [cite_start]A backlog of "stretch enhancements" once the core workflow is working (e.g., advanced exception handling, richer audit trails, improved notification parsing). [cite: 208]