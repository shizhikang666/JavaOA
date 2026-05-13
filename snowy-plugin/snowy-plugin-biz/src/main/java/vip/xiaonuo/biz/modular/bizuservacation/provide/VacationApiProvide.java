package vip.xiaonuo.biz.modular.bizuservacation.provide;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.api.VacationApi;
import vip.xiaonuo.biz.modular.bizuservacation.service.BizUserVacationService;

@Component
public class VacationApiProvide  implements VacationApi {

    @Resource
    BizUserVacationService vacationService;

    @Override
    public void refreshAnnualLeave(String userId) {
        vacationService.generateAnnualLeave(userId);
    }
}
