package vip.xiaonuo.biz.modular.bizrelation.param;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class BizRelaQueryParam {

    private  String targetId;
    private  String objectId;
    private  String category;
}

