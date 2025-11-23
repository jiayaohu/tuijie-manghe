package com.qianchao.admin.blindbox.controller;

import com.qianchao.blindbox.domain.BlindBusiness;
import com.qianchao.blindbox.domain.BlindCommodity;
import com.qianchao.blindbox.service.IBlindBusinessService;
import com.qianchao.blindbox.service.IBlindCommodityService;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 统计信息
 */
@Api(tags = "统计信息")
@RestController
@RequestMapping("/api/statistics")
public class BlindStatisticsController {

    @Autowired
    private IBlindBusinessService businessService;
    @Autowired
    private IBlindCommodityService blindCommodityService;


    @ApiOperation(value = "业务员统计信息")
    @GetMapping("/salesman")
    public R statisticsOfSalesman(@RequestParam(value = "dateTime") String dateTime) {
        Map<String, Object> map = new HashMap<>();
        String searchSql = "";
        if (StringUtils.isNotEmpty(dateTime)) {
            Pattern pattern = Pattern.compile("(\\d{4}-\\d{2}-\\d{2})-(\\d{4}-\\d{2}-\\d{2})");
            Matcher matcher = pattern.matcher(dateTime);
            if (matcher.matches()) {
                String startDate = matcher.group(1);
                String endDate = matcher.group(2);
                searchSql = "DATE_FORMAT(created_at, '%Y-%m-%d') >= '" + startDate + "' AND DATE_FORMAT(created_at, '%Y-%m-%d') <= '" + endDate + "'";
            }
        }

        //盲盒已开数
        int boxSentNumSum = 0;
        //盲盒已兑数
        int boxReturnNumSum = 0;
        //卡券已售数
        int cardSentNumSum = 0;
        //卡券已兑数
        int cardReturnNumSum = 0;
        //开通商家数
        int busCount = 0;
        // 开通商家数
        List<BlindBusiness> list = businessService.lambdaQuery()
                .eq(BlindBusiness::getRecId, SecurityUtils.getUserId())
                .apply(StringUtils.isNotEmpty(searchSql), searchSql)
                .list();
        if (!list.isEmpty()) {
            busCount = list.size();
            List<Long> busIds = list.stream().map(BlindBusiness::getId).collect(Collectors.toList());
            // 查询商家的盲盒/卡券 销售/兑换量
            List<BlindCommodity> lists = blindCommodityService.lambdaQuery()
                    .in(BlindCommodity::getBusId, busIds)
                    .apply(StringUtils.isNotEmpty(searchSql), searchSql)
                    .list();
            // 区分盲盒
            List<BlindCommodity> boxs = lists.stream().filter(t -> t.getType().equals(0L)).collect(Collectors.toList());
            if (boxs.size() > 0) {
                boxSentNumSum =  boxs.stream().mapToInt(BlindCommodity::getSentNum).sum(); // 销售量
                boxReturnNumSum =boxs.stream().mapToInt(BlindCommodity::getRedeNum).sum(); // 兑换量
            }
            // 区分卡券
            List<BlindCommodity> cards = lists.stream().filter(t -> t.getType().equals(1L)).collect(Collectors.toList());
            if (cards.size() > 0) {
                cardSentNumSum = cards.stream().mapToInt(BlindCommodity::getSentNum).sum();  // 销售量
                cardReturnNumSum =cards.stream().mapToInt(BlindCommodity::getRedeNum).sum(); // 兑换量
            }
        }
        map.put("busCount", busCount);
        map.put("boxSentNumSum", boxSentNumSum);
        map.put("boxReturnNumSum", boxReturnNumSum);
        map.put("cardSentNumSum", cardSentNumSum);
        map.put("cardReturnNumSum", cardReturnNumSum);
        return R.ok(map);
    }
}
