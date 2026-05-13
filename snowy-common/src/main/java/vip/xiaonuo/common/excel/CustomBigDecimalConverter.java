package vip.xiaonuo.common.excel;



import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.converters.ReadConverterContext;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;

import java.math.BigDecimal;

public class CustomBigDecimalConverter implements Converter<BigDecimal> {


    @Override
    public BigDecimal convertToJavaData(ReadConverterContext<?> context) {


        if(!ObjectUtil.isEmpty(context.getReadCellData().getNumberValue())){
            return  new BigDecimal((context.getReadCellData().getNumberValue()+""));
        }

        if(!ObjectUtil.isEmpty(context.getReadCellData().getStringValue())){
            return  new BigDecimal((context.getReadCellData().getStringValue()));
        }


        return   BigDecimal.ONE;
    }
}
