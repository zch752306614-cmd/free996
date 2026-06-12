package com.free996.application.assembler;

import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * MapStruct 转换器基类接口
 *
 * @param <S> 源对象
 * @param <T> 目标对象
 */
public interface BaseAssembler<S, T> {

    T toTarget(S source);

    S toSource(T target);

    List<T> toTargetList(List<S> sourceList);

    List<S> toSourceList(List<T> targetList);

    void updateTarget(S source, @MappingTarget T target);
}
