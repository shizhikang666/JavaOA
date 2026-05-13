package vip.xiaonuo.sys.modular.sysConfig.result;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public class BaseSysConfig {
    @Schema(description = "流程设置")
     @NotNull(message = "基本配置不能为空")
    Map<String,ProcessConfig> processConfigMap ;




}
