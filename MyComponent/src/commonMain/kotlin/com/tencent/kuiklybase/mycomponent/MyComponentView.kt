package com.tencent.kuiklybase.mycomponent

import com.tencent.kuikly.core.base.*
import com.tencent.kuikly.core.views.View
import com.tencent.kuikly.core.views.Text

/**
 * MyComponent 入口组件
 *
 * 使用方式：
 * ```kotlin
 * MyComponentView(dataList = { ctx.items }) {
 *     title = "示例"
 * }
 * ```
 *
 * TODO: 根据你的组件需求修改此文件
 */
fun ViewContainer<*, *>.MyComponentView(
    dataList: () -> List<MyComponentData>,
    config: MyComponentConfig.() -> Unit = {}
) {
    val cfg = MyComponentConfig().apply(config)

    View {
        attr {
            flex(1f)
            backgroundColor(Color(cfg.themeOptions.backgroundColor))
        }

        // 标题区域
        if (cfg.showHeader) {
            Text {
                attr {
                    text(cfg.title)
                    fontSize(18f)
                    fontWeightBold()
                    color(Color(cfg.themeOptions.primaryColor))
                    margin(16f)
                }
            }
        }

        // TODO: 在此添加你的组件渲染逻辑
        Text {
            attr {
                text("MyComponent 骨架代码 — 请替换为你的组件实现")
                fontSize(14f)
                color(Color(0xFF999999))
                margin(16f)
            }
        }
    }
}
