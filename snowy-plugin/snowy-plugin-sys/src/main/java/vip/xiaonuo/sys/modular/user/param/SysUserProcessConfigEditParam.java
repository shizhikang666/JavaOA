package vip.xiaonuo.sys.modular.user.param;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.sys.modular.userprocessconfig.entity.UserProcessConfig;

import java.util.List;

@Getter
@Setter
public class SysUserProcessConfigEditParam {
    @NotEmpty
    List<UserProcessConfig> config;
}
