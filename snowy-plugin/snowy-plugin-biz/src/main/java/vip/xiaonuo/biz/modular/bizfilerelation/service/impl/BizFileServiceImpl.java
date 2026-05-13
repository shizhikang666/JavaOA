package vip.xiaonuo.biz.modular.bizfilerelation.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import vip.xiaonuo.biz.modular.bizfilerelation.entity.BizFile;
import vip.xiaonuo.biz.modular.bizfilerelation.entity.BizFileRelation;
import vip.xiaonuo.biz.modular.bizfilerelation.mapper.BizFileMapper;
import vip.xiaonuo.biz.modular.bizfilerelation.mapper.BizFileRelationMapper;
import vip.xiaonuo.biz.modular.bizfilerelation.service.BizFileService;
import vip.xiaonuo.common.exception.CommonException;

import java.util.List;

@Service
public class BizFileServiceImpl extends ServiceImpl<BizFileMapper, BizFile> implements BizFileService {
    @Override
    public BizFile queryEntry(String id) {
      BizFile file =  this.getById(id);
      if(ObjectUtil.isEmpty(file)){
          throw  new CommonException("文件不存在！");
      }
      return  file;
    }

    @Override
    public List<BizFile> queryEntryList(List<String> ids) {
        QueryWrapper<BizFile> queryWrapper = new QueryWrapper<>();

        return  this.list(queryWrapper.lambda().in(BizFile::getId,ids));
    }
}
