package cn.iocoder.yudao.module.bom.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BomRecommendRespDTO {
    private Long deviceId;
    private String deviceName;
    private String version;
    private List<SubstitutePartVO> substituteParts;
    private List<MaintenanceStandardVO> maintenanceStandards;

    @Data
    @Builder
    public static class SubstitutePartVO {
        private Long sparePartId;
        private String sparePartName;
        private Integer priority;
        private Integer currentInventory;
        private String substituteType;
    }

    @Data
    @Builder
    public static class MaintenanceStandardVO {
        private String standardName;
        private String cycleType;
        private Integer cycleValue;
        private String executorRole;
        private String standardType;
    }
}