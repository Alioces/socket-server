package org.example.net.socket.tcp.httpServer.request;


public class RequestInfo {
    // 请求行
    private StringBuilder requestLine;
    // 请求体
    private StringBuilder requestBody;


    // 构造函数
    public RequestInfo() {
        this.requestLine = new StringBuilder();
        this.requestBody = new StringBuilder();
    }

    /**
     * 获取请求行
     * @return requestLine
     */
    public String getRequestLine() {
        return this.requestLine.toString();
    }

    /**
     * 添加下一行请求行
     * @param nextLine 请求行
     */
    public void addRequestLine(String nextLine) {
        this.requestLine.append(nextLine).append("\r\n");
    }

    /**
     * 获取请求体
     * @return requestBody
     */
    public String getRequestBody() {
        return this.requestBody.toString();
    }

    /**
     * 添加请求体消息
     * @param nextLine
     */
    public void addRequestBody(String nextLine) {
        this.requestBody.append(nextLine).append("\r\n");
    }

    /**
     * 获取完整的请求
     */
    public String getRequest(){
        return getRequestLine() + getRequestBody();
    }


    public String toString() {
        return "RequestInfo{requestLine = " + requestLine.toString() + ", requestBody = " + requestBody.toString() + "}";
    }
}
