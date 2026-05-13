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
package vip.xiaonuo.biz.modular.warehouses.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 仓库出入库记录实体
 *
 * @author 李治磊
 * @date  2024/08/30 15:38
 **/
@Getter
@Setter
@TableName("delivery_record")
public class DeliveryRecord  extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 仓库编号 */
    @Schema(description = "仓库编号")
    @Trans(type = TransType.SIMPLE,target = Warehouses.class,refs = {"warehousesName"},fields = {"name"})
    private String warehousesId;


    @TableField(exist = false)
    private String warehousesName;



    /** 流程编号 */
    @Schema(description = "流程编号")
    private String processId;

    /** 产品编号 */
    @Schema(description = "产品编号")
    @Trans(type = TransType.SIMPLE,target = BizProduct.class,ref = "productName",fields = {"productName"})
    private String productId;

    @TableField(exist = false)
    private String productName;

    /** 出库数量 */
    @Schema(description = "出库数量")
    private BigDecimal amount;

    /** 出库类型 */
    @Schema(description = "出库类型")
    private String category;

    /** 流程分类 */
    @Schema(description = "流程分类")
    private String processCategory;

    /** 经办人 */
    @Schema(description = "经办人")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "operatorName", ref = "operatorName")
    private String operator;


    @TableField(exist = false)
    private  String operatorName;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 出库时间 */
    @Schema(description = "出库时间")
    private Date deliveryTime;


    @Schema(description = "出入库单号")
    private  String objectId;



}
