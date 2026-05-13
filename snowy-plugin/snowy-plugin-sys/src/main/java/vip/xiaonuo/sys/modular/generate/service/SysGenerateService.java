package vip.xiaonuo.sys.modular.generate.service;

import vip.xiaonuo.sys.modular.generate.param.SysGenerateDataParams;

public interface SysGenerateService {

     /**
      * 生成默认表级别租户 系统数据
      */
     public  void  generateTenantSysData(SysGenerateDataParams sysGenerateDataParams);
}
