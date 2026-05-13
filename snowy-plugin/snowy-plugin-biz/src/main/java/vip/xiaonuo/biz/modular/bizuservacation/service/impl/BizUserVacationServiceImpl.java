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
package vip.xiaonuo.biz.modular.bizuservacation.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.bizuservacation.enums.BizUserVacationEnum;
import vip.xiaonuo.biz.modular.bizuservacation.param.*;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizuservacation.entity.BizUserVacation;
import vip.xiaonuo.biz.modular.bizuservacation.mapper.BizUserVacationMapper;
import vip.xiaonuo.biz.modular.bizuservacation.service.BizUserVacationService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;

/**
 * 用户剩余假期记录表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/10/30 14:29
 **/
@Service
public class BizUserVacationServiceImpl extends ServiceImpl<BizUserVacationMapper, BizUserVacation> implements BizUserVacationService {


    @Resource
    BizUserService bizUserService;


    @Override
    public Page<BizUserVacation> page(BizUserVacationPageParam bizUserVacationPageParam) {
        QueryWrapper<BizUserVacation> queryWrapper = new QueryWrapper<BizUserVacation>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizUserVacationPageParam.getSortField(), bizUserVacationPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizUserVacationPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizUserVacationPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizUserVacationPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizUserVacation::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizUserVacationAddParam bizUserVacationAddParam) {
        BizUserVacation bizUserVacation = BeanUtil.toBean(bizUserVacationAddParam, BizUserVacation.class);
        this.save(bizUserVacation);
    }



    // 生成年假
    @Transactional
    public void generateAnnualLeave(String userId) {
        if (ObjectUtil.isEmpty(userId)) {
            throw new CommonException("用户不存在");
        }
        BizUser user = bizUserService.queryEntity(userId);

        if (ObjectUtil.isEmpty(user.getEntryDate())) {
            return;
        }

        // 将String类型的入职日期转换为LocalDate
        LocalDate entryDate = parseEntryDate(user.getEntryDate());
        LocalDate now = LocalDate.now();

        // 计算入职年限
        long yearsWorked = ChronoUnit.YEARS.between(entryDate, now);

        // 入职不满1年，不生成年假
        if (yearsWorked < 1) {
            return;
        }

        // 检查是否已有年假记录
        BizUserVacationQueryParam queryParam = new BizUserVacationQueryParam();
        queryParam.setUserId(userId);
        queryParam.setCategory(BizUserVacationEnum.annualLeave.getValue());
        BizUserVacation bizUserVacation = this.detailOfNull(queryParam);

        if (ObjectUtil.isNotEmpty(bizUserVacation)) {
            return;
        }

        // 计算年假天数
        BigDecimal annualLeaveDays = calculateAnnualLeaveDays(entryDate, yearsWorked);

        // 创建年假记录
        BizUserVacation param = new BizUserVacation();
        param.setAmount(annualLeaveDays);
        param.setTenantId(user.getTenantId());
        param.setUserId(userId);
        param.setCategory(BizUserVacationEnum.annualLeave.getValue());

        this.save(param);
    }

    /**
     * 解析入职日期字符串
     * @param dateStr 日期字符串
     * @return LocalDate对象
     */
    private LocalDate parseEntryDate(String dateStr) {
        try {
            // 假设日期格式为 yyyy-MM-dd，如果有其他格式需要适配
            return LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } catch (Exception e) {
            throw new CommonException("入职日期格式错误: " + dateStr);
        }
    }



    /**
     * 计算年假天数
     * @param entryDate 入职日期
     * @param yearsWorked 已工作年限
     * @return 年假天数
     */
    private BigDecimal calculateAnnualLeaveDays(LocalDate entryDate, long yearsWorked) {
        // 工作10年以上，年假10天
        if (yearsWorked >= 10) {
            return new BigDecimal("10");
        }

        // 获取入职日期的月份和日期
        int entryMonth = entryDate.getMonthValue();
        int entryDay = entryDate.getDayOfMonth();

        // 获取当前年份
        LocalDate now = LocalDate.now();
        int currentYear = now.getYear();

        // 如果是1月1日入职，直接给5天（整一年）
        if (entryMonth == 1 && entryDay == 1) {
            return new BigDecimal("5");
        }

        // 计算从上个入职周年日到年底的天数
        // 例如：2023年6月1日入职，2024年计算年假
        // 上个周年日是：2024年6月1日
        LocalDate lastAnniversary;
        try {
            lastAnniversary = LocalDate.of(currentYear, entryMonth, entryDay);
        } catch (Exception e) {
            // 处理2月29日这种特殊情况
            if (entryMonth == 2 && entryDay == 29) {
                // 如果当前年不是闰年，则使用2月28日
                lastAnniversary = LocalDate.of(currentYear, 2, 28);
            } else {
                throw e;
            }
        }

        // 如果当前日期还没到周年日，说明周年日还没到
        // 这种情况下，应该使用去年的周年日
        if (lastAnniversary.isAfter(now)) {
            lastAnniversary = lastAnniversary.minusYears(1);
        }

        // 当年年底
        LocalDate yearEnd = LocalDate.of(currentYear, 12, 31);

        // 计算从上个周年日到年底的天数
        long remainingDays = ChronoUnit.DAYS.between(lastAnniversary, yearEnd);

        // 如果周年日在年底之后（理论上不会发生，因为lastAnniversary <= now <= yearEnd）
        // 或者剩余天数为负数，说明已经过了年底，这种情况不应该发生
        if (remainingDays < 0) {
            remainingDays = 0;
        }

        // 计算按比例的年假：剩余天数 * (5/365)，四舍五入
        // 使用365作为基数，不考虑闰年简化计算
        BigDecimal proportion = new BigDecimal(remainingDays)
                .multiply(new BigDecimal("5"))
                .divide(new BigDecimal("365"), 2, RoundingMode.HALF_UP);

        // 四舍五入取整，最少给1天
        BigDecimal result = proportion.setScale(0, RoundingMode.HALF_UP);

        // 确保至少1天
        if (result.compareTo(BigDecimal.ONE) < 0) {
            result = BigDecimal.ONE;
        }

        return result;
    }





