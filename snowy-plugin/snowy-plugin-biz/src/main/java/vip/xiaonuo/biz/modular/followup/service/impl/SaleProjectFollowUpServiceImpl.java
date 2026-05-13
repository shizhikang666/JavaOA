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
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.customer.entity.Customer;
import vip.xiaonuo.biz.modular.followup.entity.CustomerFollowUp;
import vip.xiaonuo.biz.modular.followup.mapper.SaleProjectFollowUpMapper;
import vip.xiaonuo.biz.modular.followup.param.*;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.followup.entity.SaleProjectFollowUp;

import vip.xiaonuo.biz.modular.followup.service.SaleProjectFollowUpService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 销售项目跟踪记录Service接口实现类
 *
 * @author 李治磊
 * @date  2024/07/29 09:01
 **/
@Service
public class SaleProjectFollowUpServiceImpl extends ServiceImpl<SaleProjectFollowUpMapper, SaleProjectFollowUp> implements SaleProjectFollowUpService {



    @Resource
    private BizSaleProjectService bizSaleProjectService;



    private   void  checkParams(SaleProjectFollowUpAddParam saleProjectFollowUpAddParam){
       BizSaleProject project = bizSaleProjectService.getById(saleProjectFollowUpAddParam.getProjectId());


        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();

        if(ObjectUtil.isEmpty(project)) {
            throw new CommonException("销售项目不存在！");
        }

        String orgId = project.getOrg();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            if(!loginUserDataScope.contains(orgId)) {
                throw new CommonException("您没有权限添加该机构下的项目记录，机构id：{}", project.getOrg());
            }
        } else {
            if(ObjectUtil.isEmpty(project)||!project.getUser().equals(StpUtil.getLoginIdAsString())) {
                throw new CommonException("您没有权限添加记录，项目负责用户：{}", project.getHeadName());
            }
        }

    };


    private   void  checkParams(SaleProjectFollowUpEditParam saleProjectFollowUpAddParam){
        BizSaleProject project = bizSaleProjectService.getById(saleProjectFollowUpAddParam.getProjectId());
        if(ObjectUtil.isEmpty(project)) {
            throw new CommonException("销售项目不存在！");
        }

        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        String orgId = project.getOrg();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            if(!loginUserDataScope.contains(orgId)) {
                throw new CommonException("您没有权限修改该机构下的项目跟进记录，机构id：{}", project.getOrg());
            }
        } else {
            if(ObjectUtil.isEmpty(project)||!project.getUser().equals(StpUtil.getLoginIdAsString())) {
                throw new CommonException("您没有权限修改项目跟进记录，项目负责用户：{}", project.getHeadName());
            }
        }

    };


    @Override
    public List<SaleProjectFollowUp> queryListInProjectId(List<String> ids) {
        QueryWrapper<SaleProjectFollowUp> queryWrapper = new QueryWrapper<>();

        queryWrapper.lambda().in(SaleProjectFollowUp::getProjectId,ids);
        return this.list(queryWrapper);
    }

    @Override
    public Page<SaleProjectFollowUp> page(SaleProjectFollowUpPageParam saleProjectFollowUpPageParam) {
        MPJLambdaWrapper<SaleProjectFollowUp> queryWrapper = new MPJLambdaWrapper<SaleProjectFollowUp>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(saleProjectFollowUpPageParam.getProjectId())) {
            queryWrapper.eq(SaleProjectFollowUp::getProjectId, saleProjectFollowUpPageParam.getProjectId());
        }
        if(ObjectUtil.isNotEmpty(saleProjectFollowUpPageParam.getStartFollowUpTime()) && ObjectUtil.isNotEmpty(saleProjectFollowUpPageParam.getEndFollowUpTime())) {
            queryWrapper.between(SaleProjectFollowUp::getFollowUpTime, saleProjectFollowUpPageParam.getStartFollowUpTime(), saleProjectFollowUpPageParam.getEndFollowUpTime());
        }
        if(ObjectUtil.isNotEmpty(saleProjectFollowUpPageParam.getCategory())) {
            queryWrapper.eq(SaleProjectFollowUp::getCategory, saleProjectFollowUpPageParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(saleProjectFollowUpPageParam.getContent())) {
            queryWrapper.like(SaleProjectFollowUp::getContent, saleProjectFollowUpPageParam.getContent());
        }


        // 校验数据范围 只能查看负责项目的跟进记录
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            queryWrapper.innerJoin(BizSaleProject.class,BizSaleProject::getId, SaleProjectFollowUp::getProjectId);
            queryWrapper.in(BizSaleProject::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的项目编号，不能看到我创建的
            queryWrapper.innerJoin(BizSaleProject.class,BizSaleProject::getId, SaleProjectFollowUp::getProjectId);
            queryWrapper.eq(BizSaleProject::getUser, StpUtil.getLoginIdAsString());
        }


        if(ObjectUtil.isAllNotEmpty(saleProjectFollowUpPageParam.getSortField(), saleProjectFollowUpPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(saleProjectFollowUpPageParam.getSortOrder());
            queryWrapper.orderBy(true, saleProjectFollowUpPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(saleProjectFollowUpPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(SaleProjectFollowUp::getId);
        }

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(SaleProjectFollowUpAddParam saleProjectFollowUpAddParam) {
        checkParams(saleProjectFollowUpAddParam);
        SaleProjectFollowUp saleProjectFollowUp = BeanUtil.toBean(saleProjectFollowUpAddParam, SaleProjectFollowUp.class);
        if(ObjectUtil.isNotEmpty(saleProjectFollowUpAddParam.getFileList()) ){
            saleProjectFollowUp.setExtJson(JSONUtil.toJsonStr(JSONUtil.createObj().set("fileList",saleProjectFollowUpAddParam.getFileList())));
        }
        this.save(saleProjectFollowUp);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(SaleProjectFollowUpEditParam saleProjectFollowUpEditParam) {
        checkParams(saleProjectFollowUpEditParam);
        SaleProjectFollowUp saleProjectFollowUp = this.queryEntity(saleProjectFollowUpEditParam.getId());
        BeanUtil.copyProperties(saleProjectFollowUpEditParam, saleProjectFollowUp);
        this.updateById(saleProjectFollowUp);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<SaleProjectFollowUpIdParam> saleProjectFollowUpIdParamList) {

        List<String>  projectIdList =   this.listByIds(saleProjectFollowUpIdParamList.stream().map(
                        SaleProjectFollowUpIdParam::getId).toList()).stream()
                .map(SaleProjectFollowUp::getProjectId).toList();
        List<BizSaleProject> projects =  bizSaleProjectService.listByIds(projectIdList);
        List<String> userIdList = projects.stream().map(BizSaleProject::getUser).toList();
        List<String> OrgIdList = projects.stream().map(BizSaleProject::getOrg).toList();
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
                throw  new CommonException("你没有权限删除其他用户的信息");
            }
        }


        // 执行删除
        this.removeByIds(CollStreamUtil.toList(saleProjectFollowUpIdParamList, SaleProjectFollowUpIdParam::getId));
    }

    @Override
    public SaleProjectFollowUp detail(SaleProjectFollowUpIdParam saleProjectFollowUpIdParam) {
        return this.queryEntity(saleProjectFollowUpIdParam.getId());
    }

    @Override
    public SaleProjectFollowUp queryEntity(String id) {
        SaleProjectFollowUp saleProjectFollowUp = this.getById(id);
        if(ObjectUtil.isEmpty(saleProjectFollowUp)) {
            throw new CommonException("销售项目跟踪记录不存在，id值为：{}", id);
        }
        return saleProjectFollowUp;
    }
}
