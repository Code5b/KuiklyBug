### 小程序端运行结果

![img.png](Screenshot/MiniApp.png)

### Android端运行结果

![img_1.png](Screenshot/Android.png)

### 环境

- Android Studio 2023.1.1
- Android 13
- 微信开发者工具 2.01.2510260
- Kuikly ComposeDSL 2.13.0

### 组件问题

#### Text组件 使用AnnotatedString实现富文本效果，图片在Android端正常，在小程序端无法显示

#### Image组件 contentScale值为 FillWidth 和 FillHeight 时在Android端正常，在小程序端无法正常显示

#### pullToRefreshItem 组件在Android端正常，在小程序端无法实现下拉刷新

### 扩展原生View

1. 实现小程序端 button 组件实现 getPhoneNumber 功能没有问题，但是登录成功后关闭页面应用卡死，无法进行后续操作
2. 实现小程序端 button 组件实现分享功能可以正常分享，但是无法自定义分享内容，在 js 中实现
   onShareAppMessage 方法也无法自定义分享内容
