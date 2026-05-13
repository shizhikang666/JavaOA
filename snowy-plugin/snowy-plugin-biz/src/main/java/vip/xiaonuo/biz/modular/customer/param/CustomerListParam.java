package vip.xiaonuo.biz.modular.customer.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerListParam {


    /** 客户名称 */
    @Schema(description = "客户名称")
    private String name;

    /** 联系人 */
    @Schema(description = "联系人")
    private String contacts;

    /** 联系电话 */
    @Schema(description = "联系电话")
    private String phone;

    /** 详细地址 */
    @Schema(description = "详细地址")
    private String detailsAddress;

    /** 客户地区 */
    @Schema(description = "客户地区")
    private String address;

    /** 状态 */
    @Schema(description = "状态")
    private String status;

    @Schema(description = "所属用户")
    private  String headName;


    @Schema(description = "来源")
    private  String sourceType;


    @Schema(description = "是否使用重复数据")
    private Boolean showRepeat;

    @Schema(description = "创建人名称")
    private String createUserName;

    @Schema(description = "所属组织")
    private  String orgId;
}
