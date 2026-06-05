package cn.iocoder.yudao.module.bom.dal.mysql;

import cn.iocoder.yudao.module.bom.dal.dataobject.BomMaintenanceStandardDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface BomMaintenanceStandardMapper extends BaseMapper<BomMaintenanceStandardDO> {
    @Select("SELECT * FROM bom_maintenance_standard WHERE bom_id = #{bomId} ORDER BY cycle_value, cycle_type")
    List<BomMaintenanceStandardDO> selectByBomId(@Param("bomId") Long bomId);
}
