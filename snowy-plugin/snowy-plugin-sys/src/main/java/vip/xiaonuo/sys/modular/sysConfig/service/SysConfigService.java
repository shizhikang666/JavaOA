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
package vip.xiaonuo.sys.modular.sysConfig.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.annotation.Resource;
import org.dromara.sms4j.provider.config.BaseConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vip.xiaonuo.biz.api.ProcessApi;
import vip.xiaonuo.sys.modular.sysConfig.entity.SysConfig;
import vip.xiaonuo.sys.modular.sysConfig.param.SysConfigAddParam;
import vip.xiaonuo.sys.modular.sysConfig.param.SysConfigEditParam;
import vip.xiaonuo.sys.modular.sysConfig.param.SysConfigIdParam;
import vip.xiaonuo.sys.modular.sysConfig.param.SysConfigPageParam;
import vip.xiaonuo.sys.modular.sysConfig.result.BaseSysConfig;
import vip.xiaonuo.sys.modular.sysConfig.result.ProcessConfig;


import java.util.HashMap;
import java.util.List;

/**
 * 系统配置表Service接口
 *
 * @author 李治磊
 * @date  2024/09/18 15:22
 **/

public interface SysConfigService extends IService<SysConfig>  {





    /**
     * 编辑系统配置表
     *
     * @author 李治磊
     * @date  2024/09/18 15:22
     */
    void edit(SysConfigEditParam sysConfigEditParam);

    /**
     * 删除系统配置表
     *
     * @author 李治磊
     * @date  2024/09/18 15:22
     */
    void delete(List<SysConfigIdParam> sysConfigIdParamList);

    BaseSysConfig generateConfig();

    BaseSysConfig getConfig();

    String getConfigJson();


}
