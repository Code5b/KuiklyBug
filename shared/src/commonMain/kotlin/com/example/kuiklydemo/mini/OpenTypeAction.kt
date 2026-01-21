package com.jiang.ding.miniprogram.button

/**
 * OpenType 按钮动作类型枚举
 * 对应微信小程序原生 open-type 支持的功能
 */
enum class OpenTypeAction(val value: String) {
    /** 打开客服会话 */
    CONTACT("contact"),

    /** 通过前端获取新的一次性订阅消息下发机制使用的 code */
    LIVE_ACTIVITY("liveActivity"),

    /** 触发用户转发 */
    SHARE("share"),

    /** 手机号快速验证 */
    GET_PHONE_NUMBER("getPhoneNumber"),

    /** 手机号实时验证 */
    GET_REALTIME_PHONE_NUMBER("getRealtimePhoneNumber"),

    /** 获取用户信息 */
    GET_USER_INFO("getUserInfo"),

    /** 打开APP */
    LAUNCH_APP("launchApp"),

    /** 打开授权设置页 */
    OPEN_SETTING("openSetting"),

    /** 打开"意见反馈"页面 */
    FEEDBACK("feedback"),

    /** 获取用户头像 */
    CHOOSE_AVATAR("chooseAvatar"),

    /** 用户同意隐私协议按钮 */
    AGREE_PRIVACY_AUTHORIZATION("agreePrivacyAuthorization")
}