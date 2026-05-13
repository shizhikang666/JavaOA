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
package vip.xiaonuo.biz.modular.bizteamproject.entity;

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
 * 待办事项管理实体
 *
 * @author 李治磊
 * @date  2025/01/18 15:51
 **/
@Getter
@Setter
@TableName("biz_team_project")
public class BizTeamProject extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 项目名称 */
    @Schema(description = "项目名称")
    private String name;

    /** 项目描述 */
    @Schema(description = "项目描述")
    private String description;

    /** 项目状态 */
    @Schema(description = "项目状态")
    private String projectStatus;

    /** 完成结束时间 */
    @Schema(description = "完成结束时间")
    private Date completionTime;

    /** 所属用户 */
    @TableField(fill = FieldFill.INSERT)
    @Schema(description = "项目负责人")
    @Trans(
            type = TransType.RPC,
            targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser",
            fields = {"name","avatar"},
            alias = "user",
            refs = {"headName","avatar"})
    private String user;
    @TableField(exist = false)
    private  String headName;

    @TableField(exist = false)
    private  String avatar;

    /** 所属部门 */
    @TableField(fill = FieldFill.INSERT)
    @Schema(description = "所属部门")
    private String org;

    @Version
    @Schema(description = "乐观锁标记")
    private Integer version;

}
