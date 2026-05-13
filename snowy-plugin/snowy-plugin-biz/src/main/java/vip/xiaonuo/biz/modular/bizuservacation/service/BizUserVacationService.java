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
package vip.xiaonuo.biz.modular.bizuservacation.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.bizuservacation.entity.BizUserVacation;
import vip.xiaonuo.biz.modular.bizuservacation.param.*;

import java.util.List;

/**
 * 用户剩余假期记录表Service接口
 *
 * @author 李治磊
 * @date  2024/10/30 14:29
 **/
public interface BizUserVacationService extends IService<BizUserVacation> {

    /**
     * 获取用户剩余假期记录表分页
     *
     * @author 李治磊
     * @date  2024/10/30 14:29
     */
    Page<BizUserVacation> page(BizUserVacationPageParam bizUserVacationPageParam);

    /**
     * 添加用户剩余假期记录表
     *
     * @author 李治磊
     * @date  2024/10/30 14:29
     */
    void add(BizUserVacationAddParam bizUserVacationAddParam);

    void  generateAnnualLeave (String userId);


    /**
     * 扣减年假
     * @param param
     */
    void reduce(BizUserVacationReduceParam param);


    /**
     * 编辑用户剩余假期记录表
     *
     * @author 李治磊
     * @date  2024/10/30 14:29
     */
    void edit(BizUserVacationEditParam bizUserVacationEditParam);

    /**
     * 删除用户剩余假期记录表
     *
     * @author 李治磊
     * @date  2024/10/30 14:29
     */
    void delete(List<BizUserVacationIdParam> bizUserVacationIdParamList);

    /**
     * 获取用户剩余假期记录表详情
     *
     * @author 李治磊
     * @date  2024/10/30 14:29
     */
    BizUserVacation detail(BizUserVacationQueryParam param);
    BizUserVacation detailOfNull(BizUserVacationQueryParam param);


    /**
     * 获取用户剩余假期记录表详情
     *
     * @author 李治磊
     * @date  2024/10/30 14:29
     **/
    BizUserVacation queryEntity(String id);
}
