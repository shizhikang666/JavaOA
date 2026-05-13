package vip.xiaonuo.biz.modular.bizprocess.result.base;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
public class BizProcessQueryResult {
    String variable;
    List<String> processIdList;
    HashMap<String,Object> variableMap;
}
