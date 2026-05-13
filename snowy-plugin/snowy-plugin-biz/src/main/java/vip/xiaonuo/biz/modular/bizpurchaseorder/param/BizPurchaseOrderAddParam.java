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
package vip.xiaonuo.biz.modular.bizpurchaseorder.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import vip.xiaonuo.biz.modular.supplier.entity.Supplier;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 采购单添加参数
 *
 * @author 李治磊
 * @date  2024/09/11 14:35
 **/
@Getter
@Setter
public class BizPurchaseOrderAddParam   {
    @Schema(description = "标题")
    @NotBlank(message = "标题不能为空")
   private String title;
    /** 结算状态 */
    @Schema(description = "结算状态")
    private String settlementStatus;

    /** 入库状态 */
    @Schema(description = "入库状态")
    private String storageStatus;

    /** 供应商编号 */
    @Schema(description = "供应商编号")
    private String supplierId;

    /** 流程实例ID */
    @Schema(description = "流程实例ID")
    @NotBlank(message = "流程实例id不能为空")
    private String instanceId;

    /** 预期采购时间 */
    @Schema(description = "预期采购时间")
    @NotEmpty(message = "预期采购时间不能为空")
    private Date desirePurchaseDate;

    /** 金额 */
    @Schema(description = "金额")
    @DecimalMin(value = "0",message = "总金额不能小于0")
    private BigDecimal amount;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    @NotEmpty(message = "子单列表不能为空")
    private List<BizPurchaseOrderItemAddParam> productList;


    @NotEmpty(message = "供應商信息必填")
    private Supplier supplier;

    private String createUser;


    private  String org;

}
