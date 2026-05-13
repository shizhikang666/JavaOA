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
package vip.xiaonuo.biz.modular.saleprojectproductinfo.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 软件打包表实体
 *
 * @author 李治磊
 * @date  2025/01/22 11:02
 **/
@Getter
@Setter
@TableName("biz_sale_project_product_info")
public class BizSaleProjectProductInfo extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 产品id */
    @Schema(description = "产品id")
    private String productId;

    /** 目标产品 */
    @Schema(description = "目标产品")
    private String targetId;

    /** 内容 */
    @Schema(description = "内容")
    private String contentText;


    private String remark;
    private String alias;
    private String versionType;
    private String versionRemark;
    private String abbreviation;
    private String hardware;
    private String oldCode;



    /** 删除标志 */
    @Schema(description = "删除标志")
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;

    /** 扩展内容 */
    @Schema(description = "扩展内容")
    private String extJson;


}
