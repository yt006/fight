package com.neu.carbon.mes.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.neu.common.annotation.Excel;
import com.neu.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * 计划排产对象 mes_product_schedule
 * 
 * @author neuedu
 * @date 2026-11-13
 */
@ApiModel("计划排产")
public class MesProductSchedule extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @ApiModelProperty("编号")
    @Excel(name = "编号")
    private Long id;

    /** 计划号 */
    @ApiModelProperty("计划号")
    @Excel(name = "计划号")
    private Long planId;

    /** 订单编号 */
    @ApiModelProperty("订单编号")
    private Long orderId;

    /** 产品 */
    @ApiModelProperty("产品")
    @Excel(name = "产品")
    private Long materialId;

    /** BOM */
    @ApiModelProperty("BOM")
    @Excel(name = "BOM")
    private Long bomId;

    /** 生产线 */
    @ApiModelProperty("生产线")
    @Excel(name = "生产线")
    private Long productLineId;

    /** 工艺 */
    @ApiModelProperty("工艺")
    @Excel(name = "工艺")
    private Long processId;

    /** 项目 */
    @ApiModelProperty("项目")
    @Excel(name = "项目")
    private Long projectId;

    

    /** 待产数量 */
    @ApiModelProperty("待产数量")
    @Excel(name = "待产数量")
    private Double requireQuantity;

    /** 已产数量 */
    @ApiModelProperty("已产数量")
    @Excel(name = "已产数量")
    private Double productQuantity;

    /** 生产日期 */
    @ApiModelProperty(value="生产日期",example = "2021-09-10")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "生产日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date productDate;

    /** 交货日期 */
    @ApiModelProperty(value="交货日期",example = "2021-09-10")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 发布状态 */
    @ApiModelProperty("发布状态")
    @Excel(name = "发布状态")
    private String status;

    /** 领料状态 */
    @ApiModelProperty("领料状态")
    @Excel(name = "领料状态")
    private String receiveStatus;

    /** 排产编号 */
    @ApiModelProperty("排产编号")
    private String serialNo;

    /** 产品名称（联表展示，非表字段） */
    private String productName;

    /** 产品型号 */
    private String productModel;

    /** 产品规格 */
    private String productSpecification;

    /** 产品单位 */
    private String productUnit;

    /** BOM名称 */
    private String bomName;

    /** 生产线名称 */
    private String productLineName;

    /** 工艺名称 */
    private String processName;

    /** 项目名称 */
    private String projectName;

    /** 计划号（生产计划流水号） */
    private String planSerialNo;

    /** 排产物料信息信息 */
	@ApiModelProperty(hidden = true)
    private List<MesProductScheduleMaterial> mesProductScheduleMaterialList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setPlanId(Long planId) 
    {
        this.planId = planId;
    }

    public Long getPlanId() 
    {
        return planId;
    }
    public void setOrderId(Long orderId) 
    {
        this.orderId = orderId;
    }

    public Long getOrderId() 
    {
        return orderId;
    }
    public void setMaterialId(Long materialId) 
    {
        this.materialId = materialId;
    }

    public Long getMaterialId() 
    {
        return materialId;
    }
    public void setBomId(Long bomId) 
    {
        this.bomId = bomId;
    }

    public Long getBomId() 
    {
        return bomId;
    }
    public void setProductLineId(Long productLineId) 
    {
        this.productLineId = productLineId;
    }

    public Long getProductLineId() 
    {
        return productLineId;
    }
    public void setProcessId(Long processId) 
    {
        this.processId = processId;
    }

    public Long getProcessId() 
    {
        return processId;
    }
    public void setProjectId(Long projectId) 
    {
        this.projectId = projectId;
    }

    public Long getProjectId() 
    {
        return projectId;
    }
    public void setRequireQuantity(Double requireQuantity) 
    {
        this.requireQuantity = requireQuantity;
    }

    public Double getRequireQuantity() 
    {
        return requireQuantity;
    }
    public void setProductQuantity(Double productQuantity) 
    {
        this.productQuantity = productQuantity;
    }

    public Double getProductQuantity() 
    {
        return productQuantity;
    }
    public void setProductDate(Date productDate) 
    {
        this.productDate = productDate;
    }

    public Date getProductDate() 
    {
        return productDate;
    }
    public void setDeliveryDate(Date deliveryDate) 
    {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() 
    {
        return deliveryDate;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setReceiveStatus(String receiveStatus) 
    {
        this.receiveStatus = receiveStatus;
    }

    public String getReceiveStatus() 
    {
        return receiveStatus;
    }
    public void setSerialNo(String serialNo) 
    {
        this.serialNo = serialNo;
    }

    public String getSerialNo() 
    {
        return serialNo;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductModel() {
        return productModel;
    }

    public void setProductModel(String productModel) {
        this.productModel = productModel;
    }

    public String getProductSpecification() {
        return productSpecification;
    }

    public void setProductSpecification(String productSpecification) {
        this.productSpecification = productSpecification;
    }

    public String getProductUnit() {
        return productUnit;
    }

    public void setProductUnit(String productUnit) {
        this.productUnit = productUnit;
    }

    public String getBomName() {
        return bomName;
    }

    public void setBomName(String bomName) {
        this.bomName = bomName;
    }

    public String getProductLineName() {
        return productLineName;
    }

    public void setProductLineName(String productLineName) {
        this.productLineName = productLineName;
    }

    public String getProcessName() {
        return processName;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getPlanSerialNo() {
        return planSerialNo;
    }

    public void setPlanSerialNo(String planSerialNo) {
        this.planSerialNo = planSerialNo;
    }

    public List<MesProductScheduleMaterial> getMesProductScheduleMaterialList()
    {
        return mesProductScheduleMaterialList;
    }

    public void setMesProductScheduleMaterialList(List<MesProductScheduleMaterial> mesProductScheduleMaterialList)
    {
        this.mesProductScheduleMaterialList = mesProductScheduleMaterialList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("planId", getPlanId())
            .append("orderId", getOrderId())
            .append("materialId", getMaterialId())
            .append("bomId", getBomId())
            .append("productLineId", getProductLineId())
            .append("processId", getProcessId())
            .append("projectId", getProjectId())
            .append("requireQuantity", getRequireQuantity())
            .append("productQuantity", getProductQuantity())
            .append("productDate", getProductDate())
            .append("deliveryDate", getDeliveryDate())
            .append("remark", getRemark())
            .append("status", getStatus())
            .append("receiveStatus", getReceiveStatus())
            .append("serialNo", getSerialNo())
            .append("mesProductScheduleMaterialList", getMesProductScheduleMaterialList())
            .toString();
    }
}
