package vip.xiaonuo.common.cache;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

//租户级缓存
@Component
public class CommonCacheTenantOperator{
    /** 所有缓存Key的前缀 */
    private static final String CACHE_KEY_PREFIX = "Cache:";



    @Resource
    private RedisTemplate<String, Object> redisTemplate;




    private String getTenantPrefix(String tenantId){
        return  CACHE_KEY_PREFIX+tenantId+":";
    }

    public void put(String tenantId, String key, Object value) {
        redisTemplate.boundValueOps(getTenantPrefix(tenantId)+ key).set(value);
    }

    public void put(String tenantId,String key, Object value, long timeoutSeconds) {
        redisTemplate.boundValueOps(getTenantPrefix(tenantId) + key).set(value, timeoutSeconds, TimeUnit.SECONDS);
    }

    public Object get(String tenantId,String key) {
        return redisTemplate.boundValueOps(getTenantPrefix(tenantId) + key).get();
    }

    public void remove(String tenantId,String... key) {
        ArrayList<String> keys = CollectionUtil.toList(key);
        List<String> withPrefixKeys = keys.stream().map(i -> getTenantPrefix(tenantId) + i).collect(Collectors.toList());
        redisTemplate.delete(withPrefixKeys);
    }

    public Collection<String> getAllKeys(String tenantId) {
        Set<String> keys = redisTemplate.keys(getTenantPrefix(tenantId) + "*");
        if (keys != null) {
            // 去掉缓存key的common prefix前缀
            return keys.stream().map(key -> StrUtil.removePrefix(key, getTenantPrefix(tenantId))).collect(Collectors.toSet());
        } else {
            return CollectionUtil.newHashSet();
        }
    }

    public Collection<Object> getAllValues(String tenantId) {
        Set<String> keys = redisTemplate.keys(getTenantPrefix(tenantId) + "*");
        if (keys != null) {
            return redisTemplate.opsForValue().multiGet(keys);
        } else {
            return CollectionUtil.newArrayList();
        }
    }

    public Map<String, Object> getAllKeyValues(String tenantId) {
        Collection<String> allKeys = this.getAllKeys(tenantId);
        HashMap<String, Object> results = MapUtil.newHashMap();
        for (String key : allKeys) {
            results.put(key, this.get(tenantId,key));
        }
        return results;
    }

    public void removeBatch(String tenantId,String pattern) {
        Set<String> keys = redisTemplate.keys(getTenantPrefix(tenantId) + pattern);
        if (keys != null) {
            redisTemplate.delete(keys);
        }
    }
}
