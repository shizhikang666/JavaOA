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
package vip.xiaonuo.biz.modular.followup.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.customer.entity.Customer;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.util.Date;

/**
 * 客户跟踪记录实体
 *
 * @author 李治磊
 * @date  2024/07/24 18:10
 **/
@Getter
@Setter
@TableName("customer_follow_up")
public class CustomerFollowUp extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** CUSTOMER_ID */

    @Trans(type = TransType.SIMPLE, target= Customer.class, fields = {"name"}, alias = "customerId", refs = {"customerName"},sort = 3)
    @Schema(description = "CUSTOMER_ID")
    private String customerId;


    @Schema(description = "客户名称")
    @TableField(exist = false)
    private String customerName;

    /** 跟进时间 */
    @Schema(description = "跟进时间")
    private Date followUpTime;

    /** 内容 */
    @Schema(description = "内容")
    private String content;


    /** 创建人 */
    @Schema(description = "创建人")
    @TableField(fill = FieldFill.INSERT)
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = {"name","avatar","orgId"}, alias = "createUser", refs = {"createUserName","avatar","createUserOrgId"},sort = 0)
    private String createUser;





    /** 创建人名称 */
    @Schema(description = "创建人名称")
    @TableField(exist = false)
    private String createUserName;


    @Schema(description = "创建人头像")
    @TableField(exist = false)
    private  String  avatar;


    @Schema(description = "创建人部门编号")
    @TableField(exist = false)
    @Trans(type = TransType.SIMPLE, target = BizOrg.class, fields = "name", alias = "org", ref = "createUserOrgName",sort = 1)
    private  String createUserOrgId;




    @Schema(description = "创建人部门")
    @TableField(exist = false)
    private  String  createUserOrgName;

    /** 扩展信息 存放附件 */
    @Schema(description = "扩展信息 存放附件")
    private String extJson;
}
