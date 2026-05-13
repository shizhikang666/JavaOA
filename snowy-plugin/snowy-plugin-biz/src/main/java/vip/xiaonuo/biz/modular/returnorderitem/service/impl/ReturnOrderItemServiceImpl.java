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
package vip.xiaonuo.biz.modular.returnorderitem.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.returnorderitem.entity.ReturnOrderItem;
import vip.xiaonuo.biz.modular.returnorderitem.mapper.ReturnOrderItemMapper;
import vip.xiaonuo.biz.modular.returnorderitem.param.ReturnOrderItemAddParam;
import vip.xiaonuo.biz.modular.returnorderitem.param.ReturnOrderItemEditParam;
import vip.xiaonuo.biz.modular.returnorderitem.param.ReturnOrderItemIdParam;
import vip.xiaonuo.biz.modular.returnorderitem.param.ReturnOrderItemPageParam;
import vip.xiaonuo.biz.modular.returnorderitem.service.ReturnOrderItemService;

import java.util.List;

/**
 * 退货单产品子表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/12/16 11:18
 **/
@Service
public class ReturnOrderItemServiceImpl extends ServiceImpl<ReturnOrderItemMapper, ReturnOrderItem> implements ReturnOrderItemService {

    @Override
    public Page<ReturnOrderItem> page(ReturnOrderItemPageParam returnOrderItemPageParam) {
        QueryWrapper<ReturnOrderItem> queryWrapper = new QueryWrapper<ReturnOrderItem>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(returnOrderItemPageParam.getSortField(), returnOrderItemPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(returnOrderItemPageParam.getSortOrder());
            queryWrapper.orderBy(true, returnOrderItemPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(returnOrderItemPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ReturnOrderItem::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ReturnOrderItemAddParam returnOrderItemAddParam) {
        ReturnOrderItem returnOrderItem = BeanUtil.toBean(returnOrderItemAddParam, ReturnOrderItem.class);
        this.save(returnOrderItem);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ReturnOrderItemEditParam returnOrderItemEditParam) {
        ReturnOrderItem returnOrderItem = this.queryEntity(returnOrderItemEditParam.getId());
        BeanUtil.copyProperties(returnOrderItemEditParam, returnOrderItem);
        this.updateById(returnOrderItem);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ReturnOrderItemIdParam> returnOrderItemIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(returnOrderItemIdParamList, ReturnOrderItemIdParam::getId));
    }

    @Override
    public ReturnOrderItem detail(ReturnOrderItemIdParam returnOrderItemIdParam) {
        return this.queryEntity(returnOrderItemIdParam.getId());
    }

    @Override
    public ReturnOrderItem queryEntity(String id) {
        ReturnOrderItem returnOrderItem = this.getById(id);
        if(ObjectUtil.isEmpty(returnOrderItem)) {
            throw new CommonException("退货单产品子表不存在，id值为：{}", id);
        }
        return returnOrderItem;
    }
}
