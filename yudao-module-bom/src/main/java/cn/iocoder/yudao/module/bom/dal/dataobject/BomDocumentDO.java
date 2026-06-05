package cn.iocoder.yudao.module.bom.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName("bom_document")
@Data
public class BomDocumentDO {
    @TableId
    private Long id;
    private Long bomId;
    private Long documentId;
    private String docType;
}