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
package vip.xiaonuo.tenant.modular.tenant.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.sys.api.SysGenerateApi;
import vip.xiaonuo.sys.api.SysRoleApi;
import vip.xiaonuo.sys.api.SysUserApi;
import vip.xiaonuo.tenant.core.enums.TenantsDataTypeEnum;
import vip.xiaonuo.tenant.modular.tenant.entity.Tenants;
import vip.xiaonuo.tenant.modular.tenant.enums.TenantsBuildEnum;
import vip.xiaonuo.tenant.modular.tenant.enums.TenantsExceptionEnum;
import vip.xiaonuo.tenant.modular.tenant.mapper.TenantsMapper;
import vip.xiaonuo.tenant.modular.tenant.param.TenantsAddParam;
import vip.xiaonuo.tenant.modular.tenant.param.TenantsEditParam;
import vip.xiaonuo.tenant.modular.tenant.param.TenantsIdParam;
import vip.xiaonuo.tenant.modular.tenant.param.TenantsPageParam;
import vip.xiaonuo.tenant.modular.tenant.service.TenantsService;


import java.util.List;
import java.util.stream.Collectors;

/**
 * 租户表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/07/03 13:39
 **/
@Service
public class TenantsServiceImpl extends ServiceImpl<TenantsMapper, Tenants> implements TenantsService {



    @Autowired
    TenantsMapper tenantsMapper;


    @Resource
    SysGenerateApi sysGenerateApi;


    @Override
    public Page<Tenants> page(TenantsPageParam tenantsPageParam) {
        QueryWrapper<Tenants> queryWrapper = new QueryWrapper<Tenants>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(tenantsPageParam.getSortField(), tenantsPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(tenantsPageParam.getSortOrder());
            queryWrapper.orderBy(true, tenantsPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(tenantsPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(Tenants::getTenantId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    /**
     * 租户添加逻辑 需要给对应的租户绑定超级用户赋予授权权限！
     * @param tenantsAddParam
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(TenantsAddParam tenantsAddParam) {

        boolean isExist =  count(new QueryWrapper<Tenants>().lambda().eq(Tenants::getTenantName,tenantsAddParam.getTenantName()))>0;
        if(isExist){
            throw  new CommonException(TenantsExceptionEnum.TENANTS_EXCEPTION_IS_EXIST.getValue());
        }
        Tenants tenants = BeanUtil.toBean(tenantsAddParam, Tenants.class);
        tenants.setCode(RandomUtil.randomNumbers(10));
        tenantsMapper.insert(tenants);
        //生成超级Admin并生成账号
        sysGenerateApi.generateDefaultSysData(tenants.getTenantId(),tenantsAddParam.getTenantName());
        CommonDataChangeEventCenter.doAddWithData(TenantsDataTypeEnum.TENANTS.getValue(), JSONUtil.createArray().put(tenants));


    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(TenantsEditParam tenantsEditParam) {
        Tenants tenants = this.queryEntity(tenantsEditParam.getTenantId());

        boolean isSystem =    TenantsBuildEnum.TENANT_IN_MODULE_CODE.getValue().equals(   tenants.getCode());

        if(isSystem){
            throw  new CommonException(TenantsExceptionEnum.TENANTS_EXCEPTION_Edit.getValue());
        }

        BeanUtil.copyProperties(tenantsEditParam, tenants);
        this.updateById(tenants);

        CommonDataChangeEventCenter.doUpdateWithData(TenantsDataTypeEnum.TENANTS.getValue(), JSONUtil.createArray().put(tenants));

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<TenantsIdParam> tenantsIdParamList) {

        List<String> IdList = CollStreamUtil.toList(tenantsIdParamList, TenantsIdParam::getId);
        boolean isSystem  =this.listByIds(IdList).stream().map(Tenants::getCode).collect(Collectors.toSet()).contains(TenantsBuildEnum.TENANT_IN_MODULE_CODE.getValue());
        if(isSystem){
            throw  new  CommonException(TenantsExceptionEnum.TENANTS_EXCEPTION_DELETE.getValue());
        }
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(tenantsIdParamList, TenantsIdParam::getId));
        CommonDataChangeEventCenter.doDeleteWithDataId(TenantsDataTypeEnum.TENANTS.getValue(), IdList);
    }

    @Override
    public Tenants detail(TenantsIdParam tenantsIdParam) {
        return this.queryEntity(tenantsIdParam.getId());
    }

    @Override
    public Tenants queryEntity(String id) {
        Tenants tenants = this.getById(id);
        if(ObjectUtil.isEmpty(tenants)) {
            throw new CommonException("租户表不存在，id值为：{}", id);
        }
        return tenants;
    }

    @Override
    public List<Tenants> getTenantsByIds(List<String> tenantIds) {
        return  this.list(new QueryWrapper<Tenants>().in("tenant_id", tenantIds));
    }
}
