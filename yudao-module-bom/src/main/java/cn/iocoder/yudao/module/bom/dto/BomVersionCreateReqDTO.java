package cn.iocoder.yudao.module.bom.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class BomVersionCreateReqDTO {
    @NotNull(message = "设备ID不能为空")
    private Long deviceId;
    private Boolean publish = false;
    private String bomCategory;
    private String baseInfo;  // JSON字符串
    private List<TechParamDTO> technicalParams; // 单个技术参数
    private List<SubstitutePartDTO> substituteParts;
    private List<MaintenanceStandardDTO> maintenanceStandards;
    private List<Long> documentIds;

    @Data
    public static class TechParamDTO {
        private String key;
        private String value;
        private String unit;
    }

    @Data
    public static class SubstitutePartDTO {
        @NotNull
        private Long sparePartId;
        private Integer priority;
        private String substituteType;
    }

    @Data
    public static class MaintenanceStandardDTO {
        private String standardName;
        private String cycleType;
        private Integer cycleValue;
        private String executorRole;
        private String standardType;
    }
}