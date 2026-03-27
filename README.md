# Kuikly 组件开发模板工程

基于 Kuikly 跨端框架的 KMP 组件库开发模板。包含完整的四端宿主应用（Android / iOS / 鸿蒙 / H5），可直接用于组件开发和 Demo 测试。

## 快速开始

### 1. 克隆模板工程

```bash
git clone https://github.com/yukiykchen/KuiklyComponentTemplete.git MyComponentName
cd MyComponentName
```

### 2. 配置 `gradle.properties`

修改以下发布配置项为你的组件信息：

```properties
MODULE_NAME=MyComponent         # 组件模块名（与 settings.gradle.kts 中 include 的名称一致）
MAVEN_VERSION=1.0.0             # 发布版本号
GROUP_ID=com.tencent.kuiklybase # 组件 Group ID
```

### 3. 创建组件模块

在项目根目录下创建你的组件模块目录（例如 `MyComponent/`），并配置 `build.gradle.kts`。

> 组件库模块**不需要** KSP 和 Kuikly 插件，只依赖 `core` 和 `core-annotations`。

### 4. 在 `settings.gradle.kts` 中注册模块

```kotlin
include(":MyComponent")
```

### 5. 开发 & 测试

在 `shared/` 模块中编写 Demo 页面，引用你的组件库模块：

```kotlin
// shared/build.gradle.kts
implementation(project(":MyComponent"))
```

### 6. 发布到 Maven

```bash
chmod +x publish-maven.sh
./publish-maven.sh
```

## 项目结构

```
MyApplication/
├── shared/                     # Demo 共享模块（KSP + Kuikly 插件）
│   ├── src/commonMain/         # KMP Demo 代码
│   └── build.gradle.kts
├── androidApp/                 # Android 宿主应用
├── iosApp/                     # iOS 宿主应用（CocoaPods）
├── ohosApp/                    # 鸿蒙宿主应用
├── buildSrc/                   # 版本常量管理
│   └── src/main/java/KotlinBuildVar.kt
├── static_server/              # 本地 H5 调试服务器
├── build.gradle.kts            # 根项目构建
├── build.ohos.gradle.kts       # 鸿蒙根项目构建
├── settings.gradle.kts         # 模块设置
├── settings.ohos.gradle.kts    # 鸿蒙模块设置
├── gradle.properties           # 发布配置（MODULE_NAME、MAVEN_VERSION 等）
├── publish-maven.sh            # Maven 发布脚本（模板化，零硬编码）
└── README.md
```

## 技术栈

- **Kuikly** 2.7.0 - 跨端 UI 框架
- **Kotlin** 2.1.21 - 标准平台
- **Kotlin** 2.0.21-KBA-010 - 鸿蒙平台
- **KSP** 2.1.21-2.0.1 - Kotlin Symbol Processing

## 发布脚本用法

发布脚本从 `gradle.properties` 自动读取所有配置，支持命令行参数覆盖。

```bash
# 默认发布（读取 gradle.properties 配置）
./publish-maven.sh

# 指定版本号
./publish-maven.sh -v 1.0.1

# 发布 SNAPSHOT
./publish-maven.sh -s true

# 发布到本地 Maven 仓库
./publish-maven.sh -l true

# 查看帮助
./publish-maven.sh -h
```

## 版本号规则

```
发布坐标: {GROUP_ID}:{MODULE_NAME}:{MAVEN_VERSION}-{kotlinVersion}
示例:     com.tencent.kuiklybase:MyComponent:1.0.0-2.0.21
SNAPSHOT: com.tencent.kuiklybase:MyComponent:1.0.0-2.0.21-SNAPSHOT
鸿蒙:     com.tencent.kuiklybase:MyComponent:1.0.0-2.0.21-KBA-010
```

## Maven 仓库

```kotlin
maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
```

## License

MIT
