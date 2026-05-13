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
package vip.xiaonuo.biz.modular.bizdraft.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.biz.modular.bizdraft.enums.BizDraftEnum;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizdraft.entity.BizDraft;
import vip.xiaonuo.biz.modular.bizdraft.mapper.BizDraftMapper;
import vip.xiaonuo.biz.modular.bizdraft.param.BizDraftAddParam;
import vip.xiaonuo.biz.modular.bizdraft.param.BizDraftEditParam;
import vip.xiaonuo.biz.modular.bizdraft.param.BizDraftIdParam;
import vip.xiaonuo.biz.modular.bizdraft.param.BizDraftPageParam;
import vip.xiaonuo.biz.modular.bizdraft.service.BizDraftService;

import java.util.List;

/**
 * 草稿表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/10/08 16:35
 **/
@Service
public class BizDraftServiceImpl extends ServiceImpl<BizDraftMapper, BizDraft> implements BizDraftService {


    @Override
    public void addOrEditSaleProjectDraft(@Validated BizDraftAddParam param) {
        QueryWrapper<BizDraft> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BizDraft::getTargetId,param.getTargetId());
        BizDraft bizDraft = this.getOne(queryWrapper);

        if(ObjectUtil.isEmpty(bizDraft)){
            bizDraft= new BizDraft();
            bizDraft.setTargetId(param.getTargetId());
            bizDraft.setCategory(BizDraftEnum.SALE_PROJECT_INIT.getValue());
        }
        bizDraft.setExtJson(param.getExtJson());
        this.saveOrUpdate(bizDraft);
    }

    @Override
    public BizDraft queryEntity(String id) {
        BizDraft bizDraft = this.getById(id);
        if(ObjectUtil.isEmpty(bizDraft)) {
            throw new CommonException("草稿表不存在，id值为：{}", id);
        }
        return bizDraft;
    }

    @Override
    public BizDraft detail(BizDraftIdParam id) {
        QueryWrapper<BizDraft> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BizDraft::getTargetId,id.getId());
        return this.getOne(queryWrapper);
    }
}
