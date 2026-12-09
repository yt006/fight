package com.neu.carbon.wms.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.neu.common.annotation.Excel;
import com.neu.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 仓库物料明细对象 wms_warehouse_material_detail
 * 
 * @author neuedu
 * @date 2026-12-08
 */
public class WmsWarehouseMaterialDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 仓库编号 */
    @Excel(name = "仓库编号")
    private Long whId;

    /** 库区编号 */
    @Excel(name = "库区编号")
    private Long whRegionId;

    /** 库位编号 */
    @Excel(name = "库位编号")
    private Long whLocationId;

    /** 仓库物料编号 */
    @Excel(name = "仓库物料编号")
    private Long whMaterialId;

    /** 序列号 */
    @Excel(name = "序列号")
    private String serialNo;

    /** 生产日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "生产日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date productDate;

    /** 生产厂家 */
    @Excel(name = "生产厂家")
    private String manufacturer;

    /** 生产批号 */
    @Excel(name = "生产批号")
    private String batchNo;

    /** 库存量 */
    @Excel(name = "库存量")
    private Long inventory;

    /** 锁定库存 */
    @Excel(name = "锁定库存")
    private Long lockInventory;

    private String whRegionName;
    private String whLocationName;

    public String getWhRegionName() {
        return whRegionName;
    }

    public void setWhRegionName(String whRegionName) {
        this.whRegionName = whRegionName;
    }

    public String getWhLocationName() {
        return whLocationName;
    }

    public void setWhLocationName(String whLocationName) {
        this.whLocationName = whLocationName;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setWhId(Long whId) 
    {
        this.whId = whId;
    }

    public Long getWhId() 
    {
        return whId;
    }
    public void setWhRegionId(Long whRegionId) 
    {
        this.whRegionId = whRegionId;
    }

    public Long getWhRegionId() 
    {
        return whRegionId;
    }
    public void setWhLocationId(Long whLocationId) 
    {
        this.whLocationId = whLocationId;
    }

    public Long getWhLocationId() 
    {
        return whLocationId;
    }
    public void setWhMaterialId(Long whMaterialId) 
    {
        this.whMaterialId = whMaterialId;
    }

    public Long getWhMaterialId() 
    {
        return whMaterialId;
    }
    public void setSerialNo(String serialNo) 
    {
        this.serialNo = serialNo;
    }

    public String getSerialNo() 
    {
        return serialNo;
    }
    public void setProductDate(Date productDate) 
    {
        this.productDate = productDate;
    }

    public Date getProductDate() 
    {
        return productDate;
    }
    public void setManufacturer(String manufacturer) 
    {
        this.manufacturer = manufacturer;
    }

    public String getManufacturer() 
    {
        return manufacturer;
    }
    public void setBatchNo(String batchNo) 
    {
        this.batchNo = batchNo;
    }

    public String getBatchNo() 
    {
        return batchNo;
    }
    public void setInventory(Long inventory) 
    {
        this.inventory = inventory;
    }

    public Long getInventory() 
    {
        return inventory;
    }
    public void setLockInventory(Long lockInventory) 
    {
        this.lockInventory = lockInventory;
    }

    public Long getLockInventory() 
    {
        return lockInventory;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("whId", getWhId())
            .append("whRegionId", getWhRegionId())
            .append("whLocationId", getWhLocationId())
            .append("whMaterialId", getWhMaterialId())
            .append("serialNo", getSerialNo())
            .append("productDate", getProductDate())
            .append("manufacturer", getManufacturer())
            .append("batchNo", getBatchNo())
            .append("inventory", getInventory())
            .append("lockInventory", getLockInventory())
            .append("remark", getRemark())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("createBy", getCreateBy())
            .append("updateBy", getUpdateBy())
            .toString();
    }
}
