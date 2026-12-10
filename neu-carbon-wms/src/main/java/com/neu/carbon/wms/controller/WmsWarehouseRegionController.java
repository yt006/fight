package com.neu.carbon.wms.controller;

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
import com.neu.carbon.wms.domain.WmsWarehouseRegion;
import com.neu.carbon.wms.service.IWmsWarehouseRegionService;
import com.neu.common.utils.poi.ExcelUtil;
import com.neu.common.core.page.TableDataInfo;

/**
 * 库区信息Controller
 * 
 * @author neuedu
 * @date 2026-12-10
 */
@Api(tags = {"库区信息"})
@RestController
@RequestMapping("/warehouse/warehouseRegion")
public class WmsWarehouseRegionController extends BaseController
{
    @Autowired
    private IWmsWarehouseRegionService wmsWarehouseRegionService;

    /**
     * 查询库区信息列表
     */
    @GetMapping("/list")
    @ApiOperation("查询库区信息列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsWarehouseRegion.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsWarehouseRegion wmsWarehouseRegion)
    {
        startPage();
        List<WmsWarehouseRegion> list = wmsWarehouseRegionService.selectWmsWarehouseRegionList(wmsWarehouseRegion);
        return getDataTable(list);
    }

    /**
     * 导出库区信息列表
     */
    @ApiOperation("导出库区信息列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseRegion:export')")
    @Log(title = "库区信息", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsWarehouseRegion wmsWarehouseRegion)
    {
        List<WmsWarehouseRegion> list = wmsWarehouseRegionService.selectWmsWarehouseRegionList(wmsWarehouseRegion);
        ExcelUtil<WmsWarehouseRegion> util = new ExcelUtil<WmsWarehouseRegion>(WmsWarehouseRegion.class);
        return util.exportExcel(list, "warehouseRegion");
    }

    /**
     * 获取库区信息详细信息
     */
    @ApiOperation("获取库区信息详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsWarehouseRegion.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(wmsWarehouseRegionService.selectWmsWarehouseRegionById(id));
    }

    /**
     * 新增库区信息
     */
    @ApiOperation("新增库区信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseRegion:add')")
    @Log(title = "库区信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsWarehouseRegion wmsWarehouseRegion)
    {
        return toAjax(wmsWarehouseRegionService.insertWmsWarehouseRegion(wmsWarehouseRegion));
    }

    /**
     * 修改库区信息
     */
    @ApiOperation("修改库区信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseRegion:edit')")
    @Log(title = "库区信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsWarehouseRegion wmsWarehouseRegion)
    {
        return toAjax(wmsWarehouseRegionService.updateWmsWarehouseRegion(wmsWarehouseRegion));
    }

    /**
     * 删除库区信息
     */
    @ApiOperation("删除库区信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseRegion:remove')")
    @Log(title = "库区信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wmsWarehouseRegionService.deleteWmsWarehouseRegionByIds(ids));
    }
}
