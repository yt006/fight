package com.neu.carbon.mes.service;

import java.util.List;
import com.neu.carbon.mes.domain.MesMaterialCheck;

/**
 * 来料检验Service接口
 * 
 * @author neuedu
 * @date 2026-11-27
 */
public interface IMesMaterialCheckService 
{
    /**
     * 查询来料检验
     * 
     * @param id 来料检验ID
     * @return 来料检验
     */
    public MesMaterialCheck selectMesMaterialCheckById(Long id);

    /**
     * 查询来料检验列表
     * 
     * @param mesMaterialCheck 来料检验
     * @return 来料检验集合
     */
    public List<MesMaterialCheck> selectMesMaterialCheckList(MesMaterialCheck mesMaterialCheck);

    /**
     * 新增来料检验
     * 
     * @param mesMaterialCheck 来料检验
     * @return 结果
     */
    public int insertMesMaterialCheck(MesMaterialCheck mesMaterialCheck);

    /**
     * 修改来料检验
     * 
     * @param mesMaterialCheck 来料检验
     * @return 结果
     */
    public int updateMesMaterialCheck(MesMaterialCheck mesMaterialCheck);

    /**
     * 批量删除来料检验
     * 
     * @param ids 需要删除的来料检验ID
     * @return 结果
     */
    public int deleteMesMaterialCheckByIds(Long[] ids);

    /**
     * 删除来料检验信息
     * 
     * @param id 来料检验ID
     * @return 结果
     */
    public int deleteMesMaterialCheckById(Long id);
}
