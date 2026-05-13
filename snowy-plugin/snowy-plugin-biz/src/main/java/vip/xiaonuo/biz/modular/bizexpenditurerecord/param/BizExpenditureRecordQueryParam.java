package vip.xiaonuo.biz.modular.bizexpenditurerecord.param;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;
import java.util.List;


@Getter
@Setter
@Accessors(chain = true)
public class BizExpenditureRecordQueryParam {


    private  String objectId;

    private String targetId;

    private String settlementCategory;

    private String payerStartTime;
    private String payerEndTime;

    private List<String> objectIds;




}
