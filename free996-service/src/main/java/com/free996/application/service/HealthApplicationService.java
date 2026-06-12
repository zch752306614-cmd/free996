package com.free996.application.service;

import com.free996.interfaces.web.dto.resp.HealthRespDTO;
import org.springframework.stereotype.Service;

/**
 * 健康检查应用服务
 */
@Service
public class HealthApplicationService {

    public HealthRespDTO checkHealth() {
        HealthRespDTO resp = new HealthRespDTO();
        resp.setApplication("free996-service");
        resp.setStatus("UP");
        return resp;
    }
}
