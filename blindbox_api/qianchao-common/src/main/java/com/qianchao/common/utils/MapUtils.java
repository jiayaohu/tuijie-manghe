package com.qianchao.common.utils;

import com.alibaba.fastjson2.JSON;
import com.qianchao.common.utils.http.HttpUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author JiaYaChao
 * @desc
 * @time 2023-12-22 15:38
 */
@Component
@Slf4j
public class MapUtils {
    public static final String[] LIST = {
            "vsVQld8ey3jKUkvGXOOVaUlrCgkznG2H",
            "uwGCSvEZY9kGWWp2fGOV3brU2zj1rFPB",
            "C23omiZXvqdLDBzKD0aVEnaozbIBDVaA",
            "x2dp5PxaSgNTy8ckiEOEagGtLIGUqXLt",
            "YY5lVvoVmMSw7AHA11VQvw57GVdA6fLp",
            "8Ab44gMcaknS587GCGnugV04MrdEA6Of",
            "7XQ17G7GYUIrz70leZXK5nhSzM1xbtx4",
            "l2MUL47f5DKb6sK0nYdyzjuj46jlCM95"
    };


    public String mapLngLat(String lat, String lng) {

        String code = "";
        for(int i=0; i<LIST.length; i++){
            String url =" https://api.map.baidu.com/reverse_geocoding/v3/?output=json&coordtype=wgs84ll&ak=";
            url = url +LIST[i] + "&location="+ lng+","+lat;
            code = HttpUtils.sendGet(url);
            com.alibaba.fastjson2.JSONObject jsonObject = JSON.parseObject(code);
            if(jsonObject.get("status").toString().equals("0")){
                break;
            }
        }
        return code;
    }
}
