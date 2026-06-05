package cn.iocoder.yudao.module.bom.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("bom_main")
@Data
public class BomMainDO {
    @TableId
    private Long id;
    private Long deviceId;
    private String version;
    private String status;  // 草稿/已发布/历史
    private String bomCategory;
    private String baseInfo;        // JSON
    private String techParamsJson;  // JSON
    private LocalDateTime createdAt;
    private LocalDateTime publishedAt;
}