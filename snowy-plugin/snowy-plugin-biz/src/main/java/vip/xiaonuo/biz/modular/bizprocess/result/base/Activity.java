package vip.xiaonuo.biz.modular.bizprocess.result.base;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class Activity {

    @Schema(description = "任务编号")
    private  String taskId;

    @Schema(description = "活动分类")
    private String category;

    @Schema(description = "流程key")
    private String processKey;


    @Schema(description = "活动变量")
    private Map<String,Object> variables;

}
