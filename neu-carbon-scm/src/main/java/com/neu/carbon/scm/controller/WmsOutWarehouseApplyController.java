package com.neu.carbon.scm.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmSaleContract;
import com.neu.carbon.scm.domain.ScmSaleCustomer;
import com.neu.carbon.scm.domain.ScmSaleDelivery;
import com.neu.carbon.scm.domain.WmsOutWarehouseApply;
import com.neu.carbon.scm.service.IScmSaleContractService;
import com.neu.carbon.scm.service.IScmSaleCustomerService;
import com.neu.carbon.scm.service.IScmSaleDeliveryService;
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
 * 出库申请Controller
 * 
 * @author neuedu
 * @date 2026-12-02
 */
@Api(tags = {"出库申请"})
@RestController
@RequestMapping("/wmsApply/outWarehouseApplyAudit")
public class WmsOutWarehouseApplyController extends BaseController
{
    @Autowired
    private IWmsOutWarehouseApplyService wmsOutWarehouseApplyService;
    //注入申请人审核人service
    @Autowired
    private ISysUserService sysUserService;
    //注入关联单据号service(发货单)
    @Autowired
    private IScmSaleDeliveryService scmSaleDeliveryService;
    //注入客户档案service
    @Autowired
    private IScmSaleCustomerService scmSaleCustomerService;
    //注入销售合同service
    @Autowired
    private IScmSaleContractService  scmSaleContractService;

    /**
     * 查询出库申请列表
     */
    @GetMapping("/list")
    @ApiOperation("查询出库申请列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsOutWarehouseApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsOutWarehouseApply wmsOutWarehouseApply)
    {
        startPage();
        List<WmsOutWarehouseApply> list = wmsOutWarehouseApplyService.selectWmsOutWarehouseApplyList(wmsOutWarehouseApply);
        for (WmsOutWarehouseApply w : list) {
            SysUser user = sysUserService.selectUserById(Long.parseLong(w.getApplyUser()));
            if (user != null) {
                w.setApplyUserName(user.getNickName());
            }
            if (w.getAuditUser() != null && !w.getAuditUser().isEmpty()) {
                SysUser user1 = sysUserService.selectUserById(Long.parseLong(w.getAuditUser()));
                if (user1 != null) {
                    w.setAuditUserName(user1.getNickName());
                }
            }
            if (w.getBizBillId() != null) {
                ScmSaleDelivery sale = scmSaleDeliveryService.selectScmSaleDeliveryById(w.getBizBillId());
                if (sale != null) {
                    w.setBizId(sale.getDeliveryNo());
                }
            }
            if (w.getCustomerId() != null) {
                ScmSaleCustomer customer = scmSaleCustomerService.selectScmSaleCustomerById(w.getCustomerId());
                if (customer != null) {
                    w.setCustomerName(customer.getName());
                }
            }
            if (w.getContractId() != null) {
                ScmSaleContract contract = scmSaleContractService.selectScmSaleContractById(w.getContractId());
                if (contract != null) {
                    w.setContractIdNum(contract.getContractNo());
                }
            }

        }
        return getDataTable(list);
    }

    /**
     * 导出出库申请列表
     */
    @ApiOperation("导出出库申请列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:outWarehouseApplyAudit:export')")
    @Log(title = "出库申请", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsOutWarehouseApply wmsOutWarehouseApply)
    {
        List<WmsOutWarehouseApply> list = wmsOutWarehouseApplyService.selectWmsOutWarehouseApplyList(wmsOutWarehouseApply);
        ExcelUtil<WmsOutWarehouseApply> util = new ExcelUtil<WmsOutWarehouseApply>(WmsOutWarehouseApply.class);
        return util.exportExcel(list, "outWarehouseApplyAudit");
    }

    /**
     * 获取出库申请详细信息
     */
    @ApiOperation("获取出库申请详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsOutWarehouseApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        WmsOutWarehouseApply wms = wmsOutWarehouseApplyService.selectWmsOutWarehouseApplyById(id);
        SysUser user1 = sysUserService.selectUserById(Long.parseLong(wms.getApplyUser()));
        if (user1 != null) {
            wms.setApplyUserName(user1.getNickName());
        }
        if (wms.getAuditUser() != null && !wms.getAuditUser().isEmpty()) {
            SysUser user2 = sysUserService.selectUserById(Long.parseLong(wms.getAuditUser()));
            if (user2 != null) {
                wms.setAuditUserName(user2.getNickName());
            }
        }
        return AjaxResult.success(wms);
    }

    /**
     * 新增出库申请
     */
    @ApiOperation("新增出库申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:outWarehouseApplyAudit:add')")
    @Log(title = "出库申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsOutWarehouseApply wmsOutWarehouseApply)
    {
        return toAjax(wmsOutWarehouseApplyService.insertWmsOutWarehouseApply(wmsOutWarehouseApply));
    }

    /**
     * 修改出库申请
     */
    @ApiOperation("修改出库申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:outWarehouseApplyAudit:edit')")
    @Log(title = "出库申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsOutWarehouseApply wmsOutWarehouseApply)
    {
        return toAjax(wmsOutWarehouseApplyService.updateWmsOutWarehouseApply(wmsOutWarehouseApply));
    }

    /**
     * 删除出库申请
     */
    @ApiOperation("删除出库申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:outWarehouseApplyAudit:remove')")
    @Log(title = "出库申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wmsOutWarehouseApplyService.deleteWmsOutWarehouseApplyByIds(ids));
    }
}
