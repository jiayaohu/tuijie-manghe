package com.qianchao.admin.blindbox.controller;

import com.qianchao.blindbox.service.IBlindCityService;
import com.qianchao.common.utils.MapUtils;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "城市管理")
@RestController
@RequestMapping("/api/city")
public class BlindCityController {

    @Autowired
    private IBlindCityService blindCityService;

    @GetMapping(value = "/getCode")
    public R getInfo(@RequestParam("lng") String lng, @RequestParam("lat") String lat) {
        return R.ok(new MapUtils().mapLngLat(lng,lat));
    }
}
