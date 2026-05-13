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
package vip.xiaonuo.biz.modular.saleproject.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.customer.entity.Customer;
import vip.xiaonuo.biz.modular.returnorder.entity.ReturnOrder;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 销售项目实体
 *
 * @author 李治磊
 * @date  2024/07/26 19:45
 **/
@Getter
@Setter
@TableName("biz_sale_project")
public class BizSaleProject  extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 项目所属客户编号 */

    @Trans(type = TransType.SIMPLE,target =
            Customer.class, fields ={ "name","address","sourceType","customType"},
            refs = {"customerName","customerAddress","customerSourceType","customType"})
    @Schema(description = "项目所属客户编号")
    private String customer;

    @TableField(exist = false)
    @Schema(description = "项目所属客户名称")
    private String customerName;

    /** 客户地区 */
    @TableField(exist = false)
    @Schema(description = "客户地区")
    private String  customerAddress;

    /** 客户来源 */
    @Schema(description = "客户来源")
    @TableField(exist = false)
    private String  customerSourceType;

    /** 客户类型 */
    @Schema(description = "客户类型")
    @TableField(exist = false)
    private String customType;

    /** 项目名称 */
    @Schema(description = "项目名称")
    private String projectName;

    /** 项目状态 */
    @Schema(description = "项目状态")
    private String projectState;

    /** 付款状态 */
    @Schema(description = "付款状态")
    private String playState;

    /** 项目显示状态 */
    @Schema(description = "项目显示状态")
    private String visibility;

    /** 订单初始金额 */
    @Schema(description = "订单初始金额")
    private BigDecimal initPrice;

    /** 累计金额 */
    @Schema(description = "累计金额")
    private BigDecimal totalPrice;

    /** 累计收款金额 */
    @Schema(description = "累计收款金额")
    private BigDecimal amountCollected;

    /** 类别直采||默认 */
    @Schema(description = "类别直采||默认")
    private String projectCategory;

    /** 项目负责人 */
    @Schema(description = "项目负责人")
    @Trans(
            type = TransType.RPC,
            targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser",
            fields = {"name","phone"},
            alias = "user",
            refs = {"headName","headPhone"})
    @TableField(fill = FieldFill.INSERT)
    private String user;

    @Schema(description = "负责人名字")
    @TableField(exist = false)
    private  String headName;

    @Schema(description = "负责人联系电话")
    @TableField(exist = false)
    private  String headPhone;


    @Schema(description = "项目所属组织")
    @TableField(fill = FieldFill.INSERT)
    private String org;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    @Schema(description = "收货联系人")
    private  String consignee;

    @Schema(description = "收货电话")
    private  String phone;

    @Schema(description = "收货单位")
    private  String unit;

    @Schema(description = "收货地址")
    private  String  address;

    @Schema(description = "指定物流信息")
    private  String logisticsCategory;

    @Schema(description = "发货备注")
    private   String deliveryNote;

    @Schema(description = "流程编号")
    private  String processId;

    @Schema(description = "标本类型")
    private  String specimenCategory;

    @Schema(description = "品牌名称")
    private  String specimenName;

    @Schema(description = "项目地区")
    private  String area;
    @Schema(description = "项目详细地址")
    private  String detailsAddress;

    @Schema(description = "项目编号")
    private  String projectCode;

    @Trans(type = TransType.SIMPLE,target = SettlementAccount.class, ref ="accountName", fields = {"accountName"})
    private  String accountId;

    @TableField(exist = false)
    private  String accountName;

    private  String payerCategory;

    private  BigDecimal freight;

    private  String freightCategory;

    @Schema(description = "成交时间")
    private  Date  completionDate;


    @Schema(description = "回扣金额")
    private  BigDecimal  rebateAmount;

    /**
     * 客户成交次数
     */
    @Schema(description = "客户成交批号")
    private  BigDecimal     dealAmount;


    @Schema(description = "历史订单，历史已收款金额不计入结算账户")
    private  BigDecimal historyAmount;



    //乐观锁插件
    @Schema(description = "乐观锁版本号")
    @Version
    private Integer version;


    @TableField(exist = false)
    private List<ReturnOrder> returnOrders;

    @TableField(exist = false)
    private List<BizSaleProjectProductItem> productList;




    //累计退款金额
    @Schema(description = "累计退款金额")
    private BigDecimal totalReturnAmount;

    //累计退货金额
    @Schema(description = "退货累计变更金额")
    private BigDecimal   totalRefundAmount;


    @Schema(description = "作废原因")
    private  String repealContent;


    @Schema(description = "特殊销售项目")
    private String specialType;




}
