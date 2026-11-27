package cn.xiaonan.server.service;

import cn.xiaonan.server.model.response.ExploreOverviewResponse;

/**
 * Explore 概览服务接口。
 *
 * @since 2026/3/27
 */
public interface ExploreService {

    /**
     * 查询概览指标。
     */
    ExploreOverviewResponse getOverview();
}
