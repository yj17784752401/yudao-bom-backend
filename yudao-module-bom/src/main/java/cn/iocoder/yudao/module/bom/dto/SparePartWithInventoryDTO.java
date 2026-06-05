package cn.iocoder.yudao.module.bom.dto;

import lombok.Data;

@Data
public class SparePartWithInventoryDTO {
    private Long id;                // bom_substitute_part.id 忽略
    private Long sparePartId;
    private String sparePartName;
    private Integer priority;
    private Integer currentInventory;
    private String substituteType;
}