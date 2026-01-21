#!/bin/bash

# 清理 miniApp 的 dist 目录
rm -rf miniApp/dist/assets/
rm -rf miniApp/dist/business/
rm -rf miniApp/dist/lib/

# 启动 npm 服务
npm run serve &
NPM_SERVE_PID=$!

./gradlew clean

# 构建 shared 项目的 Debug 版本
./gradlew :shared:packLocalJsBundleDebug

# 构建 miniApp 项目并运行 miniApp 服务器的 Debug 版本
./gradlew :miniApp:jsMiniAppDevelopmentWebpack &
MINIAPP_SERVER_PID=$!

# 将业务资源复制到 miniApp 目录
./gradlew :miniApp:copyAssets

# 等待后台进程完成（可选，取决于期望行为）
wait $NPM_SERVE_PID
wait $MINIAPP_SERVER_PID

echo "开发服务器已启动且资源已复制完成。"