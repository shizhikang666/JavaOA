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
package vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.enums;

import lombok.Getter;

/**
 * 事项日志评论表枚举
 *
 * @author 李治磊
 * @date  2025/02/07 09:12
 **/
@Getter
public enum BizTeamProjectTaskCommentLogTypeEnum {

    /** 修改属性 */
    EDIT_ATTR("EDIT_ATTR"),

    /*移除人员*/
    DELETE_USER("EDIT_USER"),
    /*移除人员*/
    ADD_USER("ADD_USER");

    private final String value;
    BizTeamProjectTaskCommentLogTypeEnum(String value) {
        this.value = value;
    }
}
