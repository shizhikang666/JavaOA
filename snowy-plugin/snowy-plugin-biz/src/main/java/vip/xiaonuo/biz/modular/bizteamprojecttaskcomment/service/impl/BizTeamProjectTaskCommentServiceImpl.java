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
package vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizteamprojecttask.entity.BizTeamProjectTask;
import vip.xiaonuo.biz.modular.bizteamprojecttask.service.BizTeamProjectTaskService;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.enums.BizTeamProjectTaskCommentEnum;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.entity.BizTeamProjectTaskComment;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.mapper.BizTeamProjectTaskCommentMapper;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentAddParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentEditParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentIdParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentPageParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.service.BizTeamProjectTaskCommentService;

import java.util.List;
import java.util.Objects;

/**
 * 事项日志评论表Service接口实现类
 *
 * @author 李治磊
 * @date  2025/02/07 09:12
 **/
@Service
public class BizTeamProjectTaskCommentServiceImpl extends ServiceImpl<BizTeamProjectTaskCommentMapper, BizTeamProjectTaskComment> implements BizTeamProjectTaskCommentService {

    @Resource
    BizTeamProjectTaskService bizTeamProjectTaskService;

    @Override
    public Page<BizTeamProjectTaskComment> page(BizTeamProjectTaskCommentPageParam bizTeamProjectTaskCommentPageParam) {
        QueryWrapper<BizTeamProjectTaskComment> queryWrapper = new QueryWrapper<BizTeamProjectTaskComment>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizTeamProjectTaskCommentPageParam.getSortField(), bizTeamProjectTaskCommentPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectTaskCommentPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectTaskCommentPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTeamProjectTaskCommentPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTeamProjectTaskComment::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<BizTeamProjectTaskComment> list(BizTeamProjectTaskCommentPageParam bizTeamProjectTaskCommentPageParam) {
        QueryWrapper<BizTeamProjectTaskComment> queryWrapper = new QueryWrapper<BizTeamProjectTaskComment>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizTeamProjectTaskCommentPageParam.getSortField(), bizTeamProjectTaskCommentPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectTaskCommentPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectTaskCommentPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTeamProjectTaskCommentPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTeamProjectTaskComment::getId);
        }
        queryWrapper.lambda().eq(BizTeamProjectTaskComment::getTeamProjectTaskId,bizTeamProjectTaskCommentPageParam.getTeamProjectTaskId());

        return this.list(queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizTeamProjectTaskCommentAddParam bizTeamProjectTaskCommentAddParam) {
        BizTeamProjectTaskComment bizTeamProjectTaskComment = BeanUtil.toBean(bizTeamProjectTaskCommentAddParam, BizTeamProjectTaskComment.class);
        bizTeamProjectTaskComment.setCategory(BizTeamProjectTaskCommentEnum.COMMENT.getValue());
        JSONObject jsonObject = JSONUtil.createObj().set("file",bizTeamProjectTaskCommentAddParam.getFiles());
        bizTeamProjectTaskComment.setExtJson(JSONUtil.toJsonStr(jsonObject));
       BizTeamProjectTask task = bizTeamProjectTaskService.queryEntity(bizTeamProjectTaskCommentAddParam.getTeamProjectTaskId());
        bizTeamProjectTaskComment.setTeamProjectId(task.getTeamProjectId());
        this.save(bizTeamProjectTaskComment);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_TEAM_PROJECT_TASK_COMMENT.getValue(),JSONUtil.createArray().put(bizTeamProjectTaskComment));

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addLog(BizTeamProjectTaskCommentAddParam bizTeamProjectTaskCommentAddParam, String extJson) {
        BizTeamProjectTaskComment bizTeamProjectTaskComment = BeanUtil.toBean(bizTeamProjectTaskCommentAddParam, BizTeamProjectTaskComment.class);
        bizTeamProjectTaskComment.setCategory(BizTeamProjectTaskCommentEnum.LOG.getValue());
        bizTeamProjectTaskComment.setExtJson(extJson);
        BizTeamProjectTask task = bizTeamProjectTaskService.queryEntity(bizTeamProjectTaskCommentAddParam.getTeamProjectTaskId());
        bizTeamProjectTaskComment.setTeamProjectId(task.getTeamProjectId());
        this.save(bizTeamProjectTaskComment);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_TEAM_PROJECT_TASK_COMMENT.getValue(), JSONUtil.createArray().put(bizTeamProjectTaskComment));

    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizTeamProjectTaskCommentEditParam bizTeamProjectTaskCommentEditParam) {
        BizTeamProjectTaskComment bizTeamProjectTaskComment = this.queryEntity(bizTeamProjectTaskCommentEditParam.getId());
        BeanUtil.copyProperties(bizTeamProjectTaskCommentEditParam, bizTeamProjectTaskComment);
        this.updateById(bizTeamProjectTaskComment);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizTeamProjectTaskCommentIdParam> bizTeamProjectTaskCommentIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizTeamProjectTaskCommentIdParamList, BizTeamProjectTaskCommentIdParam::getId));
    }

    @Override
    public BizTeamProjectTaskComment detail(BizTeamProjectTaskCommentIdParam bizTeamProjectTaskCommentIdParam) {
        return this.queryEntity(bizTeamProjectTaskCommentIdParam.getId());
    }

    @Override
    public BizTeamProjectTaskComment queryEntity(String id) {
        BizTeamProjectTaskComment bizTeamProjectTaskComment = this.getById(id);
        if(ObjectUtil.isEmpty(bizTeamProjectTaskComment)) {
            throw new CommonException("事项日志评论表不存在，id值为：{}", id);
        }
        return bizTeamProjectTaskComment;
    }
}
