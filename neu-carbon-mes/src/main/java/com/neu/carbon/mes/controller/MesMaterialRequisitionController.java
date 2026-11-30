package com.neu.carbon.mes.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.mes.domain.MesMaterialRequisition;
import com.neu.carbon.mes.domain.MesMaterialRequisitionDetail;
import com.neu.carbon.mes.domain.MesProductSchedule;
import com.neu.carbon.mes.service.IMesMaterialRequisitionService;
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
 * 领料单Controller
 * 
 * @author neuedu
 * @date 2026-11-25
 */
@Api(tags = {"领料单"})
@RestController
@RequestMapping("/mesProduct/requisitionApply")
public class MesMaterialRequisitionController extends BaseController
{
    @Autowired
    private IMesMaterialRequisitionService mesMaterialRequisitionService;
    @Autowired
    private IMesProductScheduleService mesProductScheduleService;
    @Autowired
    private IWmsMaterialInfoService wmsMaterialInfoService;
    @Autowired
    private IMesProductPlanService mesProductPlanService;

    /**
     * 查询领料单列表
     */
    @GetMapping("/list")
    @ApiOperation("查询领料单列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = MesMaterialRequisition.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(MesMaterialRequisition mesMaterialRequisition)
    {
        startPage();
        List<MesMaterialRequisition> list = mesMaterialRequisitionService.selectMesMaterialRequisitionList(mesMaterialRequisition);
        for (MesMaterialRequisition m:list){
            //填写名称、型号、规格、单位
            WmsMaterialInfo material = wmsMaterialInfoService.selectWmsMaterialInfoById(m.getProductId());

            if (material!=null){
                m.setProductName(material.getName());
                m.setProductModel(material.getModel());
                m.setProductSpecification(material.getSpecification());
                m.setProductUnit(material.getUnit());
            }
            //填写计划排产
            MesProductSchedule schedule = mesProductScheduleService.selectMesProductScheduleById(m.getScheduleId());
            if (schedule!=null){
                m.setProductSchedule(schedule.getSerialNo());
            }
            MesProductPlan plan = mesProductPlanService.selectMesProductPlanById(m.getPlanId());
            if (plan!=null){
                m.setProductPlan(plan.getSerialNo());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出领料单列表
     */
    @ApiOperation("导出领料单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:requisitionApply:export')")
    @Log(title = "领料单", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(MesMaterialRequisition mesMaterialRequisition)
    {
        List<MesMaterialRequisition> list = mesMaterialRequisitionService.selectMesMaterialRequisitionList(mesMaterialRequisition);
        ExcelUtil<MesMaterialRequisition> util = new ExcelUtil<MesMaterialRequisition>(MesMaterialRequisition.class);
        return util.exportExcel(list, "requisitionApply");
    }

    /**
     * 获取领料单详细信息
     */
    @ApiOperation("获取领料单详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = MesMaterialRequisition.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        MesMaterialRequisition requisition = mesMaterialRequisitionService.selectMesMaterialRequisitionById(id);
        WmsMaterialInfo material = wmsMaterialInfoService.selectWmsMaterialInfoById(requisition.getProductId());

        if (material!=null){
            requisition.setProductName(material.getName());
            requisition.setProductModel(material.getModel());
            requisition.setProductSpecification(material.getSpecification());
            requisition.setProductUnit(material.getUnit());
        }
        //填写计划排产
        MesProductSchedule schedule = mesProductScheduleService.selectMesProductScheduleById(requisition.getScheduleId());
        if (schedule!=null){
            requisition.setProductSchedule(schedule.getSerialNo());
            requisition.setProductNum(schedule.getRequireQuantity());
            requisition.setProductDate(schedule.getProductDate());
        }
        //从主表对象取出明细集合
        List<MesMaterialRequisitionDetail> detailLists = requisition.getMesMaterialRequisitionDetailList();
        if (detailLists!=null){
            detailLists.forEach(detail->{
                WmsMaterialInfo detailMaterial = wmsMaterialInfoService.selectWmsMaterialInfoById(detail.getMaterialId());
                if (detailMaterial!=null){
                    detail.setMaterialName(detailMaterial.getName());
                    detail.setMaterialModel(detailMaterial.getModel());
                    detail.setMaterialSpecification(detailMaterial.getSpecification());
                    detail.setMaterialUnit(detailMaterial.getUnit());
                }
            });
        }

        return AjaxResult.success(requisition);
    }

    /**
     * 新增领料单
     */
    @ApiOperation("新增领料单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:requisitionApply:add')")
    @Log(title = "领料单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesMaterialRequisition mesMaterialRequisition)
    {


        return toAjax(mesMaterialRequisitionService.insertMesMaterialRequisition(mesMaterialRequisition));
    }

    /**
     * 修改领料单
     */
    @ApiOperation("修改领料单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:requisitionApply:edit')")
    @Log(title = "领料单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesMaterialRequisition mesMaterialRequisition)
    {
        return toAjax(mesMaterialRequisitionService.updateMesMaterialRequisition(mesMaterialRequisition));
    }

    /**
     * 删除领料单
     */
    @ApiOperation("删除领料单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:requisitionApply:remove')")
    @Log(title = "领料单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesMaterialRequisitionService.deleteMesMaterialRequisitionByIds(ids));
    }
}
