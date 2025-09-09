package com.bin.service.rank.service;

import com.bin.api.model.enums.rank.ActivityRankTimeEnum;
import com.bin.api.model.vo.rank.dto.RankItemDTO;
import com.bin.service.rank.service.model.ActivityScoreBo;

import java.util.List;

/**
 * 用户活跃排行榜
 */
public interface UserActivityRankService {
    /**
     * 添加活跃分
     *
     * @param userId
     * @param activityScore
     */
    void addActivityScore(Long userId, ActivityScoreBo activityScore);

    /**
     * 查询活跃度排行榜
     * @param rankTime
     * @param i
     * @return
     */
    List<RankItemDTO> queryRankList(ActivityRankTimeEnum rankTime, int i);
}
