package com.neu.carbon.scm.domain;

import com.neu.common.annotation.Excel;
import com.neu.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 退货明细对象 scm_sale_return_detail
 * 
 * @author neuedu
 * @date 2026-12-08
 */
public class ScmSaleReturnDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 退货id */
    @Excel(name = "退货id")
    private Long returnId;

    /** 物料id */
    @Excel(name = "物料id")
    private Long materialId;

    /** 价格 */
    @Excel(name = "价格")
    private BigDecimal price;

    /** 订货数量 */
    @Excel(name = "订货数量")
    private Long bookQuantity;

    /** 发货数量 */
    @Excel(name = "发货数量")
    private Long deliveryQuantity;

    /** 退货数量 */
    @Excel(name = "退货数量")
    private Long returnQuantity;

    /** 备注 */
    @Excel(name = "备注")
    private String detailRemark;

    private String materialName;
    private String materialModel;
    private String materialSpecification;
    private String materialUnit;
//    private String customerName;
//
//    public String getCustomerName() {
//        return customerName;
//    }
//
//    public void setCustomerName(String customerName) {
//        this.customerName = customerName;
//    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getMaterialModel() {
        return materialModel;
    }

    public void setMaterialModel(String materialModel) {
        this.materialModel = materialModel;
    }

    public String getMaterialSpecification() {
        return materialSpecification;
    }

    public void setMaterialSpecification(String materialSpecification) {
        this.materialSpecification = materialSpecification;
    }

    public String getMaterialUnit() {
        return materialUnit;
    }

    public void setMaterialUnit(String materialUnit) {
        this.materialUnit = materialUnit;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setReturnId(Long returnId) 
    {
        this.returnId = returnId;
    }

    public Long getReturnId() 
    {
        return returnId;
    }
    public void setMaterialId(Long materialId) 
    {
        this.materialId = materialId;
    }

    public Long getMaterialId() 
    {
        return materialId;
    }
    public void setPrice(BigDecimal price) 
    {
        this.price = price;
    }

    public BigDecimal getPrice() 
    {
        return price;
    }
    public void setBookQuantity(Long bookQuantity) 
    {
        this.bookQuantity = bookQuantity;
    }

    public Long getBookQuantity() 
    {
        return bookQuantity;
    }
    public void setDeliveryQuantity(Long deliveryQuantity) 
    {
        this.deliveryQuantity = deliveryQuantity;
    }

    public Long getDeliveryQuantity() 
    {
        return deliveryQuantity;
    }
    public void setReturnQuantity(Long returnQuantity) 
    {
        this.returnQuantity = returnQuantity;
    }

    public Long getReturnQuantity() 
    {
        return returnQuantity;
    }
    public void setDetailRemark(String detailRemark) 
    {
        this.detailRemark = detailRemark;
    }

    public String getDetailRemark() 
    {
        return detailRemark;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("returnId", getReturnId())
            .append("materialId", getMaterialId())
            .append("price", getPrice())
            .append("bookQuantity", getBookQuantity())
            .append("deliveryQuantity", getDeliveryQuantity())
            .append("returnQuantity", getReturnQuantity())
            .append("detailRemark", getDetailRemark())
            .toString();
    }
}
