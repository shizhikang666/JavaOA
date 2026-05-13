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
package vip.xiaonuo.biz.modular.bizexpenditurerecord.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 支出记录表查询参数
 *
 * @author 李治磊
 * @date  2024/09/14 09:53
 **/
@Getter
@Setter
public class BizExpenditureRecordPageParam {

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

    /** 对象编号 */
    @Schema(description = "对象编号")
    private String objectId;

    /** 支出账号编号 */
    @Schema(description = "支出账号编号")
    private String targetId;

    /** 流水编号 */
    @Schema(description = "流水编号")
    private String serialId;

    /** 流程实例编号 */
    @Schema(description = "流程实例编号")
    private String processId;

    /** 结算分类 */
    @Schema(description = "结算分类")
    private List<String> settlementCategory;

    /** 收款人 */
    @Schema(description = "收款人")
    private String payer;

    /** 开户行 */
    @Schema(description = "开户行")
    private String bankName;

    /** 银行账户 */
    @Schema(description = "银行账户")
    private String bankAccount;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 付款时间开始 */
    @Schema(description = "付款时间开始")
    private String startPayerTime;

    /** 付款时间结束 */
    @Schema(description = "付款时间结束")
    private String endPayerTime;

    /** 创建时间开始 */
    @Schema(description = "创建时间开始")
    private String startCreateTime;

    /** 创建时间结束 */
    @Schema(description = "创建时间结束")
    private String endCreateTime;

    @Schema(description = "支出金额")
    private  BigDecimal amount;


    @Schema(description = "支出部门")
    private  String orgId;

    @Schema(description = "支出账号名称")
    private  String accountName;

}
