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
package vip.xiaonuo.biz.modular.ccrecords.entity;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 抄送记录表实体
 *
 * @author 李治磊
 * @date  2024/08/12 11:08
 **/
@Getter
@Setter
@TableName("biz_cc_records")
public class BizCcRecords extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 标题 */
    @Schema(description = "标题")
    private String title;


    /** 流程iD */
    @Schema(description = "流程iD")
    private String processId;


    /** 发起人ID */
    @Schema(description = "发起人ID")
    @TableField(fill = FieldFill.INSERT)
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "createUser", ref = "promoterName")
    private String promoterId;

    @Schema(description = "发起人名称")
    @TableField(exist = false)
    private String promoterName;


    /** 流程实例ID */
    @Schema(description = "流程实例ID")
    private String instanceId;

    /** 流程类别 */
    @Schema(description = "流程类别")
    private String category;


    @Schema(description = "所属用户")
    private  String user;

    /** 扩展信息,存放json */
    @Schema(description = "扩展信息,存放json")
    private String extJson;






}
