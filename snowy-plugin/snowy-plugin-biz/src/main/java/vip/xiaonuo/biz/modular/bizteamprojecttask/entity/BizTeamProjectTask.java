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
package vip.xiaonuo.biz.modular.bizteamprojecttask.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizteamproject.entity.BizTeamProject;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 事项任务表实体
 *
 * @author 李治磊
 * @date  2025/02/07 09:10
 **/
@Getter
@Setter
@TableName("biz_team_project_task")
public class BizTeamProjectTask  extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 团队编号 */
    @Schema(description = "团队编号")
    @Trans(type = TransType.SIMPLE,target = BizTeamProject.class,refs = {"name"},fields = {"teamProjectName"})
    private String teamProjectId;

    @TableField(exist = false)
    @Schema(description = "项目名称")
    private String  teamProjectName;



    /** 事项状态 */
    @Schema(description = "事项状态")
    private String status;

    private  String teamProjectTaskCategoryId;

    @Schema(description = "任务进度")
    private Integer  progress ;
    @Schema(description = "任务标题")
    private  String title;


    /** 任务目标 */
    @Schema(description = "任务目标")
    private String contentText;

    @Schema(description = "创建人")
    @TableField(fill = FieldFill.INSERT)
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser",
            fields = {"name","avatar"},
            alias = "createUser",
            refs = {"createUserName","createUserAvatar"})
    private String createUser;

    /** 创建人名称 */
    @Schema(description = "创建人名称")
    @TableField(exist = false)
    private String createUserName;

    /** 创建人名称 */
    @Schema(description = "创建人名称")
    @TableField(exist = false)
    private String createUserAvatar;

    @Version
    private  Integer version;


}
