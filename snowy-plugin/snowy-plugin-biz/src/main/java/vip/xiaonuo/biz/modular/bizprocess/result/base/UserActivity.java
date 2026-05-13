package vip.xiaonuo.biz.modular.bizprocess.result.base;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserActivity {

    @Schema(description = "流程分类")
    String category;

    @Schema(description = "流程名称")
    String name;

    @Schema(description = "流程任务详细信息")
    List<UserTaskDetail> taskDetailList;
}
