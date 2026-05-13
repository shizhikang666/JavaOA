/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.dev.modular.webpush.service.impl;

import cn.dev33.satoken.config.SaTokenConfig;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import vip.xiaonuo.dev.modular.webpush.param.DevSubscriptionAddParam;
import vip.xiaonuo.dev.modular.webpush.result.DevSubscriptionResult;
import vip.xiaonuo.dev.modular.webpush.service.DevSubscriptionService;

import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * webpushService接口实现类
 *
 * @author 李治磊
 * @date  2025/03/12 16:47
 **/
@Service
public class DevSubscriptionServiceImpl implements DevSubscriptionService {



    @Resource
        SaTokenConfig saTokenConfig;

    @Resource
    private RedisTemplate<String, Object> redisTemplate;


    private  final String  SUBSCRIPTION_KEY_PREFIX = "SUBSCRIPTION:";
    @Override
    public void add(DevSubscriptionAddParam devSubscriptionAddParam) {
            DevSubscriptionResult devSubscriptionResult =  new DevSubscriptionResult();
            BeanUtil.copyProperties(devSubscriptionAddParam,devSubscriptionResult);
            devSubscriptionResult.setUserId((String) StpUtil.getLoginId());
            devSubscriptionResult.setTokenValue(StpUtil.getTokenValue());
             long timeoutSeconds =   saTokenConfig.getTimeout();
             if(timeoutSeconds>0){
                 redisTemplate.boundValueOps(SUBSCRIPTION_KEY_PREFIX +(StpUtil.getLoginId()+":")
                                 +StpUtil.getTokenValue())
                         .set(devSubscriptionResult,timeoutSeconds,TimeUnit.SECONDS);
                return;
             }
            //永不过期
            redisTemplate.boundValueOps(SUBSCRIPTION_KEY_PREFIX +(StpUtil.getLoginId()+":") +StpUtil.getTokenValue()).set(devSubscriptionResult);
    }

    @Override
    public List<DevSubscriptionResult> queryWhitUser(String userId) {
        Set<String> keys = redisTemplate.keys(SUBSCRIPTION_KEY_PREFIX +(userId+":")+"*");
        List<DevSubscriptionResult> devSubscriptionResults = new ArrayList<>();
        redisTemplate.opsForValue().multiGet(keys).forEach(v->{
            DevSubscriptionResult d =       BeanUtil.toBean (v,DevSubscriptionResult.class);
            if(ObjectUtil.isEmpty( StpUtil.getLoginIdByToken( d.getTokenValue()))){
                redisTemplate.delete(SUBSCRIPTION_KEY_PREFIX + (d.getUserId()+":")+d.getTokenValue());
            }else {
                devSubscriptionResults.add(d);
            }
        });
        return  devSubscriptionResults;
    }

    @Override
    public DevSubscriptionResult queryWhitUser(String userId, String token) {
        return  BeanUtil.toBean (redisTemplate.boundValueOps(SUBSCRIPTION_KEY_PREFIX + (userId+":")+token).get(),DevSubscriptionResult.class) ;

    }

    @Override
    public void removeWhitUser(String userId) {
        Set<String> keys = redisTemplate.keys(SUBSCRIPTION_KEY_PREFIX +(userId+":")+"*");
        if (keys != null) {
            keys.forEach(v->{
                redisTemplate.delete(v);
            });

        }
    }
    @Override
    public void removeWhitUser(String userId, String token) {
        redisTemplate.delete(SUBSCRIPTION_KEY_PREFIX + (userId+":")+token);
    }


}
