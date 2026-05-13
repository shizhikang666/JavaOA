package vip.xiaonuo.sys.modular.sysConfig.result;


import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ProcessConfig {
     Boolean open =true;
     List<String> approveUserIdList = new ArrayList<>();
     List<String> copyUserIdList = new ArrayList<>();
     String  treasurer;
     String procure;
}
