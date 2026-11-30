package com.neu.carbon.mes.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.neu.common.annotation.Excel;
import com.neu.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 产品检验单对象 mes_product_check
 * 
 * @author neuedu
 * @date 2022-07-12
 */
@ApiModel("产品检验单")
@Data
public class MesProductCheck extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @ApiModelProperty("编号")
    private Long id;

    /** 流水号 */
    @ApiModelProperty("流水号")
    @Excel(name = "流水号")
    private String serialNo;

    /** 计划编号 */
    @ApiModelProperty("计划编号")
    @Excel(name = "计划编号")
    private String productPlanNo;

    /** 完工单id */
    @ApiModelProperty("完工单id")
    private Long productFinishId;

    /** 完工单号 */
    @ApiModelProperty("完工单号")
    @Excel(name = "完工单号")
    private String productFinishNo;

    /** 作业名称 */
    @ApiModelProperty("作业名称")
    @Excel(name = "作业名称")
    private String productJobName;

    @ApiModelProperty("生产线名称")
    @Excel(name = "产线名称")
    private String productLineName;

    /** 生产计划编号 */
    @ApiModelProperty("生产计划编号")
    private Long productPlanId;

    /** 计划排产编号 */
    @ApiModelProperty("计划排产编号")
    private Long productScheduleId;

    /** 生产线编号 */
    @ApiModelProperty("生产线编号")
    private Long productLineId;

    /** 生产作业编号 */
    @ApiModelProperty("生产作业编号")
    private Long productJobId;

    /** 物料档案编号 */
    @ApiModelProperty("物料档案编号")
    private Long materialId;

    /** 检验批次 */
    @ApiModelProperty("检验批次")
    @Excel(name = "检验批次")
    private String materialBatchNo;

    /** 物料名称 */
    @ApiModelProperty("产品名称")
    @Excel(name = "产品名称")
    private String materialName;

    /** 生产日期 */
    @ApiModelProperty(value="生产日期",example = "2021-09-10")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "生产日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date productDate;

    @ApiModelProperty("检验项")
    @Excel(name = "检验项")
    private String checkItemName;

    /** 生产数量 */
    @ApiModelProperty("生产数量")
    @Excel(name = "生产数量")
    private Double productQuantity;

    /** 检验标准编号 */
    @ApiModelProperty("检验标准编号")
    private Long checkStandardId;

    /** 抽检数量 */
    @ApiModelProperty("抽检数量")
    @Excel(name = "抽检数量")
    private Double checkQuantity;

    /** 检验值 */
    @ApiModelProperty("检验值")
    @Excel(name = "检验值")
    private Double checkValue;

    /** 标准值上限 */
    @ApiModelProperty("标准值上限")
    @Excel(name = "标准值上限")
    private Double maxValue;

    /** 标准值下限 */
    @ApiModelProperty("标准值下限")
    @Excel(name = "标准值下限")
    private Double minValue;

    /** 检验结果：0不合格1合格 */
    @ApiModelProperty("检验结果：0不合格1合格")
    @Excel(name = "检验结果", dictType = "mes_check_result")
    private String checkResult;

    /** 检验人 */
    @ApiModelProperty("检验人")
    private String checkUser;

    /** 检验时间 */
    @ApiModelProperty(value="检验时间",example = "2021-09-10 10:20:40")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "检验时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date checkDate;

    /** 物料编码 */
    @ApiModelProperty("物料编码")
    private String materialCode;

    /** 型号 */
    @ApiModelProperty("物料型号")
    private String materialModel;

    /** 规格 */
    @ApiModelProperty("物料规格")
    private String materialSpecification;

    /** 单位 */
    @ApiModelProperty("物料单位")
    private String materialUnit;


    @ApiModelProperty("合格率")
    private Double qualifiedRate;

    private String productName;
    private String checkStandard;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Double getQualifiedRate() {
        return qualifiedRate;
    }

    public void setQualifiedRate(Double qualifiedRate) {
        this.qualifiedRate = qualifiedRate;
    }

    public String getMaterialUnit() {
        return materialUnit;
    }

    public void setMaterialUnit(String materialUnit) {
        this.materialUnit = materialUnit;
    }

    public String getMaterialSpecification() {
        return materialSpecification;
    }

    public void setMaterialSpecification(String materialSpecification) {
        this.materialSpecification = materialSpecification;
    }

    public String getMaterialModel() {
        return materialModel;
    }

    public void setMaterialModel(String materialModel) {
        this.materialModel = materialModel;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public Date getCheckDate() {
        return checkDate;
    }

    public void setCheckDate(Date checkDate) {
        this.checkDate = checkDate;
    }

    public String getCheckUser() {
        return checkUser;
    }

    public void setCheckUser(String checkUser) {
        this.checkUser = checkUser;
    }

    public String getCheckResult() {
        return checkResult;
    }

    public void setCheckResult(String checkResult) {
        this.checkResult = checkResult;
    }

    public Double getMinValue() {
        return minValue;
    }

    public void setMinValue(Double minValue) {
        this.minValue = minValue;
    }

    public Double getMaxValue() {
        return maxValue;
    }

    public void setMaxValue(Double maxValue) {
        this.maxValue = maxValue;
    }

    public Double getCheckValue() {
        return checkValue;
    }

    public void setCheckValue(Double checkValue) {
        this.checkValue = checkValue;
    }

    public Double getCheckQuantity() {
        return checkQuantity;
    }

    public void setCheckQuantity(Double checkQuantity) {
        this.checkQuantity = checkQuantity;
    }

    public Long getCheckStandardId() {
        return checkStandardId;
    }

    public void setCheckStandardId(Long checkStandardId) {
        this.checkStandardId = checkStandardId;
    }

    public Double getProductQuantity() {
        return productQuantity;
    }

    public void setProductQuantity(Double productQuantity) {
        this.productQuantity = productQuantity;
    }

    public String getCheckItemName() {
        return checkItemName;
    }

    public void setCheckItemName(String checkItemName) {
        this.checkItemName = checkItemName;
    }

    public Date getProductDate() {
        return productDate;
    }

    public void setProductDate(Date productDate) {
        this.productDate = productDate;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getMaterialBatchNo() {
        return materialBatchNo;
    }

    public void setMaterialBatchNo(String materialBatchNo) {
        this.materialBatchNo = materialBatchNo;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public Long getProductJobId() {
        return productJobId;
    }

    public void setProductJobId(Long productJobId) {
        this.productJobId = productJobId;
    }

    public Long getProductLineId() {
        return productLineId;
    }

    public void setProductLineId(Long productLineId) {
        this.productLineId = productLineId;
    }

    public Long getProductScheduleId() {
        return productScheduleId;
    }

    public void setProductScheduleId(Long productScheduleId) {
        this.productScheduleId = productScheduleId;
    }

    public Long getProductPlanId() {
        return productPlanId;
    }

    public void setProductPlanId(Long productPlanId) {
        this.productPlanId = productPlanId;
    }

    public String getProductLineName() {
        return productLineName;
    }

    public void setProductLineName(String productLineName) {
        this.productLineName = productLineName;
    }

    public String getProductJobName() {
        return productJobName;
    }

    public void setProductJobName(String productJobName) {
        this.productJobName = productJobName;
    }

    public String getProductFinishNo() {
        return productFinishNo;
    }

    public void setProductFinishNo(String productFinishNo) {
        this.productFinishNo = productFinishNo;
    }

    public Long getProductFinishId() {
        return productFinishId;
    }

    public void setProductFinishId(Long productFinishId) {
        this.productFinishId = productFinishId;
    }

    public String getProductPlanNo() {
        return productPlanNo;
    }

    public void setProductPlanNo(String productPlanNo) {
        this.productPlanNo = productPlanNo;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCheckStandard() {
        return checkStandard;
    }

    public void setCheckStandard(String checkStandard) {
        this.checkStandard = checkStandard;
    }
}
