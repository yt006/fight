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
import com.neu.carbon.scm.domain.ScmPurchasePlan;
import com.neu.carbon.scm.service.IScmPurchasePlanService;
import com.neu.common.utils.poi.ExcelUtil;
import com.neu.common.core.page.TableDataInfo;

/**
 * 采购计划Controller
 * 
 * @author neuedu
 * @date 2026-12-01
 */
@Api(tags = {"采购计划"})
@RestController
@RequestMapping("/purchase/planAudit")
public class ScmPurchasePlanController extends BaseController
{
    @Autowired
    private IScmPurchasePlanService scmPurchasePlanService;

    /**
     * 查询采购计划列表
     */
    @GetMapping("/list")
    @ApiOperation("查询采购计划列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = ScmPurchasePlan.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(ScmPurchasePlan scmPurchasePlan)
    {
        startPage();
        List<ScmPurchasePlan> list = scmPurchasePlanService.selectScmPurchasePlanList(scmPurchasePlan);
        return getDataTable(list);
    }

    /**
     * 导出采购计划列表
     */
    @ApiOperation("导出采购计划列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('purchase:planAudit:export')")
    @Log(title = "采购计划", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(ScmPurchasePlan scmPurchasePlan)
    {
        List<ScmPurchasePlan> list = scmPurchasePlanService.selectScmPurchasePlanList(scmPurchasePlan);
        ExcelUtil<ScmPurchasePlan> util = new ExcelUtil<ScmPurchasePlan>(ScmPurchasePlan.class);
        return util.exportExcel(list, "planAudit");
    }

    /**
     * 获取采购计划详细信息
     */
    @ApiOperation("获取采购计划详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = ScmPurchasePlan.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(scmPurchasePlanService.selectScmPurchasePlanById(id));
    }

    /**
     * 新增采购计划
     */
    @ApiOperation("新增采购计划")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:planAudit:add')")
    @Log(title = "采购计划", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ScmPurchasePlan scmPurchasePlan)
    {
        return toAjax(scmPurchasePlanService.insertScmPurchasePlan(scmPurchasePlan));
    }

    /**
     * 修改采购计划
     */
    @ApiOperation("修改采购计划")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:planAudit:edit')")
    @Log(title = "采购计划", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ScmPurchasePlan scmPurchasePlan)
    {
        return toAjax(scmPurchasePlanService.updateScmPurchasePlan(scmPurchasePlan));
    }

    /**
     * 删除采购计划
     */
    @ApiOperation("删除采购计划")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:planAudit:remove')")
    @Log(title = "采购计划", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(scmPurchasePlanService.deleteScmPurchasePlanByIds(ids));
    }
}
