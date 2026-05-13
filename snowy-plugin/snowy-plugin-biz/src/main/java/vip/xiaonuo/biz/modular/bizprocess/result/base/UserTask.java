package vip.xiaonuo.biz.modular.bizprocess.result.base;


import cn.hutool.core.lang.Dict;
import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.TransPojo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Getter
@Setter
public class UserTask   implements Serializable, TransPojo {

    /** 流程实例ID */
    @Schema(description = "流程实例ID")
    private String instanceId;

    /** 流程类别 */
    @Schema(description = "流程类别")
    private String category;

    @Schema(description = "任务编号")
    private  String id;

    /** 发起人ID */
    @Schema(description = "发起人ID")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "createUser", ref = "promoterName")
    private String promoterId;


    @Schema(description = "发起人名称")
    private String promoterName;



    @Schema(description = "流程标题")
    private  String title;


    @Schema(description = "流程备注")
    private  String remark;

    @Schema(description = "创建时间")
    private Date createTime;


    @Schema(description = "完成时间")
    private Date endTime;


    @Schema(description = "任务变量")
    private Map variable;


    @Schema(description = "任务状态")
    private  String status;



    @Schema(description = "流程启动用户所在组织信息")
    List<Tree<String>> startOrgTree;








}
