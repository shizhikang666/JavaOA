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
package vip.xiaonuo.biz.modular.customer.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.PageUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.customer.enums.CustomerStautsEnum;
import vip.xiaonuo.biz.modular.customer.enums.CustomerTypeEnum;
import vip.xiaonuo.biz.modular.customer.param.*;
import vip.xiaonuo.biz.modular.customer.result.CustomerDetail;
import vip.xiaonuo.biz.modular.followup.service.CustomerFollowUpService;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleproject.result.BizSaleProjectDetail;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.param.BizUserQueryParam;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.customer.entity.Customer;
import vip.xiaonuo.biz.modular.customer.mapper.CustomerMapper;
import vip.xiaonuo.biz.modular.customer.service.CustomerService;
import vip.xiaonuo.common.util.CommonCryptogramUtil;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 客户Service接口实现类
 *
 * @author 李治磊
 * @date  2024/07/16 15:50
 **/
@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements CustomerService {

    @Resource
    BizUserService bizUserService;

    @Resource
    BizOrgService bizOrgService;


    @Resource
    CustomerFollowUpService customerFollowUpService;
    @Override
    public Page<Customer> page(CustomerPageParam customerPageParam) {
        QueryWrapper<Customer> queryWrapper = new QueryWrapper<Customer>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(customerPageParam.getName())) {
            queryWrapper.lambda().like(Customer::getName, customerPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(customerPageParam.getContacts())) {
            queryWrapper.lambda().like(Customer::getContacts, customerPageParam.getContacts());
        }
        if(ObjectUtil.isNotEmpty(customerPageParam.getPhone())) {
            //queryWrapper.lambda().like(Customer::getPhone, customerPageParam.getPhone());

            queryWrapper.lambda().eq( Customer::getPhone,  CommonCryptogramUtil.doSm4CbcEncrypt(customerPageParam.getPhone()));

        }
        if(ObjectUtil.isNotEmpty(customerPageParam.getDetailsAddress())) {
            queryWrapper.lambda().like(Customer::getDetailsAddress, customerPageParam.getDetailsAddress());
        }
        if(ObjectUtil.isNotEmpty(customerPageParam.getAddress())) {
            queryWrapper.lambda().like(Customer::getAddress, customerPageParam.getAddress());
        }
        if(ObjectUtil.isNotEmpty(customerPageParam.getStatus())) {
            queryWrapper.lambda().eq(Customer::getStatus, customerPageParam.getStatus());
        }

        if(ObjectUtil.isNotEmpty(customerPageParam.getSourceType())){
            queryWrapper.lambda().eq(Customer::getSourceType,customerPageParam.getSourceType());
        }


        if(ObjectUtil.isNotEmpty(customerPageParam.getHeadName())){

           List<String> ids= bizUserService.queryUser(new BizUserQueryParam().setName(customerPageParam.getHeadName()));

            if(ObjectUtil.isNotEmpty(ids)){
                queryWrapper.lambda().in(Customer::getUser, ids);
            }else {
                queryWrapper.lambda().eq(Customer::getUser, customerPageParam.getHeadName());
            }
        }

        if(ObjectUtil.isNotEmpty(customerPageParam.getCreateUserName())){

            List<String> ids= bizUserService.queryUser(new BizUserQueryParam().setName(customerPageParam.getCreateUserName()));

            if(ObjectUtil.isNotEmpty(ids)){
                queryWrapper.lambda().in(Customer::getCreateUser, ids);
            }else {
                queryWrapper.lambda().eq(Customer::getCreateUser, customerPageParam.getCreateUserName());
            }
        }


        if(ObjectUtil.isAllNotEmpty(customerPageParam.getSortField(), customerPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(customerPageParam.getSortOrder());
            queryWrapper.orderBy(true, customerPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(customerPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(Customer::getSortCode);
        }

        if(ObjectUtil.isNotEmpty(customerPageParam.getOrgId())){
           List<BizOrg> bizOrgList = bizOrgService.getChildListById(bizOrgService.getAllOrgList(),customerPageParam.getOrgId(),true);
            if(ObjectUtil.isNotEmpty(bizOrgList)){
                queryWrapper.lambda().in(Customer::getOrg, bizOrgList.stream().map(BizOrg::getId).collect(Collectors.toList()));
            }else {
                return CommonPageRequest.defaultPage();
            }
        }

        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {

            queryWrapper.lambda().in(Customer::getOrg, loginUserDataScope);

        } else {
            queryWrapper.lambda().eq(Customer::getUser, StpUtil.getLoginIdAsString());
        }

        if(ObjectUtil.isNotEmpty(customerPageParam.getShowRepeat())&&customerPageParam.getShowRepeat()){

            queryWrapper.inSql("phone", "SELECT phone FROM customer GROUP BY phone HAVING COUNT(*) > 1");


        }


        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<CustomerDetail> detailList(CustomerListParam customerPageParam) {
        QueryWrapper<Customer> queryWrapper = new QueryWrapper<Customer>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(customerPageParam.getName())) {
            queryWrapper.lambda().like(Customer::getName, customerPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(customerPageParam.getContacts())) {
            queryWrapper.lambda().like(Customer::getContacts, customerPageParam.getContacts());
        }
        if(ObjectUtil.isNotEmpty(customerPageParam.getPhone())) {
            //queryWrapper.lambda().like(Customer::getPhone, customerPageParam.getPhone());

            queryWrapper.lambda().eq( Customer::getPhone,  CommonCryptogramUtil.doSm4CbcEncrypt(customerPageParam.getPhone()));

        }
        if(ObjectUtil.isNotEmpty(customerPageParam.getDetailsAddress())) {
            queryWrapper.lambda().like(Customer::getDetailsAddress, customerPageParam.getDetailsAddress());
        }
        if(ObjectUtil.isNotEmpty(customerPageParam.getAddress())) {
            queryWrapper.lambda().like(Customer::getAddress, customerPageParam.getAddress());
        }
        if(ObjectUtil.isNotEmpty(customerPageParam.getStatus())) {
            queryWrapper.lambda().eq(Customer::getStatus, customerPageParam.getStatus());
        }

        if(ObjectUtil.isNotEmpty(customerPageParam.getSourceType())){
            queryWrapper.lambda().eq(Customer::getSourceType,customerPageParam.getSourceType());
        }


        if(ObjectUtil.isNotEmpty(customerPageParam.getHeadName())){

            List<String> ids= bizUserService.queryUser(new BizUserQueryParam().setName(customerPageParam.getHeadName()));

            if(ObjectUtil.isNotEmpty(ids)){
                queryWrapper.lambda().in(Customer::getUser, ids);
            }else {
                queryWrapper.lambda().eq(Customer::getUser, customerPageParam.getHeadName());
            }
        }

        if(ObjectUtil.isNotEmpty(customerPageParam.getCreateUserName())){

            List<String> ids= bizUserService.queryUser(new BizUserQueryParam().setName(customerPageParam.getCreateUserName()));

            if(ObjectUtil.isNotEmpty(ids)){
                queryWrapper.lambda().in(Customer::getCreateUser, ids);
            }else {
                queryWrapper.lambda().eq(Customer::getCreateUser, customerPageParam.getCreateUserName());
            }
        }


        if(ObjectUtil.isNotEmpty(customerPageParam.getOrgId())){
            List<BizOrg> bizOrgList = bizOrgService.getChildListById(bizOrgService.getAllOrgList(),customerPageParam.getOrgId(),true);
            if(ObjectUtil.isNotEmpty(bizOrgList)){
                queryWrapper.lambda().in(Customer::getOrg, bizOrgList.stream().map(BizOrg::getId).collect(Collectors.toList()));
            }else {
                return   ListUtil.empty();
            }
        }

        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {

            queryWrapper.lambda().in(Customer::getOrg, loginUserDataScope);

        } else {
            queryWrapper.lambda().eq(Customer::getUser, StpUtil.getLoginIdAsString());
        }




        List<Customer> customerList = this.list(queryWrapper);
        Map<String, CustomerDetail> map = customerList.stream()
                .collect(Collectors.toMap(
                        Customer::getId,
                        v -> new CustomerDetail().setCustomer(v)
                                .setCustomerFollowUps(new ArrayList<>())
                ));

        List<String> customerIds = new ArrayList<>(map.keySet());

        if(ObjectUtil.isEmpty(customerIds)){
            return  ListUtil.empty();
        }

        customerFollowUpService.queryListByIds(customerIds).stream().forEach(v->{
            map.get(v.getCustomerId()).getCustomerFollowUps().add(v);
        });


        return new ArrayList<>(map.values());

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(CustomerAddParam customerAddParam) {
        Customer customer = BeanUtil.toBean(customerAddParam, Customer.class);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.CUSTOMER.getValue(), JSONUtil.createArray().put(customer));
        this.save(customer);
    }

    @Override
    @Transactional
    public Customer addHistoryCustomer(BizHistoryCustomerAddParam param) {
        Customer customer = BeanUtil.toBean(param, Customer.class);
        customer.setName(param.getCustomerName());
        customer.setOrg(bizUserService.queryEntity(param.getUser()).getOrgName());
        customer.setCustomType(CustomerTypeEnum.OLD.getValue());
        customer.setStatus(CustomerStautsEnum.ENABLE.getValue());

        this.save(customer);

        return customer;

    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(CustomerEditParam customerEditParam) {
        Customer customer = this.queryEntity(customerEditParam.getId());
       JSONArray JSON = JSONUtil.createArray().put(customer);
        BeanUtil.copyProperties(customerEditParam, customer);
        CommonDataChangeEventCenter.doUpdateWithData(BizDataTypeEnum.CUSTOMER.getValue(), JSON.put(customer));
        this.updateById(customer);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<CustomerIdParam> customerIdParamList) {

        CommonDataChangeEventCenter.doDeleteWithDataId(BizDataTypeEnum.CUSTOMER.getValue(), customerIdParamList.stream().map(CustomerIdParam::getId).toList());
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(customerIdParamList, CustomerIdParam::getId));

    }

    @Override
    public Customer detail(CustomerIdParam customerIdParam) {
        return this.queryEntity(customerIdParam.getId());
    }

    @Override
    @Transactional
    public void editCustomerHead(CustomerHeadEditParam param) {
      BizUser bizUser =  bizUserService.queryEntityByPermission(param.getUser());
       Customer customer =  this.queryEntity(param.getId());
       customer.setUser(bizUser.getId());
       customer.setOrg(bizUser.getOrgId());
       this.updateById(customer);

    }

    @Override
    public Customer queryEntity(String id) {
        Customer customer = this.getById(id);
        if(ObjectUtil.isEmpty(customer)) {
            throw new CommonException("客户不存在，id值为：{}", id);
        }
        return customer;
    }

    @Transactional
    @Override
    public BigDecimal addDealAmount(String id) {
        QueryWrapper<Customer> queryWrapper = new QueryWrapper<Customer>();
        queryWrapper .lambda().eq(Customer::getId, id).select(Customer::getDealAmount,Customer::getVersion,Customer::getId,Customer::getAddress,Customer::getPhone);
        Customer customer = this.getOne(queryWrapper);
        customer.setDealAmount( customer.getDealAmount().add(BigDecimal.ONE));
        this.updateById(customer);
        return customer.getDealAmount();


    }



    @Override
    public List<String> queryCustomerIdList(CustomerQueryParam param) {
        QueryWrapper<Customer> queryWrapper = new QueryWrapper<Customer>();
        if(ObjectUtil.isNotEmpty(param.getCustomerSourceType())){
            queryWrapper.lambda().in(Customer::getSourceType, param.getCustomerSourceType());
        }
        if(ObjectUtil.isNotEmpty(param.getName())){
            queryWrapper.lambda().like(Customer::getName, param.getName());
        }

        return  this.list(queryWrapper).stream().map(Customer::getId).toList();

    }


}
