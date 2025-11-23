package com.qianchao.admin.blindbox.controller;

import com.qianchao.blindbox.domain.BlindLotteryImg;
import com.qianchao.blindbox.service.IBlindLotteryImgService;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@Api(tags = "抽奖图管理")
@RestController
@RequestMapping("/blindbox/img")
public class BlindLotteryImgController {

    @Autowired
    private IBlindLotteryImgService blindLotteryImgService;

    @ApiOperation(value = "抽奖图分页")
    @GetMapping("/list")
    public R list() {
        List<BlindLotteryImg> list = blindLotteryImgService.lambdaQuery().eq(BlindLotteryImg::getStatus, 0).list();
        List<BlindLotteryImg> collect = list.stream().filter(img -> img.getType().equals(0L)).collect(Collectors.toList());

        return R.ok();
    }




}
