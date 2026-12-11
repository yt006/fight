package com.neu.carbon.wms.service.impl;

import com.neu.carbon.wms.domain.WmsReplenishApply;
import com.neu.carbon.wms.domain.WmsReplenishApplyDetail;
import com.neu.carbon.wms.mapper.WmsReplenishApplyMapper;
import com.neu.carbon.wms.service.IWmsReplenishApplyService;
import com.neu.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 补货申请Service业务层处理
 * 
 * @author neuedu
 * @date 2026-12-10
 */
@Service
public class WmsReplenishApplyServiceImpl implements IWmsReplenishApplyService 
{
    @Autowired
    private WmsReplenishApplyMapper wmsReplenishApplyMapper;
    /**
     * 查询补货申请
     * 
     * @param id 补货申请ID
     * @return 补货申请
     */
    @Override
    public WmsReplenishApply selectWmsReplenishApplyById(Long id)
    {
        return wmsReplenishApplyMapper.selectWmsReplenishApplyById(id);
    }

    /**
     * 查询补货申请列表
     * 
     * @param wmsReplenishApply 补货申请
     * @return 补货申请
     */
    @Override
    public List<WmsReplenishApply> selectWmsReplenishApplyList(WmsReplenishApply wmsReplenishApply)
    {
        return wmsReplenishApplyMapper.selectWmsReplenishApplyList(wmsReplenishApply);
    }

    /**
     * 新增补货申请
     * 
     * @param wmsReplenishApply 补货申请
     * @return 结果
     */
    @Transactional
    @Override
    public int insertWmsReplenishApply(WmsReplenishApply wmsReplenishApply)
    {
        int rows = wmsReplenishApplyMapper.insertWmsReplenishApply(wmsReplenishApply);
        insertWmsReplenishApplyDetail(wmsReplenishApply);
        return rows;
    }

    /**
     * 修改补货申请
     * 
     * @param wmsReplenishApply 补货申请
     * @return 结果
     */
    @Transactional
    @Override
    public int updateWmsReplenishApply(WmsReplenishApply wmsReplenishApply)
    {
        wmsReplenishApplyMapper.deleteWmsReplenishApplyDetailByApplyId(wmsReplenishApply.getId());
        insertWmsReplenishApplyDetail(wmsReplenishApply);
        return wmsReplenishApplyMapper.updateWmsReplenishApply(wmsReplenishApply);
    }

    /**
     * 批量删除补货申请
     * 
     * @param ids 需要删除的补货申请ID
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWmsReplenishApplyByIds(Long[] ids)
    {
        wmsReplenishApplyMapper.deleteWmsReplenishApplyDetailByApplyIds(ids);
        return wmsReplenishApplyMapper.deleteWmsReplenishApplyByIds(ids);
    }

    /**
     * 删除补货申请信息
     * 
     * @param id 补货申请ID
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWmsReplenishApplyById(Long id)
    {
        wmsReplenishApplyMapper.deleteWmsReplenishApplyDetailByApplyId(id);
        return wmsReplenishApplyMapper.deleteWmsReplenishApplyById(id);
    }

    /**
     * 新增补货申请明细信息
     * 
     * @param wmsReplenishApply 补货申请对象
     */
    public void insertWmsReplenishApplyDetail(WmsReplenishApply wmsReplenishApply)
    {
        List<WmsReplenishApplyDetail> wmsReplenishApplyDetailList = wmsReplenishApply.getWmsReplenishApplyDetailList();
        Long id = wmsReplenishApply.getId();
        if (StringUtils.isNotNull(wmsReplenishApplyDetailList))
        {
            List<WmsReplenishApplyDetail> list = new ArrayList<WmsReplenishApplyDetail>();
            for (WmsReplenishApplyDetail wmsReplenishApplyDetail : wmsReplenishApplyDetailList)
            {
                wmsReplenishApplyDetail.setApplyId(id);
                list.add(wmsReplenishApplyDetail);
            }
            if (list.size() > 0)
            {
                wmsReplenishApplyMapper.batchWmsReplenishApplyDetail(list);
            }
        }
    }
}
