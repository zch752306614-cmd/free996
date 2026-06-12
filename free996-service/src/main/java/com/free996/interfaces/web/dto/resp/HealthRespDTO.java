package com.free996.interfaces.web.dto.resp;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 健康检查响应 DTO
 */
@Data
public class HealthRespDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String application;
    private String status;
}
