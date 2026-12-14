package com.neu.carbon.wms.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neu.carbon.wms.mapper.WmsWarehouseCheckMapper;
import com.neu.carbon.wms.domain.WmsWarehouseCheck;
import com.neu.carbon.wms.service.IWmsWarehouseCheckService;

/**
 * 盘点单Service业务层处理
 * 
 * @author neuedu
 * @date 2026-12-13
 */
@Service
public class WmsWarehouseCheckServiceImpl implements IWmsWarehouseCheckService 
{
    @Autowired
    private WmsWarehouseCheckMapper wmsWarehouseCheckMapper;

    /**
     * 查询盘点单
     * 
     * @param id 盘点单ID
     * @return 盘点单
     */
    @Override
    public WmsWarehouseCheck selectWmsWarehouseCheckById(Long id)
    {
        return wmsWarehouseCheckMapper.selectWmsWarehouseCheckById(id);
    }

    /**
     * 查询盘点单列表
     * 
     * @param wmsWarehouseCheck 盘点单
     * @return 盘点单
     */
    @Override
    public List<WmsWarehouseCheck> selectWmsWarehouseCheckList(WmsWarehouseCheck wmsWarehouseCheck)
    {
        return wmsWarehouseCheckMapper.selectWmsWarehouseCheckList(wmsWarehouseCheck);
    }

    /**
     * 新增盘点单
     * 
     * @param wmsWarehouseCheck 盘点单
     * @return 结果
     */
    @Override
    public int insertWmsWarehouseCheck(WmsWarehouseCheck wmsWarehouseCheck)
    {
        return wmsWarehouseCheckMapper.insertWmsWarehouseCheck(wmsWarehouseCheck);
    }

    /**
     * 修改盘点单
     * 
     * @param wmsWarehouseCheck 盘点单
     * @return 结果
     */
    @Override
    public int updateWmsWarehouseCheck(WmsWarehouseCheck wmsWarehouseCheck)
    {
        return wmsWarehouseCheckMapper.updateWmsWarehouseCheck(wmsWarehouseCheck);
    }

    /**
     * 批量删除盘点单
     * 
     * @param ids 需要删除的盘点单ID
     * @return 结果
     */
    @Override
    public int deleteWmsWarehouseCheckByIds(Long[] ids)
    {
        return wmsWarehouseCheckMapper.deleteWmsWarehouseCheckByIds(ids);
    }

    /**
     * 删除盘点单信息
     * 
     * @param id 盘点单ID
     * @return 结果
     */
    @Override
    public int deleteWmsWarehouseCheckById(Long id)
    {
        return wmsWarehouseCheckMapper.deleteWmsWarehouseCheckById(id);
    }
}
