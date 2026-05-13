/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *

 */
package vip.xiaonuo.dev.modular.webpush.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import nl.martijndwars.webpush.Subscription;
import vip.xiaonuo.dev.modular.webpush.entity.DevSubscription;
import vip.xiaonuo.dev.modular.webpush.param.DevSubscriptionAddParam;
import vip.xiaonuo.dev.modular.webpush.param.DevSubscriptionPageParam;
import vip.xiaonuo.dev.modular.webpush.result.DevSubscriptionResult;


import java.util.Collection;
import java.util.List;

/**
 * webpushService接口
 *
 * @author 李治磊
 * @date  2025/03/12 16:47
 **/
public interface DevSubscriptionService {


    /**
     * 添加webpush
     *
     * @author 李治磊
     * @date  2025/03/12 16:47
     */
    void add(DevSubscriptionAddParam devSubscriptionAddParam);




    List<DevSubscriptionResult> queryWhitUser(String userId);


    DevSubscriptionResult queryWhitUser(String userId,String token);

    void  removeWhitUser(String userId);
    void  removeWhitUser(String  userId,String token);


}
