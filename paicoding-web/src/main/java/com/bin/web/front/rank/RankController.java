package com.bin.web.front.rank;

import com.bin.api.model.enums.rank.ActivityRankTimeEnum;
import com.bin.api.model.vo.ResVo;
import com.bin.api.model.vo.rank.dto.RankInfoDTO;
import com.bin.api.model.vo.rank.dto.RankItemDTO;
import com.bin.service.rank.service.UserActivityRankService;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

/**
 * 用户活跃度排行榜
 */
@RestController
@Schema(description = "活跃度排行榜")
public class RankController {

    @Autowired
    private UserActivityRankService userActivityRankService;

    @RequestMapping(path = "/rank/{time}")
    public ResVo<RankInfoDTO> rank(@PathVariable(value = "time") String time) {
        ActivityRankTimeEnum rankTime = ActivityRankTimeEnum.nameOf(time);
        if (rankTime == null) {
            rankTime = ActivityRankTimeEnum.MONTH;
        }
        List<RankItemDTO> list = userActivityRankService.queryRankList(rankTime, 30);
        return null;
    }
}
