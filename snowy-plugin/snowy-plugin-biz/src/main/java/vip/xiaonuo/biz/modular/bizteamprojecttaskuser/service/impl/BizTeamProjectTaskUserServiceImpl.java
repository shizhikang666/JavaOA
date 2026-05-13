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
package vip.xiaonuo.biz.modular.bizteamprojecttaskuser.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizteamprojecttask.entity.BizTeamProjectTask;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.enums.BizTeamProjectTaskUserEnum;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.enums.BizTeamProjectTaskUserRoleEnum;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.entity.BizTeamProjectTaskUser;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.mapper.BizTeamProjectTaskUserMapper;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.param.BizTeamProjectTaskUserAddParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.param.BizTeamProjectTaskUserEditParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.param.BizTeamProjectTaskUserIdParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.param.BizTeamProjectTaskUserPageParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.service.BizTeamProjectTaskUserService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 事项任务用户表Service接口实现类
 *
 * @author 李治磊
 * @date  2025/02/07 09:11
 **/
@Service
public class BizTeamProjectTaskUserServiceImpl extends ServiceImpl<BizTeamProjectTaskUserMapper, BizTeamProjectTaskUser> implements BizTeamProjectTaskUserService {

    @Override
    public Page<BizTeamProjectTaskUser> page(BizTeamProjectTaskUserPageParam bizTeamProjectTaskUserPageParam) {
        QueryWrapper<BizTeamProjectTaskUser> queryWrapper = new QueryWrapper<BizTeamProjectTaskUser>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizTeamProjectTaskUserPageParam.getSortField(), bizTeamProjectTaskUserPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectTaskUserPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectTaskUserPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTeamProjectTaskUserPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTeamProjectTaskUser::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<BizTeamProjectTaskUser> queryWithTaskId(String taskId) {
        QueryWrapper<BizTeamProjectTaskUser> queryWrapper = new QueryWrapper<BizTeamProjectTaskUser>().checkSqlInjection();
        queryWrapper.lambda().eq(BizTeamProjectTaskUser::getTeamProjectTaskId,taskId);


        return this.list(queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizTeamProjectTaskUserAddParam bizTeamProjectTaskUserAddParam) {
        BizTeamProjectTaskUser bizTeamProjectTaskUser = BeanUtil.toBean(bizTeamProjectTaskUserAddParam, BizTeamProjectTaskUser.class);
        this.save(bizTeamProjectTaskUser);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_TEAM_PROJECT_TASK_USER.getValue(), JSONUtil.createArray().put(bizTeamProjectTaskUser));
    }

    @Override
    @Transactional
    public void bathAdd(List<BizTeamProjectTaskUserAddParam> bizTeamProjectTaskUserAddParam) {
       List<BizTeamProjectTaskUser> bizTeamProjectTaskUsers = bizTeamProjectTaskUserAddParam.stream().map(v->{
            BizTeamProjectTaskUser bizTeamProjectTaskUser = BeanUtil.toBean(v, BizTeamProjectTaskUser.class);
            bizTeamProjectTaskUser.setRoleType(BizTeamProjectTaskUserRoleEnum.MEMBER.getValue());
            return  bizTeamProjectTaskUser;
        }).collect(Collectors.toList());
       this.saveBatch(bizTeamProjectTaskUsers);
       CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_TEAM_PROJECT_TASK_USER.getValue(), JSONUtil.parseArray(bizTeamProjectTaskUsers));
    }

    @Override
    @Transactional
    public void addManage(BizTeamProjectTaskUserAddParam bizTeamProjectTaskUserAddParam) {
        BizTeamProjectTaskUser bizTeamProjectTaskUser = BeanUtil.toBean(bizTeamProjectTaskUserAddParam, BizTeamProjectTaskUser.class);
        bizTeamProjectTaskUser.setRoleType(BizTeamProjectTaskUserRoleEnum.MANAGE.getValue());
        this.save(bizTeamProjectTaskUser);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_TEAM_PROJECT_TASK_USER.getValue(), JSONUtil.createArray().put(bizTeamProjectTaskUser));

    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizTeamProjectTaskUserEditParam bizTeamProjectTaskUserEditParam) {
        BizTeamProjectTaskUser bizTeamProjectTaskUser = this.queryEntity(bizTeamProjectTaskUserEditParam.getId());
        BeanUtil.copyProperties(bizTeamProjectTaskUserEditParam, bizTeamProjectTaskUser);
        this.updateById(bizTeamProjectTaskUser);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizTeamProjectTaskUserIdParam> bizTeamProjectTaskUserIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizTeamProjectTaskUserIdParamList, BizTeamProjectTaskUserIdParam::getId));
    }

    @Override
    public BizTeamProjectTaskUser detail(BizTeamProjectTaskUserIdParam bizTeamProjectTaskUserIdParam) {
        return this.queryEntity(bizTeamProjectTaskUserIdParam.getId());
    }

    @Override
    public BizTeamProjectTaskUser queryEntity(String id) {
        BizTeamProjectTaskUser bizTeamProjectTaskUser = this.getById(id);
        if(ObjectUtil.isEmpty(bizTeamProjectTaskUser)) {
            throw new CommonException("事项任务用户表不存在，id值为：{}", id);
        }
        return bizTeamProjectTaskUser;
    }
}
