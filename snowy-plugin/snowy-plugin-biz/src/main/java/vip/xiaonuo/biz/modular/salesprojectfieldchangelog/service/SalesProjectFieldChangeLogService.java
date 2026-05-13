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
package vip.xiaonuo.biz.modular.salesprojectfieldchangelog.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.entity.SalesProjectFieldChangeLog;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogAddParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogEditParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogIdParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogPageParam;

import java.util.List;

/**
 * 销售项目字段变更日志表Service接口
 *
 * @author 李治磊
 * @date  2026/01/26 16:57
 **/
public interface SalesProjectFieldChangeLogService extends IService<SalesProjectFieldChangeLog> {

    /**
     * 获取销售项目字段变更日志表分页
     *
     * @author 李治磊
     * @date  2026/01/26 16:57
     */
    Page<SalesProjectFieldChangeLog> page(SalesProjectFieldChangeLogPageParam salesProjectFieldChangeLogPageParam);

    /**
     * 添加销售项目字段变更日志表
     *
     * @author 李治磊
     * @date  2026/01/26 16:57
     */
    void add(SalesProjectFieldChangeLogAddParam salesProjectFieldChangeLogAddParam);

    /**
     * 编辑销售项目字段变更日志表
     *
     * @author 李治磊
     * @date  2026/01/26 16:57
     */
    void edit(SalesProjectFieldChangeLogEditParam salesProjectFieldChangeLogEditParam);

    /**
     * 删除销售项目字段变更日志表
     *
     * @author 李治磊
     * @date  2026/01/26 16:57
     */
    void delete(List<SalesProjectFieldChangeLogIdParam> salesProjectFieldChangeLogIdParamList);

    /**
     * 获取销售项目字段变更日志表详情
     *
     * @author 李治磊
     * @date  2026/01/26 16:57
     */
    SalesProjectFieldChangeLog detail(SalesProjectFieldChangeLogIdParam salesProjectFieldChangeLogIdParam);

    /**
     * 获取销售项目字段变更日志表详情
     *
     * @author 李治磊
     * @date  2026/01/26 16:57
     **/
    SalesProjectFieldChangeLog queryEntity(String id);

    List<SalesProjectFieldChangeLog> queryListWithObjectId(String id);
}
