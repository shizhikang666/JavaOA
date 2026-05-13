package vip.xiaonuo.biz.modular.customer.result;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import vip.xiaonuo.biz.modular.customer.entity.Customer;
import vip.xiaonuo.biz.modular.followup.entity.CustomerFollowUp;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class CustomerDetail {
    private Customer customer;
    private List<CustomerFollowUp> customerFollowUps;

}
