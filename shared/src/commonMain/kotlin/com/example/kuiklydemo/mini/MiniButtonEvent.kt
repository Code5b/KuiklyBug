package com.example.kuiklydemo.mini

import com.tencent.kuikly.core.base.ComposeEvent
import com.tencent.kuikly.core.log.KLog
import com.tencent.kuikly.core.nvi.serialization.json.JSONObject
import kotlin.toString

internal class MiniButtonEvent : ComposeEvent() {
    companion object {
        const val BIND_PHONE_NUMBER_CALLBACK = "getPhoneNumberCallback"
    }

    /**
     * 监听 getPhoneNumber 事件
     */
    fun bindGetPhoneNumber(handler: (OpenTypeResult) -> Unit) {
        register(BIND_PHONE_NUMBER_CALLBACK) { params ->
            handler(fromGetPhoneNumber(params))
        }
    }

    /**
     * 监听 getUserInfo 事件
     */
    fun bindGetUserInfo(handler: (OpenTypeResult) -> Unit) {
        register("getuserinfo") { params ->
            handler(fromGetUserInfo(params))
        }
    }

    /**
     * 监听 contact 事件
     */
    fun bindContact(handler: (OpenTypeResult) -> Unit) {
        register("contact") { params ->
            handler(fromContact(params))
        }
    }

    /**
     * 监听 launchApp 事件
     */
    fun bindLaunchApp(handler: (OpenTypeResult) -> Unit) {
        register("launchapp") { params ->
            handler(fromLaunchApp(params))
        }
    }

    /**
     * 监听 openSetting 事件
     */
    fun bindOpenSetting(handler: (OpenTypeResult) -> Unit) {
        register("opensetting") { params ->
            handler(fromOpenSetting(params))
        }
    }

    /**
     * 监听 chooseAvatar 事件
     */
    fun bindChooseAvatar(handler: (OpenTypeResult) -> Unit) {
        register("chooseavatar") { params ->
            handler(fromChooseAvatar(params))
        }
    }

    /**
     * 监听 agreePrivacyAuthorization 事件
     */
    fun bindAgreePrivacyAuthorization(handler: (OpenTypeResult) -> Unit) {
        register("agreeprivacyauthorization") { params ->
            handler(fromAgreePrivacyAuthorization(params))
        }
    }

    /**
     * 扩展的 OpenTypeResult 类
     * errMsg 格式: getPhoneNumber:ok 或 getPhoneNumber:fail:cancel 用户点击取消授权
     */
    fun fromGetPhoneNumber(params: Any?): OpenTypeResult {
        return try {
            val obj = JSONObject(params.toString().ifEmpty { "{}" })
            KLog.e("getPhoneNumber", "params: ${params.toString()}")
            val errMsg = obj.optString("errMsg")
            val code = obj.optString("code")
            OpenTypeResult(
                success = errMsg.startsWith("getPhoneNumber:ok"),
                error = errMsg,
                data = code
            )
        } catch (e: Exception) {
            OpenTypeResult(success = false, error = "解析手机号获取结果失败: ${e.message}")
        }
    }

    fun fromGetUserInfo(params: Any?): OpenTypeResult {
        return try {
            val obj = params as? JSONObject ?: JSONObject()
            val errMsg = obj.optString("errMsg")
            val userInfo = obj.optString("userInfo")
            OpenTypeResult(
                success = errMsg.startsWith("getUserInfo:ok"),
                error = errMsg,
                data = userInfo
            )
        } catch (e: Exception) {
            OpenTypeResult(success = false, error = "解析用户信息获取结果失败: ${e.message}")
        }
    }

    fun fromContact(params: Any?): OpenTypeResult {
        return try {
            val obj = params as? JSONObject ?: JSONObject()
            val errMsg = obj.optString("errMsg")
            val contact = obj.optString("contact")
            OpenTypeResult(
                success = errMsg.startsWith("contact:ok"),
                error = errMsg,
                data = contact
            )
        } catch (e: Exception) {
            OpenTypeResult(success = false, error = "解析客服会话结果失败: ${e.message}")
        }
    }

    fun fromLaunchApp(params: Any?): OpenTypeResult {
        return try {
            val obj = params as? JSONObject ?: JSONObject()
            val errMsg = obj.optString("errMsg")
            val appInfo = obj.optString("appInfo")
            OpenTypeResult(
                success = errMsg.startsWith("launchApp:ok"),
                error = errMsg,
                data = appInfo
            )
        } catch (e: Exception) {
            OpenTypeResult(success = false, error = "解析打开APP结果失败: ${e.message}")
        }
    }

    fun fromOpenSetting(params: Any?): OpenTypeResult {
        return try {
            val obj = params as? JSONObject ?: JSONObject()
            val errMsg = obj.optString("errMsg")
            val authSetting = obj.optString("authSetting")
            OpenTypeResult(
                success = true,
                error = errMsg,
                data = authSetting
            )
        } catch (e: Exception) {
            OpenTypeResult(success = false, error = "解析打开设置结果失败: ${e.message}")
        }
    }

    fun fromChooseAvatar(params: Any?): OpenTypeResult {
        return try {
            val obj = params as? JSONObject ?: JSONObject()
            val errMsg = obj.optString("errMsg")
            val avatarUrl = obj.optString("avatarUrl")
            OpenTypeResult(
                success = errMsg.startsWith("chooseAvatar:ok"),
                error = errMsg,
                data = avatarUrl
            )
        } catch (e: Exception) {
            OpenTypeResult(success = false, error = "解析选择头像结果失败: ${e.message}")
        }
    }

    fun fromAgreePrivacyAuthorization(params: Any?): OpenTypeResult {
        return try {
            val obj = params as? JSONObject ?: JSONObject()
            val errMsg = obj.optString("errMsg")
            val contact = obj.optString("contact")
            OpenTypeResult(
                success = errMsg.startsWith("agreePrivacyAuthorization:ok"),
                error = errMsg,
                data = contact
            )
        } catch (e: Exception) {
            OpenTypeResult(success = false, error = "解析隐私授权结果失败: ${e.message}")
        }
    }
}