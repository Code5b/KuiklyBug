@file:OptIn(InternalResourceApi::class)

package com.example.kuiklydemo

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.example.kuiklydemo.base.BasePager
import com.tencent.kuikly.compose.foundation.Image
import com.tencent.kuikly.compose.foundation.background
import com.tencent.kuikly.compose.foundation.layout.Box
import com.tencent.kuikly.compose.foundation.layout.Column
import com.tencent.kuikly.compose.foundation.layout.fillMaxSize
import com.tencent.kuikly.compose.foundation.layout.height
import com.tencent.kuikly.compose.foundation.layout.padding
import com.tencent.kuikly.compose.foundation.layout.size
import com.tencent.kuikly.compose.foundation.layout.width
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.lazy.rememberLazyListState
import com.tencent.kuikly.compose.foundation.text.InlineTextContent
import com.tencent.kuikly.compose.foundation.text.appendInlineContent
import com.tencent.kuikly.compose.material3.Button
import com.tencent.kuikly.compose.material3.Text
import com.tencent.kuikly.compose.material3.pullToRefreshItem
import com.tencent.kuikly.compose.material3.rememberPullToRefreshState
import com.tencent.kuikly.compose.resources.DrawableResource
import com.tencent.kuikly.compose.resources.InternalResourceApi
import com.tencent.kuikly.compose.resources.painterResource
import com.tencent.kuikly.compose.setContent
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.layout.ContentScale
import com.tencent.kuikly.compose.ui.platform.LocalActivity
import com.tencent.kuikly.compose.ui.text.Placeholder
import com.tencent.kuikly.compose.ui.text.buildAnnotatedString
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.compose.ui.unit.sp
import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.attr.ImageUri
import com.tencent.kuikly.core.module.RouterModule
import com.tencent.kuikly.core.nvi.serialization.json.JSONObject
import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.utils.urlParams
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Page("router", supportInLocal = true)
internal class ComposeRoutePager : BasePager() {

    override fun willInit() {
        super.willInit()
        setContent {
            ComposeRouteImpl()
        }
    }

    @Composable
    fun ComposeRouteImpl() {
        val localPager = LocalActivity.current.getPager() as Pager
        val statusBarHeight = LocalActivity.current.pageData.statusBarHeight
        Column(
            modifier = Modifier.padding(top = (statusBarHeight + 15).dp).fillMaxSize()
                .background(Color.White)
        ) {
            Button(onClick = {
                jumpPage(localPager, "login")
            }) {
                Text("跳转小程序登录、分享功能页")
            }

            Text("AnnotatedString 示例")
            AnnotatedStringDemo()
            Text("图片示例")
            ImageDemo()
            Text("下拉刷新示例, 小程序端无法下拉刷新，Android 端可以正常下拉刷新")
            RefreshDemo()
        }
    }

    @Composable
    fun AnnotatedStringDemo() {
        val hot: DrawableResource by lazy(LazyThreadSafetyMode.NONE) {
            DrawableResource(ImageUri.pageAssets("hot.png").toUrl("common"))
        }
        val discounted: DrawableResource by lazy(LazyThreadSafetyMode.NONE) {
            DrawableResource(ImageUri.pageAssets("discounted.png").toUrl("common"))
        }
        val coupon: DrawableResource by lazy(LazyThreadSafetyMode.NONE) {
            DrawableResource(ImageUri.pageAssets("coupon.png").toUrl("common"))
        }
        val annotatedString = buildAnnotatedString {
            appendInlineContent("hot")
            appendInlineContent("discounted")
            appendInlineContent("coupon")
            append("这是一个热门、特惠、优惠券的组合的文案商品标题，热门、特惠、优惠券图片没有显示出来，在 Android 端没问题")
        }
        val inlineContent = mapOf(
            "hot" to InlineTextContent(Placeholder(width = 18.sp, height = 18.sp)) {
                Box(modifier = Modifier.size(18.dp), contentAlignment = Alignment.Center) {
                    Image(
                        painter = painterResource(hot),
                        modifier = Modifier.size(15.dp),
                        contentDescription = "热销",
                    )
                }
            },
            "discounted" to InlineTextContent(Placeholder(width = 33.sp, height = 18.sp)) {
                Box(
                    modifier = Modifier.width(33.dp).height(18.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(discounted),
                        modifier = Modifier.width(27.dp).height(15.dp),
                        contentDescription = "特惠",
                    )
                }
            },
            "coupon" to InlineTextContent(Placeholder(width = 18.sp, height = 18.sp)) {
                Box(modifier = Modifier.size(18.dp), contentAlignment = Alignment.Center) {
                    Image(
                        painter = painterResource(coupon),
                        modifier = Modifier.size(15.dp),
                        contentDescription = "优惠券"
                    )
                }
            }
        )
        Text(
            text = annotatedString,
            inlineContent = inlineContent,
            fontSize = 15.sp,
            lineHeight = 18.sp,
            color = Color.Black,
            fontWeight = FontWeight.Medium,
            maxLines = 2
        )
    }

    @Composable
    fun ImageDemo() {
        val image: DrawableResource by lazy(LazyThreadSafetyMode.NONE) {
            DrawableResource(ImageUri.pageAssets("map.png").toUrl("common"))
        }
        Text("FillWidth，宽度 100dp，高度自适应。小程序端无法显示，Android 端可以正常显示")
        Image(
            painter = painterResource(image),
            modifier = Modifier.width(100.dp),
            contentScale = ContentScale.FillWidth,
            contentDescription = "图片FillWidth示例"
        )
        Text("FillHeight，高度 100dp，高度自适应。小程序端无法显示，Android 端可以正常显示")
        Image(
            painter = painterResource(image),
            modifier = Modifier.width(100.dp),
            contentScale = ContentScale.FillHeight,
            contentDescription = "图片FillHeight示例"
        )
        Text("FillBounds，宽度 100dp，高度 100dp")
        Image(
            painter = painterResource(image),
            modifier = Modifier.width(100.dp).height(100.dp),
            contentScale = ContentScale.FillBounds,
            contentDescription = "图片FillBounds示例"
        )
    }

    @Composable
    fun RefreshDemo() {
        var isRefreshing by remember { mutableStateOf(false) }
        var itemCount by remember { mutableStateOf(20) }
        val pullToRefreshState = rememberPullToRefreshState(isRefreshing)
        val lazyListState = rememberLazyListState()
        val scope = rememberCoroutineScope()
        LazyColumn(
            modifier = Modifier.fillMaxSize(), state = lazyListState,
        ) {
            pullToRefreshItem(
                state = pullToRefreshState,
                onRefresh = {
                    scope.launch {
                        isRefreshing = true
                        delay(2000)
                        itemCount += 3
                        isRefreshing = false
                    }
                },
                scrollState = lazyListState
            )
            items(itemCount) {
                Text(text = "Item $it")
            }
        }
    }
}

fun jumpPage(pager: Pager, inputText: String) {
    val params = urlParams("pageName=$inputText")
    val pageData = JSONObject()
    params.forEach {
        pageData.put(it.key, it.value)
    }
    val pageName = pageData.optString("pageName")
    pager.acquireModule<RouterModule>(RouterModule.MODULE_NAME).openPage(pageName, pageData)
}