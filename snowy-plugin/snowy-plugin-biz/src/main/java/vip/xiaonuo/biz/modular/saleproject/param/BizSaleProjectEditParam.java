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
package vip.xiaonuo.biz.modular.saleproject.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 销售项目编辑参数
 *
 * @author 李治磊
 * @date  2024/07/26 19:45
 **/
@Getter
@Setter
public class BizSaleProjectEditParam {

    /** ID */
    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 项目名称 */
    @Schema(description = "项目名称")
    private String projectName;

    /** 项目显示状态 */
//    @Schema(description = "项目显示状态")
//    private String visibility;

    /** 类别直采||默认 */
    @Schema(description = "类别直采||默认")
    private String projectCategory;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    @Schema(description = "项目地区")
    private  String area;
    @Schema(description = "项目详细地址")
    private  String detailsAddress;

    @Schema(description = "项目编号")
    private  String projectCode;


//
//    String specimenCategory;
//
//
//    private String specimenName;



}
