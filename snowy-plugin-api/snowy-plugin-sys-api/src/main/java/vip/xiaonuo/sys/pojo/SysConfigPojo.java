package vip.xiaonuo.sys.pojo;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class SysConfigPojo {

    Map<String, ProcessConfigPojo> processConfigMap ;
}

