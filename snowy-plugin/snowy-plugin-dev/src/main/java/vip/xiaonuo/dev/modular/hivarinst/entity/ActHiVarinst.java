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
package vip.xiaonuo.dev.modular.hivarinst.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 历史数据变量实体
 *
 * @author 李治磊
 * @date  2024/11/11 11:40
 **/
@Getter
@Setter
@TableName("act_hi_varinst")
public class ActHiVarinst {

    /** ID_ */
    @TableId("ID_")

    private String id;




    /** NAME_ */
    @Schema(description = "NAME_")
    @TableField("NAME_")
    private String name;

    /** VAR_TYPE_ */
    @Schema(description = "VAR_TYPE_")
    @TableField("VAR_TYPE_")
    private String varType;



    /** BYTEARRAY_ID_ */
    @Schema(description = "BYTEARRAY_ID_")
    @TableField("BYTEARRAY_ID_")
    private String bytearrayId;

    /** TEXT_ */
    @Schema(description = "TEXT_")
    @TableField("TEXT_")
    private String text;

    /** TEXT2_ */
    @Schema(description = "TEXT2_")
    @TableField("TEXT2_")
    private String text2;


}
