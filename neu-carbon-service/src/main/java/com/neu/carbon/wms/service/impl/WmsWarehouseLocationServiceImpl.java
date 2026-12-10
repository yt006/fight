package com.neu.carbon.wms.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neu.carbon.wms.mapper.WmsWarehouseLocationMapper;
import com.neu.carbon.wms.domain.WmsWarehouseLocation;
import com.neu.carbon.wms.service.IWmsWarehouseLocationService;

/**
 * 库位信息Service业务层处理
 * 
 * @author neuedu
 * @date 2026-12-10
 */
@Service
public class WmsWarehouseLocationServiceImpl implements IWmsWarehouseLocationService 
{
    @Autowired
    private WmsWarehouseLocationMapper wmsWarehouseLocationMapper;

    /**
     * 查询库位信息
     * 
     * @param id 库位信息ID
     * @return 库位信息
     */
    @Override
    public WmsWarehouseLocation selectWmsWarehouseLocationById(Long id)
    {
        return wmsWarehouseLocationMapper.selectWmsWarehouseLocationById(id);
    }

    /**
     * 查询库位信息列表
     * 
     * @param wmsWarehouseLocation 库位信息
     * @return 库位信息
     */
    @Override
    public List<WmsWarehouseLocation> selectWmsWarehouseLocationList(WmsWarehouseLocation wmsWarehouseLocation)
    {
        return wmsWarehouseLocationMapper.selectWmsWarehouseLocationList(wmsWarehouseLocation);
    }

    /**
     * 新增库位信息
     * 
     * @param wmsWarehouseLocation 库位信息
     * @return 结果
     */
    @Override
    public int insertWmsWarehouseLocation(WmsWarehouseLocation wmsWarehouseLocation)
    {
        return wmsWarehouseLocationMapper.insertWmsWarehouseLocation(wmsWarehouseLocation);
    }

    /**
     * 修改库位信息
     * 
     * @param wmsWarehouseLocation 库位信息
     * @return 结果
     */
    @Override
    public int updateWmsWarehouseLocation(WmsWarehouseLocation wmsWarehouseLocation)
    {
        return wmsWarehouseLocationMapper.updateWmsWarehouseLocation(wmsWarehouseLocation);
    }

    /**
     * 批量删除库位信息
     * 
     * @param ids 需要删除的库位信息ID
     * @return 结果
     */
    @Override
    public int deleteWmsWarehouseLocationByIds(Long[] ids)
    {
        return wmsWarehouseLocationMapper.deleteWmsWarehouseLocationByIds(ids);
    }

    /**
     * 删除库位信息信息
     * 
     * @param id 库位信息ID
     * @return 结果
     */
    @Override
    public int deleteWmsWarehouseLocationById(Long id)
    {
        return wmsWarehouseLocationMapper.deleteWmsWarehouseLocationById(id);
    }
}
