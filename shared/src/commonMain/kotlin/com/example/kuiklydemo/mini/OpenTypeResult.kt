package com.example.kuiklydemo.mini


/**
 * OpenType 操作结果数据类
 */
data class OpenTypeResult(
    val success: Boolean = false,
    val error: String? = null,
    val data: String? = null
)