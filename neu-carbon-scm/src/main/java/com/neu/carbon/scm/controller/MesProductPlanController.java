package com.neu.carbon.scm.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.mes.domain.MesProject;
import com.neu.carbon.mes.service.IMesProjectService;
import com.neu.carbon.scm.domain.MesProductPlan;
import com.neu.carbon.scm.service.IMesProductPlanService;
import com.neu.common.annotation.Log;
import com.neu.common.core.controller.BaseController;
import com.neu.common.core.domain.AjaxResult;
import com.neu.common.core.domain.entity.SysUser;
import com.neu.common.core.page.TableDataInfo;
import com.neu.common.enums.BusinessType;
import com.neu.common.utils.poi.ExcelUtil;
import com.neu.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 生产计划Controller
 * 
 * @author neuedu
 * @date 2026-12-03
 */
@Api(tags = {"生产计划"})
@RestController
@RequestMapping("/mesPlan/productPlan")
public class MesProductPlanController extends BaseController
{
    @Autowired
    private IMesProductPlanService mesProductPlanService;
    @Autowired
    private IMesProjectService mesProjectService;
    @Autowired
    private ISysUserService sysUserService;
    /**
     * 查询生产计划列表
     */
    @GetMapping("/list")
    @ApiOperation("查询生产计划列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = MesProductPlan.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(MesProductPlan mesProductPlan)
    {
        startPage();
        List<MesProductPlan> list = mesProductPlanService.selectMesProductPlanList(mesProductPlan);
        for (MesProductPlan p : list) {
            SysUser user = sysUserService.selectUserById(Long.parseLong(p.getApplyUser()));
            if (user != null) {
                p.setApplyUserName(user.getNickName());
            }
            if (p.getAuditUser()!=null&&!p.getAuditUser().isEmpty()){
                SysUser user1 = sysUserService.selectUserById(Long.parseLong(p.getAuditUser()));
                if (user1!=null) {
                    p.setAuditUserName(user1.getNickName());
                }
            }
            MesProject project = mesProjectService.selectMesProjectById(p.getProjectId());
            if (project != null) {
                p.setProjectName(project.getName());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出生产计划列表
     */
    @ApiOperation("导出生产计划列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productPlan:export')")
    @Log(title = "生产计划", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(MesProductPlan mesProductPlan)
    {
        List<MesProductPlan> list = mesProductPlanService.selectMesProductPlanList(mesProductPlan);
        ExcelUtil<MesProductPlan> util = new ExcelUtil<MesProductPlan>(MesProductPlan.class);
        return util.exportExcel(list, "productPlan");
    }

    /**
     * 获取生产计划详细信息
     */
    @ApiOperation("获取生产计划详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = MesProductPlan.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        MesProductPlan plan = mesProductPlanService.selectMesProductPlanById(id);
        SysUser user = sysUserService.selectUserById(Long.parseLong(plan.getApplyUser()));
        if (user != null) {
            plan.setApplyUserName(user.getNickName());
        }
        if (plan.getAuditUser()!=null&&!plan.getAuditUser().isEmpty()){
            SysUser user1 = sysUserService.selectUserById(Long.parseLong(plan.getAuditUser()));
            if (user1!=null) {
                plan.setAuditUserName(user1.getNickName());
            }
        }
        return AjaxResult.success(plan);
    }

    /**
     * 新增生产计划
     */
    @ApiOperation("新增生产计划")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productPlan:add')")
    @Log(title = "生产计划", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesProductPlan mesProductPlan)
    {
        return toAjax(mesProductPlanService.insertMesProductPlan(mesProductPlan));
    }

    /**
     * 修改生产计划
     */
    @ApiOperation("修改生产计划")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productPlan:edit')")
    @Log(title = "生产计划", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesProductPlan mesProductPlan)
    {
        return toAjax(mesProductPlanService.updateMesProductPlan(mesProductPlan));
    }

    /**
     * 删除生产计划
     */
    @ApiOperation("删除生产计划")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productPlan:remove')")
    @Log(title = "生产计划", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesProductPlanService.deleteMesProductPlanByIds(ids));
    }
}
