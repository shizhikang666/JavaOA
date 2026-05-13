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
package vip.xiaonuo.biz.modular.saleprojectreissueorder.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.saleprojectproductitem.enums.BizSaleProjectProductItemCategoryEnum;
import vip.xiaonuo.biz.modular.saleprojectproductitem.param.BizSaleProjectProductQueryParam;
import vip.xiaonuo.biz.modular.saleprojectproductitem.service.BizSaleProjectProductItemService;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.param.BizSaleProjectReissueOrderQueryParam;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.result.BizSaleProjectReissueOrderDetails;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.entity.BizSaleProjectReissueOrder;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.mapper.BizSaleProjectReissueOrderMapper;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.param.BizSaleProjectReissueOrderAddParam;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.service.BizSaleProjectReissueOrderService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 项目补发单Service接口实现类
 *
 * @author 李治磊
 * @date  2024/09/19 16:20
 **/
@Service
public class BizSaleProjectReissueOrderServiceImpl extends ServiceImpl<BizSaleProjectReissueOrderMapper, BizSaleProjectReissueOrder> implements BizSaleProjectReissueOrderService {


    @Resource
    BizSaleProjectProductItemService service;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(@Validated  BizSaleProjectReissueOrderAddParam bizSaleProjectReissueOrderAddParam) {
        BizSaleProjectReissueOrder bizSaleProjectReissueOrder = BeanUtil.toBean(bizSaleProjectReissueOrderAddParam, BizSaleProjectReissueOrder.class);
        this.save(bizSaleProjectReissueOrder);
        bizSaleProjectReissueOrderAddParam.getProductList().forEach(v->{
            v.setProjectReissueOrderId(bizSaleProjectReissueOrder.getId());
            v.setCreatedUser(bizSaleProjectReissueOrder.getCreateUser());
            v.setProjectId(bizSaleProjectReissueOrder.getProjectId());
        });
        service.addBathWithReissueOrder(bizSaleProjectReissueOrderAddParam.getProductList());
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_SALE_PROJECT_REISSUE_ORDER.getValue(), JSONUtil.createArray().put(JSONUtil.parse(bizSaleProjectReissueOrder)));
    }



    @Override
    public BizSaleProjectReissueOrder queryEntity(String id) {
        BizSaleProjectReissueOrder bizSaleProjectReissueOrder = this.getById(id);
        if(ObjectUtil.isEmpty(bizSaleProjectReissueOrder)) {
            throw new CommonException("项目补发单不存在，id值为：{}", id);
        }
        return bizSaleProjectReissueOrder;
    }

    @Override
    public List<BizSaleProjectReissueOrder> queryListByProjectId(String id) {
        QueryWrapper<BizSaleProjectReissueOrder> queryWrapper = new QueryWrapper<BizSaleProjectReissueOrder>();
        queryWrapper.lambda().eq(BizSaleProjectReissueOrder::getProjectId,id);
        return this.list(queryWrapper);
    }

    @Override
    public List<BizSaleProjectReissueOrderDetails> queryDetailList(BizSaleProjectReissueOrderQueryParam param) {

             return       queryListByProjectId(param.getProjectId()).stream().map(v->{
                          BizSaleProjectReissueOrderDetails details =    new BizSaleProjectReissueOrderDetails();
                          details.setOrder(v);
                          BizSaleProjectProductQueryParam queryParam =     new BizSaleProjectProductQueryParam();
                          queryParam.setProjectReissueOrderID(v.getId());
                          queryParam.setProjectId(v.getProjectId());
                          details.setProductItemList(service.queryList(queryParam));
                        return  details;
                  }).collect(Collectors.toList());






    }
}
