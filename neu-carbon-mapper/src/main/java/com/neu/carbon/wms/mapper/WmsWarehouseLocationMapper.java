package com.neu.carbon.wms.mapper;

import java.util.List;
import com.neu.carbon.wms.domain.WmsWarehouseLocation;

/**
 * 库位信息Mapper接口
 * 
 * @author neuedu
 * @date 2026-12-10
 */
public interface WmsWarehouseLocationMapper 
{
    /**
     * 查询库位信息
     * 
     * @param id 库位信息ID
     * @return 库位信息
     */
    public WmsWarehouseLocation selectWmsWarehouseLocationById(Long id);

    /**
     * 查询库位信息列表
     * 
     * @param wmsWarehouseLocation 库位信息
     * @return 库位信息集合
     */
    public List<WmsWarehouseLocation> selectWmsWarehouseLocationList(WmsWarehouseLocation wmsWarehouseLocation);

    /**
     * 新增库位信息
     * 
     * @param wmsWarehouseLocation 库位信息
     * @return 结果
     */
    public int insertWmsWarehouseLocation(WmsWarehouseLocation wmsWarehouseLocation);

    /**
     * 修改库位信息
     * 
     * @param wmsWarehouseLocation 库位信息
     * @return 结果
     */
    public int updateWmsWarehouseLocation(WmsWarehouseLocation wmsWarehouseLocation);

    /**
     * 删除库位信息
     * 
     * @param id 库位信息ID
     * @return 结果
     */
    public int deleteWmsWarehouseLocationById(Long id);

    /**
     * 批量删除库位信息
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteWmsWarehouseLocationByIds(Long[] ids);
}
