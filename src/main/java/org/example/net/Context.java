package org.example.net;


import java.util.HashMap;
import java.util.Map;

/**
 * 包含运行时需要的各种环境量
 */
public class Context {
    // 存储环境量
    private Map<String,Object> objectMap = new HashMap<>();

    // 构造函数
    public Context() {
    }

    // 添加环境量
    public Context addParam(String key,Object value){
        // 将key和value存入Map中
        objectMap.put(key,  value);
        // 返回当前对象
        return this;
    }

    // 获取环境量
    public Object getParam(String key){
        // 根据key获取对应的value
        return objectMap.get(key);
    }
}