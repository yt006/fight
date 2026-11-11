package com.neu.carbon.mes.domain;

import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.neu.common.annotation.Excel;
import com.neu.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 产品建模对象 mes_product_model
 * 
 * @author neuedu
 * @date 2026-11-11
 */
@ApiModel("产品建模")
public class MesProductModel extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @ApiModelProperty("编号")
    private Long id;

    /** 产品 */
    @ApiModelProperty("产品")
    private Long materialId;

    /** 模型名称 */
    @ApiModelProperty("模型名称")
    @Excel(name = "模型名称")
    private String modelName;

    /** 产品（关联物料档案中的物料名称，仅用于列表展示） */
    @ApiModelProperty("产品")
    @Excel(name = "产品")
    private String productName;

    /** 产品型号（关联物料档案中的型号，仅用于列表展示） */
    @ApiModelProperty("产品型号")
    @Excel(name = "产品型号")
    private String productModel;

    /** 产品规格（关联物料档案中的规格，仅用于列表展示） */
    @ApiModelProperty("产品规格")
    @Excel(name = "产品规格")
    private String productSpecification;

    /** 产品单位（关联物料档案中的单位，仅用于列表展示） */
    @ApiModelProperty("产品单位")
    @Excel(name = "产品单位")
    private String productUnit;

    /** 产品模型明细信息 */
    @ApiModelProperty(hidden = true)
    private List<MesProductModelDetail> mesProductModelDetailList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setMaterialId(Long materialId) 
    {
        this.materialId = materialId;
    }

    public Long getMaterialId() 
    {
        return materialId;
    }
    public void setModelName(String modelName) 
    {
        this.modelName = modelName;
    }

    public String getModelName() 
    {
        return modelName;
    }
    public void setProductName(String productName) 
    {
        this.productName = productName;
    }

    public String getProductName() 
    {
        return productName;
    }
    public void setProductModel(String productModel) 
    {
        this.productModel = productModel;
    }

    public String getProductModel() 
    {
        return productModel;
    }
    public void setProductSpecification(String productSpecification) 
    {
        this.productSpecification = productSpecification;
    }

    public String getProductSpecification() 
    {
        return productSpecification;
    }
    public void setProductUnit(String productUnit) 
    {
        this.productUnit = productUnit;
    }

    public String getProductUnit() 
    {
        return productUnit;
    }

    public List<MesProductModelDetail> getMesProductModelDetailList()
    {
        return mesProductModelDetailList;
    }

    public void setMesProductModelDetailList(List<MesProductModelDetail> mesProductModelDetailList)
    {
        this.mesProductModelDetailList = mesProductModelDetailList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("materialId", getMaterialId())
            .append("modelName", getModelName())
            .append("productName", getProductName())
            .append("productModel", getProductModel())
            .append("productSpecification", getProductSpecification())
            .append("productUnit", getProductUnit())
            .append("remark", getRemark())
            .toString();
    }
}
