package vip.xiaonuo.biz.modular.saleproject.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizProjectEditVisibilityParam {

    @NotNull(message = "项目编号不能为空")
    String projectId;

    @NotNull(message = "显示状态")
    String visibilityState;


    @NotBlank(message = "项目标本状态不能为空！")
    String specimenCategory;

    @Schema(description = "品牌名称类型")
    private String specimenName;
}
