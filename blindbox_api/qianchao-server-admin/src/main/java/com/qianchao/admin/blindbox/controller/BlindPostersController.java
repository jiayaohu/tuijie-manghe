package com.qianchao.admin.blindbox.controller;

import cn.binarywang.wx.miniapp.api.WxMaService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qianchao.blindbox.domain.BlindSetting;
import com.qianchao.blindbox.service.IBlindPostersService;
import com.qianchao.blindbox.service.IBlindSettingService;
import com.qianchao.blindbox.service.IBlindUserService;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import me.chanjar.weixin.common.error.WxErrorException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.stream.Collectors;

@Api(tags = "邀请海报管理")
@RestController
@RequestMapping("/api/posters")
public class BlindPostersController {

    @Autowired
    private IBlindPostersService blindPostersService;

    @Autowired
    private WxMaService wxMaService;

    @Autowired
    private IBlindSettingService settingService;

    @Autowired
    private IBlindUserService userService;

    @ApiOperation(value = "邀请海报列表")
    @GetMapping("/postersList")
    public R postersList() {
        return R.ok(settingService.list(new LambdaQueryWrapper<BlindSetting>().eq(BlindSetting::getType,2)).stream().map(BlindSetting::getValue).collect(Collectors.toList()));
    }

    @ApiOperation(value = "邀请海报二维码")
    @GetMapping("/getCode")
    public void getCode(HttpServletResponse servletResponse) {
        try {
            //   wxMaService.getQrcodeService().createWxaCodeUnlimit(id.toString(), "pages/index/success4");  // 正式环境使用
            //   envVersion :  正式版为 release，体验版为 trial，开发版为 develop
            //   page : pages/index/success4 、 pages/indexbox/success4 、 pages/index/indexCode/indexCode
            String page = "user/index/index";
            String id = SecurityUtils.getUserId().toString();
            Integer loginType = SecurityUtils.getLoginUser().getLoginType();
            if(loginType == 1){
                id = userService.getById(SecurityUtils.getUserId()).getReleId().toString();
                page ="user/store/store";
            }
            byte[] codeBytes = wxMaService.getQrcodeService().createWxaCodeUnlimitBytes(id, page, false, "trial", 430, true, null, true);
            ServletOutputStream bos = servletResponse.getOutputStream();
            bos.write(codeBytes, 0, codeBytes.length);
            bos.flush();
            bos.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        } catch (WxErrorException e) {
            throw new RuntimeException(e);
        }
    }

}
