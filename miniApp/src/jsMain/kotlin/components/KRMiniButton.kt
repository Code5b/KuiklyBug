package components

import com.tencent.kuikly.core.render.web.export.IKuiklyRenderViewExport
import com.tencent.kuikly.core.render.web.ktx.KuiklyRenderCallback
import com.tencent.kuikly.core.render.web.runtime.miniapp.MiniGlobal
import com.tencent.kuikly.core.render.web.runtime.miniapp.core.NativeApi
import com.tencent.kuikly.core.render.web.runtime.miniapp.page.MiniPage
import dom.MiniButtonViewElement
import org.w3c.dom.Element
import kotlin.js.unsafeCast

class KRMiniButton : IKuiklyRenderViewExport {
    companion object {
        const val TEXT = "text"
        const val CLASS = "className"
        const val STYLE = "customStyle"
        const val DISABLED = "disabled"
        const val OPEN_TYPE = "openType"
        const val VIEW_NAME = "KRMiniButton"
        const val GET_PHONE_NUMBER_CALLBACK = "getPhoneNumberCallback"
    }
    private val element = MiniButtonViewElement()
    override val ele: Element
        get() = element.unsafeCast<Element>()


    private var getPhoneNumberCallback: KuiklyRenderCallback? = null

    init {
        element.addEventListener("getphonenumber", {
            getPhoneNumberCallback?.invoke(JSON.stringify(it.detail))
        })
    }

    override fun setProp(propKey: String, propValue: Any): Boolean {
        return when (propKey) {
            TEXT -> {
                element.text = propValue.unsafeCast<String>()
                true
            }

            CLASS -> {
                element.className = propValue.unsafeCast<String>()
                true
            }

            STYLE -> {
                element.customStyle = propValue.unsafeCast<String>()
                true
            }

            DISABLED -> {
                element.disabled = propValue.unsafeCast<Boolean>()
                true
            }

            OPEN_TYPE -> {
                element.openType = propValue.unsafeCast<String>()
                true
            }

            GET_PHONE_NUMBER_CALLBACK -> {
                getPhoneNumberCallback = propValue.unsafeCast<KuiklyRenderCallback>()
                true
            }

            else -> super.setProp(propKey, propValue)
        }
    }
}