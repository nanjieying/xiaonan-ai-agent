package cn.xiaonan.ai.controller;

import cn.xiaonan.ai.common.BaseResponse;
import cn.xiaonan.ai.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 专注和坚持才能胜利
 *
 * @Author xiaonan
 * @Date 2025/12/18 0:02
 * @Version 1.0
 * @Description
 */
@RestController
@RequestMapping("/health")
public class HealthController {
    
    @GetMapping("/hello")
    public BaseResponse<String> healthCheck() {
        return ResultUtils.success("ok");
    }
}

