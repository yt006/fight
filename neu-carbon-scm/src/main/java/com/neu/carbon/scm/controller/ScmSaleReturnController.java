package com.neu.carbon.scm.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmSaleCustomer;
import com.neu.carbon.scm.domain.ScmSaleReturn;
import com.neu.carbon.scm.domain.ScmSaleReturnDetail;
import com.neu.carbon.scm.service.IScmSaleCustomerService;
import com.neu.carbon.scm.service.IScmSaleReturnService;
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
 * 销售退货Controller
 * 
 * @author neuedu
 * @date 2026-12-08
 */
@Api(tags = {"销售退货"})
@RestController
@RequestMapping("/sale/return")
public class ScmSaleReturnController extends BaseController
{
    @Autowired
    private IScmSaleReturnService scmSaleReturnService;
    @Autowired
    IWmsMaterialInfoService wmsMaterialInfoService;
    @Autowired
    IScmSaleCustomerService scmSaleCustomerService;

    /**
     * 查询销售退货列表
     */
    @GetMapping("/list")
    @ApiOperation("查询销售退货列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = ScmSaleReturn.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(ScmSaleReturn scmSaleReturn)
    {
        startPage();
        List<ScmSaleReturn> list = scmSaleReturnService.selectScmSaleReturnList(scmSaleReturn);
        for (ScmSaleReturn s : list) {
            ScmSaleCustomer customer = scmSaleCustomerService.selectScmSaleCustomerById(s.getCustomerId());
            if(customer!=null){
                s.setCustomerName(customer.getName());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出销售退货列表
     */
    @ApiOperation("导出销售退货列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('sale:return:export')")
    @Log(title = "销售退货", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(ScmSaleReturn scmSaleReturn)
    {
        List<ScmSaleReturn> list = scmSaleReturnService.selectScmSaleReturnList(scmSaleReturn);
        ExcelUtil<ScmSaleReturn> util = new ExcelUtil<ScmSaleReturn>(ScmSaleReturn.class);
        return util.exportExcel(list, "return");
    }

    /**
     * 获取销售退货详细信息
     */
    @ApiOperation("获取销售退货详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = ScmSaleReturn.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        ScmSaleReturn saleReturn = scmSaleReturnService.selectScmSaleReturnById(id);
        ScmSaleCustomer customer = scmSaleCustomerService.selectScmSaleCustomerById(saleReturn.getCustomerId());
        if(customer!=null){
            saleReturn.setCustomerName(customer.getName());
        }
        List<ScmSaleReturnDetail> list = saleReturn.getScmSaleReturnDetailList();
        for (ScmSaleReturnDetail detail : list) {
            WmsMaterialInfo info = wmsMaterialInfoService.selectWmsMaterialInfoById(detail.getMaterialId());
            if (info!=null){
                detail.setMaterialName(info.getName());
                detail.setMaterialModel(info.getModel());
                detail.setMaterialUnit(info.getUnit());
                detail.setMaterialSpecification(info.getSpecification());
            }
        }

        return AjaxResult.success(saleReturn);
    }

    /**
     * 新增销售退货
     */
    @ApiOperation("新增销售退货")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:return:add')")
    @Log(title = "销售退货", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ScmSaleReturn scmSaleReturn)
    {
        return toAjax(scmSaleReturnService.insertScmSaleReturn(scmSaleReturn));
    }

    /**
     * 修改销售退货
     */
    @ApiOperation("修改销售退货")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:return:edit')")
    @Log(title = "销售退货", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ScmSaleReturn scmSaleReturn)
    {
        return toAjax(scmSaleReturnService.updateScmSaleReturn(scmSaleReturn));
    }

    /**
     * 删除销售退货
     */
    @ApiOperation("删除销售退货")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:return:remove')")
    @Log(title = "销售退货", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(scmSaleReturnService.deleteScmSaleReturnByIds(ids));
    }
}
