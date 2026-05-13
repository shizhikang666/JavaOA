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
package vip.xiaonuo.biz.modular.saleprojectproductitem.enums;

import lombok.Getter;
import vip.xiaonuo.common.exception.CommonException;

/**
 * 销售项目产品子表枚举
 *
 * @author 李治磊
 * @date  2024/07/30 11:04
 **/
@Getter
public enum BizSaleProjectProductItemStateEnum {

    FOLLOW("FOLLOW","跟进中"),
    WAIT_DELIVER("WAIT_DELIVER","代发货"),
    PART_WAIT_DELIVER("PART_WAIT_DELIVER","部分发货"),
    SHIPPED("SHIPPED","已发货");
    private final String value;
    BizSaleProjectProductItemStateEnum(String value,String name) {
        this.value = value;
    }
    public static void validate(String value) {
        boolean flag =  FOLLOW.getValue().equals(value)||WAIT_DELIVER.getValue().equals(value)||SHIPPED.getValue().equals(value)||PART_WAIT_DELIVER.getValue().equals(value);
        if(!flag) {
            throw new CommonException("不支持的字典分类：{}", value);
        }
    }

}
