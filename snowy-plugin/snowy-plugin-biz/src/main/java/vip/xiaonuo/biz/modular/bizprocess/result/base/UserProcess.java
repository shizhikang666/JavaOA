package vip.xiaonuo.biz.modular.bizprocess.result.base;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.TransPojo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

@Getter
@Setter
public class UserProcess implements Serializable, TransPojo {


    /** 流程实例ID */
    @Schema(description = "流程ID")
    private String id;



    @Schema(description = "启动用户")
    @Trans(
            type = TransType.RPC,
            targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser",
            fields = {"name","avatar"},
            refs = {"headName","avatar"})
    @TableField(fill = FieldFill.INSERT)
    private  String startUserId;


    private  String headName;
    private  String avatar;



    /** 流程类别 */
    @Schema(description = "流程类别")
    private String category;

    @Schema(description = "流程标题")
    private  String title;


    @Schema(description = "流程状态")
    private String status;



    @Schema(description = "创建时间")
    private Date createTime;


    @Schema(description = "完成时间")
    private Date endTime;


    @Schema(description = "流程实例编号")
    private  String instanceId;

    @Schema(description = "备注")
    private String  remark;


    @Schema(description = "是否可以修改")
    private Boolean  isEdit;

    @Schema(description = "流程变量")
    private Map  variable;





}
