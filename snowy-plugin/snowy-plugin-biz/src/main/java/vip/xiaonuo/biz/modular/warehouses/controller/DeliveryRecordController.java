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
package vip.xiaonuo.biz.modular.warehouses.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.warehouses.param.DeliveryRecordAddParam;
import vip.xiaonuo.biz.modular.warehouses.param.OtherCompanyRecordsParam;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.warehouses.entity.DeliveryRecord;
import vip.xiaonuo.biz.modular.warehouses.param.DeliveryRecordPageParam;
import vip.xiaonuo.biz.modular.warehouses.service.DeliveryRecordService;

import jakarta.annotation.Resource;

import java.util.List;

/**
 * 仓库出入库记录控制器
 *
 * @author 李治磊
 * @date  2024/08/30 15:38
 */
@Tag(name = "仓库出入库记录控制器")
@RestController
@Validated
public class DeliveryRecordController {

    @Resource
    private DeliveryRecordService deliveryRecordService;

    /**
     * 获取仓库出入库记录分页
     *
     * @author 李治磊
     * @date  2024/08/30 15:38
     */
    @Operation(summary = "获取仓库出入库记录分页")
    @SaCheckPermission("/biz/warehouses/delivery/page")
    @GetMapping("/biz/warehouses/delivery/page")
    public CommonResult<Page<DeliveryRecord>> page(DeliveryRecordPageParam deliveryRecordPageParam) {
        return CommonResult.data(deliveryRecordService.page(deliveryRecordPageParam));
    }


    @Operation(summary = "导出差异化订单")
    @SaCheckPermission("/biz/warehouses/delivery/exportOtherCompanyRecordsList")
    @GetMapping("/biz/warehouses/delivery/exportOtherCompanyRecordsList")
    public CommonResult<List<DeliveryRecord>> exportOtherCompanyRecordsList(@Valid  OtherCompanyRecordsParam deliveryRecordPageParam) {

        return CommonResult.data(deliveryRecordService.exportOtherCompanyRecordsList(deliveryRecordPageParam));
    }

    @Operation(summary = "盘点库存")
    @SaCheckPermission("/biz/warehouses/delivery/add")
    @PostMapping("/biz/warehouses/delivery/add")
    public CommonResult<String> add(@RequestBody @Valid DeliveryRecordAddParam addParam) {
        deliveryRecordService.add(addParam);
        return CommonResult.ok();
    }



}
