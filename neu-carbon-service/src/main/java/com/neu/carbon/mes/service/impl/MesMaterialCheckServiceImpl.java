package com.neu.carbon.mes.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neu.carbon.mes.mapper.MesMaterialCheckMapper;
import com.neu.carbon.mes.domain.MesMaterialCheck;
import com.neu.carbon.mes.service.IMesMaterialCheckService;

/**
 * 来料检验Service业务层处理
 * 
 * @author neuedu
 * @date 2026-11-27
 */
@Service
public class MesMaterialCheckServiceImpl implements IMesMaterialCheckService 
{
    @Autowired
    private MesMaterialCheckMapper mesMaterialCheckMapper;

    /**
     * 查询来料检验
     * 
     * @param id 来料检验ID
     * @return 来料检验
     */
    @Override
    public MesMaterialCheck selectMesMaterialCheckById(Long id)
    {
        return mesMaterialCheckMapper.selectMesMaterialCheckById(id);
    }

    /**
     * 查询来料检验列表
     * 
     * @param mesMaterialCheck 来料检验
     * @return 来料检验
     */
    @Override
    public List<MesMaterialCheck> selectMesMaterialCheckList(MesMaterialCheck mesMaterialCheck)
    {
        return mesMaterialCheckMapper.selectMesMaterialCheckList(mesMaterialCheck);
    }

    /**
     * 新增来料检验
     * 
     * @param mesMaterialCheck 来料检验
     * @return 结果
     */
    @Override
    public int insertMesMaterialCheck(MesMaterialCheck mesMaterialCheck)
    {
        return mesMaterialCheckMapper.insertMesMaterialCheck(mesMaterialCheck);
    }

    /**
     * 修改来料检验
     * 
     * @param mesMaterialCheck 来料检验
     * @return 结果
     */
    @Override
    public int updateMesMaterialCheck(MesMaterialCheck mesMaterialCheck)
    {
        return mesMaterialCheckMapper.updateMesMaterialCheck(mesMaterialCheck);
    }

    /**
     * 批量删除来料检验
     * 
     * @param ids 需要删除的来料检验ID
     * @return 结果
     */
    @Override
    public int deleteMesMaterialCheckByIds(Long[] ids)
    {
        return mesMaterialCheckMapper.deleteMesMaterialCheckByIds(ids);
    }

    /**
     * 删除来料检验信息
     * 
     * @param id 来料检验ID
     * @return 结果
     */
    @Override
    public int deleteMesMaterialCheckById(Long id)
    {
        return mesMaterialCheckMapper.deleteMesMaterialCheckById(id);
    }
}
