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
package vip.xiaonuo.biz.modular.bizleaveapplication.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 请假出差单编辑参数
 *
 * @author 李治磊
 * @date  2024/10/30 16:38
 **/
@Getter
@Setter
public class BizLeaveApplicationEditParam {

    /** ID */
    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 请假userId */
    @Schema(description = "请假userId", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "userId不能为空")
    private String userId;

    /** 流程iD */
    @Schema(description = "流程iD", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "processId不能为空")
    private String processId;

    /** 请假类型（如年假、病假、事假等） */
    @Schema(description = "请假类型（如年假、病假、事假等）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "category不能为空")
    private String category;

    /** 天数 */
    @Schema(description = "天数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "amount不能为空")
    private BigDecimal amount;

    /** 请假原因 */
    @Schema(description = "请假原因", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "remark不能为空")
    private String remark;

    /** 请假开始日期 */
    @Schema(description = "请假开始日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "startTime不能为空")
    private Date startTime;

    /** 请假结束日期 */
    @Schema(description = "请假结束日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "endTime不能为空")
    private Date endTime;

}
