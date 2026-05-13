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
package vip.xiaonuo.biz.modular.bizpurchaseorder.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.supplier.entity.Supplier;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 采购单实体
 *
 * @author 李治磊
 * @date  2024/09/11 14:35
 **/
@Getter
@Setter
@TableName("biz_purchase_order")
public class BizPurchaseOrder  extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    @Schema(description = "标题")
    private String title;
    /** 结算状态 */
    @Schema(description = "结算状态")
    private String settlementStatus;

    /** 入库状态 */
    @Schema(description = "入库状态")
    private String storageStatus;

    /** 供应商编号 */
//    @Schema(description = "供应商编号")
//    @Trans(type = TransType.SIMPLE,target = Supplier.class,fields = {"name"},refs = {"supplierName"})
//    private String supplierId;
//
//
//    @TableField(exist = false)
//    @Schema(description = "供应商名字")
//    private  String supplierName;


    /** 流程实例ID */
    @Schema(description = "流程实例ID")
    private String instanceId;

    /** 预期采购时间 */
    @Schema(description = "预期采购时间")
    private Date desirePurchaseDate;

    /** 金额 */
    @Schema(description = "金额")
    private BigDecimal amount;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    @Schema(description = "扩展字段")
    private  String extJson;

    @TableField(fill = FieldFill.INSERT)
    @Schema(description = "创建者部门")
    private  String org;


    /** 版本号乐观锁标记 */
    @Version
    @Schema(description = "版本号乐观锁标记")
    private Integer version;


    @TableField(exist = false)
    private List<BizPurchaseOrderItem> orderItems;



}
