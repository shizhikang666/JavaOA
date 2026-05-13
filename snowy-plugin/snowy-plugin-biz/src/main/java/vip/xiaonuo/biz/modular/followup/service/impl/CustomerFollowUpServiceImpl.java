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
package vip.xiaonuo.biz.modular.followup.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.customer.entity.Customer;
import vip.xiaonuo.biz.modular.customer.service.CustomerService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.followup.entity.CustomerFollowUp;
import vip.xiaonuo.biz.modular.followup.mapper.CustomerFollowUpMapper;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpAddParam;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpEditParam;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpIdParam;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpPageParam;
import vip.xiaonuo.biz.modular.followup.service.CustomerFollowUpService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 客户跟踪记录Service接口实现类
 *
 * @author 李治磊
 * @date  2024/07/24 18:10
 **/
@Service
public class CustomerFollowUpServiceImpl extends MPJBaseServiceImpl<CustomerFollowUpMapper, CustomerFollowUp> implements CustomerFollowUpService {


    @Resource
    private CustomerService customerService;


    @Override
    public Page<CustomerFollowUp> page(CustomerFollowUpPageParam customerFollowUpPageParam) {

        MPJLambdaWrapper<CustomerFollowUp> queryWrapper = new MPJLambdaWrapper<CustomerFollowUp>().checkSqlInjection();

        if(ObjectUtil.isNotEmpty(customerFollowUpPageParam.getCustomerId())) {
            queryWrapper.eq(CustomerFollowUp::getCustomerId, customerFollowUpPageParam.getCustomerId());
        }

        if(ObjectUtil.isNotEmpty(customerFollowUpPageParam.getStartFollowUpTime()) && ObjectUtil.isNotEmpty(customerFollowUpPageParam.getEndFollowUpTime())) {
            queryWrapper.between(CustomerFollowUp::getFollowUpTime, customerFollowUpPageParam.getStartFollowUpTime(), customerFollowUpPageParam.getEndFollowUpTime());
        }

        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            queryWrapper.innerJoin(Customer.class,Customer::getId, CustomerFollowUp::getCustomerId);
            queryWrapper.in(Customer::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.innerJoin(Customer.class,Customer::getId, CustomerFollowUp::getCustomerId);
            queryWrapper.eq(Customer::getUser, StpUtil.getLoginIdAsString());
        }

        if(ObjectUtil.isAllNotEmpty(customerFollowUpPageParam.getSortField(), customerFollowUpPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(customerFollowUpPageParam.getSortOrder());
            queryWrapper.orderBy(true, customerFollowUpPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(customerFollowUpPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(CustomerFollowUp::getId);
        }






        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }
    private   void checkParams(CustomerFollowUpAddParam customerFollowUpAddParam){
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        Customer customer =    customerService.queryEntity(customerFollowUpAddParam.getCustomerId());
        if(ObjectUtil.isEmpty(customer)) {
            throw new CommonException("客户不存在！");
        }

        String  orgId = customer.getOrg();

        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            if(!loginUserDataScope.contains(orgId)) {
                throw new CommonException("您没有权限添加该机构下的客户线索，机构id：{}", customer.getOrg());
            }
        } else {
            if(ObjectUtil.isEmpty(customer)||!customer.getUser().equals(StpUtil.getLoginIdAsString())) {
                throw new CommonException("您没有权限添加线索，客户负责用户：{}", customer.getHeadName());
            }
        }
    }
    private   void checkParams(CustomerFollowUpEditParam customerFollowUpEditParam){



        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        Customer customer =     customerService.queryEntity(this.getById(customerFollowUpEditParam.getId()).getCustomerId());
        if(ObjectUtil.isEmpty(customer)) {
            throw new CommonException("客户不存在！");
        }
        String  orgId = customer.getOrg();

        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            if(!loginUserDataScope.contains(orgId)) {
                throw new CommonException("您没有权限编辑该机构下的客户线索，机构id：{}", customer.getOrg());
            }
        } else {
            if(ObjectUtil.isEmpty(customer)||!customer.getUser().equals(StpUtil.getLoginIdAsString())) {
                throw new CommonException("您没有权限编辑线索，客户负责用户：{}", customer.getHeadName());
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(CustomerFollowUpAddParam customerFollowUpAddParam) {

        checkParams(customerFollowUpAddParam);
        CustomerFollowUp customerFollowUp = BeanUtil.toBean(customerFollowUpAddParam, CustomerFollowUp.class);
        this.save(customerFollowUp);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(CustomerFollowUpEditParam customerFollowUpEditParam) {
        CustomerFollowUp customerFollowUp = this.queryEntity(customerFollowUpEditParam.getId());
        BeanUtil.copyProperties(customerFollowUpEditParam, customerFollowUp);
        checkParams(customerFollowUpEditParam);
        this.updateById(customerFollowUp);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<CustomerFollowUpIdParam> customerFollowUpIdParamList) {
     List<String>  customerIdList =   this.listByIds(customerFollowUpIdParamList.stream().map(
                    CustomerFollowUpIdParam::getId).toList()).stream()
                .map(CustomerFollowUp::getCustomerId).collect(Collectors.toList());
              List<Customer> customers =  customerService.listByIds(customerIdList);
              List<String> userIdList = customers.stream().map(Customer::getUser).toList();
              List<String> OrgIdList = customers.stream().map(Customer::getOrg).toList();
                // 校验数据范围
                List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
                if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
                    if(!loginUserDataScope.containsAll(OrgIdList)) {
                        throw new CommonException("您没有权限删除这些机构下的线索，机构id：{}",
                                CollectionUtil.subtract(OrgIdList, loginUserDataScope));
                    }
                } else {
                    boolean  success =   userIdList.stream().allMatch(v->userIdList.contains(StpUtil.getLoginIdAsString()));
                    if(!success){
                        throw  new CommonException("你没有权限删除其他用户的线索");
                    }
                }





        // 执行删除
        this.removeByIds(CollStreamUtil.toList(customerFollowUpIdParamList, CustomerFollowUpIdParam::getId));
    }

    @Override
    public CustomerFollowUp detail(CustomerFollowUpIdParam customerFollowUpIdParam) {
        return this.queryEntity(customerFollowUpIdParam.getId());
    }

    @Override
    public CustomerFollowUp queryEntity(String id) {
        CustomerFollowUp customerFollowUp = this.getById(id);
        if(ObjectUtil.isEmpty(customerFollowUp)) {
            throw new CommonException("客户跟踪记录不存在，id值为：{}", id);
        }
        return customerFollowUp;
    }

    @Override
    public List<CustomerFollowUp> queryListByIds(List<String> ids) {
        MPJLambdaWrapper<CustomerFollowUp> queryWrapper = new MPJLambdaWrapper<CustomerFollowUp>().checkSqlInjection();
        queryWrapper.in(CustomerFollowUp::getCustomerId, ids);
        return this.list(queryWrapper);
    }
}
