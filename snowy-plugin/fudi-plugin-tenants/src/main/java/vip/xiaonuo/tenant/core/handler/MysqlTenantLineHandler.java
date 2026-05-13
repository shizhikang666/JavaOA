package vip.xiaonuo.tenant.core.handler;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.StringValue;
import org.springframework.stereotype.Component;
import vip.xiaonuo.auth.core.util.StpClientUtil;
import vip.xiaonuo.tenant.core.holder.TenantContextHolder;


import java.util.Arrays;

@Component
public class MysqlTenantLineHandler implements TenantLineHandler {

    /**
     * 忽略多租户表明
     */
    private  static  final  String[]  NOT_TENANT = {
            "DEV_JOB",//定时任务表不区分租户
            "DEV_CONFIG",//配置表不区分租户
            "SYS_RELATION",//系统关系表以唯一键值区分不需要租户 用户，菜单
            //"DEV_DICT",//字典表不区分多组胡
           // "DEV_MESSAGE",//忽略站内信模块
            "DEV_RELATION",//唯一关系表忽略多租户模块？
            "GEN_BASIC",
            "GEN_CONFIG",
            "MOBILE_RESOURCE",//手机资源不管
            "SYS_RESOURCE", //系统
            "TENANTS",//租户表忽略多租户
    };


    @Override
    public String getTenantIdColumn() {
        return TenantLineHandler.super.getTenantIdColumn();
    }

    @Override
    public Expression getTenantId() {
        return new StringValue(TenantContextHolder.getCurrentTenant());
    }

    // 这是 default 方法,默认返回 false 表示所有表都需要拼多租户条件
    @Override
    public boolean ignoreTable(String tableName) {
        return Arrays.asList(NOT_TENANT).contains(tableName);
    }


}

