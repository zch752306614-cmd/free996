package com.free996.common.result;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Collections;
import java.util.List;

/**
 * 分页统一返回模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PageResult<T> extends Result<List<T>> {

    @Serial
    private static final long serialVersionUID = 1L;

    private long pageNum;
    private long pageSize;
    private long total;
    private long pages;

    public static <T> PageResult<T> of(IPage<T> page) {
        PageResult<T> result = new PageResult<>();
        result.setCode(com.free996.common.enums.ResultCodeEnum.SUCCESS.getCode());
        result.setMessage(com.free996.common.enums.ResultCodeEnum.SUCCESS.getMessage());
        result.setData(page.getRecords());
        result.setPageNum(page.getCurrent());
        result.setPageSize(page.getSize());
        result.setTotal(page.getTotal());
        result.setPages(page.getPages());
        return result;
    }

    public static <T> PageResult<T> empty(long pageNum, long pageSize) {
        PageResult<T> result = new PageResult<>();
        result.setCode(com.free996.common.enums.ResultCodeEnum.SUCCESS.getCode());
        result.setMessage(com.free996.common.enums.ResultCodeEnum.SUCCESS.getMessage());
        result.setData(Collections.emptyList());
        result.setPageNum(pageNum);
        result.setPageSize(pageSize);
        result.setTotal(0);
        result.setPages(0);
        return result;
    }
}
