package vip.xiaonuo.biz.modular.bizprocess.provider;

import org.springframework.stereotype.Service;
import vip.xiaonuo.biz.api.ProcessApi;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProcessApiProvider implements ProcessApi {
    @Override
    public List<String> getProcessCategory() {
        return    Arrays.stream(BizProcessCategoryEnums.values()).map(BizProcessCategoryEnums::getValue).collect(Collectors.toList());
    }
}
