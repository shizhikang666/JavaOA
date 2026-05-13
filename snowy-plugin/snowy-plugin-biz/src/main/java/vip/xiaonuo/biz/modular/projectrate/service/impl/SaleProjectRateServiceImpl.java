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
package vip.xiaonuo.biz.modular.projectrate.service.impl;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.projectrate.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.projectrate.entity.SaleProjectRate;
import vip.xiaonuo.biz.modular.projectrate.mapper.SaleProjectRateMapper;
import vip.xiaonuo.biz.modular.projectrate.service.SaleProjectRateService;
import java.util.List;

/**
 * 销售项目客户点评Service接口实现类
 * @author 李治磊
 * @date  2024/12/21 09:31
 **/
@Service
public class SaleProjectRateServiceImpl extends ServiceImpl<SaleProjectRateMapper, SaleProjectRate> implements SaleProjectRateService {
    @Override
    public Page<SaleProjectRate> page(SaleProjectRatePageParam saleProjectRatePageParam) {
        QueryWrapper<SaleProjectRate> queryWrapper = new QueryWrapper<SaleProjectRate>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(saleProjectRatePageParam.getProjectId())) {
            queryWrapper.lambda().eq(SaleProjectRate::getProjectId, saleProjectRatePageParam.getProjectId());
        }
        if(ObjectUtil.isAllNotEmpty(saleProjectRatePageParam.getSortField(), saleProjectRatePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(saleProjectRatePageParam.getSortOrder());
            queryWrapper.orderBy(true, saleProjectRatePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(saleProjectRatePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(SaleProjectRate::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<SaleProjectRate> list(SaleProjectRateQueryParam param) {
        QueryWrapper<SaleProjectRate> queryWrapper =        new QueryWrapper<SaleProjectRate>();
        queryWrapper.lambda().eq(SaleProjectRate::getProjectId,param.getProjectId());
        return this.list(queryWrapper);
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(SaleProjectRateAddParam saleProjectRateAddParam) {
        SaleProjectRate saleProjectRate = BeanUtil.toBean(saleProjectRateAddParam, SaleProjectRate.class);
        if(ObjectUtil.isNotEmpty(saleProjectRateAddParam.getImgList())){
           JSONObject jsonObject = JSONUtil.createObj().set("imgList",saleProjectRateAddParam.getImgList());
            saleProjectRate.setExtJson(JSONUtil.toJsonStr(jsonObject));
        }
        this.save(saleProjectRate);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(SaleProjectRateEditParam saleProjectRateEditParam) {
        SaleProjectRate saleProjectRate = this.queryEntity(saleProjectRateEditParam.getId());
        BeanUtil.copyProperties(saleProjectRateEditParam, saleProjectRate);
        this.updateById(saleProjectRate);
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<SaleProjectRateIdParam> saleProjectRateIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(saleProjectRateIdParamList, SaleProjectRateIdParam::getId));
    }


    @Override
    public SaleProjectRate detail(SaleProjectRateIdParam saleProjectRateIdParam) {
        return this.queryEntity(saleProjectRateIdParam.getId());
    }

    @Override
    public SaleProjectRate queryEntity(String id) {
        SaleProjectRate saleProjectRate = this.getById(id);
        if(ObjectUtil.isEmpty(saleProjectRate)) {
            throw new CommonException("销售项目客户点评不存在，id值为：{}", id);
        }
        return saleProjectRate;
    }
}
