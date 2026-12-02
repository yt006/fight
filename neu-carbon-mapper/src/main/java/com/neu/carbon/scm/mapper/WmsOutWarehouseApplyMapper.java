package com.neu.carbon.scm.mapper;

import java.util.List;
import com.neu.carbon.scm.domain.WmsOutWarehouseApply;

/**
 * 出库申请Mapper接口
 * 
 * @author neuedu
 * @date 2026-12-02
 */
public interface WmsOutWarehouseApplyMapper 
{
    /**
     * 查询出库申请
     * 
     * @param id 出库申请ID
     * @return 出库申请
     */
    public WmsOutWarehouseApply selectWmsOutWarehouseApplyById(Long id);

    /**
     * 查询出库申请列表
     * 
     * @param wmsOutWarehouseApply 出库申请
     * @return 出库申请集合
     */
    public List<WmsOutWarehouseApply> selectWmsOutWarehouseApplyList(WmsOutWarehouseApply wmsOutWarehouseApply);

    /**
     * 新增出库申请
     * 
     * @param wmsOutWarehouseApply 出库申请
     * @return 结果
     */
    public int insertWmsOutWarehouseApply(WmsOutWarehouseApply wmsOutWarehouseApply);

    /**
     * 修改出库申请
     * 
     * @param wmsOutWarehouseApply 出库申请
     * @return 结果
     */
    public int updateWmsOutWarehouseApply(WmsOutWarehouseApply wmsOutWarehouseApply);

    /**
     * 删除出库申请
     * 
     * @param id 出库申请ID
     * @return 结果
     */
    public int deleteWmsOutWarehouseApplyById(Long id);

    /**
     * 批量删除出库申请
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteWmsOutWarehouseApplyByIds(Long[] ids);
}
