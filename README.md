# 项目介绍

参考 mybatis-plus-native-image-demo ，编写的适合于xbatis的 native image demo
> 该项目为 [xbatis-spring-boot-native-image](https://github.com/xbatis/xbatis-spring-boot-native-image) NativeImage 测试
> demo

## 配置环境编译

- 1.确保有 `maven` 并配置好环境变量 https://maven.apache.org/download.cgi
- 2.下载并配置好环境变量，`GRAALVM_HOME` https://www.graalvm.org/downloads/#
- 3.双击 `native-compile.sh` 或 `native-compile.cmd` 等待几分钟直到编译完成

### 编译可执行文件

> linux 下执行

```cmd
./target/xbatis-spring-boot-native-image-demo
```

> windows wsl 为例执行下面脚本

```cmd
sudo apt update
sudo apt install build-essential zlib1g-dev
```

```cmd
./target/xbatis-spring-boot-native-image-demo
```

- 建议 WSL 编译执行文件 build-wsl.sh
- 纯 WIN 下需要安装 `Visual Studio C++ Build Tools` 支持使用 `GCC` 编译 Native Image

## 特别鸣谢

mybatis-plus-native-image-demo: [mybatis-plus-native-image-demo](https://gitee.com/baomidou/mybatis-plus-native-image-demo)
