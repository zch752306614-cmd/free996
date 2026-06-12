package com.free996.interfaces.web.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 视图对象基类
 * <p>前端展示层专用，禁止与 Entity 混用</p>
 */
@Data
public class BaseVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
