package com.neu.carbon.scm.controller;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.neu.common.annotation.Log;
import com.neu.common.core.controller.BaseController;
import com.neu.common.core.domain.AjaxResult;
import com.neu.common.enums.BusinessType;
import com.neu.carbon.scm.domain.WmsReplenishApply;
import com.neu.carbon.scm.service.IWmsReplenishApplyService;
import com.neu.common.utils.poi.ExcelUtil;
import com.neu.common.core.page.TableDataInfo;

/**
 * 补货申请Controller
 * 
 * @author neuedu
 * @date 2026-12-01
 */
@Api(tags = {"补货申请"})
@RestController
@RequestMapping("/wmsApply/replenishApplyAudit")
public class WmsReplenishApplyController extends BaseController
{
    @Autowired
    private IWmsReplenishApplyService wmsReplenishApplyService;

    /**
     * 查询补货申请列表
     */
    @GetMapping("/list")
    @ApiOperation("查询补货申请列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsReplenishApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsReplenishApply wmsReplenishApply)
    {
        startPage();
        List<WmsReplenishApply> list = wmsReplenishApplyService.selectWmsReplenishApplyList(wmsReplenishApply);
        return getDataTable(list);
    }

    /**
     * 导出补货申请列表
     */
    @ApiOperation("导出补货申请列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApplyAudit:export')")
    @Log(title = "补货申请", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsReplenishApply wmsReplenishApply)
    {
        List<WmsReplenishApply> list = wmsReplenishApplyService.selectWmsReplenishApplyList(wmsReplenishApply);
        ExcelUtil<WmsReplenishApply> util = new ExcelUtil<WmsReplenishApply>(WmsReplenishApply.class);
        return util.exportExcel(list, "replenishApplyAudit");
    }

    /**
     * 获取补货申请详细信息
     */
    @ApiOperation("获取补货申请详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsReplenishApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(wmsReplenishApplyService.selectWmsReplenishApplyById(id));
    }

    /**
     * 新增补货申请
     */
    @ApiOperation("新增补货申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApplyAudit:add')")
    @Log(title = "补货申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsReplenishApply wmsReplenishApply)
    {
        return toAjax(wmsReplenishApplyService.insertWmsReplenishApply(wmsReplenishApply));
    }

    /**
     * 修改补货申请
     */
    @ApiOperation("修改补货申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApplyAudit:edit')")
    @Log(title = "补货申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsReplenishApply wmsReplenishApply)
    {
        return toAjax(wmsReplenishApplyService.updateWmsReplenishApply(wmsReplenishApply));
    }

    /**
     * 删除补货申请
     */
    @ApiOperation("删除补货申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApplyAudit:remove')")
    @Log(title = "补货申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wmsReplenishApplyService.deleteWmsReplenishApplyByIds(ids));
    }
}
