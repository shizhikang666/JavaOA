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
package vip.xiaonuo.biz.modular.bizpayroll.service.impl;

import cn.afterturn.easypoi.cache.manager.POICacheManager;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.img.ImgUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.enums.CellExtraTypeEnum;
import com.alibaba.excel.metadata.CellExtra;
import com.alibaba.excel.metadata.Head;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ColumnWidthProperty;
import com.alibaba.excel.read.listener.ReadListener;
import com.alibaba.excel.write.handler.CellWriteHandler;
import com.alibaba.excel.write.handler.context.CellWriteHandlerContext;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.alibaba.excel.write.style.column.AbstractColumnWidthStyleStrategy;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.alibaba.excel.write.style.row.AbstractRowHeightStyleStrategy;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fhs.trans.service.impl.TransService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizdatareport.enmus.BizDataReportEnum;
import vip.xiaonuo.biz.modular.bizleaveapplication.entity.BizLeaveApplication;
import vip.xiaonuo.biz.modular.bizleaveapplication.enums.BizLeaveDeductMoneyEnum;
import vip.xiaonuo.biz.modular.bizleaveapplication.service.BizLeaveApplicationService;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.service.BizPaymentRecordService;
import vip.xiaonuo.biz.modular.bizpayroll.param.*;
import vip.xiaonuo.biz.modular.bizpayroll.result.BizPayrollExcelResult;
import vip.xiaonuo.biz.modular.bizpayroll.strategy.myLongestMatchColumnWidthStyleStrategy;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleproject.enums.BizSaleProjectPlayStateEnum;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.biz.modular.user.entity.BizUser;


import vip.xiaonuo.biz.modular.user.param.BizUserQueryParam;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.excel.CommonExcelCustomMergeStrategy;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizpayroll.entity.BizPayroll;
import vip.xiaonuo.biz.modular.bizpayroll.mapper.BizPayrollMapper;
import vip.xiaonuo.biz.modular.bizpayroll.service.BizPayrollService;
import vip.xiaonuo.common.util.CommonAvatarUtil;
import vip.xiaonuo.common.util.CommonCryptogramUtil;
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * 工资单Service接口实现类
 *
 * @author 李治磊
 * @date  2024/11/01 16:58
 **/
@Service
public class BizPayrollServiceImpl extends ServiceImpl<BizPayrollMapper, BizPayroll> implements BizPayrollService {
    @Resource
    BizUserService bizUserService;



    @Resource
    BizSaleProjectService   bizSaleProjectService;

    @Resource
    BizPaymentRecordService bizPaymentRecordService;


    @Resource
    BizLeaveApplicationService  bizLeaveApplicationService;


    @Resource
    private TransService transService;


