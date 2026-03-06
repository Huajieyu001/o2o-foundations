package com.jzo2o.foundations.service;

import com.jzo2o.foundations.model.dto.response.ServeSimpleResDTO;

import java.util.List;

/**
 * @Author huajieyu
 * @Date 2026/3/5 23:32
 * @Version 1.0
 * @Description TODO
 */
public interface ServeAggregationService {
    List<ServeSimpleResDTO> findServeList(String cityCode, Long serveTypeId, String keyword);
}
