package cn.iocoder.yudao.module.bom.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BomVersionListRespDTO {
    private Long id;
    private Long deviceId;
    private String deviceName;   // 新增：设备名称
    private String version;
    private String status;
    private String bomCategory;
    private String baseInfo;
    private LocalDateTime createdAt;
    private LocalDateTime publishedAt;
}