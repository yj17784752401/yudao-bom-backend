package cn.iocoder.yudao.module.bom.controller;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.bom.dal.dataobject.BomMainDO;
import cn.iocoder.yudao.module.bom.dal.dataobject.DeviceDO;
import cn.iocoder.yudao.module.bom.dal.mysql.DeviceMapper;
import cn.iocoder.yudao.module.bom.dto.BomRecommendRespDTO;
import cn.iocoder.yudao.module.bom.dto.BomVersionCreateReqDTO;
import cn.iocoder.yudao.module.bom.dto.BomVersionListRespDTO;
import cn.iocoder.yudao.module.bom.service.BomVersionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

@Tag(name = "管理后台 - BOM版本")
@RestController
@RequestMapping("/admin-api/api/v1/bom")
@Validated
public class BomVersionController {

    @Resource
    private BomVersionService bomVersionService;

    @Resource
    private DeviceMapper deviceMapper;

    @PostMapping("/versions")
    @Operation(summary = "创建设备BOM版本")
    public CommonResult<BomMainDO> createVersion(@Valid @RequestBody BomVersionCreateReqDTO req) {
        BomMainDO bom = bomVersionService.createBomVersion(req);
        return CommonResult.success(bom);
    }

    @GetMapping("/{deviceId}/recommend")
    @Operation(summary = "获取设备BOM可换备件及保养标准")
    public CommonResult<BomRecommendRespDTO> getRecommend(
            @PathVariable Long deviceId,
            @RequestParam(required = false) String version) {
        BomRecommendRespDTO resp = bomVersionService.getRecommend(deviceId, version);
        return CommonResult.success(resp);
    }

    @GetMapping("/versions")
    @Operation(summary = "获取设备BOM版本列表（不传deviceId则查询全部）")
    public CommonResult<List<BomVersionListRespDTO>> getVersions(
            @RequestParam(required = false) Long deviceId) {
        List<BomVersionListRespDTO> list = bomVersionService.getVersionsByDeviceId(deviceId);
        return CommonResult.success(list);
    }

    // 新增：获取设备列表
    @GetMapping("/devices")
    @Operation(summary = "获取所有设备列表")
    public CommonResult<List<DeviceDO>> listDevices() {
        List<DeviceDO> devices = deviceMapper.selectList(null);
        return CommonResult.success(devices);
    }
}