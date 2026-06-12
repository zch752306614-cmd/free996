package com.free996.interfaces.web.dto.req;

import com.free996.common.constant.CommonConstants;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 分页请求基类
 */
@Data
public class PageReqDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Min(value = 1, message = "页码最小为1")
    private Long pageNum = CommonConstants.DEFAULT_PAGE_NUM;

    @Min(value = 1, message = "每页条数最小为1")
    @Max(value = 500, message = "每页条数最大为500")
    private Long pageSize = CommonConstants.DEFAULT_PAGE_SIZE;
}
