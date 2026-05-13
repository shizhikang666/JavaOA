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
package vip.xiaonuo.biz.modular.warehouses.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.warehouses.entity.Warehouses;
import vip.xiaonuo.biz.modular.warehouses.mapper.WarehousesMapper;
import vip.xiaonuo.biz.modular.warehouses.param.WarehousesAddParam;
import vip.xiaonuo.biz.modular.warehouses.param.WarehousesEditParam;
import vip.xiaonuo.biz.modular.warehouses.param.WarehousesIdParam;
import vip.xiaonuo.biz.modular.warehouses.param.WarehousesPageParam;
import vip.xiaonuo.biz.modular.warehouses.service.WarehousesService;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 系统仓库表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/07/19 09:37
 **/
@Service
public class WarehousesServiceImpl extends MPJBaseServiceImpl<WarehousesMapper, Warehouses> implements WarehousesService {


    @Autowired
    BizUserService bizUserService;




    @Override
    public List<Warehouses> queryList() {
        MPJLambdaWrapper<Warehouses> queryWrapper = new MPJLambdaWrapper<Warehouses>().checkSqlInjection();
        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            queryWrapper.innerJoin(BizUser.class,BizUser::getId,Warehouses::getUser);
            queryWrapper.in(BizUser::getOrgId,loginUserDataScope);
        } else {
            queryWrapper.eq(Warehouses::getUser, StpUtil.getLoginIdAsString());
        }


        return  this.list(queryWrapper);


    }

    @Override
    public Page<Warehouses> page(WarehousesPageParam warehousesPageParam) {
        MPJLambdaWrapper<Warehouses> queryWrapper = new MPJLambdaWrapper<Warehouses>().checkSqlInjection();

        if(ObjectUtil.isNotEmpty(warehousesPageParam.getName())) {
            queryWrapper.like(Warehouses::getName, warehousesPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(warehousesPageParam.getCode())) {
            queryWrapper.like(Warehouses::getCode, warehousesPageParam.getCode());
        }
        if(ObjectUtil.isNotEmpty(warehousesPageParam.getAddress())) {
            queryWrapper.like(Warehouses::getAddress, warehousesPageParam.getAddress());
        }
        if(ObjectUtil.isAllNotEmpty(warehousesPageParam.getSortField(), warehousesPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(warehousesPageParam.getSortOrder());
            queryWrapper.orderBy(true, warehousesPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(warehousesPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(Warehouses::getSortCode);
        }



        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            queryWrapper.innerJoin(BizUser.class,BizUser::getId,Warehouses::getUser);
            queryWrapper.in(BizUser::getOrgId,loginUserDataScope);
        } else {
            queryWrapper.eq(Warehouses::getUser, StpUtil.getLoginIdAsString());
        }

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }



    private   void checkParams(WarehousesEditParam warehousesEditParam){

        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        Warehouses warehouses =  this.getById(warehousesEditParam.getId());
        BizUser bizUser =     bizUserService.getById(warehouses.getUser());
        String orgId = "";
        if(ObjectUtil.isNotEmpty(bizUser)) {
            orgId = bizUser.getOrgId();
        }
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            if(!loginUserDataScope.contains(orgId)) {
                throw new CommonException("您没有权限编辑该机构下的仓库，机构id：{}", warehouses.getOrg());
            }
        } else {
            if(ObjectUtil.isEmpty(warehouses)||!warehouses.getUser().equals(StpUtil.getLoginIdAsString())) {
                throw new CommonException("您没有权限编辑该仓库，仓库所属用户：{}", warehouses.getHeadName());
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WarehousesAddParam warehousesAddParam) {
        Warehouses warehouses = BeanUtil.toBean(warehousesAddParam, Warehouses.class);
        this.save(warehouses);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WarehousesEditParam warehousesEditParam) {
        checkParams(warehousesEditParam);
        Warehouses warehouses = this.queryEntity(warehousesEditParam.getId());
        BeanUtil.copyProperties(warehousesEditParam, warehouses);
        this.updateById(warehouses);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WarehousesIdParam> warehousesIdParamList) {

        List<String> warehousesIdList = CollStreamUtil.toList(warehousesIdParamList, WarehousesIdParam::getId);
        if(ObjectUtil.isNotEmpty(warehousesIdList)) {
          Set<String> UserIdList  = this.listByIds(warehousesIdList).stream().map(Warehouses::getUser).collect(Collectors.toSet());
          Set<String> OrgIdList = bizUserService.listByIds(UserIdList).stream().map(BizUser::getOrgId).collect(Collectors.toSet());


            // 校验数据范围
            List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
            if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
                if(!loginUserDataScope.containsAll(OrgIdList)) {
                    throw new CommonException("您没有权限删除这些机构下的仓库，机构id：{}",
                            CollectionUtil.subtract(OrgIdList, loginUserDataScope));
                }
            } else {
                 Set<String> userIdList = this.listByIds(warehousesIdList).stream().map(Warehouses::getUser).collect(Collectors.toSet());
                  boolean  success =   userIdList.stream().allMatch(v->userIdList.contains(StpUtil.getLoginIdAsString()));
                  if(!success){
                      throw  new CommonException("你没有权限删除其他用户的仓库");
                  }
            }


        }

        // 执行删除
        this.removeByIds(CollStreamUtil.toList(warehousesIdParamList, WarehousesIdParam::getId));
    }

    @Override
    public Warehouses detail(WarehousesIdParam warehousesIdParam) {
        return this.queryEntity(warehousesIdParam.getId());
    }

    @Override
    public Warehouses queryEntity(String id) {
        Warehouses warehouses = this.getById(id);
        if(ObjectUtil.isEmpty(warehouses)) {
            throw new CommonException("系统仓库表不存在，id值为：{}", id);
        }
        return warehouses;
    }

    @Override
    public List<Warehouses> queryList(List<String> ids) {
         List<Warehouses> list = this.listByIds(ids);
        if(ids.size()!=list.size()){
            throw  new CommonException("仓库数量不符合");
        }

        return list;


    }

    @Override
    public void validateIdsExist(List<String> ids) {
        QueryWrapper<Warehouses> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(Warehouses::getId);
        queryWrapper.lambda().in(Warehouses::getId,ids);
        Set<String> existingIds =   this.list(queryWrapper).stream().map(Warehouses::getId).collect(Collectors.toSet());
        List<String> missingIds = ids.stream().filter(id -> !existingIds.contains(id)).collect(Collectors.toList());
        if (!missingIds.isEmpty()) {
            String message = "未找到的仓库ID: " + String.join(", ", missingIds);
            throw new CommonException(message);
        }

    }
}
