package vip.xiaonuo.biz.modular.bizprocess.service.impl;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.IdentityService;
import org.camunda.bpm.engine.RepositoryService;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.simpleframework.xml.core.Validate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessTitleEnums;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.project.*;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserProcess;
import vip.xiaonuo.biz.modular.bizprocess.service.BizBaseProcessService;
import vip.xiaonuo.biz.modular.bizprocess.service.BizProcessProjectService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleproject.enums.BizSaleProjectStateEnum;
import vip.xiaonuo.biz.modular.saleproject.param.BizSaleProjectIdParam;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.param.BizSaleProjectInvoicingAddParam;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectproductitem.enums.BizSaleProjectProductItemStateEnum;
import vip.xiaonuo.biz.modular.saleprojectproductitem.service.BizSaleProjectProductItemService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.biz.modular.warehouses.service.WarehousesService;
import vip.xiaonuo.common.exception.CommonException;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BizProjectProcessServiceImpl implements BizProcessProjectService {


    @Resource
    private BizBaseProcessService baseProcessService;

    @Resource
    BizSaleProjectService bizSaleProjectService;
    @Resource
    WarehousesService warehousesService;

    @Resource
    private RuntimeService runtimeService;

    @Resource
    private BizUserService bizUserService;
    @Resource
    private BizSaleProjectProductItemService bizSaleProjectProductItemService;


    @Resource
    IdentityService identityService;






    private  void  checkTaskUser(List<String> userIdList){

        if(ObjectUtil.isEmpty(userIdList)){
            return;
        }

        //审批用户
        List<BizUser>  bizUserList =  bizUserService.listByIds(userIdList);
        if(ObjectUtil.isEmpty(bizUserList)||bizUserList.size()!=userIdList.size()) {
            throw  new CommonException("数据异常，用户列表数量不符");
        }




    }


    private  void  checkParam(BizBaseProcessParam param){
        if(ObjectUtil.isNotEmpty(param.getApproveUserIdList())){
            checkTaskUser(param.getApproveUserIdList());
        }
        if(ObjectUtil.isNotEmpty(param.getCopyUserIdList())){
            checkTaskUser(param.getCopyUserIdList());
        }


    }

    private  void  checkParam(@Validate BizSaleProjectInvoicingAddParam param){
         return;
    }



    @Override
    @Transactional
    public void startProcess(BizProcessStartProjectInitParam bizSaleProjectApplyApproveParam) {
        checkTaskUser(bizSaleProjectApplyApproveParam.getApproveUserIdList());
        checkTaskUser(bizSaleProjectApplyApproveParam.getCopyUserIdList());
        String tenantId = StpLoginUserUtil.getLoginUser().getTenantId();
        BizSaleProject bizSaleProject =  bizSaleProjectService.queryEntityWithPermissionCheck(
                Dict.create().set("id",   bizSaleProjectApplyApproveParam.getBizSaleProjectId()).toBean(BizSaleProjectIdParam.class)
        );
        if(ObjectUtil.isEmpty(bizSaleProject)) {
            throw    new CommonException("销售项目不存在！");
        }
        if(!bizSaleProject.getProjectState().equals(BizSaleProjectStateEnum.FOLLOW.getValue())) {
            throw  new CommonException("非跟进中的项目无法申请");
        }

        if(ObjectUtil.isNotEmpty(bizSaleProjectApplyApproveParam.getCopyUserIdList())){
            List ccUserList =  bizUserService.listByIds( bizSaleProjectApplyApproveParam.getCopyUserIdList());
            if(ccUserList.size()!=bizSaleProjectApplyApproveParam.getCopyUserIdList().size()){
                throw  new CommonException("抄送人数量和原数量不符合");
            }
        }
        bizSaleProject.setProjectState(BizSaleProjectStateEnum.PENDING_APPROVAL.getValue());
        bizSaleProjectService.updateById(bizSaleProject);
        String title = StrUtil.format(BizProcessTitleEnums.Process_sale_project_init.getValue(), StpLoginUserUtil.getLoginUser().getName(), bizSaleProject.getProjectName());

        if(bizSaleProjectApplyApproveParam.getIsInvoicing()){
            if(ObjectUtil.isEmpty(bizSaleProjectApplyApproveParam.getInvoicingInfo())){
                throw  new CommonException("开票信息不能为空！");
            }

            checkParam(bizSaleProjectApplyApproveParam.getInvoicingInfo());

        }

        if(ObjectUtil.isEmpty(bizSaleProjectApplyApproveParam.getCompletionDate())){
            bizSaleProjectApplyApproveParam.setCompletionDate(  DateTime.now());
        }


        Dict hashMap=    Dict.parse(bizSaleProjectApplyApproveParam).set("title",title).set("projectId",bizSaleProject.getId());
        baseProcessService.start(BizProcessCategoryEnums.Process_sale_project_init.getValue(), hashMap,true);








    }

    @Override
    public void startProcess(BizProcessProjectDeliveryParam param) {

        List<BizSaleProjectProductItem> list =   bizSaleProjectProductItemService.queryList( param.getProjectProductItemList().stream().map(BizProcessProjectDeliveryParam.projectProductItemParam::getProjectProductItemId).collect(Collectors.toList()));
        BizSaleProject project = bizSaleProjectService.queryEntity(param.getProjectId());
        if(project.getProjectState().equals(BizSaleProjectProductItemStateEnum.FOLLOW.getValue())){
            throw  new CommonException("跟进中的项目无法添加发货单'");
        }
        Map<String,BizSaleProjectProductItem> map =  list.stream().collect(Collectors.toMap(BizSaleProjectProductItem::getId, item->item));
        Set<String> wid = param.getProjectProductItemList().stream()
                .map(BizProcessProjectDeliveryParam.projectProductItemParam::getWarehousesId)
                .collect(Collectors.toSet());
        //验证仓库信息
        warehousesService.validateIdsExist( new ArrayList<>(wid))     ;
        //验证子单
        if(list.size()!= param.getProjectProductItemList().size()){
            throw  new CommonException("数量错误");
        }
        //验证数量
        param.getProjectProductItemList().forEach(v->{
            BizSaleProjectProductItem  item =   map.get(v.getProjectProductItemId());
            if(v.getAmount().compareTo(BigDecimal.ZERO)<=0){
                throw new CommonException("数量错误，产品 {} 出库数量 {} 小于等于0",item.getProductName(),v.getAmount());
            }
            BigDecimal  number =  item.getNumber().subtract(item.getDelivery());
            if(v.getAmount().compareTo(number) > 0){
                throw new CommonException("产品 {} 数量大于剩余待发货数量 ，填写数量{}，剩余待发货数量{} ",item.getProductName(),v.getAmount(),number);
            }
        });
        checkParam( param);
        String title = StrUtil.format(BizProcessTitleEnums.Process_sale_project_delivery.getValue(), StpLoginUserUtil.getLoginUser().getName(), project.getProjectName());
        Dict dict=   Dict.parse(param).set("title",title);


        baseProcessService.start(BizProcessCategoryEnums.Process_sale_project_delivery.getValue(), dict,true);











    }

    @Override
    public void startProcess(BizProcessProjectReturnParam param) {
        BizSaleProject bizSaleProject =  bizSaleProjectService.queryEntityWithPermissionCheck(
                Dict.create().set("id",   param.getProjectId()).toBean(BizSaleProjectIdParam.class)
        );
        Dict dict =Dict.create().parseBean(param).set("title", StrUtil.format(BizProcessTitleEnums.Process_sale_project_product_return.getValue(), StpLoginUserUtil.getLoginUser().getName(), bizSaleProject.getProjectName()));

        baseProcessService.start(BizProcessCategoryEnums.Process_sale_project_product_return.getValue(), dict,true);




    }

    @Override
    public List<UserProcess> processList(BizProjectRuntimeQueryParam queryParam) {

         return    runtimeService.createProcessInstanceQuery()
                 .variableValueEquals("projectId",queryParam.getProjectId())
                 .list().stream().map(v->{
                   UserProcess process=  new UserProcess();

            String  title =    (String)runtimeService.createVariableInstanceQuery()
                    .processInstanceIdIn(v.getProcessInstanceId())
                    .variableName("title").singleResult().getValue();
                     process.setId(v.getProcessInstanceId());
                     String  status =    (String)runtimeService.createVariableInstanceQuery()
                             .processInstanceIdIn(v.getProcessInstanceId())
                             .variableName("status").singleResult().getValue();
                     process.setId(v.getProcessInstanceId());

                process.setStatus(status);
                process.setTitle(title);
                process.setCategory(v.getProcessDefinitionId());
                process.setInstanceId(v.getProcessInstanceId());
                return process;

            }).collect(Collectors.toList());

    }

    @Override
    public void startProcess(BizProcessProjectReissueProductParam param) {
        checkParam(param);
        String title = StrUtil.format(BizProcessTitleEnums.Process_project_reissue_product.getValue(),
                StpLoginUserUtil.getLoginUser().getName());
        Dict dict= Dict.parse(param).set("title",title);
        baseProcessService.start(BizProcessCategoryEnums.Process_project_reissue_product.getValue(), dict,true);



    }

    @Override
    @Transactional
    public void startProcess(BizProcessStartProjectPlayParam param) {
        BizSaleProject bizSaleProject =  bizSaleProjectService.queryEntityWithPermissionCheck(
                Dict.create().set("id",   param.getProjectId()).toBean(BizSaleProjectIdParam.class)
        );
        Dict dict =Dict.create().parseBean(param)
                .set("title", StrUtil.format(BizProcessTitleEnums.Process_sale_project_play.getValue(),
                        StpLoginUserUtil.getLoginUser().getName(), bizSaleProject.getProjectName()));


        baseProcessService.start(BizProcessCategoryEnums.Process_sale_project_play.getValue(), dict,true);



    }





}
