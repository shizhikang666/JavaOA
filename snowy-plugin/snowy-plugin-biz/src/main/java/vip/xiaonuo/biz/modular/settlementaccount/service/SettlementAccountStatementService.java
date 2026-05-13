package vip.xiaonuo.biz.modular.settlementaccount.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccountStatement;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementEditParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementIdParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementPageParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementQueryParam;

import java.util.List;

/**
 * 账户流水表Service接口
 *账户流水对controller层面只提供查询接口不应提供新增接口
 * @author 李治磊
 * @date  2024/08/22 16:57
 **/
public interface SettlementAccountStatementService extends IService<SettlementAccountStatement> {

    /**
     * 获取账户流水表分页
     *
     * @author 李治磊
     * @date  2024/08/22 16:57
     */
    Page<SettlementAccountStatement> page(SettlementAccountStatementPageParam bizSettlementAccountPaymentPageParam);


    /**
     * 获取账户流水表详情
     *
     * @author 李治磊
     * @date  2024/08/22 16:57
     */
    SettlementAccountStatement detail(SettlementAccountStatementIdParam settlementAccountStatementIdParam);

    /**
     * 获取账户流水表详情
     *
     * @author 李治磊
     * @date  2024/08/22 16:57
     **/
    SettlementAccountStatement queryEntity(String id);

    List<SettlementAccountStatement> queryList(SettlementAccountStatementQueryParam param);

    void  edit(SettlementAccountStatementEditParam param);

}
