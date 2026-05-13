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
package vip.xiaonuo.biz.modular.supplier.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.aliyun.tea.Validation;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.simpleframework.xml.core.Validate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.supplier.enums.SupplierEnum;
import vip.xiaonuo.biz.modular.supplier.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.supplier.entity.Supplier;
import vip.xiaonuo.biz.modular.supplier.mapper.SupplierMapper;
import vip.xiaonuo.biz.modular.supplier.service.SupplierService;

import java.util.List;

/**
 * 供应商Service接口实现类
 *
 * @author 李治磊
 * @date  2024/07/15 17:50
 **/
@Service
public class SupplierServiceImpl extends ServiceImpl<SupplierMapper, Supplier> implements SupplierService {

    @Override
    public Page<Supplier> page(SupplierPageParam supplierPageParam) {
        QueryWrapper<Supplier> queryWrapper = new QueryWrapper<Supplier>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(supplierPageParam.getName())) {
            queryWrapper.lambda().like(Supplier::getName, supplierPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getContacts())) {
            queryWrapper.lambda().like(Supplier::getContacts, supplierPageParam.getContacts());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getPhone())) {
            queryWrapper.lambda().like(Supplier::getPhone, supplierPageParam.getPhone());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getBankName())) {
            queryWrapper.lambda().like(Supplier::getBankName, supplierPageParam.getBankName());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getBankAccount())) {
            queryWrapper.lambda().like(Supplier::getBankAccount, supplierPageParam.getBankAccount());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getStatus())) {
            queryWrapper.lambda().eq(Supplier::getStatus, supplierPageParam.getStatus());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getEnterpriseNature())) {
            queryWrapper.lambda().like(Supplier::getEnterpriseNature, supplierPageParam.getEnterpriseNature());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getTaxRegistrationNumber())) {
            queryWrapper.lambda().like(Supplier::getTaxRegistrationNumber, supplierPageParam.getTaxRegistrationNumber());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getPaymentMethod())) {
            queryWrapper.lambda().like(Supplier::getPaymentMethod, supplierPageParam.getPaymentMethod());
        }
        if(ObjectUtil.isAllNotEmpty(supplierPageParam.getSortField(), supplierPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(supplierPageParam.getSortOrder());
            queryWrapper.orderBy(true, supplierPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(supplierPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(Supplier::getSortCode);
        }

      if(ObjectUtil.isNotEmpty(  StpLoginUserUtil.getLoginUserDataScope())){

            queryWrapper.lambda().in(Supplier::getOrg,StpLoginUserUtil.getLoginUserDataScope());

      }else {
          queryWrapper.lambda().eq(Supplier::getCreateUser, StpUtil.getLoginId());
      }



        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<Supplier> list(SupplierPageParam supplierPageParam) {
        QueryWrapper<Supplier> queryWrapper = new QueryWrapper<Supplier>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(supplierPageParam.getName())) {
            queryWrapper.lambda().like(Supplier::getName, supplierPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getContacts())) {
            queryWrapper.lambda().like(Supplier::getContacts, supplierPageParam.getContacts());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getPhone())) {
            queryWrapper.lambda().like(Supplier::getPhone, supplierPageParam.getPhone());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getBankName())) {
            queryWrapper.lambda().like(Supplier::getBankName, supplierPageParam.getBankName());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getBankAccount())) {
            queryWrapper.lambda().like(Supplier::getBankAccount, supplierPageParam.getBankAccount());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getStatus())) {
            queryWrapper.lambda().eq(Supplier::getStatus, supplierPageParam.getStatus());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getEnterpriseNature())) {
            queryWrapper.lambda().like(Supplier::getEnterpriseNature, supplierPageParam.getEnterpriseNature());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getTaxRegistrationNumber())) {
            queryWrapper.lambda().like(Supplier::getTaxRegistrationNumber, supplierPageParam.getTaxRegistrationNumber());
        }
        if(ObjectUtil.isNotEmpty(supplierPageParam.getPaymentMethod())) {
            queryWrapper.lambda().like(Supplier::getPaymentMethod, supplierPageParam.getPaymentMethod());
        }
        if(ObjectUtil.isAllNotEmpty(supplierPageParam.getSortField(), supplierPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(supplierPageParam.getSortOrder());
            queryWrapper.orderBy(true, supplierPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(supplierPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(Supplier::getSortCode);
        }
        return this.list(queryWrapper);
    }

    @Override
    public List<Supplier> queryListByName(SupplierQueryParam supplierQueryParam) {
        QueryWrapper<Supplier> queryWrapper = new QueryWrapper<Supplier>().checkSqlInjection();
        queryWrapper.lambda().and(
                w->w.or()
                .like(Supplier::getName, supplierQueryParam.getName()).
                or()
                .like(Supplier::getAliasName,supplierQueryParam.getName())
        );


        queryWrapper.lambda().eq(Supplier::getStatus, SupplierEnum.ENABLE);
        return  this.list(queryWrapper);
    }

    @Override
    @Transactional
    public void addNotRepeated(@Validated SupplierAddParam param) {
        QueryWrapper<Supplier> queryWrapper = new QueryWrapper<Supplier>().checkSqlInjection();
        queryWrapper.lambda().eq(Supplier::getName, param.getName());
       List<Supplier> supplier = this.list(queryWrapper);
       if(ObjectUtil.isNotEmpty(supplier)) {
           return;
       }
       this.add(param);






    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(SupplierAddParam supplierAddParam) {
        Supplier supplier = BeanUtil.toBean(supplierAddParam, Supplier.class);
        if(ObjectUtil.isEmpty(supplier.getStatus())) {
                supplier.setStatus(SupplierEnum.ENABLE.getValue());

        }
        this.save(supplier);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(SupplierEditParam supplierEditParam) {
        Supplier supplier = this.queryEntity(supplierEditParam.getId());
        BeanUtil.copyProperties(supplierEditParam, supplier);
        this.updateById(supplier);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<SupplierIdParam> supplierIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(supplierIdParamList, SupplierIdParam::getId));
    }

    @Override
    public Supplier detail(SupplierIdParam supplierIdParam) {
        return this.queryEntity(supplierIdParam.getId());
    }

    @Override
    public Supplier queryEntity(String id) {
        Supplier supplier = this.getById(id);
        if(ObjectUtil.isEmpty(supplier)) {
            throw new CommonException("供应商不存在，id值为：{}", id);
        }
        return supplier;
    }



}
