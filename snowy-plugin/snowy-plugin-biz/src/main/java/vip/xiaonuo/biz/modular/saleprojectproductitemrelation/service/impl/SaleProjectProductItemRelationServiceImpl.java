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
package vip.xiaonuo.biz.modular.saleprojectproductitemrelation.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.gson.JsonObject;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.bizproduct.service.BizProductService;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.entity.SaleProjectProductItemRelation;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.mapper.SaleProjectProductItemRelationMapper;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.service.SaleProjectProductItemRelationService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 发货产品关系用于保存套件产品关系Service接口实现类
 *
 * @author 李治磊
 * @date  2024/10/14 13:51
 **/
@Service
public class SaleProjectProductItemRelationServiceImpl extends ServiceImpl<SaleProjectProductItemRelationMapper, SaleProjectProductItemRelation> implements SaleProjectProductItemRelationService {

    @Resource
    BizProductService bizProductService;


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(SaleProjectProductItemRelationAddParam saleProjectProductItemRelationAddParam) {
        SaleProjectProductItemRelation saleProjectProductItemRelation = BeanUtil.toBean(saleProjectProductItemRelationAddParam, SaleProjectProductItemRelation.class);
        this.save(saleProjectProductItemRelation);
    }

    @Override
    public SaleProjectProductItemRelation detail(SaleProjectProductItemRelationIdParam saleProjectProductItemRelationIdParam) {
        return this.queryEntity(saleProjectProductItemRelationIdParam.getId());
    }

    @Override
    public void unBindRelationWithObjectId(List<String> objectIdList) {
            if(ObjectUtil.isEmpty(objectIdList)){
                return;
            }

            QueryWrapper<SaleProjectProductItemRelation> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(SaleProjectProductItemRelation::getObjectId, objectIdList)
                    .select(SaleProjectProductItemRelation::getId);
           List<SaleProjectProductItemRelation>  relations =  this.list(queryWrapper);

           if(ObjectUtil.isNotEmpty(relations)){
                this.removeByIds(relations);
           }

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addBthRelation(@Validated  List<SaleProjectProductItemRelationAddParam> addParams) {
        // 将 addParams 转换为 SaleProjectProductItemRelation 列表
        if(ObjectUtil.isEmpty(addParams)){

            return;
        }

        List<SaleProjectProductItemRelation> list = BeanUtil.copyToList(addParams, SaleProjectProductItemRelation.class);

        // 获取所有 targetId
        List<String> productIds = list.stream()
                .map(SaleProjectProductItemRelation::getTargetId)
                .collect(Collectors.toList());



        // 查询相关实体列表
        List<BizProduct> entities = bizProductService.queryEntityList(productIds);




        // 将实体列表转换为 Map，直接覆盖重复的 targetId
        Map<String, String> map = entities.stream().collect(Collectors.toMap(BizProduct::getId,
                v -> JSONUtil.toJsonStr(JSONUtil.createObj().set("product", v)),
                (existing, replacement) -> replacement // 直接覆盖
        ));

        // 遍历 list，设置 extJson
        for (SaleProjectProductItemRelation item : list) {
            String targetId = item.getTargetId();
            if (!map.containsKey(targetId)) {
                throw new CommonException("未找到产品信息Id:{}", targetId);
            }
            item.setExtJson(map.get(targetId));
        }

        // 批量保存
        this.saveBatch(list);

    }

    @Override
    public List<SaleProjectProductItemRelation> queryListWhitObjectId(List<String> objectIdList) {

        if(ObjectUtil.isEmpty(objectIdList)){
            return  new ArrayList<>();
        }

        QueryWrapper<SaleProjectProductItemRelation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(SaleProjectProductItemRelation::getObjectId, objectIdList);

        return this.list(queryWrapper);
    }

    @Override
    public SaleProjectProductItemRelation queryEntity(SaleProjectProductItemRelationQueryParam queryParam) {
        QueryWrapper<SaleProjectProductItemRelation> queryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(queryParam)){
            queryWrapper.lambda().in(SaleProjectProductItemRelation::getTargetId,queryParam.getTargetIds());
        }
        return this.getOne(queryWrapper);
    }

    @Override
    public void editMark(SaleProjectProductItemRelationEditParam editParam) {
      SaleProjectProductItemRelation relation =  this.queryEntity(editParam.getId());
      relation.setMark(editParam.getMark());
      this.updateById(relation);

    }

    public SaleProjectProductItemRelation queryEntity(String id) {
        SaleProjectProductItemRelation saleProjectProductItemRelation = this.getById(id);
        if(ObjectUtil.isEmpty(saleProjectProductItemRelation)) {
            throw new CommonException("发货产品关系用于保存套件产品关系不存在，id值为：{}", id);
        }
        return saleProjectProductItemRelation;
    }


}
