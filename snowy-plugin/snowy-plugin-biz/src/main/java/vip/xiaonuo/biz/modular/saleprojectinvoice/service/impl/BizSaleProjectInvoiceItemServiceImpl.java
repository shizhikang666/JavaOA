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
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.xiaoymin.knife4j.core.util.CommonUtils;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.saleprojectinvoice.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.listener.CommonDataChangeListener;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.saleprojectinvoice.entity.BizSaleProjectInvoiceItem;
import vip.xiaonuo.biz.modular.saleprojectinvoice.mapper.BizSaleProjectInvoiceItemMapper;
import vip.xiaonuo.biz.modular.saleprojectinvoice.service.BizSaleProjectInvoiceItemService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 项目产品发货子单Service接口实现类
 *
 * @author 李治磊
 * @date  2024/08/30 10:44
 **/
@Service
@Validated
public class BizSaleProjectInvoiceItemServiceImpl extends ServiceImpl<BizSaleProjectInvoiceItemMapper, BizSaleProjectInvoiceItem> implements BizSaleProjectInvoiceItemService {

    @Override
    public Page<BizSaleProjectInvoiceItem> page(BizSaleProjectInvoiceItemPageParam bizSaleProjectInvoiceItemPageParam) {
        QueryWrapper<BizSaleProjectInvoiceItem> queryWrapper = new QueryWrapper<BizSaleProjectInvoiceItem>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoiceItemPageParam.getInvoiceId())) {
            queryWrapper.lambda().eq(BizSaleProjectInvoiceItem::getInvoiceId, bizSaleProjectInvoiceItemPageParam.getInvoiceId());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoiceItemPageParam.getWarehousesId())) {
            queryWrapper.lambda().eq(BizSaleProjectInvoiceItem::getWarehousesId, bizSaleProjectInvoiceItemPageParam.getWarehousesId());
        }
        if(ObjectUtil.isAllNotEmpty(bizSaleProjectInvoiceItemPageParam.getSortField(), bizSaleProjectInvoiceItemPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSaleProjectInvoiceItemPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSaleProjectInvoiceItemPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSaleProjectInvoiceItemPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizSaleProjectInvoiceItem::getProjectProductItemId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    @Transactional
    public void addBatch(@Valid  List<BizSaleProjectInvoiceItemAddParam> params) {
        List<BizSaleProjectInvoiceItem> list =  params.stream().map(v->BeanUtil.toBean(v,BizSaleProjectInvoiceItem.class)).collect(Collectors.toList());
        this.saveBatch(list);
        //发布子单更新
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_SALE_PROJECT_INVOICE_ITEM.getValue(), JSONUtil.parseArray(list));

    }

    @Override
    public List<BizSaleProjectInvoiceItem> queryByInvoiceId(BizSaleProjectInvoiceIdParam idParam) {
        QueryWrapper<BizSaleProjectInvoiceItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BizSaleProjectInvoiceItem::getInvoiceId,idParam.getId());
        return  this.list(queryWrapper);

    }

    @Override
    public List<BizSaleProjectInvoiceItem> queryInInvoiceId(List<String> idParam) {


        QueryWrapper<BizSaleProjectInvoiceItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(BizSaleProjectInvoiceItem::getInvoiceId,idParam);
        return  this.list(queryWrapper);
    }


    @Override
    public BizSaleProjectInvoiceItem queryEntity(String id) {
        BizSaleProjectInvoiceItem bizSaleProjectInvoiceItem = this.getById(id);
        if(ObjectUtil.isEmpty(bizSaleProjectInvoiceItem)) {
            throw new CommonException("项目产品发货子单不存在，id值为：{}", id);
        }
        return bizSaleProjectInvoiceItem;
    }
}
