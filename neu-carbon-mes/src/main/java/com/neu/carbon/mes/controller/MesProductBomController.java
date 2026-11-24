package com.neu.carbon.mes.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.mes.domain.MesProductBom;
import com.neu.carbon.mes.domain.MesProductBomDetail;
import com.neu.carbon.mes.service.IMesProductBomService;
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
 * 产品BOM单Controller
 * 
 * @author neuedu
 * @date 2026-11-23
 */
@Api(tags = {"产品BOM单"})
@RestController
@RequestMapping("/mesPlan/mesBom")
public class MesProductBomController extends BaseController
{
    @Autowired
    private IMesProductBomService mesProductBomService;
    @Autowired
    private IWmsMaterialInfoService wmsMaterialInfoService;


    /**
     * 查询产品BOM单列表
     */
    @GetMapping("/list")
    @ApiOperation("查询产品BOM单列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = MesProductBom.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(MesProductBom mesProductBom)
    {
        startPage();
        List<MesProductBom> list = mesProductBomService.selectMesProductBomList(mesProductBom);
        for (MesProductBom b:list){
            WmsMaterialInfo model = wmsMaterialInfoService.selectWmsMaterialInfoById(b.getProductId());
            if (null != model){
                b.setProductName(model.getName());
                b.setProductModel(model.getModel());
                b.setProductSpecification(model.getSpecification());
                b.setProductUnit(model.getUnit());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出产品BOM单列表
     */
    @ApiOperation("导出产品BOM单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:mesBom:export')")
    @Log(title = "产品BOM单", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(MesProductBom mesProductBom)
    {
        List<MesProductBom> list = mesProductBomService.selectMesProductBomList(mesProductBom);
        ExcelUtil<MesProductBom> util = new ExcelUtil<MesProductBom>(MesProductBom.class);
        return util.exportExcel(list, "mesBom");
    }

    /**
     * 获取产品BOM单详细信息
     */
    @ApiOperation("获取产品BOM单详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = MesProductBom.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        MesProductBom b = mesProductBomService.selectMesProductBomById(id);
        WmsMaterialInfo model = wmsMaterialInfoService.selectWmsMaterialInfoById(b.getProductId());
        if (null != model){
            b.setProductName(model.getName());
            b.setProductModel(model.getModel());
            b.setProductSpecification(model.getSpecification());
            b.setProductUnit(model.getUnit());
        }
        List<MesProductBomDetail> detailList = b.getMesProductBomDetailList();  //从已经查出来的主表对象里，把它自带的明细列表取出来
        if (null != detailList){
            detailList.forEach(detail->{
                WmsMaterialInfo m = wmsMaterialInfoService.selectWmsMaterialInfoById(detail.getMaterialId());
                if (null != m){
                    detail.setMaterialName(m.getName());
                    detail.setMaterialModel(m.getModel());
                    detail.setMaterialSpecification(m.getSpecification());
                    detail.setMaterialUnit(m.getUnit());
                }
            });
        }
        return AjaxResult.success(b);
    }

    /**
     * 新增产品BOM单
     */
    @ApiOperation("新增产品BOM单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:mesBom:add')")
    @Log(title = "产品BOM单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesProductBom mesProductBom)
    {
        return toAjax(mesProductBomService.insertMesProductBom(mesProductBom));
    }

    /**
     * 修改产品BOM单
     */
    @ApiOperation("修改产品BOM单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:mesBom:edit')")
    @Log(title = "产品BOM单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesProductBom mesProductBom)
    {
        return toAjax(mesProductBomService.updateMesProductBom(mesProductBom));
    }

    /**
     * 删除产品BOM单
     */
    @ApiOperation("删除产品BOM单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:mesBom:remove')")
    @Log(title = "产品BOM单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {

        return toAjax(mesProductBomService.deleteMesProductBomByIds(ids));
    }
}
