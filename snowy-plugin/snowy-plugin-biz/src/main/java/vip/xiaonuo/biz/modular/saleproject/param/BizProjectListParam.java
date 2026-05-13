package vip.xiaonuo.biz.modular.saleproject.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class BizProjectListParam {


    /** 项目名称 */
    @Schema(description = "项目名称")
    private String projectName;

    @Schema(description = "项目编号")
    private String projectCode;

    @Schema(description = "所属组织机构")
    private  String orgId;

    /** 项目状态 */
    @Schema(description = "项目状态")
    private List<String> projectState;

    /** 付款状态 */
    @Schema(description = "付款状态")
    private List<String> playState;

    /** 项目显示状态 */
    @Schema(description = "项目显示状态")
    private String visibility;

    /** 累计金额 */
    @Schema(description = "累计金额")
    private BigDecimal totalPrice;

    /** 累计收款金额 */
    @Schema(description = "累计收款金额")
    private BigDecimal amountCollected;

    /** 类别直采||默认 */
    @Schema(description = "类别直采||默认")
    private String projectCategory;

    /** 项目负责人 */
    @Schema(description = "项目负责人")
    private String user;

    /** 创建时间开始 */
    @Schema(description = "创建时间开始")
    private String startCreateTime;

    /** 创建时间结束 */
    @Schema(description = "创建时间结束")
    private String endCreateTime;

    /** 创建时间开始 */
    @Schema(description = "创建时间开始")
    private String startCompletionTime;

    /** 创建时间结束 */
    @Schema(description = "创建时间结束")
    private String endCompletionTime;




    /** 排序字段 */
    @Schema(description = "排序字段，字段驼峰名称，如：userName")
    private String sortField;

    /** 排序方式 */
    @Schema(description = "排序方式，升序：ASCEND；降序：DESCEND")
    private String sortOrder;

    /** 关键词 */
    @Schema(description = "关键词")
    private String searchKey;

    /** 项目所属客户编号 */
    @Schema(description = "项目所属客户编号")
    private String customer;




}
