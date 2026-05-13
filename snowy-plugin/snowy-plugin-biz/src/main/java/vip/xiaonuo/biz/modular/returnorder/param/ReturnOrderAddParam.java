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
package vip.xiaonuo.biz.modular.returnorder.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import vip.xiaonuo.biz.modular.returnorderitem.param.ReturnOrderItemAddParam;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 退货单表添加参数
 *
 * @author 李治磊
 * @date  2024/12/16 11:16
 **/
@Getter
@Setter
public class ReturnOrderAddParam {

    @NotBlank
    private  String projectId;
    /** 退回金额 */
    @Schema(description = "退回金额")
    @DecimalMin(value = "0")
    private BigDecimal amount;
    /** 流程编号 */
    @Schema(description = "流程编号")
    private String processId;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 退回仓库 */
    @Schema(description = "退回仓库")
    @NotBlank
    private String warehousesId;

    /** 物流类型 */
    @Schema(description = "物流类型")
    private String logisticsCategory;

    /** 物流编号 */
    @Schema(description = "物流编号")
    private String logisticsId;


    /** 经办用户 */
    @Schema(description = "经办用户")
    private String user;

    /** 所属组织 */
    @Schema(description = "所属组织")
    private String org;


    @Schema(description = "关联发货子单")
     @NotEmpty
    List<ReturnOrderItemAddParam> productList;


}
