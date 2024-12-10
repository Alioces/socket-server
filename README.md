# 简单HTTP服务器

这是一个简单的HTTP服务器，它可以读取位于源程序根目录下的`static`文件夹中的各种文件。根据文件类型，服务器会决定是直接显示在浏览器上还是通知浏览器下载。

## 功能

- 读取`static`文件夹中的文件
- 根据文件类型决定响应行为
  - HTML文件：直接在浏览器上显示
  - 其他文件：通知浏览器下载

## 如何使用
1. **准备**：
   确保项目结构如下：
   ```
   /project
   ├── src
   │   └── org
   │       └── example
   │           └── HttpServer.java
   ├── static
   │   ├── error.html
   │   └── index.html
   └── README.md
   ```

2. **启动服务器主类**：
   
该项目的启动器位于 `HttpServer` 中的 `main()` 方法中,需要通过对齐传入 `file` 选项将其更改为 **文件HTTP服务器模式** 否则默认启动一个无法处理任何响应的 **HTTP服务端**

3. **尝试读写文件**

在服务器启动之后可以通过访问 http://localhost:8080 下的任何子域来,通知服务器按照实现逻辑文件展示或者处理
- 例如
http://localhost:8080/error.html 可以访问到与源程序同级的 `static/` 目录下的 `error.html` 并将其在浏览器上显示
- 如果是访问非 `html` 文件
http://localhost:8080/test.text 服务器会在 `static/` 目录下查找相关对应的 `test.text` 文件并将其通知给浏览器进行下载,如果找不到将会返回一个 `html` 页面来通知客户端,查找文件失败