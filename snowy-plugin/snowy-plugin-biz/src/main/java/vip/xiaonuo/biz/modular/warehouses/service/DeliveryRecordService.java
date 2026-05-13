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
package vip.xiaonuo.biz.modular.warehouses.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import vip.xiaonuo.biz.modular.warehouses.entity.DeliveryRecord;
import vip.xiaonuo.biz.modular.warehouses.param.*;

import java.util.List;

/**
 * 仓库出入库记录Service接口
 *
 * @author 李治磊
 * @date  2024/08/30 15:38
 **/
public interface DeliveryRecordService extends IService<DeliveryRecord> {

    /**
     * 获取仓库出入库记录分页
     *
     * @author 李治磊
     * @date  2024/08/30 15:38
     */
    Page<DeliveryRecord> page(DeliveryRecordPageParam deliveryRecordPageParam);
     List<DeliveryRecord> exportOtherCompanyRecordsList(OtherCompanyRecordsParam deliveryRecordPageParam);
    void add(DeliveryRecordAddParam addParam);
    /**
     * 添加仓库出库记录
     *
     * @author 李治磊
     * @date  2024/08/30 15:38
     */
    void addOutRecord(@Valid  DeliveryOutRecordAddParam deliveryRecordAddParam);

    void addBathOutRecord(@Valid  List<DeliveryOutRecordAddParam> deliveryRecordAddParam);

    /**
     * 添加入库记录
     * @param deliveryRecordAddParam
     */
    void addInRecord(@Valid DeliveryInRecordAddParam deliveryRecordAddParam);

    /**
     * 批量添加入库记录
     * @param deliveryRecordAddParam
     */
    void addBathInRecord(@Valid  List<DeliveryInRecordAddParam> deliveryRecordAddParam);

    /**
     * 编辑仓库出入库记录
     *
     * @author 李治磊
     * @date  2024/08/30 15:38
     */
    void edit(DeliveryRecordEditParam deliveryRecordEditParam);

    /**
     * 删除仓库出入库记录
     *
     * @author 李治磊
     * @date  2024/08/30 15:38
     */
    void delete(List<DeliveryRecordIdParam> deliveryRecordIdParamList);

    /**
     * 获取仓库出入库记录详情
     *
     * @author 李治磊
     * @date  2024/08/30 15:38
     */
    DeliveryRecord detail(DeliveryRecordIdParam deliveryRecordIdParam);

    /**
     * 获取仓库出入库记录详情
     *
     * @author 李治磊
     * @date  2024/08/30 15:38
     **/
    DeliveryRecord queryEntity(String id);
}
