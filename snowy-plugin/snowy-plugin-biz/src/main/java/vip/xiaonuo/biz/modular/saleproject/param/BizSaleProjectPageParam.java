/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.biz.modular.saleproject.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 销售项目查询参数
 *
 * @author 李治磊
 * @date  2024/07/26 19:45
 **/
@Getter
@Setter
public class BizSaleProjectPageParam {

    /** 当前页 */
    @Schema(description = "当前页码")
    private Integer current;

    /** 每页条数 */
    @Schema(description = "每页条数")
    private Integer size;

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

    /** 项目名称 */
    @Schema(description = "项目名称")
    private String projectName;

    @Schema(description = "客户名称")
    private  String  customerName;

    @Schema(description = "项目编号")
    private String projectCode;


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

    @Schema(description = "成交时间开始")
    private String startCompletionTime;

    /** 创建时间结束 */
    @Schema(description = "成交时间结束")
    private String endCompletionTime;


    @Schema(description = "指定部门")
    private  String orgId;

    @Schema(description = "客户来源")
    private List<String>  customerSourceType;

    @Schema(description = "是否显示已作废项目")
    private  Boolean showDiscard;

    @Schema(description = "有无回扣")
    private  Boolean kickback;


    @Schema(description = "有无案例")
    private  Boolean isCase;


    @Schema(description = "是否报销公开类型")
    private  String specialType;


}
