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
package vip.xiaonuo.biz.modular.returnorder.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import vip.xiaonuo.biz.modular.returnorder.entity.ReturnOrder;
import vip.xiaonuo.biz.modular.returnorder.param.*;

import java.util.List;

/**
 * 退货单表Service接口
 *
 * @author 李治磊
 * @date  2024/12/16 11:16
 **/
public interface ReturnOrderService extends IService<ReturnOrder> {

    /**
     * 获取退货单表分页
     *
     * @author 李治磊
     * @date  2024/12/16 11:16
     */
    Page<ReturnOrder> page(ReturnOrderPageParam returnOrderPageParam);

    List<ReturnOrder> query(ReturnOrderQueryParam param);
    /**
     * 添加退货单表
     *
     * @author 李治磊
     * @date  2024/12/16 11:16
     */
    void add(@Valid  ReturnOrderAddParam returnOrderAddParam);

    List<ReturnOrder> queryListByProjectId(String projectId);

    List<ReturnOrder> queryListByProjectId(List<String> projectIds);

    List<ReturnOrder> queryByProjectIds(List<String> projectIds);


    /**
     * 获取退货单表详情
     *
     * @author 李治磊
     * @date  2024/12/16 11:16
     */
    ReturnOrder detail(ReturnOrderIdParam returnOrderIdParam);

    /**
     * 获取退货单表详情
     *
     * @author 李治磊
     * @date  2024/12/16 11:16
     **/
    ReturnOrder queryEntity(String id);

    void  updateStatus(String id);

}
