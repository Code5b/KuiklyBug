package com.example.kuiklydemo

import androidx.compose.runtime.Composable
import com.example.kuiklydemo.base.BasePager
import com.example.kuiklydemo.mini.MiniOpenTypeButton
import com.jiang.ding.miniprogram.button.OpenTypeAction
import com.tencent.kuikly.compose.foundation.layout.Column
import com.tencent.kuikly.compose.foundation.layout.fillMaxSize
import com.tencent.kuikly.compose.foundation.layout.fillMaxWidth
import com.tencent.kuikly.compose.foundation.layout.height
import com.tencent.kuikly.compose.foundation.layout.padding
import com.tencent.kuikly.compose.material3.Button
import com.tencent.kuikly.compose.material3.CenterAlignedTopAppBar
import com.tencent.kuikly.compose.material3.ExperimentalMaterial3Api
import com.tencent.kuikly.compose.material3.MaterialTheme
import com.tencent.kuikly.compose.material3.Scaffold
import com.tencent.kuikly.compose.material3.Text
import com.tencent.kuikly.compose.material3.TopAppBarDefaults
import com.tencent.kuikly.compose.setContent
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.module.RouterModule

@Page("login", supportInLocal = true)
internal class LoginPage : BasePager() {
    override fun willInit() {
        super.willInit()
        setContent {
            LoginImpl()
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun LoginImpl() {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("微信登录") },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors().copy(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Button(onClick = ::finish) {
                    Text("关闭")
                }
                Text("登录 示例")
                MiniOpenTypeButton(
                    text = "微信登录",
                    action = OpenTypeAction.GET_PHONE_NUMBER,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    onGetPhoneNumber = { result ->
                        println("获取手机号成功 ${result.data}")
                    }
                )
                Text("分享 示例，在小程序侧实现了 onShareAppMessage 方法没生效")
                MiniOpenTypeButton(
                    text = "分享",
                    action = OpenTypeAction.SHARE,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                )
            }
        }
    }

    private fun finish() {
        acquireModule<RouterModule>(RouterModule.MODULE_NAME).closePage()
    }
}