package com.free996.interfaces.web.controller;

import com.free996.application.service.HealthApplicationService;
import com.free996.common.result.Result;
import com.free996.interfaces.web.dto.resp.HealthRespDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 健康检查控制器
 */
@RestController
@RequestMapping("/health")
@RequiredArgsConstructor
public class HealthController {

    private final HealthApplicationService healthApplicationService;

    @GetMapping
    public Result<HealthRespDTO> health() {
        return Result.success(healthApplicationService.checkHealth());
    }
}
