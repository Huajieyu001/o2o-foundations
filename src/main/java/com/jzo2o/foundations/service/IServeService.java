package com.jzo2o.foundations.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.foundations.model.domain.Serve;
import com.jzo2o.foundations.model.dto.request.ServePageQueryReqDTO;
import com.jzo2o.foundations.model.dto.request.ServeUpsertReqDTO;
import com.jzo2o.foundations.model.dto.response.ServeResDTO;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author huajieyu
 * @Date 2026/3/2 17:51
 * @Version 1.0
 * @Description TODO
 */
public interface IServeService extends IService<Serve> {

    /**
     * 分页查询服务列表
     *
     * @param servePageQueryReqDTO 查询条件
     * @return 分页结果
     */
    PageResult<ServeResDTO> page(ServePageQueryReqDTO servePageQueryReqDTO);

    /**
     * 批量新增
     *
     * @param serveUpsertReqDTOList 批量新增数据
     */
    void batchAdd(List<ServeUpsertReqDTO> serveUpsertReqDTOList);

    /**
     * 根据id修改价格
     *
     * @param id    服务id
     * @param price 价格
     */
    Serve update(Long id, BigDecimal price);

    /**
     * 上架
     *
     * @param id         服务id
     */
    Serve onSale(Long id);

    /**
     * 删除区域服务
     *
     * @param id         服务id
     */
    int delete(Long id);

    /**
     * 下架
     *
     * @param id         服务id
     */
    Serve offSale(Long id);

    /**
     * 上热门
     *
     * @param id         服务id
     */
    Serve onHot(Long id);

    /**
     * 下热门
     *
     * @param id         服务id
     */
    Serve offHot(Long id);
}
