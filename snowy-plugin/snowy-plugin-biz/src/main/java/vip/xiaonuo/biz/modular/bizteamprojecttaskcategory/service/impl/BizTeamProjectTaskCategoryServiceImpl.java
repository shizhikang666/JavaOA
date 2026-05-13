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
package vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.entity.BizTeamProjectTaskCategory;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.mapper.BizTeamProjectTaskCategoryMapper;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryAddParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryEditParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryIdParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryPageParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.service.BizTeamProjectTaskCategoryService;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 事项任务分类Service接口实现类
 *
 * @author 李治磊
 * @date  2025/02/25 13:47
 **/
@Service
public class BizTeamProjectTaskCategoryServiceImpl extends ServiceImpl<BizTeamProjectTaskCategoryMapper, BizTeamProjectTaskCategory> implements BizTeamProjectTaskCategoryService {

    @Override
    public Page<BizTeamProjectTaskCategory> page(BizTeamProjectTaskCategoryPageParam bizTeamProjectTaskCategoryPageParam) {
        QueryWrapper<BizTeamProjectTaskCategory> queryWrapper = new QueryWrapper<BizTeamProjectTaskCategory>().checkSqlInjection();
        queryWrapper.lambda().eq(BizTeamProjectTaskCategory::getTeamProjectId,bizTeamProjectTaskCategoryPageParam.getTeamProjectId());
        if(ObjectUtil.isAllNotEmpty(bizTeamProjectTaskCategoryPageParam.getSortField(), bizTeamProjectTaskCategoryPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectTaskCategoryPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectTaskCategoryPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()), StrUtil.toUnderlineCase(bizTeamProjectTaskCategoryPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTeamProjectTaskCategory::getSortCode);
        }


        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<BizTeamProjectTaskCategory> list(BizTeamProjectTaskCategoryPageParam bizTeamProjectTaskCategoryPageParam) {



        QueryWrapper<BizTeamProjectTaskCategory> queryWrapper = new QueryWrapper<BizTeamProjectTaskCategory>().checkSqlInjection();

        queryWrapper.lambda().eq(BizTeamProjectTaskCategory::getTeamProjectId,bizTeamProjectTaskCategoryPageParam.getTeamProjectId());

        if(ObjectUtil.isAllNotEmpty(bizTeamProjectTaskCategoryPageParam.getSortField(), bizTeamProjectTaskCategoryPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTeamProjectTaskCategoryPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTeamProjectTaskCategoryPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTeamProjectTaskCategoryPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTeamProjectTaskCategory::getSortCode);
        }

        return this.list(CommonPageRequest.defaultPage(), queryWrapper);

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public BizTeamProjectTaskCategory add(BizTeamProjectTaskCategoryAddParam bizTeamProjectTaskCategoryAddParam) {
        BizTeamProjectTaskCategory bizTeamProjectTaskCategory = BeanUtil.toBean(bizTeamProjectTaskCategoryAddParam, BizTeamProjectTaskCategory.class);
        bizTeamProjectTaskCategory.setSortCode(99);
        this.save(bizTeamProjectTaskCategory);
        return  bizTeamProjectTaskCategory;
     }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizTeamProjectTaskCategoryEditParam bizTeamProjectTaskCategoryEditParam) {
        BizTeamProjectTaskCategory bizTeamProjectTaskCategory = this.queryEntity(bizTeamProjectTaskCategoryEditParam.getId());
        BeanUtil.copyProperties(bizTeamProjectTaskCategoryEditParam, bizTeamProjectTaskCategory);
        this.updateById(bizTeamProjectTaskCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizTeamProjectTaskCategoryIdParam> bizTeamProjectTaskCategoryIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizTeamProjectTaskCategoryIdParamList, BizTeamProjectTaskCategoryIdParam::getId));
        CommonDataChangeEventCenter.doDeleteWithDataId(BizDataTypeEnum.BIZ_TEAM_PROJECT_TASK_CATEGORY.getValue(),
                bizTeamProjectTaskCategoryIdParamList.stream().map(BizTeamProjectTaskCategoryIdParam::getId).collect(Collectors.toList()));
    }

    @Override
    @Transactional
    public void sort(List<BizTeamProjectTaskCategoryIdParam> bizTeamProjectTaskCategoryIdParamList) {
             List<BizTeamProjectTaskCategory> categoryList =    this.listByIds(bizTeamProjectTaskCategoryIdParamList.stream().map(BizTeamProjectTaskCategoryIdParam::getId).collect(Collectors.toList()));
            if(ObjectUtil.isEmpty(categoryList)||categoryList.size()!=bizTeamProjectTaskCategoryIdParamList.size()){
                throw  new CommonException("错误分类不存在！");
            }
            HashMap<String,Integer> map =  new HashMap<String,Integer>();
            for (int i=0;i<bizTeamProjectTaskCategoryIdParamList.size();i++){
                map.put(bizTeamProjectTaskCategoryIdParamList.get(i).getId(),i);
            }
            categoryList.forEach(v->{
                    v.setSortCode( map.get(v.getId()));
            });
            this.updateBatchById(categoryList);
    }

    @Override
    public BizTeamProjectTaskCategory detail(BizTeamProjectTaskCategoryIdParam bizTeamProjectTaskCategoryIdParam) {
        return this.queryEntity(bizTeamProjectTaskCategoryIdParam.getId());
    }

    @Override
    public BizTeamProjectTaskCategory queryEntity(String id) {
        BizTeamProjectTaskCategory bizTeamProjectTaskCategory = this.getById(id);
        if(ObjectUtil.isEmpty(bizTeamProjectTaskCategory)) {
            throw new CommonException("事项任务分类不存在，id值为：{}", id);
        }
        return bizTeamProjectTaskCategory;
    }
}
