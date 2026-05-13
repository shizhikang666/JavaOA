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
package vip.xiaonuo.biz.modular.bizteamprojecttask.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.ListUtil;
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
import vip.xiaonuo.biz.modular.bizteamproject.param.BizTeamProjectAddParam;
import vip.xiaonuo.biz.modular.bizteamprojecttask.enums.BizTeamProjectTaskStatusEnum;
import vip.xiaonuo.biz.modular.bizteamprojecttask.param.*;
import vip.xiaonuo.biz.modular.bizteamprojecttask.result.BizTeamProjectTaskDetail;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.entity.BizTeamProjectTaskCategory;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.service.BizTeamProjectTaskCategoryService;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.entity.BizTeamProjectTaskUser;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.param.BizTeamProjectTaskUserAddParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.param.BizTeamProjectTaskUserIdParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.service.BizTeamProjectTaskUserService;
import vip.xiaonuo.biz.modular.bizteamprojectuser.entity.BizTeamProjectUser;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizteamprojecttask.entity.BizTeamProjectTask;
import vip.xiaonuo.biz.modular.bizteamprojecttask.mapper.BizTeamProjectTaskMapper;
import vip.xiaonuo.biz.modular.bizteamprojecttask.service.BizTeamProjectTaskService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 事项任务表Service接口实现类
 *
 * @author 李治磊
 * @date  2025/02/07 09:10
 **/
@Service
public class BizTeamProjectTaskServiceImpl extends ServiceImpl<BizTeamProjectTaskMapper, BizTeamProjectTask> implements BizTeamProjectTaskService {


    @Resource
    BizTeamProjectTaskUserService bizTeamProjectTaskUserService;

    @Resource
    BizTeamProjectTaskCategoryService bizTeamProjectTaskCategoryService;

