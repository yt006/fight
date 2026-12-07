package com.neu.carbon.mes.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.mes.domain.*;
import com.neu.carbon.mes.service.*;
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
 * 计划排产Controller
 * 
 * @author neuedu
 * @date 2026-11-13
 */
@Api(tags = {"计划排产"})
@RestController
@RequestMapping("/mesPlan/productSchedule")
public class MesProductScheduleController extends BaseController
{
    @Autowired
    private IMesProductScheduleService mesProductScheduleService;
    @Autowired
    private IWmsMaterialInfoService  wmsMaterialInfoService;
    @Autowired
    private IMesProjectService  mesProjectService;
    @Autowired
    private IMesProductBomService mesProductBomService;
    @Autowired
    private IMesFactoryModelService  mesFactoryModelService;
    @Autowired
    private IMesProcessModelService  mesProcessModelService;

    /**
     * 查询计划排产列表
     */
    @GetMapping("/list")
    @ApiOperation("查询计划排产列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = MesProductSchedule.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(MesProductSchedule mesProductSchedule)
    {
        startPage();
        List<MesProductSchedule> list = mesProductScheduleService.selectMesProductScheduleList(mesProductSchedule);
//        for (MesProductSchedule s : list) {
//            WmsMaterialInfo info = wmsMaterialInfoService.selectWmsMaterialInfoById(s.getMaterialId());
//            if (info != null) {
//                s.setProductName(info.getName());
//            }
//            MesProject project = mesProjectService.selectMesProjectById(s.getProjectId());
//            if (project != null) {
//                s.setProjectName(project.getName());
//            }
//            MesProductBom bom = mesProductBomService.selectMesProductBomById(s.getBomId());
//            if (bom != null) {
//                s.setBomName(bom.getName());
//            }
//            MesFactoryModel model = mesFactoryModelService.selectMesFactoryModelById(s.getProductLineId());
//            if (model != null) {
//                s.setProductLineName(model.getProductLineName());
//            }
//            MesProcessModel id = mesProcessModelService.selectMesProcessModelById(s.getProcessId());
//            if (id != null) {
//                s.setProcessName(id.getProcessName());
//            }
//        }
        return getDataTable(list);
    }

    /**
     * 导出计划排产列表
     */
    @ApiOperation("导出计划排产列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productSchedule:export')")
    @Log(title = "计划排产", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(MesProductSchedule mesProductSchedule)
    {
        List<MesProductSchedule> list = mesProductScheduleService.selectMesProductScheduleList(mesProductSchedule);
        ExcelUtil<MesProductSchedule> util = new ExcelUtil<MesProductSchedule>(MesProductSchedule.class);
        return util.exportExcel(list, "productSchedule");
    }

    /**
     * 获取计划排产详细信息
     */
    @ApiOperation("获取计划排产详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = MesProductSchedule.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        MesProductSchedule s= mesProductScheduleService.selectMesProductScheduleById(id);
        WmsMaterialInfo info = wmsMaterialInfoService.selectWmsMaterialInfoById(s.getMaterialId());
        if (info != null) {
            s.setProductName(info.getName());
        }
        MesProject project = mesProjectService.selectMesProjectById(s.getProjectId());
        if (project != null) {
            s.setProjectName(project.getName());
        }
        MesProductBom bom = mesProductBomService.selectMesProductBomById(s.getBomId());
        if (bom != null) {
            s.setBomName(bom.getName());
        }
        MesFactoryModel model = mesFactoryModelService.selectMesFactoryModelById(s.getProductLineId());
        if (model != null) {
            s.setProductLineName(model.getProductLineName());
        }
        MesProcessModel id1 = mesProcessModelService.selectMesProcessModelById(s.getProcessId());
        if (id != null) {
            s.setProcessName(id1.getProcessName());
        }
        return AjaxResult.success(s);
    }

    /**
     * 新增计划排产
     */
    @ApiOperation("新增计划排产")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productSchedule:add')")
    @Log(title = "计划排产", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesProductSchedule mesProductSchedule)
    {
        return toAjax(mesProductScheduleService.insertMesProductSchedule(mesProductSchedule));
    }

    /**
     * 修改计划排产
     */
    @ApiOperation("修改计划排产")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productSchedule:edit')")
    @Log(title = "计划排产", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesProductSchedule mesProductSchedule)
    {
        return toAjax(mesProductScheduleService.updateMesProductSchedule(mesProductSchedule));
    }

    /**
     * 删除计划排产
     */
    @ApiOperation("删除计划排产")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productSchedule:remove')")
    @Log(title = "计划排产", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesProductScheduleService.deleteMesProductScheduleByIds(ids));
    }
}
