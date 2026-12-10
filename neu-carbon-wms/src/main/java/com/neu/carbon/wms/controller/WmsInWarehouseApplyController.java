package com.neu.carbon.wms.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmPurchaseArrive;
import com.neu.carbon.scm.service.IScmPurchaseArriveService;
import com.neu.carbon.wms.domain.WmsInWarehouseApply;
import com.neu.carbon.wms.service.IWmsInWarehouseApplyService;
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
 * 入库申请Controller
 * 
 * @author neuedu
 * @date 2026-12-09
 */
@Api(tags = {"入库申请"})
@RestController
@RequestMapping("/wmsApply/inWarahouseApply")
public class WmsInWarehouseApplyController extends BaseController
{
    @Autowired
    private IWmsInWarehouseApplyService wmsInWarehouseApplyService;
    @Autowired
    private ISysUserService sysUserService;
    @Autowired
    private IScmPurchaseArriveService scmPurchaseArriveService;
    /**
     * 查询入库申请列表
     */
    @GetMapping("/list")
    @ApiOperation("查询入库申请列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsInWarehouseApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsInWarehouseApply wmsInWarehouseApply)
    {
        startPage();
        List<WmsInWarehouseApply> list = wmsInWarehouseApplyService.selectWmsInWarehouseApplyList(wmsInWarehouseApply);
        for (WmsInWarehouseApply w : list) {
            if (w.getApplyUser() != null&&!w.getApplyUser().isEmpty()) {
                SysUser user = sysUserService.selectUserById(Long.parseLong(w.getApplyUser()));
                if (user != null) {
                    w.setApplyUserName(user.getNickName());
                }
            }
            if(w.getAuditUser() != null&&!w.getAuditUser().isEmpty()) {
                SysUser user1 = sysUserService.selectUserById(Long.parseLong(w.getAuditUser()));
                if (user1 != null&&!user1.getNickName().isEmpty()) {
                    w.setAuditUserName(user1.getNickName());
                }
            }

            ScmPurchaseArrive arrive = scmPurchaseArriveService.selectScmPurchaseArriveById(w.getSupplierId());
            if (arrive != null) {
                w.setSerialId(arrive.getArriveNo());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出入库申请列表
     */
    @ApiOperation("导出入库申请列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:inWarahouseApply:export')")
    @Log(title = "入库申请", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsInWarehouseApply wmsInWarehouseApply)
    {
        List<WmsInWarehouseApply> list = wmsInWarehouseApplyService.selectWmsInWarehouseApplyList(wmsInWarehouseApply);
        ExcelUtil<WmsInWarehouseApply> util = new ExcelUtil<WmsInWarehouseApply>(WmsInWarehouseApply.class);
        return util.exportExcel(list, "inWarahouseApply");
    }

    /**
     * 获取入库申请详细信息
     */
    @ApiOperation("获取入库申请详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsInWarehouseApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(wmsInWarehouseApplyService.selectWmsInWarehouseApplyById(id));
    }

    /**
     * 新增入库申请
     */
    @ApiOperation("新增入库申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:inWarahouseApply:add')")
    @Log(title = "入库申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsInWarehouseApply wmsInWarehouseApply)
    {
        return toAjax(wmsInWarehouseApplyService.insertWmsInWarehouseApply(wmsInWarehouseApply));
    }

    /**
     * 修改入库申请
     */
    @ApiOperation("修改入库申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:inWarahouseApply:edit')")
    @Log(title = "入库申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsInWarehouseApply wmsInWarehouseApply)
    {
        return toAjax(wmsInWarehouseApplyService.updateWmsInWarehouseApply(wmsInWarehouseApply));
    }

    /**
     * 删除入库申请
     */
    @ApiOperation("删除入库申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:inWarahouseApply:remove')")
    @Log(title = "入库申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wmsInWarehouseApplyService.deleteWmsInWarehouseApplyByIds(ids));
    }
}
