package com.neu.carbon.scm.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmSaleCustomer;
import com.neu.carbon.scm.domain.ScmSaleDelivery;
import com.neu.carbon.scm.domain.WmsCarrierApply;
import com.neu.carbon.scm.domain.WmsOutWarehouseApply;
import com.neu.carbon.scm.service.IScmSaleCustomerService;
import com.neu.carbon.scm.service.IScmSaleDeliveryService;
import com.neu.carbon.scm.service.IWmsCarrierApplyService;
import com.neu.carbon.scm.service.IWmsOutWarehouseApplyService;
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
 * 产品承运申请Controller
 * 
 * @author neuedu
 * @date 2026-12-02
 */
@Api(tags = {"产品承运申请"})
@RestController
@RequestMapping("/transportApply/carrierApplyAudit")
public class WmsCarrierApplyController extends BaseController
{
    @Autowired
    private IWmsCarrierApplyService wmsCarrierApplyService;
    @Autowired
    private ISysUserService sysUserService;
    //注入出库申请单
    @Autowired
    private IWmsOutWarehouseApplyService wmsOutWarehouseApplyService;
    //注入发货单
    @Autowired
    private IScmSaleDeliveryService scmSaleDeliveryService;
    //注入客户单
    @Autowired
    private IScmSaleCustomerService scmSaleCustomerService;
    /**
     * 查询产品承运申请列表
     */
    @GetMapping("/list")
    @ApiOperation("查询产品承运申请列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsCarrierApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsCarrierApply wmsCarrierApply)
    {
        startPage();
        List<WmsCarrierApply> list = wmsCarrierApplyService.selectWmsCarrierApplyList(wmsCarrierApply);
        for (WmsCarrierApply a : list) {
            SysUser user = sysUserService.selectUserById(Long.parseLong(a.getApplyUser()));
            if(user!=null){
                a.setApplyUserName(user.getNickName());
            }
            if (a.getAuditUser()!=null&&!a.getAuditUser().isEmpty()) {
                SysUser user1 = sysUserService.selectUserById(Long.parseLong(a.getAuditUser()));
                if (user1 != null) {
                    a.setAuditUserName(user1.getNickName());
                }
            }
            WmsOutWarehouseApply wms = wmsOutWarehouseApplyService.selectWmsOutWarehouseApplyById(a.getOutWarehouseId());
            if (wms!=null){
                a.setOutId(wms.getSerialNo());
            }
            ScmSaleCustomer customer = scmSaleCustomerService.selectScmSaleCustomerById(a.getCustomerId());
            if (customer!=null){
                a.setCustomerName(customer.getName());
            }
            ScmSaleDelivery delivery = scmSaleDeliveryService.selectScmSaleDeliveryById(a.getId());
            if (delivery!=null){
                a.setSaleId(delivery.getDeliveryNo());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出产品承运申请列表
     */
    @ApiOperation("导出产品承运申请列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:carrierApplyAudit:export')")
    @Log(title = "产品承运申请", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsCarrierApply wmsCarrierApply)
    {
        List<WmsCarrierApply> list = wmsCarrierApplyService.selectWmsCarrierApplyList(wmsCarrierApply);
        ExcelUtil<WmsCarrierApply> util = new ExcelUtil<WmsCarrierApply>(WmsCarrierApply.class);
        return util.exportExcel(list, "carrierApplyAudit");
    }

    /**
     * 获取产品承运申请详细信息
     */
    @ApiOperation("获取产品承运申请详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsCarrierApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        WmsCarrierApply w = wmsCarrierApplyService.selectWmsCarrierApplyById(id);
        SysUser user = sysUserService.selectUserById(Long.parseLong(w.getApplyUser()));
        if(user!=null){
            w.setApplyUserName(user.getNickName());
        }
        if(w.getAuditUser()!=null&&!w.getAuditUser().isEmpty()){
            SysUser user1 = sysUserService.selectUserById(Long.parseLong(w.getAuditUser()));
            if(user1!=null){
                w.setAuditUserName(user1.getNickName());
            }
        }
        return AjaxResult.success(w);
    }

    /**
     * 新增产品承运申请
     */
    @ApiOperation("新增产品承运申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:carrierApplyAudit:add')")
    @Log(title = "产品承运申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsCarrierApply wmsCarrierApply)
    {
        return toAjax(wmsCarrierApplyService.insertWmsCarrierApply(wmsCarrierApply));
    }

    /**
     * 修改产品承运申请
     */
    @ApiOperation("修改产品承运申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:carrierApplyAudit:edit')")
    @Log(title = "产品承运申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsCarrierApply wmsCarrierApply)
    {
        return toAjax(wmsCarrierApplyService.updateWmsCarrierApply(wmsCarrierApply));
    }

    /**
     * 删除产品承运申请
     */
    @ApiOperation("删除产品承运申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:carrierApplyAudit:remove')")
    @Log(title = "产品承运申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wmsCarrierApplyService.deleteWmsCarrierApplyByIds(ids));
    }
}
