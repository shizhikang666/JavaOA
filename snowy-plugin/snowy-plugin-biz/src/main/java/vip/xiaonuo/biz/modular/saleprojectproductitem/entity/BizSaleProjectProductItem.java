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
package vip.xiaonuo.biz.modular.saleprojectproductitem.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.apache.tika.config.Field;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.entity.SaleProjectProductItemRelation;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 销售项目产品子表实体
 *
 * @author 李治磊
 * @date  2024/07/30 11:04
 **/
@Getter
@Setter
@TableName("biz_sale_project_product_item")
public class BizSaleProjectProductItem extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 项目编号 */
    @Schema(description = "项目编号")
    private String projectId;

    /** 产品编号 */
    @Schema(description = "产品编号")
    @Trans(type = TransType.SIMPLE,target = BizProduct.class,
            fields = {"productName","productCategory","category","specs","purchasePrice"},refs = {"productName","productCategory","productSysCategory","productSpecs","productPurchasePrice"},
            sort = 0
    )
    private String productId;


    @Schema(description = "产品名称")
    @TableField(exist = false)
    private String productName;


    @Schema(description = "产品系统分类 单品 套件")
    @TableField(exist = false)
    private String productSysCategory;





    @Schema(description = "产品分类")
    @TableField(exist = false)
    private String productCategory;



    @Schema(description = "产品规格")
    @TableField(exist = false)
    private String productSpecs;


    @Schema(description = "采购价格")
    @TableField(exist = false)
    private  BigDecimal productPurchasePrice;

    /** 类别 */
    @Schema(description = "订单类别")
    private String category;

    /** 状态 */
    @Schema(description = "订单状态")
    private String state;

    /** 数量 */
    @Schema(description = "数量")
    private BigDecimal number;

    /** 单价 */
    @Schema(description = "单价")
    private BigDecimal unitPrice;

    /** 优惠率 */
    @Schema(description = "优惠率")
    private BigDecimal discountRate;

    /** 金额 */
    @Schema(description = "金额")
    private BigDecimal price;

    @Schema(description = "备注")
    private  String remark;

    @Schema(description = "已发货数量")
    private  BigDecimal delivery;


    @Schema(description = "补发订单")
    private String projectReissueOrderId;

    @Version
    private  Integer version;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;


    private  String mark;

    @TableField(exist = false)
    private List<SaleProjectProductItemRelation> children;
}
