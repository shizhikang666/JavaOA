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
package vip.xiaonuo.biz.modular.settlementaccount.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccountStatement;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;
import vip.xiaonuo.biz.modular.settlementaccount.param.*;


import java.util.List;

/**
 * 结算账户表Service接口
 *
 * @author 系统
 * @date  2024/07/10 09:12
 **/

@Validated
public interface SettlementAccountService extends IService<SettlementAccount> {

    /**
     * 获取结算账户表分页
     *
     * @author 系统
     * @date  2024/07/10 09:12
     */
    Page<SettlementAccount> page(SettlementAccountPageParam settlementAccountPageParam);


    boolean nameExists(String name);
    /**
     * 添加结算账户表
     *
     * @author 系统
     * @date  2024/07/10 09:12
     */
    void add(SettlementAccountAddParam settlementAccountAddParam);

    /**
     * 编辑结算账户表
     *
     * @author 系统
     * @date  2024/07/10 09:12
     */
    void edit(SettlementAccountEditParam settlementAccountEditParam);

    /**
     * 删除结算账户表
     *
     * @author 系统
     * @date  2024/07/10 09:12
     */
    void delete(List<SettlementAccountIdParam> settlementAccountIdParamList);

    /**
     * 获取结算账户表详情
     *
     * @author 系统
     * @date  2024/07/10 09:12
     */
    SettlementAccount detail(SettlementAccountIdParam settlementAccountIdParam);

    /**
     * 获取结算账户表详情
     *
     * @author 系统
     * @date  2024/07/10 09:12
     **/
    SettlementAccount queryEntity(String id);


    String queryName(SettlementAccountIdParam id);




    List<SettlementAccount> queryEnableList();
    List<SettlementAccount> queryList();
    List<SettlementAccount> queryList(SettlementAccountQueryParam param);


    void  updateSettlementAccountStatus(SettlementAccountEditParam settlementAccountEditParam);


    /**
     * 变更账户金额。同时会添加流水信息
     * @param param
     */

    SettlementAccountStatement addAmount(@Valid  SettlementAccountCalculateAmountParam param);
    SettlementAccountStatement subtractAmount(@Valid  SettlementAccountCalculateAmountParam param);

    void  SettlementAccountCorrectExpenses(@Valid  SettlementAccountCorrectParam param);

    /**
     * 快速添加收入记录
     * @param param
     */
    void  SettlementAccountCorrectIncome(@Valid  SettlementAccountCorrectParam param);

    /**
     * 转账会记录流水
     * @param param
     */
    void  transfer(@Valid  SettlementAccountTransferParam param);

    /**
     * 转账不记录流水
     * @param param
     */
    void  transferNotCreatedRecord(@Valid  SettlementAccountTransferParam param);




    /**
     * 对指定账户金额进行归档，前三个月
     * @param param
     */
    void  archive(@Valid  SettlementAccountIdParam param);






}
