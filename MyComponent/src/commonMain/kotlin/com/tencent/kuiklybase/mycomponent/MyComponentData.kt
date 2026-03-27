package com.tencent.kuiklybase.mycomponent

/**
 * MyComponent 数据模型
 *
 * TODO: 根据你的组件需求修改此文件
 */
data class MyComponentData(
    val id: String,
    val content: String,
    val type: MyComponentType = MyComponentType.DEFAULT,
    val timestamp: Long = 0L,
    val extra: Map<String, String> = emptyMap()
)

/**
 * 数据类型枚举
 */
enum class MyComponentType {
    DEFAULT,
    CUSTOM
}

/**
 * 工具类 — 工厂方法
 */
object MyComponentHelper {
    private var counter = 0

    fun generateId(): String = "mc_${++counter}_${kotlin.system.getTimeMillis()}"

    fun createDefault(content: String): MyComponentData {
        return MyComponentData(id = generateId(), content = content)
    }
}
