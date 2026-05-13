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
package vip.xiaonuo.biz.modular.bizteamprojectcomment.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.entity.BizTeamProjectCommentReply;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.param.BizTeamProjectCommentRelyQueryParam;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.service.BizTeamProjectCommentReplyService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.entity.BizTeamProjectComment;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.mapper.BizTeamProjectCommentMapper;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.param.BizTeamProjectCommentAddParam;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.param.BizTeamProjectCommentEditParam;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.param.BizTeamProjectCommentIdParam;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.param.BizTeamProjectCommentPageParam;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.service.BizTeamProjectCommentService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 事项任务表Service接口实现类
 *
 * @author 李治磊
 * @date  2025/01/21 16:43
 **/
@Service
public class BizTeamProjectCommentServiceImpl extends ServiceImpl<BizTeamProjectCommentMapper, BizTeamProjectComment> implements BizTeamProjectCommentService {


        @Resource
        BizTeamProjectCommentReplyService bizTeamProjectCommentReplyService;

    @Override
    public Page<BizTeamProjectComment> page(BizTeamProjectCommentPageParam bizTeamProjectCommentPageParam) {
        QueryWrapper<BizTeamProjectComment> queryWrapper = new QueryWrapper<BizTeamProjectComment>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizTeamProjectCommentPageParam.getSortField(), bizTeamProjectCommentPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectCommentPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectCommentPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTeamProjectCommentPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTeamProjectComment::getId);
        }

        queryWrapper.lambda().eq(BizTeamProjectComment::getTeamProjectId,bizTeamProjectCommentPageParam.getTeamProjectId());


        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<BizTeamProjectComment> list(BizTeamProjectCommentPageParam bizTeamProjectCommentPageParam) {
        QueryWrapper<BizTeamProjectComment> queryWrapper = new QueryWrapper<BizTeamProjectComment>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizTeamProjectCommentPageParam.getSortField(), bizTeamProjectCommentPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectCommentPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectCommentPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTeamProjectCommentPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTeamProjectComment::getId);
        }
        queryWrapper.lambda().eq(BizTeamProjectComment::getTeamProjectId,bizTeamProjectCommentPageParam.getTeamProjectId());

        List<BizTeamProjectComment> bizTeamProjectComments = this.list( queryWrapper);
       List<String> ids =  bizTeamProjectComments.stream().map(BizTeamProjectComment::getId).collect(Collectors.toList());
        Map<String,BizTeamProjectComment> bizTeamProjectCommentHashMap =
                bizTeamProjectComments.stream().collect(Collectors.toMap(BizTeamProjectComment::getId,(v)->{
                    v.setBizTeamProjectCommentReplies(new ArrayList<>());
            return v;
        }));

        List<BizTeamProjectCommentReply>  bizTeamProjectCommentReplies= bizTeamProjectCommentReplyService.queryList(new BizTeamProjectCommentRelyQueryParam().setTargetIds(ids).setSortField(bizTeamProjectCommentPageParam.getSortField()).setSortOrder(bizTeamProjectCommentPageParam.getSortOrder()));

        if(ObjectUtil.isNotEmpty(bizTeamProjectCommentReplies)&&ObjectUtil.isNotEmpty(bizTeamProjectCommentHashMap)){
            bizTeamProjectCommentReplies.stream().forEach(v->{
                bizTeamProjectCommentHashMap.get(v.getTargetId()).getBizTeamProjectCommentReplies().add(v);

            });
        }
        return  bizTeamProjectComments;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizTeamProjectCommentAddParam bizTeamProjectCommentAddParam) {
        BizTeamProjectComment bizTeamProjectComment = BeanUtil.toBean(bizTeamProjectCommentAddParam, BizTeamProjectComment.class);
        JSONObject jsonObject=  JSONUtil.createObj().set("mentionableUsers",bizTeamProjectCommentAddParam.getMentionableUsers());
        bizTeamProjectComment.setExtJson(JSONUtil.toJsonStr(jsonObject));
        this.save(bizTeamProjectComment);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_TEAM_PROJECT_COMMENT.getValue(),new JSONArray().put(bizTeamProjectComment));


    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizTeamProjectCommentEditParam bizTeamProjectCommentEditParam) {
        BizTeamProjectComment bizTeamProjectComment = this.queryEntity(bizTeamProjectCommentEditParam.getId());
        BeanUtil.copyProperties(bizTeamProjectCommentEditParam, bizTeamProjectComment);
        this.updateById(bizTeamProjectComment);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizTeamProjectCommentIdParam> bizTeamProjectCommentIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizTeamProjectCommentIdParamList, BizTeamProjectCommentIdParam::getId));
    }

    @Override
    public BizTeamProjectComment detail(BizTeamProjectCommentIdParam bizTeamProjectCommentIdParam) {
        return this.queryEntity(bizTeamProjectCommentIdParam.getId());
    }

    @Override
    public BizTeamProjectComment queryEntity(String id) {
        BizTeamProjectComment bizTeamProjectComment = this.getById(id);
        if(ObjectUtil.isEmpty(bizTeamProjectComment)) {
            throw new CommonException("事项任务表不存在，id值为：{}", id);
        }
        return bizTeamProjectComment;
    }
}