    @Override
    public List<BizTeamProjectTask> list(BizTeamProjectTaskPageParam bizTeamProjectTaskPageParam) {
        QueryWrapper<BizTeamProjectTask> queryWrapper = new QueryWrapper<BizTeamProjectTask>().checkSqlInjection();
        queryWrapper.lambda().eq(BizTeamProjectTask::getTeamProjectId,bizTeamProjectTaskPageParam.getTeamProjectId());

        if(ObjectUtil.isNotEmpty(bizTeamProjectTaskPageParam.getTeamProjectTaskCategoryId())){
            queryWrapper.lambda().eq(BizTeamProjectTask::getTeamProjectTaskCategoryId,bizTeamProjectTaskPageParam.getTeamProjectTaskCategoryId());
        }

        if(ObjectUtil.isAllNotEmpty(bizTeamProjectTaskPageParam.getSortField(), bizTeamProjectTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTeamProjectTaskPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTeamProjectTask::getId);
        }
        return this.list( queryWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void editUser(BizTeamProjectTaskUserEditParam param) {
        // 查询任务实体
        BizTeamProjectTask task = this.queryEntity(param.getId());

        // 获取数据库中已有的用户列表
        Map<String, String> existingUserMap = bizTeamProjectTaskUserService.queryWithTaskId(task.getId())
                .stream()
                .collect(Collectors.toMap(BizTeamProjectTaskUser::getUserId, BizTeamProjectTaskUser::getId));

        // 需要添加的用户列表
        List<BizTeamProjectTaskUserAddParam> usersToAdd = new ArrayList<>();
        // 需要删除的用户ID列表
        List<BizTeamProjectTaskUserIdParam> usersToRemove = new ArrayList<>();

        // 传入的用户列表
        Set<String> newUserIds = new HashSet<>(param.getUser());

        // 筛选需要添加的用户
        for (String userId : newUserIds) {
            if (!existingUserMap.containsKey(userId)) {
                BizTeamProjectTaskUserAddParam addParam = new BizTeamProjectTaskUserAddParam();
                addParam.setUserId(userId);
                addParam.setTeamProjectId(task.getTeamProjectId());
                addParam.setTeamProjectTaskId(task.getId());
                usersToAdd.add(addParam);
            }
        }

        // 筛选需要删除的用户
        for (Map.Entry<String, String> entry : existingUserMap.entrySet()) {
            String userId = entry.getKey();
            if (!newUserIds.contains(userId)) {
                usersToRemove.add(new BizTeamProjectTaskUserIdParam().setId(entry.getValue()));
            }
        }

        // 批量添加新用户
        if (!usersToAdd.isEmpty()) {
            bizTeamProjectTaskUserService.bathAdd(usersToAdd);
        }

        // 批量删除不再需要的用户
        if (!usersToRemove.isEmpty()) {
            bizTeamProjectTaskUserService.delete(usersToRemove);
        }

        

        // 更新任务信息
        this.updateById(task);
    }
    @Override
    public Page<BizTeamProjectTask> page(BizTeamProjectTaskPageParam bizTeamProjectTaskPageParam) {
        QueryWrapper<BizTeamProjectTask> queryWrapper = new QueryWrapper<BizTeamProjectTask>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizTeamProjectTaskPageParam.getSortField(), bizTeamProjectTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTeamProjectTaskPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTeamProjectTask::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    @Transactional
    public void removeByCategory(List<String> categoryId) {
        if(ObjectUtil.isEmpty(categoryId)){
            throw  new CommonException("分类编号不能为空！");
        }
        QueryWrapper<BizTeamProjectTask> taskQueryWrapper = new QueryWrapper<>();
        taskQueryWrapper.lambda().in(BizTeamProjectTask::getTeamProjectTaskCategoryId,categoryId);

          List<String> ids =  this.list(taskQueryWrapper).stream().map(BizTeamProjectTask::getId).collect(Collectors.toList());
         this.removeByIds(ids);

        CommonDataChangeEventCenter.doDeleteWithDataId(BizDataTypeEnum.BIZ_TEAM_PROJECT_TASK.getValue(),ids);


    }





    @Transactional(rollbackFor = Exception.class)
    @Override
    public BizTeamProjectTask add(BizTeamProjectTaskAddParam bizTeamProjectTaskAddParam) {

        bizTeamProjectTaskCategoryService.queryEntity(bizTeamProjectTaskAddParam.getTeamProjectTaskCategoryId());
        BizTeamProjectTask bizTeamProjectTask = BeanUtil.toBean(bizTeamProjectTaskAddParam, BizTeamProjectTask.class);
        bizTeamProjectTask.setStatus(BizTeamProjectTaskStatusEnum.TODO.getValue());
        bizTeamProjectTask.setProgress(0);
        this.save(bizTeamProjectTask);
        BizTeamProjectTaskUserAddParam bizTeamProjectTaskUserAddParam = new BizTeamProjectTaskUserAddParam();
        bizTeamProjectTaskUserAddParam.setTeamProjectTaskId(bizTeamProjectTask.getId());
        bizTeamProjectTaskUserAddParam.setTeamProjectId(bizTeamProjectTask.getTeamProjectId());
        bizTeamProjectTaskUserAddParam.setUserId((String) StpUtil.getLoginId());
        bizTeamProjectTaskUserService.addManage(bizTeamProjectTaskUserAddParam);
        if(ObjectUtil.isNotEmpty(bizTeamProjectTaskAddParam.getUsers())){
             List<BizTeamProjectTaskUserAddParam> bizTeamProjectTasks =   bizTeamProjectTaskAddParam.getUsers().stream().map(v->{
                    BizTeamProjectTaskUserAddParam param = new BizTeamProjectTaskUserAddParam();
                             param.setTeamProjectId(bizTeamProjectTask.getTeamProjectId());
                             param.setTeamProjectTaskId(bizTeamProjectTask.getId());
                             param.setUserId(v);
                    return  param;
            }).collect(Collectors.toList());
            bizTeamProjectTaskUserService.bathAdd(bizTeamProjectTasks);
        }

        return  bizTeamProjectTask;



    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizTeamProjectTaskEditParam bizTeamProjectTaskEditParam) {
        BizTeamProjectTask bizTeamProjectTask = this.queryEntity(bizTeamProjectTaskEditParam.getId());
        JSONObject  old = JSONUtil.parseObj(bizTeamProjectTask);
        BeanUtil.copyProperties(bizTeamProjectTaskEditParam, bizTeamProjectTask);
        this.updateById(bizTeamProjectTask);
        CommonDataChangeEventCenter.doUpdateWithData(BizDataTypeEnum.BIZ_TEAM_PROJECT_TASK.getValue(),
                JSONUtil.createArray().put(old));


    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizTeamProjectTaskIdParam> bizTeamProjectTaskIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizTeamProjectTaskIdParamList, BizTeamProjectTaskIdParam::getId));
    }

    @Override
    public BizTeamProjectTaskDetail detail(BizTeamProjectTaskIdParam bizTeamProjectTaskIdParam) {
       BizTeamProjectTask teamProjectTask =  this.queryEntity(bizTeamProjectTaskIdParam.getId());
       BizTeamProjectTaskDetail result =  new BizTeamProjectTaskDetail();
       BeanUtil.copyProperties(teamProjectTask,result);

       result.setUsers(bizTeamProjectTaskUserService.queryWithTaskId(bizTeamProjectTaskIdParam.getId()));



       return  result;


    }

    @Override
    public BizTeamProjectTask queryEntity(String id) {
        BizTeamProjectTask bizTeamProjectTask = this.getById(id);
        if(ObjectUtil.isEmpty(bizTeamProjectTask)) {
            throw new CommonException("事项任务表不存在，id值为：{}", id);
        }
        return bizTeamProjectTask;
    }





}
