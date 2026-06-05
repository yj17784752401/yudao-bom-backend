package cn.iocoder.yudao.module.bom.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("device")
@Data
public class DeviceDO {
    @TableId
    private Long id;
    private String code;
    private String name;
    private String status;  // 正常/禁用
    private LocalDateTime createdAt;
}