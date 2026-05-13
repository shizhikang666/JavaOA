
package vip.xiaonuo.biz.modular.bizteamprojectuser.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizrelation.enums.BizRelationCategoryEnum;
import vip.xiaonuo.biz.modular.bizrelation.service.BizRelationService;
import vip.xiaonuo.biz.modular.bizteamproject.entity.BizTeamProject;
import vip.xiaonuo.biz.modular.bizteamproject.enums.BizTeamProjectEnum;
import vip.xiaonuo.biz.modular.bizteamproject.service.BizTeamProjectService;
import vip.xiaonuo.biz.modular.bizteamprojectuser.enums.BizTeamProjectUserRoleEnum;
import vip.xiaonuo.biz.modular.bizteamprojectuser.param.*;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizteamprojectuser.entity.BizTeamProjectUser;
import vip.xiaonuo.biz.modular.bizteamprojectuser.mapper.BizTeamProjectUserMapper;
import vip.xiaonuo.biz.modular.bizteamprojectuser.service.BizTeamProjectUserService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 团队项目表Service接口实现类
 *
 * @author 李治磊
 * @date  2025/01/18 16:35
 **/
@Service
public class BizTeamProjectUserServiceImpl extends MPJBaseServiceImpl<BizTeamProjectUserMapper, BizTeamProjectUser> implements BizTeamProjectUserService {

    @Resource
    BizTeamProjectService bizTeamProjectService;


    @Resource
    BizUserService bizUserService;

    @Resource
    BizRelationService bizRelationService;


