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
package vip.xiaonuo.biz.modular.bizpayroll.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.biz.modular.bizpayroll.entity.BizPayroll;
import vip.xiaonuo.biz.modular.bizpayroll.param.*;

import java.io.IOException;
import java.util.List;

/**
 * 工资单Service接口
 *
 * @author 李治磊
 * @date  2024/11/01 16:58
 **/
public interface BizPayrollService extends IService<BizPayroll> {

    void downloadImportPayrollTemplate(HttpServletResponse response) throws IOException;
    public JSONObject importPayroll(MultipartFile file, String orgId);


    /**
     * 获取工资单分页
     *
     * @author 李治磊
     * @date  2024/11/01 16:58
     */
    Page<BizPayroll> page(BizPayrollPageParam bizPayrollPageParam);

    Page<BizPayroll> mypage(BizPayrollPageParam bizPayrollPageParam);

    /**
     * 添加工资单
     *
     * @author 李治磊
     * @date  2024/11/01 16:58
     */
    void add(BizPayrollAddParam bizPayrollAddParam);

    /**
     * 编辑工资单
     *
     * @author 李治磊
     * @date  2024/11/01 16:58
     */
    void edit(BizPayrollEditParam bizPayrollEditParam);

    void bathEdit(BizPayrollBathEditParam bizPayrollBathEditParam);

    /**
     * 删除工资单
     *
     * @author 李治磊
     * @date  2024/11/01 16:58
     */
    void delete(List<BizPayrollIdParam> bizPayrollIdParamList);

    /**
     * 获取工资单详情
     *
     * @author 李治磊
     * @date  2024/11/01 16:58
     */
    BizPayroll detail(BizPayrollIdParam bizPayrollIdParam);

    /**
     * 获取工资单详情
     *
     * @author 李治磊
     * @date  2024/11/01 16:58
     **/
    BizPayroll queryEntity(String id);


    void  generate(BizPayrollGenerateParam param);

    void export(BizPayrollQueryParam param, HttpServletResponse response) throws IOException;
}
