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
package vip.xiaonuo.biz.modular.bizteamprojectuser.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.yulichang.base.MPJBaseService;
import vip.xiaonuo.biz.modular.bizteamprojectuser.entity.BizTeamProjectUser;
import vip.xiaonuo.biz.modular.bizteamprojectuser.param.*;

import java.util.List;

/**
 * 团队项目表Service接口
 *
 * @author 李治磊
 * @date  2025/01/18 16:35
 **/
public interface BizTeamProjectUserService extends MPJBaseService<BizTeamProjectUser> {

    /**
     * 获取团队项目表分页
     *
     * @author 李治磊
     * @date  2025/01/18 16:35
     */
    Page<BizTeamProjectUser> page(BizTeamProjectUserPageParam bizTeamProjectUserPageParam);


    void  addLeader(String projectId);

    void checkPermission(String projectId,String code);




  void  batchAdd(BizTeamProjectUserAddParam bizTeamProjectUserAddParam);





    /**
     * 编辑团队项目表
     *
     * @author 李治磊
     * @date  2025/01/18 16:35
     */
    void edit(BizTeamProjectUserEditParam bizTeamProjectUserEditParam);

    /**
     * 删除团队项目表
     *
     * @author 李治磊
     * @date  2025/01/18 16:35
     */
    void delete(List<BizTeamProjectUserIdParam> bizTeamProjectUserIdParamList);

    /**
     * 获取团队项目表详情
     *
     * @author 李治磊
     * @date  2025/01/18 16:35
     */
    BizTeamProjectUser detail(BizTeamProjectUserIdParam bizTeamProjectUserIdParam);

    /**
     * 获取团队项目表详情
     *
     * @author 李治磊
     * @date  2025/01/18 16:35
     **/
    BizTeamProjectUser queryEntity(String id);

    BizTeamProjectUser queryEntity(BizTeamProjectUserQueryParam param);


    List<BizTeamProjectUser> queryEntityList(BizTeamProjectUserQueryParam param);
}
