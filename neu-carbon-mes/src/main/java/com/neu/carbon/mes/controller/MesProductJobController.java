package com.neu.carbon.mes.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.mes.domain.MesProductJob;
import com.neu.carbon.mes.domain.MesProductJobMaterial;
import com.neu.carbon.mes.domain.MesProductSchedule;
import com.neu.carbon.mes.service.IMesProductJobService;
import com.neu.carbon.mes.service.IMesProductScheduleService;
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
 * 生产作业Controller
 * 
 * @author neuedu
 * @date 2026-12-04
 */
@Api(tags = {"生产作业"})
@RestController
@RequestMapping("/mesProduct/productJob")
public class MesProductJobController extends BaseController
{
    @Autowired
    private IMesProductJobService mesProductJobService;
    //注入物料service
    @Autowired
    private IWmsMaterialInfoService wmsMaterialInfoService;
    //注入生产计划service
    @Autowired
    private IMesProductPlanService mesProductPlanService;
    //注入计划排产service
    @Autowired
    private IMesProductScheduleService  mesProductScheduleService;

    /**
     * 查询生产作业列表
     */
    @GetMapping("/list")
    @ApiOperation("查询生产作业列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = MesProductJob.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(MesProductJob mesProductJob)
    {
        startPage();
        List<MesProductJob> list = mesProductJobService.selectMesProductJobList(mesProductJob);
        for (MesProductJob job : list) {
            MesProductPlan plan = mesProductPlanService.selectMesProductPlanById(job.getPlanId());
            if (plan != null) {
                job.setProductPlan(plan.getSerialNo());
            }
            MesProductSchedule schedule = mesProductScheduleService.selectMesProductScheduleById(job.getScheduleId());
            if (schedule != null) {
                job.setPlanScheduler((schedule.getSerialNo()));
            }
            WmsMaterialInfo info = wmsMaterialInfoService.selectWmsMaterialInfoById(job.getProductId());
            if (info != null) {
                job.setProductName(info.getName());
                job.setProductModel(info.getModel());
                job.setProductSpecification(info.getSpecification());
                job.setProductUnit(info.getUnit());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出生产作业列表
     */
    @ApiOperation("导出生产作业列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productJob:export')")
    @Log(title = "生产作业", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(MesProductJob mesProductJob)
    {
        List<MesProductJob> list = mesProductJobService.selectMesProductJobList(mesProductJob);
        ExcelUtil<MesProductJob> util = new ExcelUtil<MesProductJob>(MesProductJob.class);
        return util.exportExcel(list, "productJob");
    }

    /**
     * 获取生产作业详细信息
     */
    @ApiOperation("获取生产作业详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = MesProductJob.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        MesProductJob job = mesProductJobService.selectMesProductJobById(id);
        List<MesProductJobMaterial> list1 = job.getMesProductJobMaterialList();
        for (MesProductJobMaterial material : list1) {
            WmsMaterialInfo info = wmsMaterialInfoService.selectWmsMaterialInfoById(material.getMaterialId());
            if (info != null) {
                material.setMaterialName(info.getName());
                material.setMaterialModel(info.getModel());
                material.setMaterialSpecification(info.getSpecification());
                material.setMaterialUnit(info.getUnit());
            }
        }

        return AjaxResult.success(job);
    }

    /**
     * 新增生产作业
     */
    @ApiOperation("新增生产作业")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productJob:add')")
    @Log(title = "生产作业", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesProductJob mesProductJob)
    {
        return toAjax(mesProductJobService.insertMesProductJob(mesProductJob));
    }

    /**
     * 修改生产作业
     */
    @ApiOperation("修改生产作业")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productJob:edit')")
    @Log(title = "生产作业", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesProductJob mesProductJob)
    {
        return toAjax(mesProductJobService.updateMesProductJob(mesProductJob));
    }

    /**
     * 删除生产作业
     */
    @ApiOperation("删除生产作业")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productJob:remove')")
    @Log(title = "生产作业", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesProductJobService.deleteMesProductJobByIds(ids));
    }
}
