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
package vip.xiaonuo.dev.modular.webpush.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Generated;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import vip.xiaonuo.dev.modular.webpush.param.DevPushParam;
import vip.xiaonuo.dev.modular.webpush.param.DevSubscriptionAddParam;
import vip.xiaonuo.dev.modular.webpush.service.DevSubscriptionService;
import vip.xiaonuo.dev.modular.webpush.service.DevWebPushService;

/**
 * webpush控制器
 *
 * @author 李治磊
 * @date  2025/03/12 16:47
 */
@Tag(name = "订阅控制器")
@RestController
@Validated
public class DevSubscriptionController {

    @Resource
    private DevWebPushService webPushService;

    /**
     * 添加webpush
     *
     * @author 李治磊
     * @date  2025/03/12 16:47
     */

//    @Operation(summary = "添加订阅")
//    @PostMapping("/dev/subscription/add")
//    public CommonResult<String> add(@RequestBody @Valid DevSubscriptionAddParam devSubscriptionAddParam) {
//        devSubscriptionService.add(devSubscriptionAddParam);
//        return CommonResult.ok();
//    }



    @Operation(summary = "发送订阅")
    @GetMapping("/dev/subscription/send")
    public CommonResult<String> send(String userId) {
        webPushService.sendNotification(new DevPushParam(userId,"测试","测试测试",""));
        return CommonResult.ok();
    }

}
