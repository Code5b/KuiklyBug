package com.example.kuiklydemo.mini

import androidx.compose.runtime.Composable
import com.jiang.ding.miniprogram.button.OpenTypeAction
import com.tencent.kuikly.compose.extension.MakeKuiklyComposeNode
import com.tencent.kuikly.compose.foundation.layout.Box
import com.tencent.kuikly.compose.foundation.layout.fillMaxWidth
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.core.base.DeclarativeBaseView
import com.tencent.kuikly.core.base.ViewContainer


internal class MiniButton : DeclarativeBaseView<MiniButtonAttr, MiniButtonEvent>() {
    override fun createAttr(): MiniButtonAttr {
        return MiniButtonAttr()
    }

    override fun createEvent(): MiniButtonEvent {
        return MiniButtonEvent()
    }

    override fun viewName(): String {
        return "KRMiniButton"
    }
}

internal fun ViewContainer<*, *>.MiniButton(init: MiniButton.() -> Unit) {
    addChild(MiniButton(), init)
}

@Composable
fun MiniOpenTypeButton(
    text: String, action: OpenTypeAction, className: String = "quick-button", modifier: Modifier = Modifier, onGetPhoneNumber: (OpenTypeResult) -> Unit = {}
) {
    Box(modifier = modifier) {
        MakeKuiklyComposeNode(
            factory = {
                MiniButton()
            },
            modifier = Modifier.fillMaxWidth(),
            viewInit = {
                getViewAttr().run {
                    text(text)
                    className(className)
                    customStyle("color: #ffffff; background: #ff6700;")
                    disabled(false)
                    openType(action.value)
                }
                getViewEvent().run {
                    bindGetPhoneNumber(onGetPhoneNumber)
                }
            },
            viewUpdate = {
//            it.getViewAttr().run {
//                disabled(true)
//            }
            }
        )
    }
}