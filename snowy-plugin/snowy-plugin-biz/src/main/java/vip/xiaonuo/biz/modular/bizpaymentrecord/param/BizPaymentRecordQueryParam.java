package vip.xiaonuo.biz.modular.bizpaymentrecord.param;

import com.alibaba.excel.annotation.format.DateTimeFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class BizPaymentRecordQueryParam {

        private String objectId;
        private String targetId;

        private String settlementCategory;

        private String payerStartTime;

        private String payerEndTime;
        private List<String> objectIds;



}
