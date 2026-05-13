package vip.xiaonuo.biz.modular.saleproject.result;


import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.TransPojo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.Id;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;


@Getter
@Setter
@Accessors(chain = true)
public class BizSaleProjectCostItem  implements TransPojo {
    Map<String, Object> transMap=new HashMap<>();
    @Trans(type = TransType.SIMPLE,target = BizProduct.class,refs={
            "productName"
    },fields = {
            "productName"
    })
    private  String productId;
    private  String productName;
    @Schema(description = "数量")
    private BigDecimal amount;
    @Schema(description = "平均采购单价")
    private  BigDecimal avgUnitAmount;
}
