package vip.xiaonuo.biz.modular.user.param;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class BizUserQueryParam {
        private String name;
        private  String nickname;
        private  String orgId;


}
