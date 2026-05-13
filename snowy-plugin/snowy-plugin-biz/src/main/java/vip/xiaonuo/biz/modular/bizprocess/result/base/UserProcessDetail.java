package vip.xiaonuo.biz.modular.bizprocess.result.base;


import cn.hutool.core.lang.tree.Tree;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.user.entity.BizUser;

import javax.swing.tree.TreeNode;
import java.util.List;

@Getter
@Setter
public class UserProcessDetail {
    UserProcess userProcess;

    @Schema(description = "启动用户")
    BizUser startUser;

    @Schema(description = "流程启动用户所在组织信息")
    List<Tree<String>> startOrgTree;

    @Schema(description = "抄送用户")
    List<BizUser> ccUser;


    @Schema(description = "用户活动列表")
    List<UserActivity> userActivityList;







}


