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
package vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 事项日志评论表实体
 *
 * @author 李治磊
 * @date  2025/02/07 09:12
 **/
@Getter
@Setter
@TableName("biz_team_project_task_comment")
public class BizTeamProjectTaskComment extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 事项ID */
    @Schema(description = "事项ID")
    private String teamProjectTaskId;


    @Schema(description = "任务编号")
    private  String teamProjectId;

    /** 内容 */
    @Schema(description = "内容")
    private String contentText;

    /** 类型 log or comment */
    @Schema(description = "类型 log or comment")
    private String category;

    /** 删除标志 */
    @Schema(description = "删除标志")
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;

    /** 扩展内容 */
    @Schema(description = "扩展内容")
    private String extJson;


    @Schema(description = "创建人")
    @TableField(fill = FieldFill.INSERT)
    @Trans(type = TransType.SIMPLE, target = BizUser.class,
            fields = {"name","avatar"},
            refs = {"createUserName","avatar"})
    private String createUser;

    /** 创建人名称 */
    @Schema(description = "创建人名称")
    @TableField(exist = false)
    private String createUserName;

    @TableField(exist = false)
    private  String avatar;

}
