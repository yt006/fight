package com.neu.carbon.mes.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.neu.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.neu.carbon.mes.domain.MesProductJobMaterial;
import com.neu.carbon.mes.mapper.MesProductJobMapper;
import com.neu.carbon.mes.domain.MesProductJob;
import com.neu.carbon.mes.service.IMesProductJobService;

/**
 * 生产作业Service业务层处理
 * 
 * @author neuedu
 * @date 2026-12-04
 */
@Service
public class MesProductJobServiceImpl implements IMesProductJobService 
{
    @Autowired
    private MesProductJobMapper mesProductJobMapper;

    /**
     * 查询生产作业
     * 
     * @param id 生产作业ID
     * @return 生产作业
     */
    @Override
    public MesProductJob selectMesProductJobById(Long id)
    {
        return mesProductJobMapper.selectMesProductJobById(id);
    }

    /**
     * 查询生产作业列表
     * 
     * @param mesProductJob 生产作业
     * @return 生产作业
     */
    @Override
    public List<MesProductJob> selectMesProductJobList(MesProductJob mesProductJob)
    {
        return mesProductJobMapper.selectMesProductJobList(mesProductJob);
    }

    /**
     * 新增生产作业
     * 
     * @param mesProductJob 生产作业
     * @return 结果
     */
    @Transactional
    @Override
    public int insertMesProductJob(MesProductJob mesProductJob)
    {
        int rows = mesProductJobMapper.insertMesProductJob(mesProductJob);
        insertMesProductJobMaterial(mesProductJob);
        return rows;
    }

    /**
     * 修改生产作业
     * 
     * @param mesProductJob 生产作业
     * @return 结果
     */
    @Transactional
    @Override
    public int updateMesProductJob(MesProductJob mesProductJob)
    {
        mesProductJobMapper.deleteMesProductJobMaterialByJobId(mesProductJob.getId());
        insertMesProductJobMaterial(mesProductJob);
        return mesProductJobMapper.updateMesProductJob(mesProductJob);
    }

    /**
     * 批量删除生产作业
     * 
     * @param ids 需要删除的生产作业ID
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteMesProductJobByIds(Long[] ids)
    {
        mesProductJobMapper.deleteMesProductJobMaterialByJobIds(ids);
        return mesProductJobMapper.deleteMesProductJobByIds(ids);
    }

    /**
     * 删除生产作业信息
     * 
     * @param id 生产作业ID
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteMesProductJobById(Long id)
    {
        mesProductJobMapper.deleteMesProductJobMaterialByJobId(id);
        return mesProductJobMapper.deleteMesProductJobById(id);
    }

    /**
     * 新增生产作业物料信息
     * 
     * @param mesProductJob 生产作业对象
     */
    public void insertMesProductJobMaterial(MesProductJob mesProductJob)
    {
        List<MesProductJobMaterial> mesProductJobMaterialList = mesProductJob.getMesProductJobMaterialList();
        Long id = mesProductJob.getId();
        if (StringUtils.isNotNull(mesProductJobMaterialList))
        {
            List<MesProductJobMaterial> list = new ArrayList<MesProductJobMaterial>();
            for (MesProductJobMaterial mesProductJobMaterial : mesProductJobMaterialList)
            {
                mesProductJobMaterial.setJobId(id);
                list.add(mesProductJobMaterial);
            }
            if (list.size() > 0)
            {
                mesProductJobMapper.batchMesProductJobMaterial(list);
            }
        }
    }
}
