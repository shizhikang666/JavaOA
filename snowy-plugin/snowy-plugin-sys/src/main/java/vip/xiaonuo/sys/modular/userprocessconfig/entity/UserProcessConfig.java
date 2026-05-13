package vip.xiaonuo.sys.modular.userprocessconfig.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class UserProcessConfig {

    String processName;
    List<String> approveUserIdList = new ArrayList<>();
    List<String> copyUserIdList = new ArrayList<>();
    String  treasurer;
    String procure;

}




