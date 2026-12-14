package com.neu.carbon.wms.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.wms.domain.*;
import com.neu.carbon.wms.service.*;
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
 * 盘点单Controller
 * 
 * @author neuedu
 * @date 2026-12-13
 */
@Api(tags = {"盘点单"})
@RestController
@RequestMapping("/warehouse/warehouseCheck")
public class WmsWarehouseCheckController extends BaseController
{
    @Autowired
    private IWmsWarehouseCheckService wmsWarehouseCheckService;
    @Autowired
    private IWmsMaterialInfoService wmsMaterialInfoService;
    @Autowired
    private ISysUserService sysUserService;
    @Autowired
    private IWmsWarehouseLocationService  wmsWarehouseLocationService;
    @Autowired
    private IWmsWarehouseRegionService   wmsWarehouseRegionService;
    @Autowired
    private IWmsWarehouseService  wmsWarehouseService;
    /**
     * 查询盘点单列表
     */
    @GetMapping("/list")
    @ApiOperation("查询盘点单列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsWarehouseCheck.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsWarehouseCheck wmsWarehouseCheck)
    {
        startPage();
        List<WmsWarehouseCheck> list = wmsWarehouseCheckService.selectWmsWarehouseCheckList(wmsWarehouseCheck);
        for (WmsWarehouseCheck check: list) {
            if(check.getCheckUser()!=null&&!check.getCheckUser().isEmpty()){
                SysUser user = sysUserService.selectUserById(Long.parseLong(check.getCheckUser()));
                if (user!=null){
                    check.setCheckUserName(user.getNickName());
                }
            }
            WmsMaterialInfo info = wmsMaterialInfoService.selectWmsMaterialInfoById(check.getMaterialId());
            if(info!=null){
                check.setMaterialName(info.getName());
            }
            WmsWarehouse check1 = wmsWarehouseService.selectWmsWarehouseById(check.getWarehouseId());
            if(check1!=null){
                check.setWarehouseName(check1.getName());
            }
            WmsWarehouseLocation byId = wmsWarehouseLocationService.selectWmsWarehouseLocationById(check.getWhLocationId());
            if (byId!=null){
                check.setWhLocationName(byId.getName());
            }
            WmsWarehouseRegion region = wmsWarehouseRegionService.selectWmsWarehouseRegionById(check.getWhRegionId());
            if (region!=null){
                check.setWhRegionName(region.getName());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出盘点单列表
     */
    @ApiOperation("导出盘点单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseCheck:export')")
    @Log(title = "盘点单", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsWarehouseCheck wmsWarehouseCheck)
    {
        List<WmsWarehouseCheck> list = wmsWarehouseCheckService.selectWmsWarehouseCheckList(wmsWarehouseCheck);
        ExcelUtil<WmsWarehouseCheck> util = new ExcelUtil<WmsWarehouseCheck>(WmsWarehouseCheck.class);
        return util.exportExcel(list, "warehouseCheck");
    }

    /**
     * 获取盘点单详细信息
     */
    @ApiOperation("获取盘点单详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsWarehouseCheck.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        WmsWarehouseCheck check = wmsWarehouseCheckService.selectWmsWarehouseCheckById(id);
        WmsMaterialInfo info = wmsMaterialInfoService.selectWmsMaterialInfoById(check.getMaterialId());
        if(info!=null){
            check.setMaterialName(info.getName());
        }
        return AjaxResult.success(check);
    }

    /**
     * 新增盘点单
     */
    @ApiOperation("新增盘点单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseCheck:add')")
    @Log(title = "盘点单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsWarehouseCheck wmsWarehouseCheck)
    {
        return toAjax(wmsWarehouseCheckService.insertWmsWarehouseCheck(wmsWarehouseCheck));
    }

    /**
     * 修改盘点单
     */
    @ApiOperation("修改盘点单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseCheck:edit')")
    @Log(title = "盘点单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsWarehouseCheck wmsWarehouseCheck)
    {
        return toAjax(wmsWarehouseCheckService.updateWmsWarehouseCheck(wmsWarehouseCheck));
    }

    /**
     * 删除盘点单
     */
    @ApiOperation("删除盘点单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseCheck:remove')")
    @Log(title = "盘点单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wmsWarehouseCheckService.deleteWmsWarehouseCheckByIds(ids));
    }
}
