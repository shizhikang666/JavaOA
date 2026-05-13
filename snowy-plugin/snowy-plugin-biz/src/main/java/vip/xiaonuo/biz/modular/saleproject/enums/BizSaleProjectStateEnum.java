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
package vip.xiaonuo.biz.modular.saleproject.enums;

import lombok.Getter;
import vip.xiaonuo.common.exception.CommonException;

import java.util.Arrays;
import java.util.List;

/**
 * 项目状态情况
 *
 * @author 李治磊
 * @date  2024/07/26 19:45
 **/
@Getter
public enum BizSaleProjectStateEnum {
    FOLLOW("FOLLOW","跟进中"),
    PENDING_APPROVAL("PENDING_APPROVAL","审核中"),
    PARTIALLY_SHIPPED("PARTIALLY_SHIPPED","部分发货"),
    SHIPPED("SHIPPED","已发货"),
    COMPLETED("COMPLETED","已完成"),
    WAIT_DELIVER("WAIT_DELIVER","待发货"),
    DISCARD("DISCARD","已作废");
    private final String value;
    private final String name;
    BizSaleProjectStateEnum(String value, String name) {
        this.value = value;
        this.name = name;
    }

    public static void validate(String value) {
        boolean flag = FOLLOW.getValue().equals(value)
                ||PENDING_APPROVAL.getValue().equals(value)
                ||PARTIALLY_SHIPPED.getValue().equals(value)
                ||SHIPPED.getValue().equals(value)
                ||COMPLETED.getValue().equals(value)
                ||DISCARD.getValue().equals(value)
                ||WAIT_DELIVER.getValue().equals(value)

                ;

        if(!flag) {
            throw new CommonException("不支持的字典分类：{}", value);
        }
    }


    /**
     * 获取能开票的状态列表（已发货、已完成、部分发货）
     * @return 能开票的状态值列表
     */
    public static List<String> getInvoiceableStates() {
        return Arrays.asList(
                PARTIALLY_SHIPPED.getValue(),
                SHIPPED.getValue(),
                COMPLETED.getValue()
        );
    }

    /**
     * 获取能开票的状态枚举列表（已发货、已完成、部分发货）
     * @return 能开票的状态枚举列表
     */
    public static List<BizSaleProjectStateEnum> getInvoiceableEnums() {
        return Arrays.asList(
                PARTIALLY_SHIPPED,
                SHIPPED,
                COMPLETED
        );
    }

}
