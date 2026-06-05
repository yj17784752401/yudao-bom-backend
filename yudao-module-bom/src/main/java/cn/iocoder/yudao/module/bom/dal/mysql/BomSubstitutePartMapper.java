// BomSubstitutePartMapper.java (联表查询备件库存)
package cn.iocoder.yudao.module.bom.dal.mysql;
import cn.iocoder.yudao.module.bom.dal.dataobject.BomSubstitutePartDO;
import cn.iocoder.yudao.module.bom.dto.SparePartWithInventoryDTO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface BomSubstitutePartMapper extends BaseMapper<BomSubstitutePartDO> {
    /** 根据bomId查询可换备件列表，并关联备件表获取库存与名称，按优先级排序 */
    @Select("SELECT bsp.id, bsp.spare_part_id, sp.name AS spare_part_name, bsp.priority, " +
            "COALESCE(sp.inventory, 0) AS current_inventory, bsp.substitute_type " +
            "FROM bom_substitute_part bsp LEFT JOIN spare_part sp ON bsp.spare_part_id = sp.id " +
            "WHERE bsp.bom_id = #{bomId} ORDER BY bsp.priority ASC")
    List<SparePartWithInventoryDTO> selectSubstitutePartsWithInventory(@Param("bomId") Long bomId);
}