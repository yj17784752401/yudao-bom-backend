package cn.iocoder.yudao.module.bom.dal.mysql;

// BomMainMapper.java

import cn.iocoder.yudao.module.bom.dal.dataobject.BomMainDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * @author yj
 */
@Mapper
public interface BomMainMapper extends BaseMapper<BomMainDO> {
    /** 查询某设备下最大版本号字符串 */
    @Select("SELECT MAX(version) FROM bom_main WHERE device_id = #{deviceId}")
    String selectMaxVersionByDeviceId(@Param("deviceId") Long deviceId);

    /** 根据设备ID和版本号查询 */
    @Select("SELECT * FROM bom_main WHERE device_id = #{deviceId} AND version = #{version}")
    BomMainDO selectByDeviceIdAndVersion(@Param("deviceId") Long deviceId, @Param("version") String version);

    /** 查询设备当前“已发布”版本 */
    @Select("SELECT * FROM bom_main WHERE device_id = #{deviceId} AND status = '已发布' LIMIT 1")
    BomMainDO selectPublishedByDeviceId(@Param("deviceId") Long deviceId);
}
