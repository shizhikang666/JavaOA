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
package vip.xiaonuo.biz.modular.bizteamproject.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizteamproject.result.BizTeamProjectDetail;
import vip.xiaonuo.biz.modular.bizteamprojectuser.entity.BizTeamProjectUser;
import vip.xiaonuo.biz.modular.bizteamprojectuser.param.BizTeamProjectUserQueryParam;
import vip.xiaonuo.biz.modular.bizteamprojectuser.service.BizTeamProjectUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizteamproject.entity.BizTeamProject;
import vip.xiaonuo.biz.modular.bizteamproject.mapper.BizTeamProjectMapper;
import vip.xiaonuo.biz.modular.bizteamproject.param.BizTeamProjectAddParam;
import vip.xiaonuo.biz.modular.bizteamproject.param.BizTeamProjectEditParam;
import vip.xiaonuo.biz.modular.bizteamproject.param.BizTeamProjectIdParam;
import vip.xiaonuo.biz.modular.bizteamproject.param.BizTeamProjectPageParam;
import vip.xiaonuo.biz.modular.bizteamproject.service.BizTeamProjectService;

import java.util.List;

/**
 * 待办事项管理Service接口实现类
 *
 * @author 李治磊
 * @date  2025/01/18 15:51
 **/
@Service
public class BizTeamProjectServiceImpl extends MPJBaseServiceImpl<BizTeamProjectMapper, BizTeamProject> implements BizTeamProjectService {


    @Resource
    BizTeamProjectUserService bizTeamProjectUserService;


    @Override
    public Page<BizTeamProject> page(BizTeamProjectPageParam bizTeamProjectPageParam) {


        MPJLambdaWrapper<BizTeamProject> queryWrapper = new MPJLambdaWrapper<BizTeamProject>()
                .checkSqlInjection()
                .selectAll(BizTeamProject.class)
                .leftJoin(BizTeamProjectUser.class, BizTeamProjectUser::getTeamProjectId, BizTeamProject::getId)
                .eq(BizTeamProjectUser::getUserId,StpUtil.getLoginId());

        if(ObjectUtil.isNotEmpty(bizTeamProjectPageParam.getStartCompletionTime()) && ObjectUtil.isNotEmpty(bizTeamProjectPageParam.getEndCompletionTime())) {
            queryWrapper.between(BizTeamProject::getCompletionTime, bizTeamProjectPageParam.getStartCompletionTime(), bizTeamProjectPageParam.getEndCompletionTime());
        }
        if(ObjectUtil.isNotEmpty(bizTeamProjectPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizTeamProjectPageParam.getEndCreateTime())) {
            queryWrapper.between(BizTeamProject::getCreateTime, bizTeamProjectPageParam.getStartCreateTime(), bizTeamProjectPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizTeamProjectPageParam.getSortField(), bizTeamProjectPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTeamProjectPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizTeamProject::getId);
        }







        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizTeamProjectAddParam bizTeamProjectAddParam) {
        BizTeamProject bizTeamProject = BeanUtil.toBean(bizTeamProjectAddParam, BizTeamProject.class);
        this.save(bizTeamProject);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_TEAM_PROJECT.getValue(),JSONUtil.createArray().put(bizTeamProject));

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizTeamProjectEditParam bizTeamProjectEditParam) {
        BizTeamProject bizTeamProject = this.queryEntity(bizTeamProjectEditParam.getId());
        BeanUtil.copyProperties(bizTeamProjectEditParam, bizTeamProject);
        this.updateById(bizTeamProject);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizTeamProjectIdParam> bizTeamProjectIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizTeamProjectIdParamList, BizTeamProjectIdParam::getId));
    }

    @Override
    public BizTeamProjectDetail detail(BizTeamProjectIdParam bizTeamProjectIdParam) {
        BizTeamProject bizTeamProject = this.queryEntity(bizTeamProjectIdParam.getId());
        BizTeamProjectDetail bizTeamProjectDetail = new BizTeamProjectDetail();
             BizTeamProjectUser bizTeamProjectUser =   bizTeamProjectUserService
             .queryEntity(new BizTeamProjectUserQueryParam()
                 .setTeamProjectId(bizTeamProjectIdParam.getId())
                .setUserId((String) StpUtil.getLoginId()));
        bizTeamProjectDetail.setUser(bizTeamProjectUser);
        bizTeamProjectDetail.setProject(bizTeamProject);

        return  bizTeamProjectDetail;



    }

    @Override
    public BizTeamProject queryEntity(String id) {
        BizTeamProject bizTeamProject = this.getById(id);
        if(ObjectUtil.isEmpty(bizTeamProject)) {
            throw new CommonException("待办事项管理不存在，id值为：{}", id);
        }
        return bizTeamProject;
    }
}
