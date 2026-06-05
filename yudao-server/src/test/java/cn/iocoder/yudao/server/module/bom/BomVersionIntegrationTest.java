package cn.iocoder.yudao.server.module.bom;

import cn.iocoder.yudao.module.bom.dal.dataobject.BomMainDO;
import cn.iocoder.yudao.module.bom.dto.BomRecommendRespDTO;
import cn.iocoder.yudao.module.bom.dto.BomVersionCreateReqDTO;
import cn.iocoder.yudao.module.bom.service.BomVersionService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@Transactional  // 每个测试自动回滚
@Slf4j
public class BomVersionIntegrationTest {


}