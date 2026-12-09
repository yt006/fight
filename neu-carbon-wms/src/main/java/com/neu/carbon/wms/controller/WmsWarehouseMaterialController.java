package com.neu.carbon.wms.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.wms.domain.*;
import com.neu.carbon.wms.service.*;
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
 * 仓库物料信息Controller
 * 
 * @author neuedu
 * @date 2026-12-08
 */
@Api(tags = {"仓库物料信息"})
@RestController
@RequestMapping("/material/materialInventory")
public class WmsWarehouseMaterialController extends BaseController
{
    @Autowired
    private IWmsWarehouseMaterialService wmsWarehouseMaterialService;
    @Autowired
    private IWmsMaterialInfoService wmsMaterialInfoService;
    @Autowired
    private IWmsWarehouseService wmsWarehouseService;
    //库区管理
    @Autowired
    private IWmsWarehouseRegionService wmsWarehouseRegionService;
    //库位管理
    @Autowired
    private IWmsWarehouseLocationService wmsWarehouseLocationService;

    /**
     * 查询仓库物料信息列表
     */
    @GetMapping("/list")
    @ApiOperation("查询仓库物料信息列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsWarehouseMaterial.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsWarehouseMaterial wmsWarehouseMaterial)
    {
        startPage();
        List<WmsWarehouseMaterial> list = wmsWarehouseMaterialService.selectWmsWarehouseMaterialList(wmsWarehouseMaterial);
        for (WmsWarehouseMaterial w : list) {
            WmsMaterialInfo info = wmsMaterialInfoService.selectWmsMaterialInfoById(w.getMaterialId());
            if(info!=null){
                w.setMaterialCode(info.getCode());
                w.setMaterialName(info.getName());
                w.setMaterialModel(info.getModel());
                w.setMaterialSpecification(info.getSpecification());
                w.setMaterialUnit(info.getUnit());
                w.setMaterialPrice(info.getPrice());
            }
            WmsWarehouse byId = wmsWarehouseService.selectWmsWarehouseById(w.getWarehouseId());
            if(byId!=null){
                w.setWarehouseName(byId.getName());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出仓库物料信息列表
     */
    @ApiOperation("导出仓库物料信息列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('material:materialInventory:export')")
    @Log(title = "仓库物料信息", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsWarehouseMaterial wmsWarehouseMaterial)
    {
        List<WmsWarehouseMaterial> list = wmsWarehouseMaterialService.selectWmsWarehouseMaterialList(wmsWarehouseMaterial);
        ExcelUtil<WmsWarehouseMaterial> util = new ExcelUtil<WmsWarehouseMaterial>(WmsWarehouseMaterial.class);
        return util.exportExcel(list, "materialInventory");
    }

    /**
     * 获取仓库物料信息详细信息
     */
    @ApiOperation("获取仓库物料信息详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsWarehouseMaterial.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        WmsWarehouseMaterial material = wmsWarehouseMaterialService.selectWmsWarehouseMaterialById(id);
        List<WmsWarehouseMaterialDetail> list = material.getWmsWarehouseMaterialDetailList();
        for (WmsWarehouseMaterialDetail detail : list) {
            WmsWarehouseLocation byId = wmsWarehouseLocationService.selectWmsWarehouseLocationById(detail.getWhLocationId());
            if(byId!=null){
                detail.setWhLocationName(byId.getName());
            }
            WmsWarehouseRegion region = wmsWarehouseRegionService.selectWmsWarehouseRegionById(detail.getWhRegionId());
            if(region!=null){
                detail.setWhRegionName(region.getName());
            }
        }
        return AjaxResult.success(material);
    }

    /**
     * 新增仓库物料信息
     */
    @ApiOperation("新增仓库物料信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('material:materialInventory:add')")
    @Log(title = "仓库物料信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsWarehouseMaterial wmsWarehouseMaterial)
    {
        return toAjax(wmsWarehouseMaterialService.insertWmsWarehouseMaterial(wmsWarehouseMaterial));
    }

    /**
     * 修改仓库物料信息
     */
    @ApiOperation("修改仓库物料信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('material:materialInventory:edit')")
    @Log(title = "仓库物料信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsWarehouseMaterial wmsWarehouseMaterial)
    {
        return toAjax(wmsWarehouseMaterialService.updateWmsWarehouseMaterial(wmsWarehouseMaterial));
    }

    /**
     * 删除仓库物料信息
     */
    @ApiOperation("删除仓库物料信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('material:materialInventory:remove')")
    @Log(title = "仓库物料信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wmsWarehouseMaterialService.deleteWmsWarehouseMaterialByIds(ids));
    }
}
