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
package vip.xiaonuo.biz.modular.supplier.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.handler.CommonSm4CbcTypeHandler;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 供应商实体
 *
 * @author 李治磊
 * @date  2024/07/15 17:50
 **/
@Getter
@Setter
@TableName(value = "supplier",autoResultMap = true)
public class Supplier extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 供应商名称 */
    @Schema(description = "供应商名称")
    private String name;

    /** 联系人 */
    @Schema(description = "联系人")
    private String contacts;

    /** 联系电话 */
    @Schema(description = "联系电话")
    @TableField
    private String phone;

    /** 开户行 */
    @Schema(description = "开户行")
    private String bankName;

    /** 银行账户 */
    @Schema(description = "银行账户")
    @TableField
    private String bankAccount;

    /** 供应商状态 */
    @Schema(description = "供应商状态")
    private String status;

    /** 企业性质 */
    @Schema(description = "企业性质")
    private String enterpriseNature;

    /** 税务登记号 */
    @Schema(description = "税务登记号")
    private String taxRegistrationNumber;

    /** 结算方式 */
    @Schema(description = "结算方式")
    private String paymentMethod;

    /** 排序编码 */
    @Schema(description = "排序编码")
    private Integer sortCode;

    /** 删除标志 */
    @Schema(description = "删除标志")
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;



    @Schema(description = "别名")
    private  String aliasName;

    @Schema(description = "所属部门组织")
    @TableField(fill = FieldFill.INSERT)
    private String org;


    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;



}
