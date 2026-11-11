package com.neu.carbon.mes.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.neu.common.annotation.Excel;
import com.neu.common.core.domain.BaseEntity;

/**
 * 产品模型明细对象 mes_product_model_detail
 * 
 * @author neuedu
 * @date 2026-11-11
 */
public class MesProductModelDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 产品模型编号 */
    @Excel(name = "产品模型编号")
    private Long productModelId;

    /** 物料 */
    private Long materialId;

    /** 备注 */
    private String detailRemark;

    /** 物料名称（关联物料档案，仅用于页面回显） */
    private String materialName;

    /** 型号（关联物料档案，仅用于页面回显） */
    private String materialModel;

    /** 规格（关联物料档案，仅用于页面回显） */
    private String materialSpecification;

    /** 单位（关联物料档案，仅用于页面回显） */
    private String materialUnit;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setProductModelId(Long productModelId) 
    {
        this.productModelId = productModelId;
    }

    public Long getProductModelId() 
    {
        return productModelId;
    }
    public void setMaterialId(Long materialId) 
    {
        this.materialId = materialId;
    }

    public Long getMaterialId() 
    {
        return materialId;
    }
    public void setDetailRemark(String detailRemark) 
    {
        this.detailRemark = detailRemark;
    }

    public String getDetailRemark() 
    {
        return detailRemark;
    }

    public String getMaterialName()
    {
        return materialName;
    }

    public void setMaterialName(String materialName)
    {
        this.materialName = materialName;
    }

    public String getMaterialModel()
    {
        return materialModel;
    }

    public void setMaterialModel(String materialModel)
    {
        this.materialModel = materialModel;
    }

    public String getMaterialSpecification()
    {
        return materialSpecification;
    }

    public void setMaterialSpecification(String materialSpecification)
    {
        this.materialSpecification = materialSpecification;
    }

    public String getMaterialUnit()
    {
        return materialUnit;
    }

    public void setMaterialUnit(String materialUnit)
    {
        this.materialUnit = materialUnit;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productModelId", getProductModelId())
            .append("materialId", getMaterialId())
            .append("detailRemark", getDetailRemark())
            .append("materialName", getMaterialName())
            .append("materialModel", getMaterialModel())
            .append("materialSpecification", getMaterialSpecification())
            .append("materialUnit", getMaterialUnit())
            .toString();
    }
}
