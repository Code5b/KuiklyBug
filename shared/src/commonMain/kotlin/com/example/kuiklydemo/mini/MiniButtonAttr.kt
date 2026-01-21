package com.example.kuiklydemo.mini

import com.tencent.kuikly.core.base.ComposeAttr

internal class MiniButtonAttr : ComposeAttr() {
    /**
     * 设置按钮文本
     */
    fun text(text: String): MiniButtonAttr {
        "text" with text
        return this
    }

    fun className(className: String): MiniButtonAttr {
        "className" with className
        return this
    }

    fun customStyle(style: String): MiniButtonAttr {
        "customStyle" with style
        return this
    }

    /**
     * 设置是否禁用
     */
    fun disabled(disabled: Boolean): MiniButtonAttr {
        "disabled" with disabled
        return this
    }

    /**
     * 设置open-type（contact/phoneNumber/email）
     */
    fun openType(openType: String): MiniButtonAttr {
        "openType" with openType
        return this
    }

    /**
     * 设置form-type（submit/reset）
     */
    fun formType(formType: String): MiniButtonAttr {
        "formType" with formType
        return this
    }
}