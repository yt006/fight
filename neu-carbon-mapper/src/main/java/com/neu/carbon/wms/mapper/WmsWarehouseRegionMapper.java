package com.neu.carbon.wms.mapper;

import java.util.List;
import com.neu.carbon.wms.domain.WmsWarehouseRegion;

/**
 * 库区信息Mapper接口
 * 
 * @author neuedu
 * @date 2026-12-10
 */
public interface WmsWarehouseRegionMapper 
{
    /**
     * 查询库区信息
     * 
     * @param id 库区信息ID
     * @return 库区信息
     */
    public WmsWarehouseRegion selectWmsWarehouseRegionById(Long id);

    /**
     * 查询库区信息列表
     * 
     * @param wmsWarehouseRegion 库区信息
     * @return 库区信息集合
     */
    public List<WmsWarehouseRegion> selectWmsWarehouseRegionList(WmsWarehouseRegion wmsWarehouseRegion);

    /**
     * 新增库区信息
     * 
     * @param wmsWarehouseRegion 库区信息
     * @return 结果
     */
    public int insertWmsWarehouseRegion(WmsWarehouseRegion wmsWarehouseRegion);

    /**
     * 修改库区信息
     * 
     * @param wmsWarehouseRegion 库区信息
     * @return 结果
     */
    public int updateWmsWarehouseRegion(WmsWarehouseRegion wmsWarehouseRegion);

    /**
     * 删除库区信息
     * 
     * @param id 库区信息ID
     * @return 结果
     */
    public int deleteWmsWarehouseRegionById(Long id);

    /**
     * 批量删除库区信息
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteWmsWarehouseRegionByIds(Long[] ids);
}
