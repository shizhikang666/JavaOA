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
package vip.xiaonuo.biz.modular.bizteamprojecttaskuser.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.entity.BizTeamProjectTaskUser;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.param.BizTeamProjectTaskUserAddParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.param.BizTeamProjectTaskUserEditParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.param.BizTeamProjectTaskUserIdParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.param.BizTeamProjectTaskUserPageParam;
import vip.xiaonuo.biz.modular.bizteamprojectuser.entity.BizTeamProjectUser;
import vip.xiaonuo.biz.modular.bizteamprojectuser.param.BizTeamProjectUserQueryParam;

import java.util.List;

/**
 * 事项任务用户表Service接口
 *
 * @author 李治磊
 * @date  2025/02/07 09:11
 **/
public interface BizTeamProjectTaskUserService extends IService<BizTeamProjectTaskUser> {

    /**
     * 获取事项任务用户表分页
     *
     * @author 李治磊
     * @date  2025/02/07 09:11
     */
    Page<BizTeamProjectTaskUser> page(BizTeamProjectTaskUserPageParam bizTeamProjectTaskUserPageParam);

    /**
     * 添加事项任务用户表
     *
     * @author 李治磊
     * @date  2025/02/07 09:11
     */

    List<BizTeamProjectTaskUser> queryWithTaskId(String taskId);
    void add(BizTeamProjectTaskUserAddParam bizTeamProjectTaskUserAddParam);
    void  bathAdd(List<BizTeamProjectTaskUserAddParam> bizTeamProjectTaskUserAddParam);
    void  addManage( BizTeamProjectTaskUserAddParam bizTeamProjectTaskUserAddParam);

    /**
     * 编辑事项任务用户表
     *
     * @author 李治磊
     * @date  2025/02/07 09:11
     */
    void edit(BizTeamProjectTaskUserEditParam bizTeamProjectTaskUserEditParam);

    /**
     * 删除事项任务用户表
     *
     * @author 李治磊
     * @date  2025/02/07 09:11
     */
    void delete(List<BizTeamProjectTaskUserIdParam> bizTeamProjectTaskUserIdParamList);

    /**
     * 获取事项任务用户表详情
     *
     * @author 李治磊
     * @date  2025/02/07 09:11
     */
    BizTeamProjectTaskUser detail(BizTeamProjectTaskUserIdParam bizTeamProjectTaskUserIdParam);

    /**
     * 获取事项任务用户表详情
     *
     * @author 李治磊
     * @date  2025/02/07 09:11
     **/
    BizTeamProjectTaskUser queryEntity(String id);
}
