package com.neu.carbon.mes.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.mes.domain.MesCheckStandard;
import com.neu.carbon.mes.domain.MesMaterialCheck;
import com.neu.carbon.mes.domain.MesMaterialRequisition;
import com.neu.carbon.mes.service.IMesCheckStandardService;
import com.neu.carbon.mes.service.IMesMaterialCheckService;
import com.neu.carbon.mes.service.IMesMaterialRequisitionService;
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
 * 来料检验Controller
 * 
 * @author neuedu
 * @date 2026-11-27
 */
@Api(tags = {"来料检验"})
@RestController
@RequestMapping("/mesCheck/materialCheck")
public class MesMaterialCheckController extends BaseController
{
    @Autowired
    private IMesMaterialCheckService mesMaterialCheckService;
    //注入物料service
    @Autowired
    private IWmsMaterialInfoService wmsMaterialInfoService;
    //注入领料service
    @Autowired
    private IMesMaterialRequisitionService mesMaterialRequisitionService;
    //注入质检service
    @Autowired
    private IMesCheckStandardService mesCheckStandardService;
    /**
     * 查询来料检验列表
     */
    @GetMapping("/list")
    @ApiOperation("查询来料检验列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = MesMaterialCheck.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(MesMaterialCheck mesMaterialCheck)
    {
        startPage();
        List<MesMaterialCheck> list = mesMaterialCheckService.selectMesMaterialCheckList(mesMaterialCheck);
        for (MesMaterialCheck m : list) {
            //填写物料名称、型号、规格、单位
            WmsMaterialInfo material = wmsMaterialInfoService.selectWmsMaterialInfoById(m.getMaterialId());
            if (material!=null) {
                m.setMaterialName(material.getName());
                m.setProductModel(material.getModel());
                m.setProductUnit(material.getUnit());
                m.setProductSpecification(material.getSpecification());
            }
            //填写领料单号
            MesMaterialRequisition requisition = mesMaterialRequisitionService.selectMesMaterialRequisitionById(m.getMaterialRequisitionId());
            if (requisition!=null) {
                m.setRequisitionId(requisition.getSerialNo());
            }
            //填写检验项
            MesCheckStandard mesCheckStandard = mesCheckStandardService.selectMesCheckStandardById(m.getCheckStandardId());
            if (mesCheckStandard!=null) {
                m.setCheckProject(mesCheckStandard.getCheckItemName());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出来料检验列表
     */
    @ApiOperation("导出来料检验列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('mesCheck:materialCheck:export')")
    @Log(title = "来料检验", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(MesMaterialCheck mesMaterialCheck)
    {
        List<MesMaterialCheck> list = mesMaterialCheckService.selectMesMaterialCheckList(mesMaterialCheck);
        ExcelUtil<MesMaterialCheck> util = new ExcelUtil<MesMaterialCheck>(MesMaterialCheck.class);
        return util.exportExcel(list, "materialCheck");
    }

    /**
     * 获取来料检验详细信息
     */
    @ApiOperation("获取来料检验详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = MesMaterialCheck.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        MesMaterialCheck check = mesMaterialCheckService.selectMesMaterialCheckById(id);
        WmsMaterialInfo wmsMaterialInfo = wmsMaterialInfoService.selectWmsMaterialInfoById(id);
        if (wmsMaterialInfo!=null) {
            check.setMaterialName(wmsMaterialInfo.getName());
        }
        MesMaterialRequisition requisition = mesMaterialRequisitionService.selectMesMaterialRequisitionById(check.getMaterialRequisitionId());
        if (requisition!=null) {
            check.setRequisitionNum(requisition.getId());
        }
        return AjaxResult.success(check);
    }

    /**
     * 新增来料检验
     */
    @ApiOperation("新增来料检验")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesCheck:materialCheck:add')")
    @Log(title = "来料检验", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesMaterialCheck mesMaterialCheck)
    {
        return toAjax(mesMaterialCheckService.insertMesMaterialCheck(mesMaterialCheck));
    }

    /**
     * 修改来料检验
     */
    @ApiOperation("修改来料检验")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesCheck:materialCheck:edit')")
    @Log(title = "来料检验", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesMaterialCheck mesMaterialCheck)
    {
        return toAjax(mesMaterialCheckService.updateMesMaterialCheck(mesMaterialCheck));
    }

    /**
     * 删除来料检验
     */
    @ApiOperation("删除来料检验")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesCheck:materialCheck:remove')")
    @Log(title = "来料检验", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesMaterialCheckService.deleteMesMaterialCheckByIds(ids));
    }
}
