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
package vip.xiaonuo.sys.modular.sysConfig.service.impl;

import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.api.ProcessApi;
import vip.xiaonuo.common.cache.CommonCacheTenantOperator;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.sys.modular.sysConfig.entity.SysConfig;
import vip.xiaonuo.sys.modular.sysConfig.mapper.SysConfigMapper;
import vip.xiaonuo.sys.modular.sysConfig.param.SysConfigEditParam;
import vip.xiaonuo.sys.modular.sysConfig.param.SysConfigIdParam;
import vip.xiaonuo.sys.modular.sysConfig.result.BaseSysConfig;
import vip.xiaonuo.sys.modular.sysConfig.result.ProcessConfig;
import vip.xiaonuo.sys.modular.sysConfig.service.SysConfigService;
import vip.xiaonuo.tenants.api.DevConfigApi;

import java.util.HashMap;
import java.util.List;

/**
 * 系统配置表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/09/18 15:22
 **/
@Service
public class SysConfigServiceImpl extends ServiceImpl<SysConfigMapper, SysConfig> implements SysConfigService {


    @Resource
    DevConfigApi devConfigApi;

    @Resource
    ProcessApi processApi;


    private static final String CONFIG_CACHE_KEY = "sys-config:";
    @Resource
    CommonCacheTenantOperator commonCacheTenantOperator;



    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(SysConfigEditParam sysConfigEditParam) {
        SysConfig sysConfig = this.getOne(new QueryWrapper<SysConfig>());
        sysConfig.setConfigJson(JSONUtil.toJsonStr(sysConfigEditParam.getConfig()));
        this.updateById(sysConfig);
        commonCacheTenantOperator.put(StpLoginUserUtil.getLoginUser().getTenantId(),CONFIG_CACHE_KEY,sysConfig.getConfigJson());

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<SysConfigIdParam> sysConfigIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(sysConfigIdParamList, SysConfigIdParam::getId));
    }

    @Override
    public BaseSysConfig generateConfig() {
       BaseSysConfig baseSysConfig =   createdDefaultConfig();
       String json =JSONUtil.toJsonStr(baseSysConfig);
       SysConfig sysConfig =     this.getOne(new QueryWrapper<>());
        if(ObjectUtil.isEmpty(sysConfig)){
            sysConfig = new SysConfig();
        }

       sysConfig.setConfigJson(json);
       this.saveOrUpdate(sysConfig);


       commonCacheTenantOperator.put(StpLoginUserUtil.getLoginUser().getTenantId(),CONFIG_CACHE_KEY,json);

       return  baseSysConfig;
    }

    @Override
    public BaseSysConfig getConfig() {
        // 从缓存中取
         String cacheValue  =(String) commonCacheTenantOperator.get(StpLoginUserUtil.getLoginUser().getTenantId(),CONFIG_CACHE_KEY);
         if(ObjectUtil.isNotEmpty(cacheValue)) {
            return  JSONUtil.toBean(cacheValue,BaseSysConfig.class);
        }
        SysConfig sysConfig =  this.getOne(new QueryWrapper<>());
        if(ObjectUtil.isNotEmpty(sysConfig)) {
            BaseSysConfig baseConfig =  JSONUtil.toBean(sysConfig.getConfigJson(),BaseSysConfig.class);
            // 更新到缓存
            commonCacheTenantOperator.put(StpLoginUserUtil.getLoginUser().getTenantId(), CONFIG_CACHE_KEY,sysConfig.getConfigJson());
            return baseConfig;
        }else {
           return generateConfig();
        }

    }

    @Override
    public String getConfigJson() {
        String cacheValue  =(String) commonCacheTenantOperator.get(StpLoginUserUtil.getLoginUser().getTenantId(),CONFIG_CACHE_KEY);
        if(ObjectUtil.isNotEmpty(cacheValue)) {
            return     cacheValue;
        }
        SysConfig sysConfig =  this.getOne(new QueryWrapper<>());
        if(ObjectUtil.isNotEmpty(sysConfig)) {
            BaseSysConfig baseConfig =  JSONUtil.toBean(sysConfig.getConfigJson(),BaseSysConfig.class);
            // 更新到缓存
            commonCacheTenantOperator.put(StpLoginUserUtil.getLoginUser().getTenantId(), CONFIG_CACHE_KEY,sysConfig.getConfigJson());
            return  sysConfig.getConfigJson();
        }


        throw  new CommonException("未找到配置文件");
    }



    public  BaseSysConfig  createdDefaultConfig(){

        BaseSysConfig baseSysConfig = new BaseSysConfig();
        HashMap<String, ProcessConfig> processConfigHashMap = new HashMap<>();
        processApi.getProcessCategory().forEach(v->{
            processConfigHashMap.put(v,new ProcessConfig());
        });
        baseSysConfig.setProcessConfigMap(processConfigHashMap);

        return  baseSysConfig;

    }
}
