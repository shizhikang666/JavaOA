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
package vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.entity.BizTeamProjectTaskCategory;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryAddParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryEditParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryIdParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryPageParam;

import java.util.List;

/**
 * 事项任务分类Service接口
 *
 * @author 李治磊
 * @date  2025/02/25 13:47
 **/
public interface BizTeamProjectTaskCategoryService extends IService<BizTeamProjectTaskCategory> {

    /**
     * 获取事项任务分类分页
     *
     * @author 李治磊
     * @date  2025/02/25 13:47
     */
    Page<BizTeamProjectTaskCategory> page(BizTeamProjectTaskCategoryPageParam bizTeamProjectTaskCategoryPageParam);
    List<BizTeamProjectTaskCategory> list(BizTeamProjectTaskCategoryPageParam bizTeamProjectTaskCategoryPageParam);

    /**
     * 添加事项任务分类
     *
     * @author 李治磊
     * @date  2025/02/25 13:47
     */
    BizTeamProjectTaskCategory add(BizTeamProjectTaskCategoryAddParam bizTeamProjectTaskCategoryAddParam);

    /**
     * 编辑事项任务分类
     *
     * @author 李治磊
     * @date  2025/02/25 13:47
     */
    void edit(BizTeamProjectTaskCategoryEditParam bizTeamProjectTaskCategoryEditParam);

    /**
     * 删除事项任务分类
     *
     * @author 李治磊
     * @date  2025/02/25 13:47
     */
    void delete(List<BizTeamProjectTaskCategoryIdParam> bizTeamProjectTaskCategoryIdParamList);


    void sort(List<BizTeamProjectTaskCategoryIdParam> bizTeamProjectTaskCategoryIdParamList);


    /**
     * 获取事项任务分类详情
     *
     * @author 李治磊
     * @date  2025/02/25 13:47
     */
    BizTeamProjectTaskCategory detail(BizTeamProjectTaskCategoryIdParam bizTeamProjectTaskCategoryIdParam);

    /**
     * 获取事项任务分类详情
     *
     * @author 李治磊
     * @date  2025/02/25 13:47
     **/
    BizTeamProjectTaskCategory queryEntity(String id);
}
