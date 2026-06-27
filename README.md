# 医疗预约挂号

一款基于 Android 原生开发的医疗预约挂号应用，提供用户注册登录、科室门诊预约、我的预约、门诊缴费记录、检查/检验报告查看以及后台用户管理等功能。项目内置本地 SQLite 数据库存储用户、预约和订单信息，适合作为 Android 课程设计、毕业设计或移动端医疗预约场景 Demo。

## 项目截图

| 登录页 | 注册页 |
| --- | --- |
| <img src="./ScreenShot_2026-06-27_211449_828.png" width="260" alt="登录页"> | <img src="./ScreenShot_2026-06-27_211500_424.png" width="260" alt="注册页"> |

| 首页 | 门诊预约 |
| --- | --- |
| <img src="./ScreenShot_2026-06-27_211517_487.png" width="260" alt="首页"> | <img src="./ScreenShot_2026-06-27_211524_296.png" width="260" alt="门诊预约"> |

| 我的预约 | 个人中心 |
| --- | --- |
| <img src="./ScreenShot_2026-06-27_211536_604.png" width="260" alt="我的预约"> | <img src="./ScreenShot_2026-06-27_211544_114.png" width="260" alt="个人中心"> |

## 功能介绍

- 用户注册与登录：支持普通用户注册、登录，并使用 SQLite 保存用户信息。
- 管理员登录：管理员可进入后台用户管理页面，查看用户列表并删除用户。
- 门诊预约：按科室分类展示门诊项目，支持内科、外科、妇产科、儿科、眼科、耳鼻咽喉科、口腔科、皮肤科、精神科等科室。
- 我的预约：展示当前用户的预约记录，支持查看预约详情、取消预约和生成待缴费记录。
- 门诊缴费记录：展示预约订单、门诊类型、费用和生成时间。
- 报告查看：提供检验报告和检查报告入口，用于展示医疗报告相关页面。
- 个人中心：展示当前就诊人信息，支持退出登录。

## 技术栈

- 开发语言：Java
- 开发平台：Android
- 构建工具：Gradle 6.4.1
- Android Gradle Plugin：4.0.2
- SDK 版本：`compileSdkVersion 30`，`minSdkVersion 22`，`targetSdkVersion 30`
- 数据存储：SQLite
- 主要依赖：AppCompat、ConstraintLayout、Design Support、Genius UI

## 目录结构

```text
.
├── app/                         # Android 应用模块
│   ├── src/main/java/           # Java 源码
│   ├── src/main/res/            # 布局、图片、样式等资源
│   └── build.gradle             # App 模块构建配置
├── gradle/wrapper/              # Gradle Wrapper 配置
├── app-release.apk              # 已生成的安装包
├── ScreenShot_*.png             # 项目截图
├── build.gradle                 # 根项目构建配置
├── settings.gradle              # Gradle 模块配置
├── gradlew
└── gradlew.bat
```

## 快速开始

### 环境要求

- Android Studio 4.x 或更高版本
- JDK 8
- Android SDK Platform 30
- Gradle Wrapper 会自动下载 Gradle 6.4.1

### 使用 Android Studio 运行

1. 使用 Android Studio 打开项目根目录。
2. 等待 Gradle Sync 完成。
3. 连接 Android 设备或启动模拟器。
4. 选择 `app` 运行配置，点击 Run 即可安装运行。

### 使用命令行构建

Windows：

```powershell
.\gradlew.bat assembleDebug
```

macOS / Linux：

```bash
./gradlew assembleDebug
```

构建完成后，Debug APK 通常位于：

```text
app/build/outputs/apk/debug/app-debug.apk
```

## 安装包

根目录已包含 Release 安装包：

```text
app-release.apk
```

可将该文件安装到 Android 设备或模拟器中体验应用。

## 账号说明

- 普通用户：在注册页自行注册后登录。
- 管理员账号：`admin`
- 管理员密码：`123456`

## 数据说明

应用启动后会在本地创建 SQLite 数据库 `user_msg.db3`，主要包含以下数据表：

- `user_msg`：用户账号、密码、身份证信息。
- `reservation`：普通门诊预约记录。
- `user_order`：门诊缴费/订单记录。
- `nucleic`：核酸预约相关信息。
- `vaccine`：疫苗预约相关信息。
- `HospitalCard_msg`：就诊卡信息。
- `BuildCard_msg`：建卡信息。

## 注意事项

- 本项目使用本地 SQLite 保存数据，卸载应用或清除应用数据后，本地注册信息和预约记录会被清空。
- 当前项目未接入真实医院接口、支付接口和云端数据库，主要用于学习和演示医疗预约挂号流程。
- 如 Gradle 依赖同步较慢，可检查网络环境或使用项目中已配置的国内 Maven 镜像源。
