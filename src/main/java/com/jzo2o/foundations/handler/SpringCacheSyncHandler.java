package com.jzo2o.foundations.handler;

import com.jzo2o.api.foundations.dto.response.RegionSimpleResDTO;
import com.jzo2o.foundations.constants.RedisConstants;
import com.jzo2o.foundations.service.HomeService;
import com.jzo2o.foundations.service.IRegionService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author huajieyu
 * @Date 2026/3/5 12:55
 * @Version 1.0
 * @Description TODO
 */
@Component
@Slf4j
public class SpringCacheSyncHandler {

    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private IRegionService regionService;

    @Resource
    private HomeService homeService;

    @XxlJob("activeRegionCacheSync")
    public void activeRegionsCacheSync(){
        log.info(">>>>>>>>>>>activeRegionsCacheSync start");
        redisTemplate.delete(RedisConstants.CacheName.JZ_CACHE + "ACTIVE_REGIONS");

        List<RegionSimpleResDTO> regionSimpleResDTOS = regionService.queryActiveRegionListCache();

        regionSimpleResDTOS.forEach(regionSimpleResDTO -> {
            Long regionId = regionSimpleResDTO.getId();

            String key1 = RedisConstants.CacheName.SERVE_ICON + "::" + regionId;
            redisTemplate.delete(key1);
            homeService.queryServeIconCategoryByRegionIdCache(regionId);

            String key2 = RedisConstants.CacheName.SERVE_TYPE + "::" + regionId;
            redisTemplate.delete(key2);
            homeService.queryAllServeIconCategoryByRegionIdCache(regionId);

            String key3 = RedisConstants.CacheName.HOT_SERVE + "::" + regionId;
            redisTemplate.delete(key3);
            homeService.queryHotServeListCache(regionId);
        });
        log.info(">>>>>>>>>>>activeRegionsCacheSync end");
    }
}
