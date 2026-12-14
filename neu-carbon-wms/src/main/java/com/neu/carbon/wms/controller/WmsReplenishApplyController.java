package com.neu.carbon.wms.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.wms.domain.WmsMaterialInfo;
import com.neu.carbon.wms.domain.WmsReplenishApply;
import com.neu.carbon.wms.domain.WmsReplenishApplyDetail;
import com.neu.carbon.wms.service.IWmsMaterialInfoService;
import com.neu.carbon.wms.service.IWmsReplenishApplyService;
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
 * 补货申请Controller
 * 
 * @author neuedu
 * @date 2026-12-10
 */
@Api(tags = {"补货申请"})
@RestController
@RequestMapping({"/wmsApply/replenishApply","wmsApply/replenishApplyAudit"})
public class WmsReplenishApplyController extends BaseController
{
    @Autowired
    private IWmsReplenishApplyService wmsReplenishApplyService;
    @Autowired
    private ISysUserService sysUserService;
    @Autowired
    private IWmsMaterialInfoService  wmsMaterialInfoService;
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
        for (WmsReplenishApply a : list) {
            if (a.getApplyUser()!=null&&!a.getApplyUser().isEmpty()){
                SysUser user = sysUserService.selectUserById(Long.parseLong(a.getApplyUser()));
                if (user!=null){
                    a.setApplyUserName(user.getNickName());
                }
            }
            if (a.getAuditUser()!=null&&!a.getAuditUser().isEmpty()){
                SysUser user1 = sysUserService.selectUserById(Long.parseLong(a.getAuditUser()));
                if (user1!=null){
                    a.setAuditUserName(user1.getNickName());
                }
            }
        }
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
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApply:export')")
    @Log(title = "补货申请", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsReplenishApply wmsReplenishApply)
    {
        List<WmsReplenishApply> list = wmsReplenishApplyService.selectWmsReplenishApplyList(wmsReplenishApply);
        ExcelUtil<WmsReplenishApply> util = new ExcelUtil<WmsReplenishApply>(WmsReplenishApply.class);
        return util.exportExcel(list, "replenishApply");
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
        WmsReplenishApply apply = wmsReplenishApplyService.selectWmsReplenishApplyById(id);
        List<WmsReplenishApplyDetail> list = apply.getWmsReplenishApplyDetailList();
        for (WmsReplenishApplyDetail detail : list) {
            WmsMaterialInfo info = wmsMaterialInfoService.selectWmsMaterialInfoById(detail.getMaterialId());
            if (info!=null){
                detail.setMaterialName(info.getName());
            }
        }
        return AjaxResult.success(apply);
    }

    /**
     * 新增补货申请
     */
    @ApiOperation("新增补货申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApply:add')")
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
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApply:edit')")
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
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApply:remove')")
    @Log(title = "补货申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wmsReplenishApplyService.deleteWmsReplenishApplyByIds(ids));
    }
}
