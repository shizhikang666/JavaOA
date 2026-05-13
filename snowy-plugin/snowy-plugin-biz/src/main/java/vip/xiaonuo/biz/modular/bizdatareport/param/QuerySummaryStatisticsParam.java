package vip.xiaonuo.biz.modular.bizdatareport.param;


import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class QuerySummaryStatisticsParam {

    @NotNull
    private Date year;


}
