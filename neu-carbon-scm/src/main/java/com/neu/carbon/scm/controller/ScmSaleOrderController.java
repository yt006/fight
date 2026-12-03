package com.neu.carbon.scm.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmSaleCustomer;
import com.neu.carbon.scm.domain.ScmSaleOrder;
import com.neu.carbon.scm.service.IScmSaleCustomerService;
import com.neu.carbon.scm.service.IScmSaleOrderService;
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
 * 销售订单Controller
 * 
 * @author neuedu
 * @date 2026-12-03
 */
@Api(tags = {"销售订单"})
@RestController
@RequestMapping("/sale/orderAudit")
public class ScmSaleOrderController extends BaseController
{
    @Autowired
    private IScmSaleOrderService scmSaleOrderService;
    @Autowired
    private ISysUserService sysUserService;
    @Autowired
    private IScmSaleCustomerService  scmSaleCustomerService;

    /**
     * 查询销售订单列表
     */
    @GetMapping("/list")
    @ApiOperation("查询销售订单列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = ScmSaleOrder.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(ScmSaleOrder scmSaleOrder)
    {
        startPage();
        List<ScmSaleOrder> list = scmSaleOrderService.selectScmSaleOrderList(scmSaleOrder);
        for (ScmSaleOrder s : list) {
            SysUser user = sysUserService.selectUserById(Long.parseLong(s.getApplyUser()));
            if (user != null) {
                s.setApplyUserName(user.getNickName());
            }
            if (s.getAuditUser() != null&&!s.getAuditUser().isEmpty()) {
                SysUser user1 = sysUserService.selectUserById(Long.parseLong(s.getAuditUser()));
                if (user1 != null) {
                    s.setAuditUserName(user1.getNickName());
                }
            }
            ScmSaleCustomer customer = scmSaleCustomerService.selectScmSaleCustomerById(s.getCustomerId());
            if (customer != null) {
                s.setCustomerName(customer.getName());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出销售订单列表
     */
    @ApiOperation("导出销售订单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('sale:orderAudit:export')")
    @Log(title = "销售订单", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(ScmSaleOrder scmSaleOrder)
    {
        List<ScmSaleOrder> list = scmSaleOrderService.selectScmSaleOrderList(scmSaleOrder);
        ExcelUtil<ScmSaleOrder> util = new ExcelUtil<ScmSaleOrder>(ScmSaleOrder.class);
        return util.exportExcel(list, "orderAudit");
    }

    /**
     * 获取销售订单详细信息
     */
    @ApiOperation("获取销售订单详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = ScmSaleOrder.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        ScmSaleOrder order = scmSaleOrderService.selectScmSaleOrderById(id);
        SysUser user = sysUserService.selectUserById(Long.parseLong(order.getApplyUser()));
        if (user != null) {
            order.setApplyUserName(user.getNickName());
        }
        if (order.getAuditUser() != null&&!order.getAuditUser().isEmpty()) {
            SysUser user1 = sysUserService.selectUserById(Long.parseLong(order.getAuditUser()));
            if (user1 != null) {
                order.setAuditUserName(user1.getNickName());
            }
        }
        return AjaxResult.success(order);
    }

    /**
     * 新增销售订单
     */
    @ApiOperation("新增销售订单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:orderAudit:add')")
    @Log(title = "销售订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ScmSaleOrder scmSaleOrder)
    {
        return toAjax(scmSaleOrderService.insertScmSaleOrder(scmSaleOrder));
    }

    /**
     * 修改销售订单
     */
    @ApiOperation("修改销售订单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:orderAudit:edit')")
    @Log(title = "销售订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ScmSaleOrder scmSaleOrder)
    {
        return toAjax(scmSaleOrderService.updateScmSaleOrder(scmSaleOrder));
    }

    /**
     * 删除销售订单
     */
    @ApiOperation("删除销售订单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:orderAudit:remove')")
    @Log(title = "销售订单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(scmSaleOrderService.deleteScmSaleOrderByIds(ids));
    }
}
