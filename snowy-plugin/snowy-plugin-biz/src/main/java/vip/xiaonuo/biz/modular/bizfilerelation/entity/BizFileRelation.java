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
package vip.xiaonuo.biz.modular.bizfilerelation.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.TransPojo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 业务文件关系实体
 *
 * @author 李治磊
 * @date  2024/09/02 16:59
 **/
@Getter
@Setter
@TableName("biz_file_relation")
public class BizFileRelation    implements Serializable, TransPojo {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 对象ID */
    @Schema(description = "对象ID")

    private String objectId;

    /** fileID */
    @Schema(description = "fileID")
    @Trans(type = TransType.SIMPLE, target = BizFile.class, fields = {"downloadPath","thumbnail","sizeKb","suffix","name"},
            refs ={"downloadPath","thumbnail","sizeKb","suffix","name"})
    private String targetId;


    @TableField(exist = false)
    private  String downloadPath;

    @TableField(exist = false)
    @Schema(description = "")
    private String thumbnail;

    @TableField(exist = false)
    @Schema(description = "")
    private String sizeKb;

    @TableField(exist = false)
    @Schema(description = "")
    private String suffix;


    @TableField(exist = false)
    @Schema(description = "")

    private  String name;


    /** 分类 */
    @Schema(description = "分类")
    private String category;

    /** 文件名称 */
    @Schema(description = "文件名称")
    private String fileName;

    /** 删除标志 */
    @JsonIgnore
    @TableLogic
    @Schema(description = "删除标志")
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /** 创建人 */
    @Schema(description = "创建人")
    @TableField(fill = FieldFill.INSERT)
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = {"name","avatar"}, refs = {"createUserName","avatar"})
    private String createUser;

    /** 创建人名称 */
    @Schema(description = "创建人名称")
    @TableField(exist = false)
    private String createUserName;

    @Schema(description = "创建人头像")
    @TableField(exist = false)
    private String avatar;




    @Schema(description = "公司编码")
    @TableField(fill = FieldFill.INSERT,updateStrategy = FieldStrategy.NOT_NULL)
    private  String tenantId;



}
