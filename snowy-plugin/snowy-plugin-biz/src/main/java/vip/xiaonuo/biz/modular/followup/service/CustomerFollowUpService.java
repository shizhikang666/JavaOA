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
package vip.xiaonuo.biz.modular.followup.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.base.MPJBaseService;
import vip.xiaonuo.biz.modular.followup.entity.CustomerFollowUp;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpAddParam;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpEditParam;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpIdParam;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpPageParam;

import java.util.List;

/**
 * 客户跟踪记录Service接口
 *
 * @author 李治磊
 * @date  2024/07/24 18:10
 **/
public interface CustomerFollowUpService extends MPJBaseService<CustomerFollowUp> {

    /**
     * 获取客户跟踪记录分页
     *
     * @author 李治磊
     * @date  2024/07/24 18:10
     */
    Page<CustomerFollowUp> page(CustomerFollowUpPageParam customerFollowUpPageParam);

    /**
     * 添加客户跟踪记录
     *
     * @author 李治磊
     * @date  2024/07/24 18:10
     */
    void add(CustomerFollowUpAddParam customerFollowUpAddParam);

    /**
     * 编辑客户跟踪记录
     *
     * @author 李治磊
     * @date  2024/07/24 18:10
     */
    void edit(CustomerFollowUpEditParam customerFollowUpEditParam);

    /**
     * 删除客户跟踪记录
     *
     * @author 李治磊
     * @date  2024/07/24 18:10
     */
    void delete(List<CustomerFollowUpIdParam> customerFollowUpIdParamList);

    /**
     * 获取客户跟踪记录详情
     *
     * @author 李治磊
     * @date  2024/07/24 18:10
     */
    CustomerFollowUp detail(CustomerFollowUpIdParam customerFollowUpIdParam);

    /**
     * 获取客户跟踪记录详情
     *
     * @author 李治磊
     * @date  2024/07/24 18:10
     **/
    CustomerFollowUp queryEntity(String id);


    List<CustomerFollowUp> queryListByIds(List<String> ids);
}
