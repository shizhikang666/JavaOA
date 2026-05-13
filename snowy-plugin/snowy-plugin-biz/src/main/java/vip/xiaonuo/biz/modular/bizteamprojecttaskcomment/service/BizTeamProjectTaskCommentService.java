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
package vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.entity.BizTeamProjectTaskComment;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentAddParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentEditParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentIdParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentPageParam;

import java.util.List;

/**
 * 事项日志评论表Service接口
 *
 * @author 李治磊
 * @date  2025/02/07 09:12
 **/
public interface BizTeamProjectTaskCommentService extends IService<BizTeamProjectTaskComment> {

    /**
     * 获取事项日志评论表分页
     *
     * @author 李治磊
     * @date  2025/02/07 09:12
     */
    Page<BizTeamProjectTaskComment> page(BizTeamProjectTaskCommentPageParam bizTeamProjectTaskCommentPageParam);
    List<BizTeamProjectTaskComment> list(BizTeamProjectTaskCommentPageParam bizTeamProjectTaskCommentPageParam);

    /**
     * 添加事项日志评论表
     *
     * @author 李治磊
     * @date  2025/02/07 09:12
     */
    void add(BizTeamProjectTaskCommentAddParam bizTeamProjectTaskCommentAddParam);
    void addLog(BizTeamProjectTaskCommentAddParam bizTeamProjectTaskCommentAddParam,String extJson);

    /**
     * 编辑事项日志评论表
     *
     * @author 李治磊
     * @date  2025/02/07 09:12
     */
    void edit(BizTeamProjectTaskCommentEditParam bizTeamProjectTaskCommentEditParam);

    /**
     * 删除事项日志评论表
     *
     * @author 李治磊
     * @date  2025/02/07 09:12
     */
    void delete(List<BizTeamProjectTaskCommentIdParam> bizTeamProjectTaskCommentIdParamList);

    /**
     * 获取事项日志评论表详情
     *
     * @author 李治磊
     * @date  2025/02/07 09:12
     */
    BizTeamProjectTaskComment detail(BizTeamProjectTaskCommentIdParam bizTeamProjectTaskCommentIdParam);

    /**
     * 获取事项日志评论表详情
     *
     * @author 李治磊
     * @date  2025/02/07 09:12
     **/
    BizTeamProjectTaskComment queryEntity(String id);
}
