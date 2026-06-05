package cn.iocoder.yudao.module.bom.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName("bom_substitute_part")
@Data
public class BomSubstitutePartDO {
    @TableId
    private Long id;
    private Long bomId;
    private Long sparePartId;
    private Integer priority;
    private String substituteType;
}