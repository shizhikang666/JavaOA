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
package vip.xiaonuo.biz.modular.bizproduct.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.anno.TransDefaultSett;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 产品管理实体
 *
 * @author 李治磊
 * @date  2024/07/20 20:18
 **/
@Getter
@Setter
@TableName("biz_product")
@TransDefaultSett(isUseCache = true)
public class BizProduct  extends CommonTenantEntity {

    /**
     * ID
     */
    @TableId
    @Schema(description = "ID")
    private String id;

    /**
     * 产品名称
     */
    @Schema(description = "产品名称")
    private String productName;

    /**
     * 产品分类
     */
    @Schema(description = "产品分类")
    private String productCategory;

    /**
     * 安全库存
     */
    @Schema(description = "安全库存")
    private BigDecimal safetyStock;

    /**
     * 采购价格
     */
    @Schema(description = "采购价格")
    private BigDecimal purchasePrice;

    /**
     * 销售价格
     */
    @Schema(description = "销售价格")
    private BigDecimal salePrice;

    /**
     * 最低售价
     */
    @Schema(description = "最低售价")
    private BigDecimal minPrice;

    /**
     * 类别 单品 套件
     */
    @Schema(description = "类别 单品 套件")
    private String category;

    @Schema(description = "规格")
    private  String specs;

    @Schema(description = "账户所属组织所属组织")
    @TableField(fill = FieldFill.INSERT)
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.org.entity.SysOrg", fields = "name", alias = "org", ref = "orgName")
    private  String org;

    @TableField(exist = false)
    private  String orgName;

    private String coverImage;
    // 对应 COVER_IMAGE 列
    private String reconciliationType;  // 对应 RECONCILIATION_TYPE 列
    private BigDecimal reconciliationAmount; // 对应 RECONCILIATION_AMOUNT 列

    private  String status;



}
