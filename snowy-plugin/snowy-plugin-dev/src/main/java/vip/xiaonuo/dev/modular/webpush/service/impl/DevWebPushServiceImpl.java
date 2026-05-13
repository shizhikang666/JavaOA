package vip.xiaonuo.dev.modular.webpush.service.impl;


import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import nl.martijndwars.webpush.Notification;
import nl.martijndwars.webpush.PushService;
import nl.martijndwars.webpush.Subscription;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.jose4j.lang.JoseException;
import org.springframework.stereotype.Component;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.common.prop.WebPushProperties;
import vip.xiaonuo.dev.modular.webpush.entity.DevSubscription;
import vip.xiaonuo.dev.modular.webpush.param.DevPushParam;
import vip.xiaonuo.dev.modular.webpush.service.DevSubscriptionService;
import vip.xiaonuo.dev.modular.webpush.service.DevWebPushService;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.Security;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

@Component
@Slf4j
public class DevWebPushServiceImpl implements DevWebPushService {
    private final ExecutorService executorService = Executors.newFixedThreadPool(10);


    private static final String SUBJECT = "mailto:your-email@example.com";



    PushService pushService;

    @Resource
    DevSubscriptionService devSubscriptionService;

    private DevWebPushServiceImpl(WebPushProperties webPushProperties) throws GeneralSecurityException {
        Security.addProvider(new BouncyCastleProvider());
        pushService  =   new PushService(webPushProperties.getPublicKey(), webPushProperties.getPrivateKey(), SUBJECT);
    }
    @Override
    public void sendNotification(DevPushParam param) {
        List<Subscription> subscriptions = BeanUtil.copyToList( devSubscriptionService.queryWhitUser(param.getUserId()),Subscription.class);
        for (Subscription subscription : subscriptions) {
                // 创建通知内容
                String payload = JSONUtil.toJsonStr(JSONUtil.parse(param));
                executorService.submit(() -> {
                    try {
                        Notification notification = new Notification(subscription,payload);
                        pushService.send(notification);
                    } catch (IOException | JoseException | ExecutionException | InterruptedException |
                             GeneralSecurityException e) {
                        log.error("推送失败", e);
                    }
                });


        }

    }
}

