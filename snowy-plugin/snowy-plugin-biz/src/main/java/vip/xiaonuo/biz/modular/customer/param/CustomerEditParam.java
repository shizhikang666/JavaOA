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
package vip.xiaonuo.biz.modular.customer.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.joda.time.DateTime;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 客户编辑参数
 *
 * @author 李治磊
 * @date  2024/07/16 15:50
 **/
@Getter
@Setter
public class CustomerEditParam {

    /** ID */
    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 客户名称 */
    @Schema(description = "客户名称")
    private String name;

    /** 联系人 */
    @Schema(description = "联系人")
    private String contacts;

    /** 联系电话 */
    @Schema(description = "联系电话")
    private String phone;

    /** 详细地址 */
    @Schema(description = "详细地址")
    private String detailsAddress;

    /** 客户地区 */
    @Schema(description = "客户地区")
    private String address;

    /** 客户来源 */
    @Schema(description = "客户来源")
    private String sourceType;

    /** 客户类型 */
    @Schema(description = "客户类型")
    private String customType;

    /** 状态 */
    @Schema(description = "状态")
    private String status;

    /** 排序编码 */
    @Schema(description = "排序编码")
    private Integer sortCode;

    @Schema(description = "营业执照")
    @NotBlank(message = "请上传营业执照")
    private  String fileId;

    @Schema(description = "备注")
    private  String remark;




    @Schema(description = "首次联系实际")
    private Date firstContactTime; // 首次联系时间

}