    @Resource
    private BizOrgService bizOrgService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public JSONObject importPayroll(MultipartFile file,String orgId) {
        try {
            int successCount = 0;
            int errorCount = 0;
            JSONArray errorDetail = JSONUtil.createArray();
            // 创建临时文件
            File tempFile = FileUtil.writeBytes(file.getBytes(), FileUtil.file(FileUtil.getTmpDir() +
                    FileUtil.FILE_SEPARATOR + "payrollImportTemplate.xlsx"));
            List<List<String>> data = EasyExcel.read(tempFile)
                    .sheet(0) // 指定第一个 sheet
                    .headRowNumber(2).doReadSync();
            // 读取excel


                  List<String> list = new ArrayList<>();






            List<BizPayrollImportParam> importParamList = EasyExcel.read(tempFile, new ReadListener() {
                        @Override
                        public void invokeHead(Map headMap, AnalysisContext context) {
                            Object cellData = headMap.get(0);
                            if (cellData instanceof ReadCellData) {

                                list.add(((ReadCellData<?>) cellData).getStringValue());
                            }

                        }

                        @Override
                        public void invoke(Object object, AnalysisContext analysisContext) {

                        }

                        @Override
                        public void doAfterAllAnalysed(AnalysisContext analysisContext) {

                        }

                        @Override
                        public void extra(CellExtra extra, AnalysisContext context) {
                            ReadListener.super.extra(extra, context);




                        }
                    })
                            .extraRead(CellExtraTypeEnum.MERGE).head(BizPayrollImportParam.class).sheet()
                    .headRowNumber(3).doReadSync();

                  Map<String,BizUser> allUserList = bizUserService.queryEntityList(new BizUserQueryParam().setOrgId(orgId)).stream()
                    .collect(Collectors.toMap(BizUser::getName, bizUser -> bizUser, (a,b)-> {
                        throw  new CommonException("错误,重复用户名{}",a.getName());
                    }));



                  if(ObjectUtil.isEmpty(list.get(0))){
                      throw  new CommonException("日期格式错误！");
                  }


                Date payTime = DateUtil.parse(list.get(0),"yyyy年MM月工资表");



                  for (int i=0;i<importParamList.size();i++){

                      JSONObject jsonObject =     this.doImport(allUserList,importParamList.get(i),i,payTime);

                      if(jsonObject.getBool("success")) {
                            successCount += 1;
                        } else {
                            errorCount += 1;
                            errorDetail.add(jsonObject);
                        }
                   }

                return JSONUtil.createObj()
                    .set("totalCount", importParamList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail);




        } catch (Exception e) {
            log.error(">>> 工资单导入失败：", e);
            throw new CommonException("用户工资单导入失败{}",e.getMessage());
        }
    }


