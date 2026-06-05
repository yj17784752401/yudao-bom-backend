package cn.iocoder.yudao.module.bom.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName("bom_maintenance_standard")
@Data
public class BomMaintenanceStandardDO {
    @TableId
    private Long id;
    private Long bomId;
    private String standardName;
    private String cycleType;
    private Integer cycleValue;
    private String executorRole;
    private String standardType;
}