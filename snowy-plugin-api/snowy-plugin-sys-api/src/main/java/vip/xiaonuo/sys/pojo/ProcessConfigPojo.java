package vip.xiaonuo.sys.pojo;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ProcessConfigPojo {
    Boolean open = true;
    List<String> approveUserIdList = new ArrayList<>();
    List<String> copyUserIdList = new ArrayList<>();
    String treasurer;
}
