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
package vip.xiaonuo.biz.core.enums;

import lombok.Getter;

/**
 * 业务模块数据类型枚举
 *
 * @author xuyuxiang
 * @date 2023/3/3 10:40
 **/
@Getter
public enum BizDataTypeEnum {

    /**
     * 机构
     */
    ORG("ORG"),

    /**
     * 岗位
     */
    POSITION("POSITION"),

    /**
     * 人员
     */
    USER("USER"),

    /**
     * 结算账户表
     */
    SETTLEMENT_ACCOUNT("SETTLEMENT_ACCOUNT"),


    /**
     * 供应商
     */
    SUPPLIER("SUPPLIER"),

    /**
     * 产品
     */
    BIZ_PRODUCT("BIZ_PRODUCT"),


    /**
     * 客户
     */
    CUSTOMER("CUSTOMER"),


    /**
     *
     * 销售订单
     */
    BIZ_SALE_PROJECT("BIZ_SALE_PROJECT"),

    /**
     * 补货单
     */
    BIZ_SALE_PROJECT_REISSUE_ORDER("BIZ_SALE_PROJECT_REISSUE_ORDER"),

    /**
     * 新增收款款单
     */
    BIZ_PAYMENT_RECORD("BIZ_PAYMENT_RECORD"),

    /**
     * 新增支出款单
     */
    BIZ_EXPENDITURE_RECORD("BIZ_EXPENDITURE_RECORD"),


    /**
     * 新增发货子单
     */
    BIZ_SALE_PROJECT_INVOICE_ITEM("BIZ_SALE_PROJECT_INVOICE_ITEM"),
    BIZ_SALE_PROJECT_PRODUCT_ITEM("BIZ_SALE_PROJECT_PRODUCT_ITEM"),


    //新增仓库出入库记录
    BIZ_WAREHOUSES_DELIVERY_RECORD("BIZ_WAREHOUSES_DELIVERY_RECORD"),

    //库存更新
    BIZ_WAREHOUSES_INVENTORY_RECORD("BIZ_WAREHOUSES_INVENTORY_RECORD"),
    BIZ_PURCHASE_ORDER("BIZ_PURCHASE_ORDER"),
    //请假出差单
    BizLeaveApplication("BizLeaveApplication"),
    BIZ_RETURN_ORDER("BIZ_RETURN_ORDER"),
    BIZ_TEAM_PROJECT("BIZ_TEAM_PROJECT"),
    BIZ_TEAM_PROJECT_USER("BIZ_TEAM_PROJECT_USER"),
    BIZ_TEAM_PROJECT_COMMENT("BIZ_TEAM_PROJECT_COMMENT"),
    BIZ_TEAM_PROJECT_TASK_USER("BIZ_TEAM_PROJECT_TASK_USER"),
    BIZ_TEAM_PROJECT_TASK_CATEGORY("BIZ_TEAM_PROJECT_TASK_CATEGORY"),
    BIZ_TEAM_PROJECT_TASK("BIZ_TEAM_PROJECT_TASK"),
    BIZ_TEAM_PROJECT_TASK_COMMENT("BIZ_TEAM_PROJECT_TASK_COMMENT"),
    BIZ_PAYROLL("BIZ_PAYROLL");






    private final String value;

    BizDataTypeEnum(String value) {
        this.value = value;
    }

}
