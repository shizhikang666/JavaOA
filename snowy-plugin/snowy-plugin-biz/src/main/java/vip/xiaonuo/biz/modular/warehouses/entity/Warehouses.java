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
package vip.xiaonuo.biz.modular.warehouses.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 系统仓库表实体
 *
 * @author 李治磊
 * @date  2024/07/19 09:37
 **/
@Getter
@Setter
@TableName(value = "warehouses",autoResultMap = true)
public class Warehouses extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 仓库名称 */
    @Schema(description = "仓库名称")
    private String name;

    /** 仓库编码 */
    @Schema(description = "仓库编码")
    private String code;

    /** 仓库地址 */
    @Schema(description = "仓库地址")
    private String address;

    /** 排序码 */
    @Schema(description = "排序码")
    private Integer sortCode;

    @TableField(fill = FieldFill.INSERT)
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", alias = "user", refs = {"headName"},fields = {"name"})
    @Schema(description = "所属用户ID")
    private String user;

    @Schema(description = "所属用户名称")
    @TableField(exist = false)
    private  String headName;

    @Schema(description = "所属机构")
    @Trans(type = TransType.SIMPLE, target = BizOrg.class, fields = "name", alias = "org", ref = "orgName")
    @TableField(fill = FieldFill.INSERT)
    private  String org;
    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    @TableField(exist = false)
    private String orgName;




}
