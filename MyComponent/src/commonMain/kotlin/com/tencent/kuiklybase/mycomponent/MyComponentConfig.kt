package com.tencent.kuiklybase.mycomponent

/**
 * MyComponent 配置类
 *
 * 支持 DSL 分组 + 平铺兼容两种写法：
 * ```kotlin
 * MyComponentView(dataList = { items }) {
 *     // 平铺写法
 *     title = "标题"
 *     primaryColor = 0xFF6C5CE7
 *
 *     // 分组写法
 *     theme { primaryColor = 0xFF6C5CE7 }
 * }
 * ```
 *
 * TODO: 根据你的组件需求修改此文件
 */
class MyComponentConfig {
    // ===== 基础属性 =====
    var title: String = "MyComponent"
    var showHeader: Boolean = true

    // ===== 事件回调 =====
    var onItemClick: ((MyComponentData) -> Unit)? = null

    // ===== DSL 分组 =====
    internal val themeOptions = MyComponentThemeOptions()

    fun theme(block: MyComponentThemeOptions.() -> Unit) {
        themeOptions.block()
    }

    // ===== 向后兼容代理属性 =====
    var primaryColor: Long
        get() = themeOptions.primaryColor
        set(value) { themeOptions.primaryColor = value }
}

/**
 * 主题配置
 */
class MyComponentThemeOptions {
    var primaryColor: Long = 0xFF4F8FFF
    var backgroundColor: Long = 0xFFF0F2F5
    var textColor: Long = 0xFF333333
}
