package com.neu.carbon.scm.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmSaleContract;
import com.neu.carbon.scm.domain.ScmSaleContractDetail;
import com.neu.carbon.scm.domain.ScmSaleCustomer;
import com.neu.carbon.scm.domain.ScmSaleOrder;
import com.neu.carbon.scm.service.IScmSaleContractService;
import com.neu.carbon.scm.service.IScmSaleCustomerService;
import com.neu.carbon.scm.service.IScmSaleOrderService;
import com.neu.carbon.wms.domain.WmsMaterialInfo;
import com.neu.carbon.wms.service.IWmsMaterialInfoService;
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
 * 销售合同Controller
 * 
 * @author neuedu
 * @date 2026-12-07
 */
@Api(tags = {"销售合同"})
@RestController
@RequestMapping("/sale/contract")
public class ScmSaleContractController extends BaseController
{
    @Autowired
    private IScmSaleContractService scmSaleContractService;
    @Autowired
    private IScmSaleCustomerService scmSaleCustomerService;
    @Autowired
    private IScmSaleOrderService  scmSaleOrderService;
    @Autowired
    private ISysUserService sysUserService;
    @Autowired
    private IWmsMaterialInfoService  wmsMaterialInfoService;
    /**
     * 查询销售合同列表
     */
    @GetMapping("/list")
    @ApiOperation("查询销售合同列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = ScmSaleContract.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(ScmSaleContract scmSaleContract)
    {
        startPage();
        List<ScmSaleContract> list = scmSaleContractService.selectScmSaleContractList(scmSaleContract);
        for (ScmSaleContract c : list) {
            ScmSaleCustomer customer = scmSaleCustomerService.selectScmSaleCustomerById(c.getCustomerId());
            if (customer != null) {
                c.setCustomerName(customer.getName());
            }
            ScmSaleOrder order = scmSaleOrderService.selectScmSaleOrderById(c.getOrderId());
            if (order != null) {
                c.setSumMoney(order.getOrderAmount());
            }


            SysUser user = sysUserService.selectUserById(Long.parseLong(c.getApplyUser()));
            if (user != null) {
                c.setApplyUserName(user.getNickName());
            }
            SysUser user1 = sysUserService.selectUserById(Long.parseLong(c.getAuditUser()));
            if (user1 != null) {
                c.setAuditUserName(user1.getNickName());
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出销售合同列表
     */
    @ApiOperation("导出销售合同列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('sale:contract:export')")
    @Log(title = "销售合同", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(ScmSaleContract scmSaleContract)
    {
        List<ScmSaleContract> list = scmSaleContractService.selectScmSaleContractList(scmSaleContract);
        ExcelUtil<ScmSaleContract> util = new ExcelUtil<ScmSaleContract>(ScmSaleContract.class);
        return util.exportExcel(list, "contract");
    }

    /**
     * 获取销售合同详细信息
     */
    @ApiOperation("获取销售合同详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = ScmSaleContract.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        ScmSaleContract contract = scmSaleContractService.selectScmSaleContractById(id);
        List<ScmSaleContractDetail> list1 = contract.getScmSaleContractDetailList();
        for (ScmSaleContractDetail detail : list1) {
            WmsMaterialInfo info = wmsMaterialInfoService.selectWmsMaterialInfoById(detail.getMaterialId());
            if(info!=null){
                detail.setMaterialName(info.getName());
                detail.setMaterialModel(info.getModel());
                detail.setMaterialUnit(info.getUnit());
                detail.setMaterialSpecification(info.getSpecification());
            }
        }
        return AjaxResult.success(contract);
    }

    /**
     * 新增销售合同
     */
    @ApiOperation("新增销售合同")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:contract:add')")
    @Log(title = "销售合同", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ScmSaleContract scmSaleContract)
    {
        return toAjax(scmSaleContractService.insertScmSaleContract(scmSaleContract));
    }

    /**
     * 修改销售合同
     */
    @ApiOperation("修改销售合同")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:contract:edit')")
    @Log(title = "销售合同", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ScmSaleContract scmSaleContract)
    {
        return toAjax(scmSaleContractService.updateScmSaleContract(scmSaleContract));
    }

    /**
     * 删除销售合同
     */
    @ApiOperation("删除销售合同")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:contract:remove')")
    @Log(title = "销售合同", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(scmSaleContractService.deleteScmSaleContractByIds(ids));
    }
}
