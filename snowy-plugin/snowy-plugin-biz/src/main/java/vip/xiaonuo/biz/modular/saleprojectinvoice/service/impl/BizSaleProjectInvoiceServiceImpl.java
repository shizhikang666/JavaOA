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
package vip.xiaonuo.biz.modular.saleprojectinvoice.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.biz.modular.saleprojectinvoice.entity.BizSaleProjectInvoiceItem;
import vip.xiaonuo.biz.modular.saleprojectinvoice.param.*;
import vip.xiaonuo.biz.modular.saleprojectinvoice.result.BizSaleProjectInvoiceResult;
import vip.xiaonuo.biz.modular.saleprojectinvoice.service.BizSaleProjectInvoiceItemService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.saleprojectinvoice.entity.BizSaleProjectInvoice;
import vip.xiaonuo.biz.modular.saleprojectinvoice.mapper.BizSaleProjectInvoiceMapper;
import vip.xiaonuo.biz.modular.saleprojectinvoice.service.BizSaleProjectInvoiceService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 项目产品发货主单Service接口实现类
 *
 * @author 李治磊
 * @date  2024/08/30 10:30
 **/
@Service
@Validated
public class BizSaleProjectInvoiceServiceImpl extends ServiceImpl<BizSaleProjectInvoiceMapper, BizSaleProjectInvoice> implements BizSaleProjectInvoiceService {

    @Override
    public Page<BizSaleProjectInvoice> page(BizSaleProjectInvoicePageParam bizSaleProjectInvoicePageParam) {
        QueryWrapper<BizSaleProjectInvoice> queryWrapper = new QueryWrapper<BizSaleProjectInvoice>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicePageParam.getProjectId())) {
            queryWrapper.lambda().eq(BizSaleProjectInvoice::getProjectId, bizSaleProjectInvoicePageParam.getProjectId());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicePageParam.getLogisticsCategory())) {
            queryWrapper.lambda().eq(BizSaleProjectInvoice::getLogisticsCategory, bizSaleProjectInvoicePageParam.getLogisticsCategory());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicePageParam.getPhone())) {
            queryWrapper.lambda().eq(BizSaleProjectInvoice::getPhone, bizSaleProjectInvoicePageParam.getPhone());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicePageParam.getLogisticsId())) {
            queryWrapper.lambda().like(BizSaleProjectInvoice::getLogisticsId, bizSaleProjectInvoicePageParam.getLogisticsId());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicePageParam.getStartFreightTime()) && ObjectUtil.isNotEmpty(bizSaleProjectInvoicePageParam.getEndFreightTime())) {
            queryWrapper.lambda().between(BizSaleProjectInvoice::getFreightTime, bizSaleProjectInvoicePageParam.getStartFreightTime(), bizSaleProjectInvoicePageParam.getEndFreightTime());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicePageParam.getFreightCategory())) {
            queryWrapper.lambda().eq(BizSaleProjectInvoice::getFreightCategory, bizSaleProjectInvoicePageParam.getFreightCategory());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicePageParam.getUnit())) {
            queryWrapper.lambda().like(BizSaleProjectInvoice::getUnit, bizSaleProjectInvoicePageParam.getUnit());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicePageParam.getAddress())) {
            queryWrapper.lambda().like(BizSaleProjectInvoice::getAddress, bizSaleProjectInvoicePageParam.getAddress());
        }
        if(ObjectUtil.isAllNotEmpty(bizSaleProjectInvoicePageParam.getSortField(), bizSaleProjectInvoicePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSaleProjectInvoicePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSaleProjectInvoicePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSaleProjectInvoicePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizSaleProjectInvoice::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }


    @Resource
    BizSaleProjectInvoiceItemService bizSaleProjectInvoiceItemService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(@Valid  BizSaleProjectInvoiceAddParam bizSaleProjectInvoiceAddParam) {
        BizSaleProjectInvoice bizSaleProjectInvoice = BeanUtil.copyProperties(bizSaleProjectInvoiceAddParam, BizSaleProjectInvoice.class);
        this.save(bizSaleProjectInvoice);
        List<BizSaleProjectInvoiceItemAddParam> params =  BeanUtil.copyToList(bizSaleProjectInvoiceAddParam.getProjectProductItemList(), BizSaleProjectInvoiceItemAddParam.class);
        params.forEach(v->v.setInvoiceId(bizSaleProjectInvoice.getId()));
        //添加子单
        bizSaleProjectInvoiceItemService.addBatch(params);

    }



    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizSaleProjectInvoiceEditParam bizSaleProjectInvoiceEditParam) {
        BizSaleProjectInvoice bizSaleProjectInvoice = this.queryEntity(bizSaleProjectInvoiceEditParam.getId());
        BeanUtil.copyProperties(bizSaleProjectInvoiceEditParam, bizSaleProjectInvoice);
        this.updateById(bizSaleProjectInvoice);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizSaleProjectInvoiceIdParam> bizSaleProjectInvoiceIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizSaleProjectInvoiceIdParamList, BizSaleProjectInvoiceIdParam::getId));
    }

    @Override
    public BizSaleProjectInvoice detail(BizSaleProjectInvoiceIdParam bizSaleProjectInvoiceIdParam) {
        return this.queryEntity(bizSaleProjectInvoiceIdParam.getId());
    }

    @Override
    public BizSaleProjectInvoice queryEntity(String id) {
        BizSaleProjectInvoice bizSaleProjectInvoice = this.getById(id);
        if(ObjectUtil.isEmpty(bizSaleProjectInvoice)) {
            throw new CommonException("项目产品发货主单不存在，id值为：{}", id);
        }
        return bizSaleProjectInvoice;
    }

    @Override
    public List<BizSaleProjectInvoiceResult> queryListByProjectId(String id) {
        QueryWrapper<BizSaleProjectInvoice> queryWrapper = new QueryWrapper<>();
        List<BizSaleProjectInvoice> list = this.list(queryWrapper.lambda().eq(BizSaleProjectInvoice::getProjectId, id));
        Map<String, BizSaleProjectInvoiceResult> map = list.stream()
                .collect(Collectors.toMap(
                        BizSaleProjectInvoice::getId,
                        v -> {
                            BizSaleProjectInvoiceResult result = new BizSaleProjectInvoiceResult();
                            result.setInvoiceItems(new ArrayList<>());
                            result.setBizSaleProjectInvoice(v);
                            return result;
                        }
                ));


        if(ObjectUtil.isNotEmpty(list)){
            List<BizSaleProjectInvoiceItem> items = bizSaleProjectInvoiceItemService.queryInInvoiceId(
                    list.stream().map(BizSaleProjectInvoice::getId).collect(Collectors.toList())
            );
            items.forEach(v -> map.get(v.getInvoiceId()).getInvoiceItems().add(v));
        }



        return map.values().stream().collect(Collectors.toList());
    }

    @Override
    public List<BizSaleProjectInvoice> queryListInProjectId(List<String> ids) {


        QueryWrapper<BizSaleProjectInvoice> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(BizSaleProjectInvoice::getProjectId, ids);
        List<BizSaleProjectInvoice> list = this.list(queryWrapper);
        return  ObjectUtil.isEmpty(list)?new ArrayList<>():list;
    }
}
