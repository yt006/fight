package com.neu.carbon.wms.service;

import java.util.List;
import com.neu.carbon.wms.domain.WmsWarehouse;

/**
 * 仓库信息Service接口
 * 
 * @author neuedu
 * @date 2026-12-09
 */
public interface IWmsWarehouseService 
{
    /**
     * 查询仓库信息
     * 
     * @param id 仓库信息ID
     * @return 仓库信息
     */
    public WmsWarehouse selectWmsWarehouseById(Long id);

    /**
     * 查询仓库信息列表
     * 
     * @param wmsWarehouse 仓库信息
     * @return 仓库信息集合
     */
    public List<WmsWarehouse> selectWmsWarehouseList(WmsWarehouse wmsWarehouse);

    /**
     * 新增仓库信息
     * 
     * @param wmsWarehouse 仓库信息
     * @return 结果
     */
    public int insertWmsWarehouse(WmsWarehouse wmsWarehouse);

    /**
     * 修改仓库信息
     * 
     * @param wmsWarehouse 仓库信息
     * @return 结果
     */
    public int updateWmsWarehouse(WmsWarehouse wmsWarehouse);

    /**
     * 批量删除仓库信息
     * 
     * @param ids 需要删除的仓库信息ID
     * @return 结果
     */
    public int deleteWmsWarehouseByIds(Long[] ids);

    /**
     * 删除仓库信息信息
     * 
     * @param id 仓库信息ID
     * @return 结果
     */
    public int deleteWmsWarehouseById(Long id);
}
