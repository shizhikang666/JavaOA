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
package vip.xiaonuo.biz.modular.bizteamprojectuser.enums;

import lombok.Getter;
import vip.xiaonuo.common.exception.CommonException;

import java.util.Arrays;
import java.util.List;

/**
 * 团队项目表枚举
 *
 * @author 李治磊
 * @date  2025/01/18 16:35
 **/
@Getter
public enum BizTeamProjectUserRoleEnum {

    /** 测试 */
    LEADER("LEADER","组织者",List.of("delComment","delProject","addUser","addManage","addComment","delComment")),
    MANAGE("MANAGE","管理员",List.of("delComment","addUser","addComment","delComment")),
    //普通的
    MEMBER("MEMBER","参与者",List.of("addComment"));

    private final String value;
    private final List<String> permission;
    private final String name;
    BizTeamProjectUserRoleEnum(String value, String name,List<String> permission) {
        this.value = value;
        this.name =name;
        this.permission =permission;
    }



    public static void valid(String value) {
       if(!Arrays.stream(BizTeamProjectUserRoleEnum.values()).anyMatch(role -> role.getValue().equals(value))){

           throw  new CommonException("角色不存在!");
       }

    }


    public static BizTeamProjectUserRoleEnum getEnum(String roleValue) {
        return Arrays.stream(BizTeamProjectUserRoleEnum.values())
                .filter(role -> role.getValue().equals(roleValue)) // 过滤匹配的角色
                .findFirst()
                .orElseThrow(() -> new CommonException("角色不存在!")); // 如果角色不存在，抛出异常
    }



    public static List<String> getPermissionsByRole(String roleValue) {
        return Arrays.stream(BizTeamProjectUserRoleEnum.values())
                .filter(role -> role.getValue().equals(roleValue)) // 过滤匹配的角色
                .findFirst() // 找到第一个匹配的角色
                .map(BizTeamProjectUserRoleEnum::getPermission) // 获取权限列表
                .orElseThrow(() -> new CommonException("角色不存在!")); // 如果角色不存在，抛出异常
    }



}
