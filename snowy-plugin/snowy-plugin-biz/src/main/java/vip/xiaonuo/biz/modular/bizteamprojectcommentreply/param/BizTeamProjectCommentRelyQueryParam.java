package vip.xiaonuo.biz.modular.bizteamprojectcommentreply.param;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class BizTeamProjectCommentRelyQueryParam {
        List<String> targetIds;

        /** 排序字段 */
        @Schema(description = "排序字段，字段驼峰名称，如：userName")
        private String sortField;

        /** 排序方式 */
        @Schema(description = "排序方式，升序：ASCEND；降序：DESCEND")
        private String sortOrder;



}
