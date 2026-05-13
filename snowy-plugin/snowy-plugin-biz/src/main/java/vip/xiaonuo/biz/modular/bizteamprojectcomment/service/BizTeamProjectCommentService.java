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
package vip.xiaonuo.biz.modular.bizteamprojectcomment.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.entity.BizTeamProjectComment;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.param.BizTeamProjectCommentAddParam;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.param.BizTeamProjectCommentEditParam;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.param.BizTeamProjectCommentIdParam;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.param.BizTeamProjectCommentPageParam;

import java.util.List;

/**
 * 事项任务表Service接口
 *
 * @author 李治磊
 * @date  2025/01/21 16:43
 **/
public interface BizTeamProjectCommentService extends IService<BizTeamProjectComment> {

    /**
     * 获取事项任务表分页
     *
     * @author 李治磊
     * @date  2025/01/21 16:43
     */
    Page<BizTeamProjectComment> page(BizTeamProjectCommentPageParam bizTeamProjectCommentPageParam);
    List<BizTeamProjectComment> list(BizTeamProjectCommentPageParam bizTeamProjectCommentPageParam);

    /**
     * 添加事项任务表
     *
     * @author 李治磊
     * @date  2025/01/21 16:43
     */
    void add(BizTeamProjectCommentAddParam bizTeamProjectCommentAddParam);

    /**
     * 编辑事项任务表
     *
     * @author 李治磊
     * @date  2025/01/21 16:43
     */
    void edit(BizTeamProjectCommentEditParam bizTeamProjectCommentEditParam);

    /**
     * 删除事项任务表
     *
     * @author 李治磊
     * @date  2025/01/21 16:43
     */
    void delete(List<BizTeamProjectCommentIdParam> bizTeamProjectCommentIdParamList);

    /**
     * 获取事项任务表详情
     *
     * @author 李治磊
     * @date  2025/01/21 16:43
     */
    BizTeamProjectComment detail(BizTeamProjectCommentIdParam bizTeamProjectCommentIdParam);

    /**
     * 获取事项任务表详情
     *
     * @author 李治磊
     * @date  2025/01/21 16:43
     **/
    BizTeamProjectComment queryEntity(String id);
}
