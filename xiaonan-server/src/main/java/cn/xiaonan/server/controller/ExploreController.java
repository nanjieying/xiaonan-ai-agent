package cn.xiaonan.server.controller;

import cn.xiaonan.common.core.ApiResponse;
import cn.xiaonan.server.model.response.ExploreOverviewResponse;
import cn.xiaonan.server.service.ExploreService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Explore 概览控制器。
 *
 * @since 2026/3/27
 */
@RestController
@RequestMapping("/api/v1/explore")
@RequiredArgsConstructor
@Slf4j
public class ExploreController {

    private final ExploreService exploreService;

    /**
     * 查询控台概览数据。
     */
    @GetMapping("/overview")
    public ApiResponse<ExploreOverviewResponse> overview() {
        return ApiResponse.success(exploreService.getOverview());
    }
}
