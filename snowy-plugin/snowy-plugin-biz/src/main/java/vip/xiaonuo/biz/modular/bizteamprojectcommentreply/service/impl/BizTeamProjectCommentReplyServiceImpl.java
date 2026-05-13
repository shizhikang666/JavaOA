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
package vip.xiaonuo.biz.modular.bizteamprojectcommentreply.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.entity.BizTeamProjectCommentReply;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.mapper.BizTeamProjectCommentReplyMapper;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.service.BizTeamProjectCommentReplyService;

import java.util.List;

/**
 * 时间轴回复表Service接口实现类
 *
 * @author 李治磊
 * @date  2025/01/23 11:36
 **/
@Service
public class BizTeamProjectCommentReplyServiceImpl extends ServiceImpl<BizTeamProjectCommentReplyMapper, BizTeamProjectCommentReply> implements BizTeamProjectCommentReplyService {

    @Override
    public Page<BizTeamProjectCommentReply> page(BizTeamProjectCommentReplyPageParam bizTeamProjectCommentReplyPageParam) {
        QueryWrapper<BizTeamProjectCommentReply> queryWrapper = new QueryWrapper<BizTeamProjectCommentReply>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizTeamProjectCommentReplyPageParam.getSortField(), bizTeamProjectCommentReplyPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectCommentReplyPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectCommentReplyPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTeamProjectCommentReplyPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTeamProjectCommentReply::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizTeamProjectCommentReplyAddParam bizTeamProjectCommentReplyAddParam) {
        BizTeamProjectCommentReply bizTeamProjectCommentReply = BeanUtil.toBean(bizTeamProjectCommentReplyAddParam, BizTeamProjectCommentReply.class);
        this.save(bizTeamProjectCommentReply);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizTeamProjectCommentReplyEditParam bizTeamProjectCommentReplyEditParam) {
        BizTeamProjectCommentReply bizTeamProjectCommentReply = this.queryEntity(bizTeamProjectCommentReplyEditParam.getId());
        BeanUtil.copyProperties(bizTeamProjectCommentReplyEditParam, bizTeamProjectCommentReply);
        this.updateById(bizTeamProjectCommentReply);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizTeamProjectCommentReplyIdParam> bizTeamProjectCommentReplyIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizTeamProjectCommentReplyIdParamList, BizTeamProjectCommentReplyIdParam::getId));
    }

    @Override
    public BizTeamProjectCommentReply detail(BizTeamProjectCommentReplyIdParam bizTeamProjectCommentReplyIdParam) {
        return this.queryEntity(bizTeamProjectCommentReplyIdParam.getId());
    }

    @Override
    public BizTeamProjectCommentReply queryEntity(String id) {
        BizTeamProjectCommentReply bizTeamProjectCommentReply = this.getById(id);
        if(ObjectUtil.isEmpty(bizTeamProjectCommentReply)) {
            throw new CommonException("时间轴回复表不存在，id值为：{}", id);
        }
        return bizTeamProjectCommentReply;
    }

    @Override
    public List<BizTeamProjectCommentReply> queryList(BizTeamProjectCommentRelyQueryParam param) {

        QueryWrapper<BizTeamProjectCommentReply> bizTeamProjectCommentReplyQueryWrapper= new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(param.getTargetIds())){
                bizTeamProjectCommentReplyQueryWrapper.lambda().in(BizTeamProjectCommentReply::getTargetId,param.getTargetIds());
        }
        if(ObjectUtil.isAllNotEmpty(param.getSortField(), param.getSortOrder())) {
            CommonSortOrderEnum.validate(param.getSortOrder());
            bizTeamProjectCommentReplyQueryWrapper.orderBy(true, param.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(param.getSortField()));
        } else {
            bizTeamProjectCommentReplyQueryWrapper.lambda().orderByAsc(BizTeamProjectCommentReply::getId);
        }
        return  this.list(bizTeamProjectCommentReplyQueryWrapper);
    }
}
