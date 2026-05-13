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
package vip.xiaonuo.sys.modular.userprocessconfig.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.api.ProcessApi;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.sys.modular.userprocessconfig.entity.SysUserProcessConfig;
import vip.xiaonuo.sys.modular.userprocessconfig.mapper.SysUserProcessConfigMapper;
import vip.xiaonuo.sys.modular.userprocessconfig.param.SysUserProcessConfigAddParam;
import vip.xiaonuo.sys.modular.userprocessconfig.entity.UserProcessConfig;

import vip.xiaonuo.sys.modular.userprocessconfig.service.SysUserProcessConfigService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户流程自定义配置表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/10/22 09:13
 **/
@Service
public class SysUserProcessConfigServiceImpl extends ServiceImpl<SysUserProcessConfigMapper, SysUserProcessConfig> implements SysUserProcessConfigService {

    @Resource
    ProcessApi processApi;


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void save(SysUserProcessConfigAddParam sysUserProcessConfigAddParam) {
        String id = (String) StpUtil.getLoginId();
        QueryWrapper<SysUserProcessConfig> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysUserProcessConfig::getCreateUser, id);
        SysUserProcessConfig sysUserProcessConfig =   this.getOne(queryWrapper);

        if(ObjectUtil.isEmpty(sysUserProcessConfig)){
            sysUserProcessConfig = new SysUserProcessConfig();
        }

        sysUserProcessConfig.setConfigJson( JSONUtil.toJsonStr(sysUserProcessConfigAddParam));
        this.saveOrUpdate(sysUserProcessConfig);
    }



    @Override
    public SysUserProcessConfig detail() {
       String id = (String) StpUtil.getLoginId();
       QueryWrapper<SysUserProcessConfig> queryWrapper = new QueryWrapper<>();
       queryWrapper.lambda().eq(SysUserProcessConfig::getCreateUser, id);
        SysUserProcessConfig sysUserProcessConfig =   this.getOne(queryWrapper);
        if(ObjectUtil.isEmpty(sysUserProcessConfig)){
                return  generateUserProcessConfig();
        }
        sysUserProcessConfig.setConfig((List<UserProcessConfig>) JSONUtil.parseObj(sysUserProcessConfig.getConfigJson()).get("config"));


        return sysUserProcessConfig;









    }


    SysUserProcessConfig generateUserProcessConfig() {

        ArrayList< UserProcessConfig>  list= new ArrayList<>();
        processApi.getProcessCategory().forEach(v->{
           UserProcessConfig processConfig = new UserProcessConfig();
            processConfig.setProcessName(v);
            list.add(processConfig);
        });
        SysUserProcessConfig config = new SysUserProcessConfig();
        config.setConfig(list);
        return  config;

    }



    @Override
    public SysUserProcessConfig queryEntity(String id) {
        SysUserProcessConfig sysUserProcessConfig = this.getById(id);
        if(ObjectUtil.isEmpty(sysUserProcessConfig)) {
            throw new CommonException("用户流程自定义配置表不存在，id值为：{}", id);
        }
        return sysUserProcessConfig;
    }
}
