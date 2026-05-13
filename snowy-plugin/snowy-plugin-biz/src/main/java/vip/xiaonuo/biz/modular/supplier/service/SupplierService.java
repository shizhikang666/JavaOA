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
package vip.xiaonuo.biz.modular.supplier.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.supplier.entity.Supplier;
import vip.xiaonuo.biz.modular.supplier.param.*;

import java.util.List;

/**
 * 供应商Service接口
 *
 * @author 李治磊
 * @date  2024/07/15 17:50
 **/
public interface SupplierService extends IService<Supplier> {

    /**
     * 获取供应商分页
     *
     * @author 李治磊
     * @date  2024/07/15 17:50
     */
    Page<Supplier> page(SupplierPageParam supplierPageParam);


    List<Supplier> list(SupplierPageParam supplierPageParam);

    List<Supplier> queryListByName(SupplierQueryParam supplierQueryParam);
    void addNotRepeated(SupplierAddParam param);

    /**
     * 添加供应商
     *
     * @author 李治磊
     * @date  2024/07/15 17:50
     */
    void add(SupplierAddParam supplierAddParam);

    /**
     * 编辑供应商
     *
     * @author 李治磊
     * @date  2024/07/15 17:50
     */
    void edit(SupplierEditParam supplierEditParam);

    /**
     * 删除供应商
     *
     * @author 李治磊
     * @date  2024/07/15 17:50
     */
    void delete(List<SupplierIdParam> supplierIdParamList);

    /**
     * 获取供应商详情
     *
     * @author 李治磊
     * @date  2024/07/15 17:50
     */
    Supplier detail(SupplierIdParam supplierIdParam);

    /**
     * 获取供应商详情
     *
     * @author 李治磊
     * @date  2024/07/15 17:50
     **/
    Supplier queryEntity(String id);
}
