package com.neu.carbon.wms.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neu.carbon.wms.mapper.WmsWarehouseRegionMapper;
import com.neu.carbon.wms.domain.WmsWarehouseRegion;
import com.neu.carbon.wms.service.IWmsWarehouseRegionService;

/**
 * 库区信息Service业务层处理
 * 
 * @author neuedu
 * @date 2026-12-10
 */
@Service
public class WmsWarehouseRegionServiceImpl implements IWmsWarehouseRegionService 
{
    @Autowired
    private WmsWarehouseRegionMapper wmsWarehouseRegionMapper;

    /**
     * 查询库区信息
     * 
     * @param id 库区信息ID
     * @return 库区信息
     */
    @Override
    public WmsWarehouseRegion selectWmsWarehouseRegionById(Long id)
    {
        return wmsWarehouseRegionMapper.selectWmsWarehouseRegionById(id);
    }

    /**
     * 查询库区信息列表
     * 
     * @param wmsWarehouseRegion 库区信息
     * @return 库区信息
     */
    @Override
    public List<WmsWarehouseRegion> selectWmsWarehouseRegionList(WmsWarehouseRegion wmsWarehouseRegion)
    {
        return wmsWarehouseRegionMapper.selectWmsWarehouseRegionList(wmsWarehouseRegion);
    }

    /**
     * 新增库区信息
     * 
     * @param wmsWarehouseRegion 库区信息
     * @return 结果
     */
    @Override
    public int insertWmsWarehouseRegion(WmsWarehouseRegion wmsWarehouseRegion)
    {
        return wmsWarehouseRegionMapper.insertWmsWarehouseRegion(wmsWarehouseRegion);
    }

    /**
     * 修改库区信息
     * 
     * @param wmsWarehouseRegion 库区信息
     * @return 结果
     */
    @Override
    public int updateWmsWarehouseRegion(WmsWarehouseRegion wmsWarehouseRegion)
    {
        return wmsWarehouseRegionMapper.updateWmsWarehouseRegion(wmsWarehouseRegion);
    }

    /**
     * 批量删除库区信息
     * 
     * @param ids 需要删除的库区信息ID
     * @return 结果
     */
    @Override
    public int deleteWmsWarehouseRegionByIds(Long[] ids)
    {
        return wmsWarehouseRegionMapper.deleteWmsWarehouseRegionByIds(ids);
    }

    /**
     * 删除库区信息信息
     * 
     * @param id 库区信息ID
     * @return 结果
     */
    @Override
    public int deleteWmsWarehouseRegionById(Long id)
    {
        return wmsWarehouseRegionMapper.deleteWmsWarehouseRegionById(id);
    }
}
