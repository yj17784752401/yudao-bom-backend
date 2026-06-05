package cn.iocoder.yudao.module.bom.service;

import cn.iocoder.yudao.module.bom.dal.dataobject.BomMainDO;
import cn.iocoder.yudao.module.bom.dto.BomRecommendRespDTO;
import cn.iocoder.yudao.module.bom.dto.BomVersionCreateReqDTO;
import cn.iocoder.yudao.module.bom.dto.BomVersionListRespDTO;

import java.util.List;

public interface BomVersionService {
    /**
     * 创建设备BOM版本
     * @param req 请求参数
     * @return 创建的BOM简要信息
     */
    BomMainDO createBomVersion(BomVersionCreateReqDTO req);

    /**
     * 获取设备BOM推荐信息（可换备件 + 保养标准）
     * @param deviceId 设备ID
     * @param version  版本号（可选）
     * @return 推荐信息
     */
    BomRecommendRespDTO getRecommend(Long deviceId, String version);

    /***
     *获取bom列表
     * @param deviceId
     * @return
     */
    List<BomVersionListRespDTO> getVersionsByDeviceId(Long deviceId); // 保持参数不变，但允许null
}