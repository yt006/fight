package com.neu.carbon.wms.service;

import java.util.List;
import com.neu.carbon.wms.domain.WmsWarehouseCheck;

/**
 * 盘点单Service接口
 * 
 * @author neuedu
 * @date 2026-12-13
 */
public interface IWmsWarehouseCheckService 
{
    /**
     * 查询盘点单
     * 
     * @param id 盘点单ID
     * @return 盘点单
     */
    public WmsWarehouseCheck selectWmsWarehouseCheckById(Long id);

    /**
     * 查询盘点单列表
     * 
     * @param wmsWarehouseCheck 盘点单
     * @return 盘点单集合
     */
    public List<WmsWarehouseCheck> selectWmsWarehouseCheckList(WmsWarehouseCheck wmsWarehouseCheck);

    /**
     * 新增盘点单
     * 
     * @param wmsWarehouseCheck 盘点单
     * @return 结果
     */
    public int insertWmsWarehouseCheck(WmsWarehouseCheck wmsWarehouseCheck);

    /**
     * 修改盘点单
     * 
     * @param wmsWarehouseCheck 盘点单
     * @return 结果
     */
    public int updateWmsWarehouseCheck(WmsWarehouseCheck wmsWarehouseCheck);

    /**
     * 批量删除盘点单
     * 
     * @param ids 需要删除的盘点单ID
     * @return 结果
     */
    public int deleteWmsWarehouseCheckByIds(Long[] ids);

    /**
     * 删除盘点单信息
     * 
     * @param id 盘点单ID
     * @return 结果
     */
    public int deleteWmsWarehouseCheckById(Long id);
}
