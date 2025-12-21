package org.example.net.socket.tcp.client.jsonServer;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import org.example.net.socket.SocketClient;
import org.example.net.socket.request.RequestInfo;

import java.util.HashMap;
import java.util.Map;

public class JsonClient implements SocketClient {
    private Map<String,Integer> deiceMap = new HashMap<>();

    public JsonClient(){
        deiceMap.put("0001",1);
        deiceMap.put("000F",1);
        deiceMap.put("0002",1);
        deiceMap.put("0003",1);
        deiceMap.put("0004",1);
        deiceMap.put("0005",1);
        deiceMap.put("0006",1);
        deiceMap.put("0007",1);
        deiceMap.put("0008",1);
        deiceMap.put("0009",1);
        deiceMap.put("000A",1);
        deiceMap.put("0010",1);
        deiceMap.put("000B",1);
        deiceMap.put("000C",1);
        deiceMap.put("000D",1);
        deiceMap.put("000E",1);
    }
    /**
     * 获取响应信息的方法
     * @param request 文本响应
     * @return 返回一个字符串类型的响应信息
     */
    @Override
    public String getResponse(RequestInfo request) {
        System.out.println(request.toString());
        JSONObject jsonObject = JSON.parseObject(request.getRequestBody());
        switch (jsonObject.get("type").toString()){
            case "login" ->{
                int code = 400;
                String msg = "登录失败";
                if (
                        jsonObject.get("username").toString().equals("user01") &&
                        jsonObject.get("username").toString().equals("user01")
                ){
                    code = 200;
                    msg = "登录成功";
                }
                return "{\n" +
                        " \"type\":\"login\",\n" +
                        " \"code\":" + code +
                        " \"msg\":\""+ msg + "\"\n" +
                        " }";
            }
            case "getDeviceInfo" ->{
                return getDeviceInfo();
            }
            case "control" ->{
                String key = jsonObject.get("deviceId").toString();
                Integer data = deiceMap.get(key);
                int code = 200;
                String msg = "控制成功";
                if (data == null){
                    code = 400;
                    msg = "控制失败";
                }
                return "{\n" +
                        " \"type\":\"control\",\n" +
                        " \"deviceId\":\""+ key +"\",\n"+
                        " \"code\":" + code +
                        " \"msg\":\""+ msg + "\"\n" +
                        " }";
            }
            default -> {
                return "";
            }
        }
    }

    private static String getDeviceInfo() {
        return "{\n" +
                " \"type\":\"getDeviceInfo\",\n" +
                " \"deviceList\":[\n" +
                "{\n" +
                "\t\t\tDeviceId:   \"0001\",\n" +
                "\t\t\tDeviceType: \"空气温湿度传感器\",\n" +
                "\t\t\tData:       \"20.1,60.3\",\n" +
                "\t\t\tOnline:     0,\n" +
                "\t\t},\n" +
                "\t\t// 2. 喷雾加湿器（1个数字：工作状态）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"000F\",\n" +
                "\t\t\tDeviceType: \"喷雾加湿器\",\n" +
                "\t\t\tData:       \"0\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t},\n" +
                "\t\t// 3. 光照强度传感器（1个数字：光照值）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"0002\",\n" +
                "\t\t\tDeviceType: \"光照强度传感器\",\n" +
                "\t\t\tData:       \"3200\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t},\n" +
                "\t\t// 4. 土壤温湿度传感器（2个数字：土壤温度,土壤湿度）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"0003\",\n" +
                "\t\t\tDeviceType: \"土壤温湿度传感器\",\n" +
                "\t\t\tData:       \"22.5,70.8\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t},\n" +
                "\t\t// 5. CO2浓度传感器（1个数字：浓度值）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"0004\",\n" +
                "\t\t\tDeviceType: \"CO2浓度传感器\",\n" +
                "\t\t\tData:       \"450\",\n" +
                "\t\t\tOnline:     0,\n" +
                "\t\t},\n" +
                "\t\t// 6. 智能空调（4个数字：设定温度,模式,风速,运行状态）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"0005\",\n" +
                "\t\t\tDeviceType: \"智能空调\",\n" +
                "\t\t\tData:       \"24,1,80,1\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t},\n" +
                "\t\t// 7. PM2.5检测仪（1个数字：检测值）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"0006\",\n" +
                "\t\t\tDeviceType: \"PM2.5检测仪\",\n" +
                "\t\t\tData:       \"35\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t},\n" +
                "\t\t// 8. 智能门禁（2个数字：开关状态,最后操作时间戳）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"0007\",\n" +
                "\t\t\tDeviceType: \"智能门禁\",\n" +
                "\t\t\tData:       \"0,1734624000\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t},\n" +
                "\t\t// 9. 烟雾传感器（1个数字：浓度值）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"0008\",\n" +
                "\t\t\tDeviceType: \"烟雾传感器\",\n" +
                "\t\t\tData:       \"0.02\",\n" +
                "\t\t\tOnline:     0,\n" +
                "\t\t},\n" +
                "\t\t// 10. 水位传感器（2个数字：水位占比,等级）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"0009\",\n" +
                "\t\t\tDeviceType: \"水位传感器\",\n" +
                "\t\t\tData:       \"85.5,3\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t},\n" +
                "\t\t// 11. 温控设备（2个数字：水位占比）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"000A\",\n" +
                "\t\t\tDeviceType: \"温控设备\",\n" +
                "\t\t\tData:       \"85.5\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t},\n" +
                "\t\t// 12. 排风扇（3个数字：开关状态）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"0010\",\n" +
                "\t\t\tDeviceType: \"排风扇\",\n" +
                "\t\t\tData:       \"1\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t},\n" +
                "\t\t// 13. 电磁阀（2个数字：开关状态,压力值）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"000B\",\n" +
                "\t\t\tDeviceType: \"电磁阀\",\n" +
                "\t\t\tData:       \"1,0.8\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t},\n" +
                "\t\t// 14. 补光灯（2个数字：开关状态,色温值）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"000C\",\n" +
                "\t\t\tDeviceType: \"补光灯\",\n" +
                "\t\t\tData:       \"1,5000\",\n" +
                "\t\t\tOnline:     0,\n" +
                "\t\t},\n" +
                "\t\t// 15. 声光报警器（2个数字：开关状态,报警状态）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"000D\",\n" +
                "\t\t\tDeviceType: \"声光报警器\",\n" +
                "\t\t\tData:       \"0,0\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t},\n" +
                "\t\t// 16. 土壤pH值传感器（1个数字：pH值）\n" +
                "\t\t{\n" +
                "\t\t\tDeviceId:   \"000E\",\n" +
                "\t\t\tDeviceType: \"土壤pH值传感器\",\n" +
                "\t\t\tData:       \"6.8\",\n" +
                "\t\t\tOnline:     1,\n" +
                "\t\t}," +
                "   ]\n" +
                "}";
    }
}
