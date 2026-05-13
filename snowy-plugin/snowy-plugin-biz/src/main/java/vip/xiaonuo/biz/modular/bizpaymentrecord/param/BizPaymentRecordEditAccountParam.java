package vip.xiaonuo.biz.modular.bizpaymentrecord.param;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizPaymentRecordEditAccountParam {
    @NotBlank(message = "编号不能为空！")
    private  String id;


    @NotBlank(message = "目标账号不能为空")
    private  String targetId;


    @NotBlank(message = "原账号不能为空")
    private  String currentTargetId;


}
