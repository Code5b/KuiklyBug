package dom

import com.tencent.kuikly.core.render.web.runtime.miniapp.dom.MiniElement
import com.tencent.kuikly.core.render.web.runtime.miniapp.dom.MiniElementUtil
import kotlin.collections.joinToString

class MiniButtonViewElement(
    nodeName: String = NODE_NAME,
    nodeType: Int = MiniElementUtil.ELEMENT_NODE
) : MiniElement(nodeName, nodeType) {

    companion object {
        const val NODE_NAME = "button" // 小程序原生标签名
        val componentsAlias = js(
            """
                {
                _num: '75',
                text: 'p0',
                class: 'p1',
                style: 'p2',
                disabled: 'p3',
                openType: 'p4'
                }
            """
        )
    }
    var text: String = ""
        set(value) {
            field = value
            setAttribute("text", value)
        }

    var className: String = ""
        set(value) {
            field = value
            console.error("设置按钮类名: $className")
            setAttribute("class", value)
        }
    var customStyle: String = ""
        set(value) {
            field = value
            console.error("设置按钮样式: $value")
            setAttribute("style", value)
        }

    var disabled: Boolean = false
        set(value) {
            field = value
            setAttribute("disabled", value)
        }
    var openType: String = ""
        set(value) {
            field = value
            setAttribute("open-type", value) // 对应小程序 open-type 属性
        }
}