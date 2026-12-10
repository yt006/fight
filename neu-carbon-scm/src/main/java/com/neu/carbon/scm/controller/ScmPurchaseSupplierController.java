package com.neu.carbon.scm.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmPurchaseSupplier;
import com.neu.carbon.scm.service.IScmPurchaseSupplierService;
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
 * 供应商Controller
 * 
 * @author neuedu
 * @date 2026-12-02
 */
@Api(tags = {"供应商"})
@RestController
@RequestMapping({"/purchase/supplierAudit","/purchase/supplier"})
public class ScmPurchaseSupplierController extends BaseController
{
    @Autowired
    private IScmPurchaseSupplierService scmPurchaseSupplierService;
    @Autowired
    private ISysUserService sysUserService;
    /**
     * 查询供应商列表
     */
    @GetMapping("/list")
    @ApiOperation("查询供应商列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = ScmPurchaseSupplier.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(ScmPurchaseSupplier scmPurchaseSupplier)
    {
        startPage();
        List<ScmPurchaseSupplier> list = scmPurchaseSupplierService.selectScmPurchaseSupplierList(scmPurchaseSupplier);
        for (ScmPurchaseSupplier supplier : list) {
            if (supplier.getApplyUser() != null&&!supplier.getApplyUser().isEmpty()){
                SysUser user = sysUserService.selectUserById(Long.parseLong(supplier.getApplyUser()));
                if (user != null) {
                    supplier.setApplyUserName(user.getNickName());
                }
            }
            if (supplier.getAuditUser() != null && !supplier.getAuditUser().isEmpty()){
                SysUser user1 = sysUserService.selectUserById(Long.parseLong(supplier.getAuditUser()));
                if (user1 != null) {
                    supplier.setAuditUserName(user1.getNickName());
                }
            } 

        }
        return getDataTable(list);
    }

    /**
     * 导出供应商列表
     */
    @ApiOperation("导出供应商列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('purchase:supplierAudit:export')")
    @Log(title = "供应商", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(ScmPurchaseSupplier scmPurchaseSupplier)
    {
        List<ScmPurchaseSupplier> list = scmPurchaseSupplierService.selectScmPurchaseSupplierList(scmPurchaseSupplier);
        ExcelUtil<ScmPurchaseSupplier> util = new ExcelUtil<ScmPurchaseSupplier>(ScmPurchaseSupplier.class);
        return util.exportExcel(list, "supplierAudit");
    }

    /**
     * 获取供应商详细信息
     */
    @ApiOperation("获取供应商详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = ScmPurchaseSupplier.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        ScmPurchaseSupplier supplier = scmPurchaseSupplierService.selectScmPurchaseSupplierById(id);
        if (supplier != null&&!supplier.getApplyUser().isEmpty()) {
            SysUser user1 = sysUserService.selectUserById(Long.parseLong(supplier.getApplyUser()));
            if (user1 != null) {
                supplier.setApplyUserName(user1.getNickName());
            }
        }
        if (supplier.getAuditUser() != null && !supplier.getAuditUser().isEmpty()) {
            SysUser user1 = sysUserService.selectUserById(Long.parseLong(supplier.getAuditUser()));
            if (user1 != null) {
                supplier.setAuditUserName(user1.getNickName());
            }
        }


        return AjaxResult.success(supplier);
    }

    /**
     * 新增供应商
     */
    @ApiOperation("新增供应商")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:supplierAudit:add')")
    @Log(title = "供应商", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ScmPurchaseSupplier scmPurchaseSupplier)
    {
        return toAjax(scmPurchaseSupplierService.insertScmPurchaseSupplier(scmPurchaseSupplier));
    }

    /**
     * 修改供应商
     */
    @ApiOperation("修改供应商")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:supplierAudit:edit')")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ScmPurchaseSupplier scmPurchaseSupplier)
    {
        return toAjax(scmPurchaseSupplierService.updateScmPurchaseSupplier(scmPurchaseSupplier));
    }

    /**
     * 删除供应商
     */
    @ApiOperation("删除供应商")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:supplierAudit:remove')")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(scmPurchaseSupplierService.deleteScmPurchaseSupplierByIds(ids));
    }
}