    @Override
    @Transactional
    public void reduce(BizUserVacationReduceParam param) {


      BizUserVacation bizUserVacation =   this.detailOfNull( BeanUtil.copyProperties(param,BizUserVacationQueryParam.class));

      if(ObjectUtil.isNull(bizUserVacation)) {
          throw  new CommonException("用户年假信息不存在");
      }

      BigDecimal amount = bizUserVacation.getAmount().subtract(bizUserVacation.getUsedAmount());

      if(amount.compareTo(param.getAmount()) <0) {
          throw  new CommonException("用户年假日期剩余天数不足！！");
      }

      bizUserVacation.setUsedAmount(bizUserVacation.getUsedAmount().add(param.getAmount()));


      this.updateById(bizUserVacation);








    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizUserVacationEditParam bizUserVacationEditParam) {
        BizUserVacation bizUserVacation = this.queryEntity(bizUserVacationEditParam.getId());
        BeanUtil.copyProperties(bizUserVacationEditParam, bizUserVacation);
        this.updateById(bizUserVacation);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizUserVacationIdParam> bizUserVacationIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizUserVacationIdParamList, BizUserVacationIdParam::getId));
    }

    @Override
    public BizUserVacation detail(BizUserVacationQueryParam param) {
        QueryWrapper<BizUserVacation> queryWrapper = new QueryWrapper<>();
        Date date = DateUtil.date();

        if(ObjectUtil.isNotEmpty(param.getUserId())){
            queryWrapper.lambda().eq(BizUserVacation::getUserId, param.getUserId());
        }else {
            queryWrapper.lambda().eq(BizUserVacation::getUserId, StpUtil.getLoginId());
        }
        if(ObjectUtil.isNotEmpty(param.getCategory())){
            queryWrapper.lambda().eq(BizUserVacation::getCategory ,param.getCategory());
        }else {
            queryWrapper.lambda().eq(BizUserVacation::getCategory ,BizUserVacationEnum.annualLeave.getValue());
        }
        queryWrapper.lambda().between(BizUserVacation::getCreateTime, DateUtil.beginOfYear(date), DateUtil.endOfYear(date));
        BizUserVacation bizUserVacation =  this.getOne(queryWrapper);
        if(ObjectUtil.isNotEmpty(bizUserVacation)){
            return  bizUserVacation;
        }else {
             bizUserVacation =  new BizUserVacation();
            bizUserVacation.setCategory(BizUserVacationEnum.annualLeave.getValue());
            bizUserVacation.setAmount(BigDecimal.ZERO);
            return  bizUserVacation;
        }


    }

    @Override
    public BizUserVacation detailOfNull(BizUserVacationQueryParam param) {
        QueryWrapper<BizUserVacation> queryWrapper = new QueryWrapper<>();
        Date date = DateUtil.date();

        if(ObjectUtil.isNotEmpty(param.getUserId())){
            queryWrapper.lambda().eq(BizUserVacation::getUserId, param.getUserId());
        }else {
            queryWrapper.lambda().eq(BizUserVacation::getUserId, StpUtil.getLoginId());
        }
        if(ObjectUtil.isNotEmpty(param.getCategory())){
            queryWrapper.lambda().eq(BizUserVacation::getCategory ,param.getCategory());
        }else {
            queryWrapper.lambda().eq(BizUserVacation::getCategory ,BizUserVacationEnum.annualLeave.getValue());
        }
        queryWrapper.lambda().between(BizUserVacation::getCreateTime, DateUtil.beginOfYear(date), DateUtil.endOfYear(date));
       return  this.getOne(queryWrapper);
    }








    @Override
    public BizUserVacation queryEntity(String id) {
        BizUserVacation bizUserVacation = this.getById(id);
        if(ObjectUtil.isEmpty(bizUserVacation)) {
            throw new CommonException("用户剩余假期记录表不存在，id值为：{}", id);
        }
        return bizUserVacation;
    }
}
