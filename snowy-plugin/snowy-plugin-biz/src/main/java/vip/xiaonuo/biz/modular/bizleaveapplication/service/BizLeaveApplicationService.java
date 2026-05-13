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
package vip.xiaonuo.biz.modular.bizleaveapplication.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.yulichang.base.MPJBaseService;
import jakarta.validation.Valid;
import vip.xiaonuo.biz.modular.bizleaveapplication.entity.BizLeaveApplication;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationAddParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationEditParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationIdParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationPageParam;

import java.util.List;

/**
 * 请假出差单Service接口
 *
 * @author 李治磊
 * @date  2024/10/30 16:38
 **/
public interface BizLeaveApplicationService extends MPJBaseService<BizLeaveApplication> {

    /**
     * 获取请假出差单分页
     *
     * @author 李治磊
     * @date  2024/10/30 16:38
     */
    Page<BizLeaveApplication> page(BizLeaveApplicationPageParam bizLeaveApplicationPageParam);
    Page<BizLeaveApplication> myPage(BizLeaveApplicationPageParam bizLeaveApplicationPageParam);
    /**
     * 添加请假出差单
     *
     * @author 李治磊
     * @date  2024/10/30 16:38
     */
    void add(@Valid BizLeaveApplicationAddParam bizLeaveApplicationAddParam);

    /**
     * 编辑请假出差单
     *
     * @author 李治磊
     * @date  2024/10/30 16:38
     */
    void edit(BizLeaveApplicationEditParam bizLeaveApplicationEditParam);

    /**
     * 删除请假出差单
     *
     * @author 李治磊
     * @date  2024/10/30 16:38
     */
    void delete(List<BizLeaveApplicationIdParam> bizLeaveApplicationIdParamList);

    /**
     * 获取请假出差单详情
     *
     * @author 李治磊
     * @date  2024/10/30 16:38
     */
    BizLeaveApplication detail(BizLeaveApplicationIdParam bizLeaveApplicationIdParam);

    /**
     * 获取请假出差单详情
     *
     * @author 李治磊
     * @date  2024/10/30 16:38
     **/
    BizLeaveApplication queryEntity(String id);
}
