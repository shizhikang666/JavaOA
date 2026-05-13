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
package vip.xiaonuo.biz.modular.salesprojectfieldchangelog.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 销售项目字段变更日志表实体
 *
 * @author 李治磊
 * @date  2026/01/26 16:57
 **/
@Getter
@Setter
@TableName("sales_project_field_change_log")
public class SalesProjectFieldChangeLog extends CommonTenantEntity {

    /** 主键ID */
    @TableId
    @Schema(description = "主键ID")
    private String id;

    /** 销售项目ID */
    @Schema(description = "销售项目ID")
    private String objectId;

    /** 字段名称 */
    @Schema(description = "字段名称")
    private String fieldName;

    /** 字段显示名称 */
    @Schema(description = "字段显示名称")
    private String fieldLabel;

    /** 修改前值 */
    @Schema(description = "修改前值")
    private String beforeValue;

    /** 修改后值 */
    @Schema(description = "修改后值")
    private String afterValue;

    /** 变更原因 */
    @Schema(description = "变更原因")
    private String changeReason;


}
