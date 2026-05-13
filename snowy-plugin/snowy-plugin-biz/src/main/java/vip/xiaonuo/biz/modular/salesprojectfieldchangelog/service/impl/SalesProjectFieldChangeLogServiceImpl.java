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
package vip.xiaonuo.biz.modular.salesprojectfieldchangelog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.ListUtil;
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
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.entity.SalesProjectFieldChangeLog;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.mapper.SalesProjectFieldChangeLogMapper;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogAddParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogEditParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogIdParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogPageParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.service.SalesProjectFieldChangeLogService;

import java.util.List;

/**
 * 销售项目字段变更日志表Service接口实现类
 *
 * @author 李治磊
 * @date  2026/01/26 16:57
 **/
@Service
public class SalesProjectFieldChangeLogServiceImpl extends ServiceImpl<SalesProjectFieldChangeLogMapper, SalesProjectFieldChangeLog> implements SalesProjectFieldChangeLogService {

    @Override
    public Page<SalesProjectFieldChangeLog> page(SalesProjectFieldChangeLogPageParam salesProjectFieldChangeLogPageParam) {
        QueryWrapper<SalesProjectFieldChangeLog> queryWrapper = new QueryWrapper<SalesProjectFieldChangeLog>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(salesProjectFieldChangeLogPageParam.getSortField(), salesProjectFieldChangeLogPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(salesProjectFieldChangeLogPageParam.getSortOrder());
            queryWrapper.orderBy(true, salesProjectFieldChangeLogPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(salesProjectFieldChangeLogPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(SalesProjectFieldChangeLog::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(SalesProjectFieldChangeLogAddParam salesProjectFieldChangeLogAddParam) {
        SalesProjectFieldChangeLog salesProjectFieldChangeLog = BeanUtil.toBean(salesProjectFieldChangeLogAddParam, SalesProjectFieldChangeLog.class);
        this.save(salesProjectFieldChangeLog);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(SalesProjectFieldChangeLogEditParam salesProjectFieldChangeLogEditParam) {
        SalesProjectFieldChangeLog salesProjectFieldChangeLog = this.queryEntity(salesProjectFieldChangeLogEditParam.getId());
        BeanUtil.copyProperties(salesProjectFieldChangeLogEditParam, salesProjectFieldChangeLog);
        this.updateById(salesProjectFieldChangeLog);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<SalesProjectFieldChangeLogIdParam> salesProjectFieldChangeLogIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(salesProjectFieldChangeLogIdParamList, SalesProjectFieldChangeLogIdParam::getId));
    }

    @Override
    public SalesProjectFieldChangeLog detail(SalesProjectFieldChangeLogIdParam salesProjectFieldChangeLogIdParam) {
        return this.queryEntity(salesProjectFieldChangeLogIdParam.getId());
    }

    @Override
    public SalesProjectFieldChangeLog queryEntity(String id) {
        SalesProjectFieldChangeLog salesProjectFieldChangeLog = this.getById(id);
        if(ObjectUtil.isEmpty(salesProjectFieldChangeLog)) {
            throw new CommonException("销售项目字段变更日志表不存在，id值为：{}", id);
        }
        return salesProjectFieldChangeLog;
    }

    @Override
    public List<SalesProjectFieldChangeLog> queryListWithObjectId(String id) {
        QueryWrapper<SalesProjectFieldChangeLog> queryWrapper = new QueryWrapper<SalesProjectFieldChangeLog>();
        queryWrapper.lambda().eq(SalesProjectFieldChangeLog::getObjectId,id);
       List<SalesProjectFieldChangeLog> changeLogs = this.list(queryWrapper);

       if(ObjectUtil.isEmpty(changeLogs)){
           return ListUtil.empty();
       }
        return changeLogs;
    }
}
