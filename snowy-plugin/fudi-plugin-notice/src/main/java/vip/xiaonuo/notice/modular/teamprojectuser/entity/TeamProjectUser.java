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
package vip.xiaonuo.notice.modular.teamprojectuser.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.util.List;

/**
 * 团队项目表实体
 *
 * @author 李治磊
 * @date  2025/01/18 16:35
 **/
@Getter
@Setter
@TableName("biz_team_project_user")
public class TeamProjectUser extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;


    /** 团队编号 */
    @Schema(description = "团队编号")
    private String teamProjectId;


    /** 所属用户 */
    @Schema(description = "所属用户")
    @Trans(
            type = TransType.RPC,
            targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser",
            fields = {"name","avatar"},
            alias = "user",
            refs = {"headName","avatar"})
    private String userId;




    @TableField(exist = false)
    private  String headName;


    @TableField(exist = false)
    private  String avatar;


    @Schema(description = "角色标识")
    private  String roleType;


    @TableField(exist = false)
    private  String roleName;

    //身份所拥有的权限
    @TableField(exist = false)
    private List<String> permissionCode;




}
