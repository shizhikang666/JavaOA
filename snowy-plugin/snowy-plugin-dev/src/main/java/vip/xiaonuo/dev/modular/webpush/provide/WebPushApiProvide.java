package vip.xiaonuo.dev.modular.webpush.provide;

import cn.dev33.satoken.stp.StpUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.dev.api.WebPushApi;
import vip.xiaonuo.dev.modular.webpush.entity.DevSubscription;
import vip.xiaonuo.dev.modular.webpush.param.DevSubscriptionAddParam;
import vip.xiaonuo.dev.modular.webpush.service.DevSubscriptionService;

@Component
public class WebPushApiProvide implements WebPushApi {

    @Resource
    DevSubscriptionService devSubscriptionService;

    @Override
    public void addSubscription(String endpoint, String p256dh, String auth) {
        DevSubscriptionAddParam.Keys keys = new DevSubscriptionAddParam.Keys();
        keys.setAuth(auth);
        keys.setP256dh(p256dh);
        devSubscriptionService.add(new DevSubscriptionAddParam().setEndpoint(endpoint).setKeys(keys));
    }


    @Override
    public void deleteSubscription() {

        devSubscriptionService.removeWhitUser((String) StpUtil.getLoginId(), StpUtil.getTokenValue());

    }

}