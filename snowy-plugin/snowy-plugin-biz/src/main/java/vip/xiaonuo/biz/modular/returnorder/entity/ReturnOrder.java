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
package vip.xiaonuo.biz.modular.returnorder.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.returnorderitem.entity.ReturnOrderItem;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.warehouses.entity.Warehouses;
import vip.xiaonuo.common.pojo.CommonTenantEntity;
import vip.xiaonuo.tenants.core.pojo.BaseTenant;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 退货单表实体
 *
 * @author 李治磊
 * @date  2024/12/16 11:16
 **/
@Getter
@Setter
@TableName("return_order")
public class ReturnOrder  extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 项目编号 */
    @Schema(description = "项目编号")
    @Trans(type = TransType.SIMPLE, target = BizSaleProject.class, fields = "projectName", alias = "projectName", ref = "projectName")
    private String projectId;

    @Schema(description = "项目名称")
    @TableField(exist = false)
    private String projectName;


    /** 退回金额 */
    @Schema(description = "退回金额")
    private BigDecimal amount;

    /** 退回状态 */
    @Schema(description = "退回状态")
    private String state;

    /** 流程编号 */
    @Schema(description = "流程编号")
    private String processId;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 退回仓库 */
    @Schema(description = "退回仓库")
    @Trans(type = TransType.SIMPLE, target = Warehouses.class, fields = "name", alias = "name", ref = "warehouseName")
    private String warehousesId;


    @TableField(exist = false)
    private  String warehouseName;

    /** 物流类型 */
    @Schema(description = "物流类型")
    private String logisticsCategory;

    /** 物流编号 */
    @Schema(description = "物流编号")
    private String logisticsId;


    @TableField(fill = FieldFill.INSERT)
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "user", ref = "headName")
    private String user;


    @TableField(exist = false)
    private String headName;


    /** 所属组织 */
    @TableField(fill = FieldFill.INSERT)
    @Schema(description = "所属组织")
    private String org;


    @TableField(exist = false)
    @Schema(description = "退回单列表")
    private List<ReturnOrderItem> productList;


}
