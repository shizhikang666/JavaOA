package vip.xiaonuo.biz.modular.bizfilerelation.service;

import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.bizfilerelation.entity.BizFile;
import vip.xiaonuo.biz.modular.bizfilerelation.entity.BizFileRelation;

import java.util.List;

public interface BizFileService  extends IService<BizFile> {

    BizFile queryEntry(String id);

    List<BizFile> queryEntryList(List<String> id);
}
