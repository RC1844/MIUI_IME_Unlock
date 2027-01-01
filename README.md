# MIUI IME Unlock

[![Build](https://github.com/VastCoreOS3/MIUI_IME_Unlock/actions/workflows/build.yml/badge.svg)](https://github.com/VastCoreOS3/MIUI_IME_Unlock/actions/workflows/build.yml)

解锁 MIUI 全面屏优化限制

## 测试环境

LSPosed v1.2.2(API 93.0)

MUI 12.5

Android 11(R,API 30)

## 使用方法

Xposed API Version >= 93

本模块**仅支持超级小爱输入法**（`com.xiaomi.type`），不再为讯飞/搜狗/百度/Google 等输入法提供解锁。

在作用域勾选 `com.xiaomi.type` 即可；`android`（系统输入法服务）与 `com.miui.phrase`（常用语/剪贴板校验）这两项用于修复切换输入法列表和剪贴板访问，建议一并勾选。

## 构建

推送或手动触发 GitHub Actions 即会自动构建，产物在 workflow 的 Artifacts 中；推送 `v*` 标签时会自动附到 Release。

本地构建：

```
./gradlew assembleDebug
./gradlew assembleRelease
```

release 包只有在仓库 Secrets 里配置了 `KEYSTORE_BASE64`、`KEYSTORE_PASSWORD`、`KEY_ALIAS`、`KEY_PASSWORD` 时才会签名，否则为未签名包（不可直接安装）。

## 下载

[app-release.apk](../../release)

## 特别说明

1. 全面屏优化与百度输入法官方版存在兼容问题，这不属于本模块 BUG。
2. 因为本人在用的是 MIUI12.5、Android11，所以对于其他版本的 MIUI 适配并不完整，存在不可用的可能性。
3. ~~托盘按钮设置为小爱语音输入时，按钮失效不可用，目前未发现原因，但通过长按选择启动小爱似乎没有问题。~~
4. 本模块已收窄为仅支持超级小爱输入法（`com.xiaomi.type`），其他输入法已被显式排除。
5. 使用了小白条沉浸模块的系统，可能在部分输入法上无法使用全面屏优化(郑重声明：这事关我屁事)

## 更新日志

v1.21

    仅支持超级小爱输入法（com.xiaomi.type），其他输入法一律跳过不再 hook
    作用域精简为 android / com.miui.phrase / com.xiaomi.type
    删除已无意义的 miuiImeList、systemImeList 与 isXiaoAiEnable 替换逻辑

v1.20

    支持超级小爱输入法（com.xiaomi.type）
    超级小爱输入法虽然属于小米自家输入法，但不在系统硬编码的三家定制输入法白名单内，现已改为按需要解锁的输入法处理
    超级小爱输入法自带小爱入口，不再对其替换 isXiaoAiEnable
    加入 GitHub Actions 构建（debug/release，release 支持 secrets 签名与标签发布）

v1.09

    无实质更新
    加了个try

v1.08

    删除一个hook函数，解决重复hook
    整理代码

v1.07

    增加检查prop ro.miui.support_miui_ime_bottom
    底部按钮改为反色按钮
    尝试在安卓9使用与安卓10相同的hook方法

v1.06

    更换检查MIUI版本为检查Android版本
    删除旧方法依赖的代码

v1.05

    感谢 @ketal178 帮忙删除无用的代码
    删除一些非必要的Hook
    删除一些过时的代码
    尝试修复小爱语音输入按钮失效问题

v1.04

    对 MIUI12 改回使用旧的hook点

v1.03

    加入对 MIUI 版本的检查
    修复 MIUI12 输入法切换菜单不全的问题
    现在仅对 MIUI12、MIUI12.5 生效

v1.02

    优化执行逻辑
    部分hook方法不会对定制版进行hook
    增加对底视图颜色的修改，颜色完全由输入法控制
