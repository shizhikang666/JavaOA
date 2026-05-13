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
package vip.xiaonuo.biz.modular.bizhistoryexcel.service.impl;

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
import vip.xiaonuo.biz.modular.bizhistoryexcel.entity.BizHistoryExcel;
import vip.xiaonuo.biz.modular.bizhistoryexcel.mapper.BizHistoryExcelMapper;
import vip.xiaonuo.biz.modular.bizhistoryexcel.param.BizHistoryExcelAddParam;
import vip.xiaonuo.biz.modular.bizhistoryexcel.param.BizHistoryExcelEditParam;
import vip.xiaonuo.biz.modular.bizhistoryexcel.param.BizHistoryExcelIdParam;
import vip.xiaonuo.biz.modular.bizhistoryexcel.param.BizHistoryExcelPageParam;
import vip.xiaonuo.biz.modular.bizhistoryexcel.service.BizHistoryExcelService;

import java.util.List;

/**
 * 历史EXCLE数据表Service接口实现类
 *
 * @author 李治磊
 * @date  2026/01/08 17:54
 **/
@Service
public class BizHistoryExcelServiceImpl extends ServiceImpl<BizHistoryExcelMapper, BizHistoryExcel> implements BizHistoryExcelService {

    @Override
    public Page<BizHistoryExcel> page(BizHistoryExcelPageParam bizHistoryExcelPageParam) {
        QueryWrapper<BizHistoryExcel> queryWrapper = new QueryWrapper<BizHistoryExcel>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizHistoryExcelPageParam.getSortField(), bizHistoryExcelPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizHistoryExcelPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizHistoryExcelPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizHistoryExcelPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizHistoryExcel::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizHistoryExcelAddParam bizHistoryExcelAddParam) {
        BizHistoryExcel bizHistoryExcel = BeanUtil.toBean(bizHistoryExcelAddParam, BizHistoryExcel.class);
        this.save(bizHistoryExcel);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizHistoryExcelEditParam bizHistoryExcelEditParam) {
        BizHistoryExcel bizHistoryExcel = this.queryEntity(bizHistoryExcelEditParam.getId());
        BeanUtil.copyProperties(bizHistoryExcelEditParam, bizHistoryExcel);
        this.updateById(bizHistoryExcel);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizHistoryExcelIdParam> bizHistoryExcelIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizHistoryExcelIdParamList, BizHistoryExcelIdParam::getId));
    }

    @Override
    public BizHistoryExcel detail(BizHistoryExcelIdParam bizHistoryExcelIdParam) {
        return this.queryEntity(bizHistoryExcelIdParam.getId());
    }

    @Override
    public BizHistoryExcel queryEntity(String id) {
        BizHistoryExcel bizHistoryExcel = this.getById(id);
        if(ObjectUtil.isEmpty(bizHistoryExcel)) {
            throw new CommonException("历史EXCLE数据表不存在，id值为：{}", id);
        }
        return bizHistoryExcel;
    }
}