    @Override
    public Page<BizTeamProjectUser> page(BizTeamProjectUserPageParam bizTeamProjectUserPageParam) {
        QueryWrapper<BizTeamProjectUser> queryWrapper = new QueryWrapper<BizTeamProjectUser>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizTeamProjectUserPageParam.getSortField(), bizTeamProjectUserPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectUserPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectUserPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTeamProjectUserPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTeamProjectUser::getId);
        }

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    @Transactional
    public void addLeader(String projectId) {
        BizTeamProject bizTeamProject =  bizTeamProjectService.queryEntity(projectId);
        if(ObjectUtil.isEmpty(bizTeamProject)){
            throw  new CommonException("团队项目不存在！");
        }
        QueryWrapper<BizTeamProjectUser> bizTeamProjectUserQueryWrapper = new QueryWrapper<>();
        bizTeamProjectUserQueryWrapper.lambda().eq(BizTeamProjectUser::getTeamProjectId,projectId);
        bizTeamProjectUserQueryWrapper.lambda().eq(BizTeamProjectUser::getUserId,StpUtil.getLoginId());
        if(ObjectUtil.isNotEmpty(this.getOne(bizTeamProjectUserQueryWrapper))){
            throw  new CommonException("用户已经在团队了！");
        }
        BizTeamProjectUser bizTeamProjectUser = new BizTeamProjectUser();
        bizTeamProjectUser.setTeamProjectId(projectId);
        bizTeamProjectUser.setUserId((String) StpUtil.getLoginId());
        bizTeamProjectUser.setRoleType(BizTeamProjectUserRoleEnum.LEADER.getValue());
        //添加权限
        bizRelationService.saveRelationWithClear(projectId,(String) StpUtil.getLoginId(), BizRelationCategoryEnum.TEAM_PROJECT_USER_HAS_RESOURCE_PERMISSION.getValue(),JSONUtil.toJsonStr(BizTeamProjectUserRoleEnum.LEADER.getPermission()));
        this.save(bizTeamProjectUser);



    }






    @Override
    @Transactional
    public void batchAdd(BizTeamProjectUserAddParam bizTeamProjectUserAddParam) {
        if(ObjectUtil.isEmpty(bizTeamProjectUserAddParam)){
            throw  new CommonException("加入用户列表不能为空！");
        }

        List<BizUser> users =  bizUserService.queryEntityList(bizTeamProjectUserAddParam.getUsers());
        if(users.size()!=bizTeamProjectUserAddParam.getUsers().size()){
            throw  new CommonException("错误用户数量不负");
        }
        BizTeamProject bizTeamProject =   bizTeamProjectService.queryEntity(bizTeamProjectUserAddParam.getTeamProjectId());
        QueryWrapper<BizTeamProjectUser> bizTeamProjectUserQueryWrapper = new QueryWrapper<>();
        bizTeamProjectUserQueryWrapper.lambda().eq(BizTeamProjectUser::getTeamProjectId,bizTeamProject);
        bizTeamProjectUserQueryWrapper.lambda().in(BizTeamProjectUser::getUserId,bizTeamProjectUserAddParam.getUsers());
       if(ObjectUtil.isNotEmpty(  this.list(bizTeamProjectUserQueryWrapper))){
           throw  new CommonException("已有用户在团队之中无法添加！");
       }
        List<BizTeamProjectUser> list =    bizTeamProjectUserAddParam.getUsers().stream().map(v->{
             BizTeamProjectUser bizTeamProjectUser =  new BizTeamProjectUser();
             bizTeamProjectUser.setUserId(v);
             bizTeamProjectUser.setRoleType(bizTeamProjectUserAddParam.getRoleType());
             bizTeamProjectUser.setTeamProjectId(bizTeamProjectUserAddParam.getTeamProjectId());
            return  bizTeamProjectUser;
        }).collect(Collectors.toList());
       this.saveBatch(list);
       bizTeamProjectService.updateById(bizTeamProject);
       CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_TEAM_PROJECT_USER.getValue(), JSONUtil.parseArray(list));




    }



    //检测当前登录用户对某个资源的管理权限
    @Override
    public  void checkPermission(String projectId,String code){

        BizTeamProject bizTeamProject =  bizTeamProjectService.queryEntity(projectId);
        if(ObjectUtil.isEmpty(bizTeamProject)){
            throw  new CommonException("团队项目不存在！");
        }

        QueryWrapper<BizTeamProjectUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BizTeamProjectUser::getTeamProjectId,projectId);
        queryWrapper.lambda().eq(BizTeamProjectUser::getUserId, StpUtil.getLoginId());
        BizTeamProjectUser bizTeamProjectUser =  this.getOne(queryWrapper);
        if(ObjectUtil.isEmpty( bizTeamProjectUser)){
            throw  new CommonException("没有权限！");
        }

        if(ObjectUtil.isEmpty(code)){
            return;
        }
        String find =   BizTeamProjectUserRoleEnum.getPermissionsByRole(bizTeamProjectUser.getRoleType()).stream().filter(v->v.equals(code)).findFirst().orElse(null);
        if(ObjectUtil.isEmpty(find)){
            throw  new CommonException("没有此项权限：{}",code);
        }



    }






    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizTeamProjectUserEditParam bizTeamProjectUserEditParam) {
        BizTeamProjectUser bizTeamProjectUser = this.queryEntity(bizTeamProjectUserEditParam.getId());
        BeanUtil.copyProperties(bizTeamProjectUserEditParam, bizTeamProjectUser);
        this.updateById(bizTeamProjectUser);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizTeamProjectUserIdParam> bizTeamProjectUserIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizTeamProjectUserIdParamList, BizTeamProjectUserIdParam::getId));
    }

    @Override
    public BizTeamProjectUser detail(BizTeamProjectUserIdParam bizTeamProjectUserIdParam) {
        return this.queryEntity(bizTeamProjectUserIdParam.getId());
    }

    @Override
    public BizTeamProjectUser queryEntity(String id) {
        BizTeamProjectUser bizTeamProjectUser = this.getById(id);
        if(ObjectUtil.isEmpty(bizTeamProjectUser)) {
            throw new CommonException("团队项目表不存在，id值为：{}", id);
        }
        return bizTeamProjectUser;
    }

    @Override
    public BizTeamProjectUser queryEntity(BizTeamProjectUserQueryParam param) {

        if(ObjectUtil.isEmpty(param)){
            throw  new CommonException("查询参数不能为空！");
        }

        QueryWrapper<BizTeamProjectUser> bizTeamProjectUserQueryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(param.getTeamProjectId())){
                    bizTeamProjectUserQueryWrapper.lambda().eq(BizTeamProjectUser::getTeamProjectId,param.getTeamProjectId());

            }

        if(ObjectUtil.isNotEmpty(param.getUserId())){
                bizTeamProjectUserQueryWrapper.lambda().eq(BizTeamProjectUser::getUserId,param.getUserId());
        }

       BizTeamProjectUser bizTeamProjectUser =  this.getOne(bizTeamProjectUserQueryWrapper);

        if(ObjectUtil.isEmpty(bizTeamProjectUser)){
            throw  new CommonException("用户不存在！");
        }

        BizTeamProjectUserRoleEnum bizTeamProjectEnum = BizTeamProjectUserRoleEnum.getEnum(bizTeamProjectUser.getRoleType());
        bizTeamProjectUser.setPermissionCode(bizTeamProjectEnum.getPermission());
        bizTeamProjectUser.setRoleName(bizTeamProjectEnum.getName());

        return  bizTeamProjectUser;



    }

    @Override
    public List<BizTeamProjectUser> queryEntityList(BizTeamProjectUserQueryParam param) {
        QueryWrapper<BizTeamProjectUser> bizTeamProjectUserQueryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(param.getTeamProjectId())){
            bizTeamProjectUserQueryWrapper.lambda().eq(BizTeamProjectUser::getTeamProjectId,param.getTeamProjectId());
        }
        if(ObjectUtil.isNotEmpty(param.getUserId())){
            bizTeamProjectUserQueryWrapper.lambda().eq(BizTeamProjectUser::getTeamProjectId,param.getTeamProjectId());
        }
        List<BizTeamProjectUser> bizTeamProjectUser =  this.list(bizTeamProjectUserQueryWrapper);
        bizTeamProjectUser.forEach(v->{
            BizTeamProjectUserRoleEnum bizTeamProjectEnum = BizTeamProjectUserRoleEnum.getEnum(v.getRoleType());
            v.setPermissionCode(bizTeamProjectEnum.getPermission());
            v.setRoleName(bizTeamProjectEnum.getName());

        });




        return bizTeamProjectUser;
    }
}
