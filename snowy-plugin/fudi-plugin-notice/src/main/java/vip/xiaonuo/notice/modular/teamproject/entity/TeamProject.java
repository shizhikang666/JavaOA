package vip.xiaonuo.notice.modular.teamproject.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.util.Date;
@Getter
@Setter
@TableName("biz_team_project")
public class TeamProject  extends CommonTenantEntity {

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
