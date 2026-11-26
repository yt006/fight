package com.neu.carbon.mes.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.mes.domain.MesProductFinish;
import com.neu.carbon.mes.domain.MesProductJob;
import com.neu.carbon.mes.service.IMesProductFinishService;
import com.neu.carbon.mes.service.IMesProductJobService;
import com.neu.carbon.scm.domain.MesProductPlan;
import com.neu.carbon.scm.service.IMesProductPlanService;
import com.neu.carbon.wms.domain.WmsMaterialInfo;
import com.neu.carbon.wms.service.IWmsMaterialInfoService;
import com.neu.common.annotation.Log;
import com.neu.common.core.controller.BaseController;
import com.neu.common.core.domain.AjaxResult;
import com.neu.common.core.page.TableDataInfo;
import com.neu.common.enums.BusinessType;
import com.neu.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 生产完工单Controller
 * 
 * @author neuedu
 * @date 2026-11-26
 */
@Api(tags = {"生产完工单"})
@RestController
@RequestMapping("/mesProduct/productFinish")
public class MesProductFinishController extends BaseController
{
    @Autowired
    private IMesProductFinishService mesProductFinishService;
    @Autowired
    private IWmsMaterialInfoService wmsMaterialInfoService;
    @Autowired
    private IMesProductJobService mesProductJobService;
    @Autowired
    private IMesProductPlanService mesProductPlanService;
    /**
     * 查询生产完工单列表
     */
    @GetMapping("/list")
    @ApiOperation("查询生产完工单列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = MesProductFinish.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(MesProductFinish mesProductFinish)
    {
        startPage();
        List<MesProductFinish> list = mesProductFinishService.selectMesProductFinishList(mesProductFinish);
        for (MesProductFinish m : list) {
            WmsMaterialInfo material = wmsMaterialInfoService.selectWmsMaterialInfoById(m.getMaterialId());
            if (material!=null) {
                m.setProductName(material.getName());
                m.setProductModel(material.getModel());
                m.setProductSpecification(material.getSpecification());
                m.setProductUnit(material.getUnit());
            }
            MesProductJob job = mesProductJobService.selectMesProductJobById(m.getJobId());
            if (job!=null) {
                m.setJobName(job.getName());
            }
            MesProductPlan plan = mesProductPlanService.selectMesProductPlanById(m.getPlanId());
            if (plan!=null) {
                m.setPlanSerialNo(plan.getSerialNo());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出生产完工单列表
     */
    @ApiOperation("导出生产完工单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productFinish:export')")
    @Log(title = "生产完工单", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(MesProductFinish mesProductFinish)
    {
        List<MesProductFinish> list = mesProductFinishService.selectMesProductFinishList(mesProductFinish);
        ExcelUtil<MesProductFinish> util = new ExcelUtil<MesProductFinish>(MesProductFinish.class);
        return util.exportExcel(list, "productFinish");
    }

    /**
     * 获取生产完工单详细信息
     */
    @ApiOperation("获取生产完工单详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = MesProductFinish.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        MesProductFinish finish = mesProductFinishService.selectMesProductFinishById(id);
        WmsMaterialInfo material = wmsMaterialInfoService.selectWmsMaterialInfoById(finish.getMaterialId());
        if (material!=null) {
            finish.setProductName(material.getName());
            finish.setProductModel(material.getModel());
            finish.setProductSpecification(material.getSpecification());
            finish.setProductUnit(material.getUnit());
        }
        MesProductJob job = mesProductJobService.selectMesProductJobById(finish.getJobId());
        if (job!=null) {
            finish.setJobName(job.getName());
        }
        MesProductPlan plan = mesProductPlanService.selectMesProductPlanById(finish.getPlanId());
        if (plan!=null) {
            finish.setPlanSerialNo(plan.getSerialNo());
        }
        return AjaxResult.success(finish);
    }

    /**
     * 新增生产完工单
     */
    @ApiOperation("新增生产完工单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productFinish:add')")
    @Log(title = "生产完工单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesProductFinish mesProductFinish)
    {
        return toAjax(mesProductFinishService.insertMesProductFinish(mesProductFinish));
    }

    /**
     * 修改生产完工单
     */
    @ApiOperation("修改生产完工单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productFinish:edit')")
    @Log(title = "生产完工单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesProductFinish mesProductFinish)
    {
        return toAjax(mesProductFinishService.updateMesProductFinish(mesProductFinish));
    }

    /**
     * 删除生产完工单
     */
    @ApiOperation("删除生产完工单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productFinish:remove')")
    @Log(title = "生产完工单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesProductFinishService.deleteMesProductFinishByIds(ids));
    }
}