    public JSONObject doImport(Map<String,BizUser> map, BizPayrollImportParam importParam, int i,Date time) {


        if(ObjectUtil.isNotEmpty(importParam)){
            String result =  StringUtils.deleteWhitespace(importParam.getName()); // 去除所有空白字符
            importParam.setName(result);
        }


        // 校验必填参数
        if(!map.containsKey(importParam.getName())){
            return JSONUtil.createObj().set("index", i + 1).set("success", false).set("msg", "未找到此用户");

        } else {
            try {
                // 查找账号对应索引
                BizUser bizUser = map.get(importParam.getName());
                BizPayroll payroll = new BizPayroll();
                // 设置机构id和职位id
                payroll.setOrg(bizUser.getOrgId());
                payroll.setUser(bizUser.getId());
                // 拷贝属性
                payroll.setSalaryTime(time);
                BeanUtil.copyProperties(importParam, payroll);


                // 保存或更新
                this.saveOrUpdate(payroll);

                CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_PAYROLL.getValue(),JSONUtil.createArray().put(payroll));

                // 返回成功
                return JSONUtil.createObj().set("success", true);
            } catch (Exception e) {
                log.error(">>> 数据导入异常：", e);
                return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
            }
        }
    }


    @Override
    public void downloadImportPayrollTemplate(HttpServletResponse response) throws IOException {
        try {
            InputStream inputStream = POICacheManager.getFile("userPayrollTemplate.xlsx");
            byte[] bytes = IoUtil.readBytes(inputStream);
            CommonDownloadUtil.download("工资条导入模板.xlsx", bytes, response);
        } catch (Exception e) {
            log.error(">>> 下载用户导入模板失败：", e);
            CommonResponseUtil.renderError(response, "下载用户导入模板失败");
        }
    }

    @Override
    public Page<BizPayroll> page(BizPayrollPageParam bizPayrollPageParam) {
        QueryWrapper<BizPayroll> queryWrapper = new QueryWrapper<BizPayroll>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizPayrollPageParam.getStartSalaryTime()) && ObjectUtil.isNotEmpty(bizPayrollPageParam.getEndSalaryTime())) {
            queryWrapper.lambda().between(BizPayroll::getSalaryTime, bizPayrollPageParam.getStartSalaryTime(), bizPayrollPageParam.getEndSalaryTime());
        }
        if(ObjectUtil.isNotEmpty(bizPayrollPageParam.getOrgId())) {

           List<String> ids = bizOrgService.getChildListById(bizOrgService.getAllOrgList(),bizPayrollPageParam.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList());

           if(ObjectUtil.isEmpty(ids)){
               return  CommonPageRequest.defaultPage();
           }
           queryWrapper.lambda().in(BizPayroll::getOrg, ids);

        }




        if(ObjectUtil.isAllNotEmpty(bizPayrollPageParam.getSortField(), bizPayrollPageParam.getSortOrder())) {

            StringBuilder sqlBuilder = new StringBuilder("ORDER BY  CASE org ");
              if (bizPayrollPageParam.getSortField().equals("org")) {
                bizOrgService.getAllOrgList().forEach(v -> {
                    sqlBuilder.append("WHEN '").append(v.getId()).append("' THEN ").append(v.getSortCode()).append(" ");
                });
                sqlBuilder.append("END");
                queryWrapper.last(sqlBuilder.toString());
            } else {

                CommonSortOrderEnum.validate(bizPayrollPageParam.getSortOrder());
                queryWrapper.orderBy(true, bizPayrollPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()), StrUtil.toUnderlineCase(bizPayrollPageParam.getSortField()));

            }

        } else {
            queryWrapper.lambda().orderByAsc(BizPayroll::getId);
        }

        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            queryWrapper.lambda().in(BizPayroll::getOrg, loginUserDataScope);
        } else {
            queryWrapper.lambda().eq(BizPayroll::getUser, StpUtil.getLoginIdAsString());
        }


        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public Page<BizPayroll> mypage(BizPayrollPageParam bizPayrollPageParam) {
        QueryWrapper<BizPayroll> queryWrapper = new QueryWrapper<BizPayroll>().checkSqlInjection();
        queryWrapper.lambda().eq(BizPayroll::getUser,StpUtil.getLoginId());
        if(ObjectUtil.isNotEmpty(bizPayrollPageParam.getStartSalaryTime()) && ObjectUtil.isNotEmpty(bizPayrollPageParam.getEndSalaryTime())) {
            queryWrapper.lambda().between(BizPayroll::getSalaryTime, bizPayrollPageParam.getStartSalaryTime(), bizPayrollPageParam.getEndSalaryTime());
        }
        if(ObjectUtil.isNotEmpty(bizPayrollPageParam.getOrgId())) {
            queryWrapper.lambda().eq(BizPayroll::getOrg, bizPayrollPageParam.getOrgId());
        }
        if(ObjectUtil.isAllNotEmpty(bizPayrollPageParam.getSortField(), bizPayrollPageParam.getSortOrder())) {

            StringBuilder sqlBuilder = new StringBuilder("ORDER BY  CASE org ");
            if (bizPayrollPageParam.getSortField().equals("org")) {
                bizOrgService.getAllOrgList().forEach(v -> {
                    sqlBuilder.append("WHEN '").append(v.getId()).append("' THEN ").append(v.getSortCode()).append(" ");
                });
                sqlBuilder.append("END");
                queryWrapper.last(sqlBuilder.toString());
            } else {

                CommonSortOrderEnum.validate(bizPayrollPageParam.getSortOrder());
                queryWrapper.orderBy(true, bizPayrollPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()), StrUtil.toUnderlineCase(bizPayrollPageParam.getSortField()));

            }

        } else {
            queryWrapper.lambda().orderByAsc(BizPayroll::getId);
        }

        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            queryWrapper.lambda().in(BizPayroll::getOrg, loginUserDataScope);
        } else {
            queryWrapper.lambda().eq(BizPayroll::getUser, StpUtil.getLoginIdAsString());
        }


        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizPayrollAddParam bizPayrollAddParam) {
        BizPayroll bizPayroll = BeanUtil.toBean(bizPayrollAddParam, BizPayroll.class);
        this.save(bizPayroll);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizPayrollEditParam bizPayrollEditParam) {
        BizPayroll bizPayroll = this.queryEntity(bizPayrollEditParam.getId());
        BeanUtil.copyProperties(bizPayrollEditParam, bizPayroll);
        this.updateById(bizPayroll);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void bathEdit(BizPayrollBathEditParam bizPayrollBathEditParam) {
       List<BizPayroll> payrolls = this.listByIds(bizPayrollBathEditParam.getList().stream().map(BizPayrollEditParam::getId).collect(Collectors.toList()));

      Map<String,BizPayrollEditParam>  paramMap = bizPayrollBathEditParam.getList().stream().collect(Collectors.toMap(BizPayrollEditParam::getId,v->v));


       if(payrolls.size() !=bizPayrollBathEditParam.getList().size()) {
           throw new CommonException("错误保存数量不服");
       }
        List<BizPayroll> result =     payrolls.stream().map(v->{
                BeanUtil.copyProperties(paramMap.get(v.getId()),v);
                return  v;
        }).collect(Collectors.toList());

       this.updateBatchById(result);


    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizPayrollIdParam> bizPayrollIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizPayrollIdParamList, BizPayrollIdParam::getId));
    }

    @Override
    public BizPayroll detail(BizPayrollIdParam bizPayrollIdParam) {
        return this.queryEntity(bizPayrollIdParam.getId());
    }

    @Override
    public BizPayroll queryEntity(String id) {
        BizPayroll bizPayroll = this.getById(id);
        if(ObjectUtil.isEmpty(bizPayroll)) {
            throw new CommonException("工资单不存在，id值为：{}", id);
        }
        return bizPayroll;
    }

    private List<List<String>> head(String title) {
        List<List<String>> list = new ArrayList<>();
        list.add(createColumn(title, "机构分组"));
//        list.add(createColumn(title, "员工信息", "组织名称"));
        list.add(createColumn(title, "员工信息", "姓名"));
        list.add(createColumn(title, "工资成本", "底薪工资"));
        list.add(createColumn(title, "工资成本", "工龄工资"));
        list.add(createColumn(title, "工资成本", "绩效工资"));
        list.add(createColumn(title, "工资成本", "加班工资"));
        list.add(createColumn(title, "工资成本", "房租补贴"));
        list.add(createColumn(title, "工资成本", "餐补补贴"));
        list.add(createColumn(title, "工资成本", "宿舍租金"));
        list.add(createColumn(title, "工资成本", "基本工资(合计)"));
        list.add(createColumn(title, "提成成本", "当月成交额"));
        list.add(createColumn(title, "提成成本", "当月到账额"));
        list.add(createColumn(title, "提成成本", "税运费"));
        list.add(createColumn(title, "提成成本", "当月提成"));
        list.add(createColumn(title, "提成成本", "以往到账额"));
        list.add(createColumn(title, "提成成本", "以往提成"));
        list.add(createColumn(title, "提成成本", "提成总计"));
        list.add(createColumn(title, "提成成本", "业绩奖金"));
        list.add(createColumn(title, "事病假", "天数"));
        list.add(createColumn(title, "事病假", "事假扣款"));
        list.add(createColumn(title, "应发金额"));
        list.add(createColumn(title, "代扣款项","个税"));
        list.add(createColumn(title, "代扣款项","社保"));
        list.add(createColumn(title, "实发金额"));

//
//        list.add(createColumn("工资表", "机构分组"));
//        list.add(createColumn("工资表", "员工信息", "组织名称"));
//        list.add(createColumn("工资表", "员工信息", "姓名"));
//        list.add(createColumn("工资表", "工资成本", "底薪工资"));
//        list.add(createColumn("工资表", "工资成本", "工龄工资"));
//        list.add(createColumn("工资表", "工资成本", "绩效工资"));
//        list.add(createColumn("工资表", "工资成本", "加班工资"));
//        list.add(createColumn("工资表", "工资成本", "房租补贴"));
//        list.add(createColumn("工资表", "工资成本", "餐补补贴"));
//        list.add(createColumn("工资表", "工资成本", "宿舍租金"));
//        list.add(createColumn("工资表", "工资成本", "基本工资(合计)"));
//        list.add(createColumn("工资表", "提成成本", "当月成交额"));
//        list.add(createColumn("工资表", "提成成本", "当月到账额"));
//        list.add(createColumn("工资表", "提成成本", "税运费"));
//        list.add(createColumn("工资表", "提成成本", "当月提成"));
//        list.add(createColumn("工资表", "提成成本", "以往到账额"));
//        list.add(createColumn("工资表", "提成成本", "以往提成"));
//        list.add(createColumn("工资表", "提成成本", "提成总计"));
//        list.add(createColumn("工资表", "提成成本", "业绩奖金"));
//        list.add(createColumn("工资表", "事病假", "天数"));
//        list.add(createColumn("工资表", "事病假", "事假扣款"));
//        list.add(createColumn("工资表", "应发金额"));
//        list.add(createColumn("工资表", "代扣款项", "个税"));
//        list.add(createColumn("工资表", "代扣款项", "社保"));
//        list.add(createColumn("工资表", "实发金额"));

        return list;
    }

    public static List<String> createColumn(String... a) {
        // 使用Arrays.asList将可变参数转换为List
        List<String> columnList = new ArrayList<>(Arrays.asList(a));
        return columnList;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void generate(BizPayrollGenerateParam param) {
       DateTime createdTime = DateUtil.beginOfMonth(param.getSalaryTime());
       DateTime endTime =      DateUtil.endOfMonth(param.getSalaryTime());
       List<BizUser> users =  bizUserService.queryEntityList(param.getUser());
        HashMap<String, BizPayroll> payrollHashMap = new HashMap();
       List<BizPayroll> payrolls =  users.stream().map(v->{
             BizPayroll payroll = new BizPayroll()
                   .setUser(v.getId())
                   .setOrg(v.getOrgId())
                   .setSalaryTime(param.getSalaryTime())
                   .setSenioritySalary(BigDecimal.ZERO)
                   .setPerformanceSalary(BigDecimal.ZERO)
                   .setWorkSalary(BigDecimal.ZERO)
                   .setBasicSalary(v.getBasicSalary())
                   .setRentSubsidies(BigDecimal.ZERO)
                   .setMealAllowance(BigDecimal.ZERO)
                   .setDormitoryRent(BigDecimal.ZERO)
                   .setTransactionVolume(BigDecimal.ZERO)
                   .setReceivedAmount(BigDecimal.ZERO)
                   .setTaxFreight(BigDecimal.ZERO)
                   .setMonthlyCommission(BigDecimal.ZERO)
                   .setBeforeReceivedAmount(BigDecimal.ZERO)
                   .setBeforeCommission(BigDecimal.ZERO).
                   setTotalCommission(BigDecimal.ZERO)
                   .setMeritBonuses(BigDecimal.ZERO)
                   .setPayableAmount(BigDecimal.ZERO)
                   .setPersonalIncomeTax(BigDecimal.ZERO)
                   .setSocialSecurity(param.getSocialSecurity())
                   .setActualAmount(BigDecimal.ZERO).
                   setVacation(BigDecimal.ZERO);

           payrollHashMap.put(payroll.getUser(),payroll);
           return  payroll;
       }).collect(Collectors.toList());
        QueryWrapper<BizSaleProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(BizSaleProject::getProjectState, BizDataReportEnum.SALE_PROJECT_DEAL_STATE.getValue());
        queryWrapper.lambda().in(BizSaleProject::getUser, param.getUser());
        queryWrapper.lambda().between(BizSaleProject::getCreateTime, createdTime, endTime);
        //已成交项目总金额
        bizSaleProjectService.list(queryWrapper).forEach(v->{
            if(!payrollHashMap.containsKey(v.getUser())){
                throw  new CommonException("未找到用户{}",v.getUser());
            }
            BizPayroll payroll =  payrollHashMap.get(v.getUser());
            payroll.setTransactionVolume(payroll.getTransactionVolume().add(v.getTotalPrice()));

        });
        QueryWrapper<BizPaymentRecord>  paymentRecordQueryWrapper = new QueryWrapper<>();
        paymentRecordQueryWrapper.lambda().between(BizPaymentRecord::getCreateTime,createdTime,endTime)
                .eq(BizPaymentRecord::getSettlementCategory,SettlementCategoryEnum.PROJECT_PLAY.getValue());
        List<String> projectId = bizPaymentRecordService.list(paymentRecordQueryWrapper)
                        .stream().map(BizPaymentRecord::getObjectId)
               .collect(Collectors.toSet()).stream().toList();
        QueryWrapper<BizSaleProject> saleProjectQueryWrapper = new QueryWrapper<>();
        saleProjectQueryWrapper.lambda().eq(BizSaleProject::getPlayState, BizSaleProjectPlayStateEnum.PAID.getValue());
        saleProjectQueryWrapper.lambda().in(BizSaleProject::getId, projectId);
        bizSaleProjectService.list(saleProjectQueryWrapper).forEach(v->{
             BizPayroll payroll =  payrollHashMap.get(v.getUser());
             if(ObjectUtil.isEmpty(payroll)){
                    return;
             }
            BigDecimal amount =   v.getTotalPrice().subtract(v.getRebateAmount());
            if(  DateUtil.isIn(v.getCreateTime(),createdTime,endTime)){
                BigDecimal count =  payroll.getReceivedAmount().add(amount);
                payroll.setReceivedAmount(count);
            }else {
                BigDecimal count =payroll.getBeforeReceivedAmount().add(amount);
                payroll.setBeforeReceivedAmount(count);
            }

        });
        QueryWrapper<BizLeaveApplication> bizLeaveApplicationQueryWrapper = new QueryWrapper<>();
        bizLeaveApplicationQueryWrapper.lambda()
                .in(BizLeaveApplication::getCategory, BizLeaveDeductMoneyEnum.deductionCategory.getValue())
                .and(v -> v.between(BizLeaveApplication::getStartTime, createdTime, endTime)
                        .or(o -> o.between(BizLeaveApplication::getEndTime, createdTime, endTime)))
                .in(BizLeaveApplication::getUserId, param.getUser());
        bizLeaveApplicationService.list(bizLeaveApplicationQueryWrapper).forEach(v->{
            BizPayroll payroll  =  payrollHashMap.get(v.getUserId());
            //如果请假日期都在同一个月
           if(DateUtil.isIn(v.getStartTime(),createdTime,endTime)&&DateUtil.isIn(v.getEndTime(),createdTime,endTime)){
                payroll.setVacation(payroll.getVacation().add(v.getAmount()));
            }else {
               BigDecimal amount =  calcVacation(createdTime,endTime,v);
               payroll.setVacation(payroll.getVacation().add(amount));
           }
        });



        payrolls.forEach(v->{
                BigDecimal  baseAmount =     v.getSenioritySalary().add(v.getPerformanceSalary()).add(v.getWorkSalary()).add(v.getBasicSalary()).add(v.getRentSubsidies()).add(v.getMealAllowance()).subtract(v.getDormitoryRent());
                v.setBaseAmount(baseAmount);

                //计算请假天数应扣金额
                if(v.getBasicSalary().compareTo(BigDecimal.ZERO)>0){

                    BigDecimal result = v.getBasicSalary().divide(new BigDecimal(24), 2, RoundingMode.DOWN).multiply(v.getVacation());
                    v.setVacationSubAmount(result);

                }else {
                    v.setVacationSubAmount(BigDecimal.ZERO);
                }

                v.setPayableAmount(v.getBaseAmount().add(v.getTotalCommission().subtract(v.getVacationSubAmount())));
                v.setActualAmount(v.getPayableAmount().subtract(v.getPerformanceSalary()).subtract(v.getSocialSecurity()));
        });






        this.saveBatch(payrolls);





    }

    @Override
    public void export(BizPayrollQueryParam param, HttpServletResponse response) throws IOException {

        File tempFile = null;
        try {
            QueryWrapper<BizPayroll> queryWrapper = new QueryWrapper<BizPayroll>().checkSqlInjection();
            if (ObjectUtil.isNotEmpty(param.getStartSalaryTime()) && ObjectUtil.isNotEmpty(param.getEndSalaryTime())) {
                queryWrapper.lambda().between(BizPayroll::getSalaryTime, param.getStartSalaryTime(), param.getEndSalaryTime());
            }
            List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
            if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
                queryWrapper.lambda().in(BizPayroll::getOrg, loginUserDataScope);
            } else {
                queryWrapper.lambda().eq(BizPayroll::getUser, StpUtil.getLoginIdAsString());
            }


           Map<String,Integer> orgs = bizOrgService.getAllOrgList().stream().collect(Collectors.toMap(BizOrg::getId,BizOrg::getSortCode));



            List<BizPayroll> bizPayrolls =      this.list(queryWrapper);
            String fileName =    DateUtil.format(   DateUtil.parse(param.getStartSalaryTime()), "yyyy-MM")+"系统人员工资清单.xlsx";
            if(ObjectUtil.isEmpty(bizPayrolls)) {
                throw new CommonException("无数据可导出");
            }
            transService.transBatch(bizPayrolls);
            //部门排序
            bizPayrolls = CollectionUtil.sort(bizPayrolls, Comparator.comparing(v-> orgs.get(v.getOrg())));
            // 创建临时文件
            tempFile = FileUtil.file(FileUtil.getTmpDir() + FileUtil.FILE_SEPARATOR + fileName);
            WriteCellStyle headWriteCellStyle = new WriteCellStyle();
            WriteFont headWriteFont = new WriteFont();
            headWriteFont.setFontHeightInPoints((short) 14);
            headWriteCellStyle.setWriteFont(headWriteFont);
            // 水平垂直居中
            headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
            headWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

            // 内容的策略
            WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
            // 这里需要指定 FillPatternType 为FillPatternType.SOLID_FOREGROUND 不然无法显示背景颜色.头默认了 FillPatternType所以可以不指定
            contentWriteCellStyle.setFillPatternType(FillPatternType.SOLID_FOREGROUND);
            // 内容背景白色
            contentWriteCellStyle.setFillForegroundColor(IndexedColors.WHITE.getIndex());
            WriteFont contentWriteFont = new WriteFont();

            // 内容字体大小
            contentWriteFont.setFontHeightInPoints((short) 12);
            contentWriteCellStyle.setWriteFont(contentWriteFont);

            //设置边框样式，细实线
            contentWriteCellStyle.setBorderLeft(BorderStyle.THIN);
            contentWriteCellStyle.setBorderTop(BorderStyle.THIN);
            contentWriteCellStyle.setBorderRight(BorderStyle.THIN);
            contentWriteCellStyle.setBorderBottom(BorderStyle.THIN);

            // 水平垂直居中
            contentWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);
            contentWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

            // 这个策略是 头是头的样式 内容是内容的样式 其他的策略可以自己实现
            HorizontalCellStyleStrategy horizontalCellStyleStrategy = new HorizontalCellStyleStrategy(headWriteCellStyle,
                    contentWriteCellStyle);
            AtomicInteger i = new AtomicInteger(0);


            List<BizPayrollExcelResult> bizPayrollExcelResults = bizPayrolls.stream()
                    .map((bizPayroll) -> {
                        BizPayrollExcelResult bizPayrollExcelResult = new BizPayrollExcelResult();
                        BeanUtil.copyProperties(bizPayroll, bizPayrollExcelResult);
                        bizPayrollExcelResult.setGroupName(ObjectUtil.isNotEmpty(bizPayrollExcelResult.getOrgName())?
                                bizPayrollExcelResult.getOrgName():"无组织");

                        // 状态枚举转为文字
                        return bizPayrollExcelResult;
                    }).collect(Collectors.toList());


//            BizPayrollExcelResult totalResult = new BizPayrollExcelResult();

//            BeanUtil.copyProperties(bizPayrollExcelResults.get(0), totalResult);
//            totalResult.setBaseAmount("=SUM(C4:C7)");
//
//
//            bizPayrollExcelResults.add(totalResult);


            // 写excel
            EasyExcel.write(tempFile.getPath(), BizPayrollExcelResult.class)
                    .head(head(
                            DateUtil.format(DateUtil.parse(param.getStartSalaryTime()), "yyyy年MM月工资表")
                    ))
                    // 自定义样式
                    .registerWriteHandler(horizontalCellStyleStrategy)
                    // 自动列宽
                      .registerWriteHandler(new myLongestMatchColumnWidthStyleStrategy())
                    // 机构分组合并单元格
                    .registerWriteHandler(new CommonExcelCustomMergeStrategy(bizPayrollExcelResults.stream().map(BizPayrollExcelResult::getGroupName)
                            .collect(Collectors.toList()), 0))
                    // 设置第一行字体
                    .registerWriteHandler(new CellWriteHandler() {
                        @Override
                        public void afterCellDispose(CellWriteHandlerContext context) {
                            WriteCellData<?> cellData = context.getFirstCellData();
                            WriteCellStyle writeCellStyle = cellData.getOrCreateStyle();
                            Integer rowIndex = context.getRowIndex();
                            Integer columnIndex = context.getColumnIndex();
                            if(rowIndex == 0) {
                                WriteFont headWriteFont = new WriteFont();
                                headWriteFont.setFontName("宋体");
                                headWriteFont.setBold(true);
                                headWriteFont.setFontHeightInPoints((short) 16);
                                writeCellStyle.setWriteFont(headWriteFont);
                            }
                        }
                    })
                    // 设置表头行高
                    .registerWriteHandler(new AbstractRowHeightStyleStrategy() {
                        @Override
                        protected void setHeadColumnHeight(Row row, int relativeRowIndex) {
                            if(relativeRowIndex == 0) {
                                // 表头第一行
                                row.setHeightInPoints(34);
                            } else {
                                // 表头其他行
                                row.setHeightInPoints(30);
                            }
                        }
                        @Override
                        protected void setContentColumnHeight(Row row, int relativeRowIndex) {
                            // 内容行
                            row.setHeightInPoints(20);
                        }
                    }).sheet("工资单信息")

                    .doWrite(bizPayrollExcelResults);
            CommonDownloadUtil.download(tempFile, response);


        }catch (Exception e) {
            log.error(">>> 人员导出异常：", e);
            CommonResponseUtil.renderError(response, "导出失败");
        } finally {
            FileUtil.del(tempFile);
        }




    }


    public  BigDecimal calcVacation(Date startTime,Date endTime,BizLeaveApplication bizLeaveApplication){
        Date monthLeaveStartTime = bizLeaveApplication.getStartTime();
        Date monthLeaveEndTime = bizLeaveApplication.getEndTime();

        //如果开始日期不属于本月份
        if(!DateUtil.isIn(bizLeaveApplication.getStartTime(),startTime,endTime)){
           //请假开始日期
            monthLeaveStartTime= DateUtil.beginOfMonth(startTime);
        }

        if(!DateUtil.isIn(bizLeaveApplication.getEndTime(),startTime,endTime)){
            //请假结束日期日期
            monthLeaveEndTime= DateUtil.endOfMonth(endTime);
        }

        BigDecimal amont = new BigDecimal(DateUtil.between(monthLeaveStartTime, monthLeaveEndTime, DateUnit.DAY));
        amont = amont.add(BigDecimal.ONE);

        BigDecimal   reduce = new BigDecimal("0.5");



        if(LocalDateTimeUtil.of(monthLeaveStartTime).getHour()==12){
            amont=amont.subtract(reduce);
        }


        if(LocalDateTimeUtil.of(monthLeaveEndTime).getHour()==12){
            amont=amont.subtract(reduce);
        }


        return  amont;
























    }

}
