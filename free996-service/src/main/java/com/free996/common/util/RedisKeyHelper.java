package com.free996.common.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Redis Key 规范工具
 * <p>格式: free996:业务名:主键</p>
 */
@Component
public class RedisKeyHelper {

    private final String keyPrefix;

    public RedisKeyHelper(@Value("${free996.redis.key-prefix:free996}") String keyPrefix) {
        this.keyPrefix = keyPrefix;
    }

    /**
     * 构建 Redis Key
     *
     * @param bizName 业务名
     * @param id      主键
     * @return free996:业务名:主键
     */
    public String buildKey(String bizName, Object id) {
        return keyPrefix + ":" + bizName + ":" + id;
    }

    /**
     * 构建带后缀的 Redis Key
     *
     * @param bizName 业务名
     * @param id      主键
     * @param suffix  后缀
     * @return free996:业务名:主键:后缀
     */
    public String buildKey(String bizName, Object id, String suffix) {
        return buildKey(bizName, id) + ":" + suffix;
    }
}
