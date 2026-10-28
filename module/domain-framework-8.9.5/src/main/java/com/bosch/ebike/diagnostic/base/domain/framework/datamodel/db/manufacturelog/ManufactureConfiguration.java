package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import java.io.IOException;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Objects;
import org.apache.commons.lang3.ObjectUtils;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class ManufactureConfiguration extends DatabaseObject implements Serializable {
   public static final String TABLE_NAME = "manufactureconfiguration";
   public static final Field<ManufactureConfiguration, Boolean> _rangeExtenderReadiness = new Field<>("rangeExtenderReadiness");
   public static final Field<ManufactureConfiguration, MultiPurposePortStatus> _multiPurposePortConfiguration = new Field<>("multiPurposePortConfiguration");
   public static final Field<ManufactureConfiguration, Boolean> _multiPurposePortConfigurationCapability = new Field<>(
      "multiPurposePortConfigurationCapability"
   );
   private static final long serialVersionUID = -5810059986306149611L;
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   @JsonProperty("2ndSpeedSourceForSPedelec")
   private SpeedSourceConfigurationEnum secondSpeed = null;
   @JsonProperty("bikeCategory")
   private BikeCategoryEnum absBikeCategory = null;
   @JsonProperty("absBrakeDiscSizeFront")
   private Integer absBrakeDiscSizeFront = null;
   @JsonProperty("absBrakeFoundationFront")
   private String absBrakeFoundFront = "";
   @JsonProperty("absCalibrationType")
   private String absCalibrationType = "";
   @JsonProperty("absBrakeHoseLengthMaster")
   private Integer absBrakeHoseLengthMaster = null;
   @JsonProperty("absBrakeHoseLengthCaliper")
   private Integer absBrakeHoseLengthCaliper = null;
   @JsonProperty("absAssembled")
   private Boolean absAssembled = false;
   @JsonProperty("assistanceModesAvailableAtBrc")
   private String assistModesAvailBrc = "";
   @JsonProperty("assistanceModeConfigurationLocked")
   private Boolean assistModeConfigurationLocked = null;
   @JsonProperty("assistanceModesInBdu")
   private String assistModesBdu = "";
   @JsonProperty("batteryLockKeyNumber")
   private String batLockKeyNo = "";
   @JsonProperty("connectModuleReadiness")
   private EConnectModuleReadiness connectModuleReadiness = null;
   @JsonProperty("rangeExtenderReadiness")
   private Boolean rangeExtenderReadiness = false;
   @JsonProperty("systemId")
   private String systemId = "";
   @JsonProperty("frontWheelCircumference")
   @JsonSerialize(using = ManufactureConfiguration.OneDecimalDoubleSerializer.class)
   private Double frontWheelCircumference = null;
   @JsonProperty("gearRatio")
   @JsonSerialize(using = ManufactureConfiguration.TwoDecimalDoubleSerializer.class)
   private Double gearRatio = null;
   @JsonProperty("gearingSystemId")
   private String gearSystemId = "";
   @JsonProperty("gearingSystemName")
   private String gearSystemName = "";
   @JsonProperty("highPowerPortConfiguration")
   private Configuration.PowerPortStatus hppConfiguration = null;
   @JsonProperty("highPowerPortConfigurationCapability")
   private Boolean hppConfigurationCapability = null;
   @JsonProperty("language")
   private String language = "";
   @JsonProperty("lightAvailable")
   private Boolean lightAvailable = false;
   @JsonProperty("lightConfiguration")
   private BikeLightConfigurationEnum lightConfiguration = null;
   @JsonProperty("lightConfigurationCapability")
   private Boolean lightConfigurationCapability = null;
   @JsonProperty("lightPower")
   @JsonSerialize(using = ManufactureConfiguration.OneDecimalDoubleSerializer.class)
   private Double lightPower = null;
   @JsonProperty("lowPowerPortConfiguration")
   private Configuration.PowerPortStatus lppConfiguration = null;
   @JsonProperty("lowPowerPortConfigurationCapability")
   private Boolean lppConfigurationCapability = null;
   @JsonProperty("multiPurposePortConfiguration")
   private MultiPurposePortStatus multiPurposePortConfiguration = null;
   @JsonProperty("multiPurposePortConfigurationCapability")
   private Boolean multiPurposePortConfigurationCapability = null;
   @JsonProperty("oemFreeTextField")
   private String oemFreeTextField = "";
   @JsonProperty("productionDate")
   private String productionDate = "";
   @JsonProperty("productionLine")
   private String productionLine = "";
   @JsonProperty("productionSite")
   private String productionSite = "";
   @JsonProperty("productLineId")
   private String productLineId = "";
   @JsonProperty("productLineName")
   private String productLineName = "";
   @JsonProperty("rearWheelCircumference")
   @JsonSerialize(using = ManufactureConfiguration.OneDecimalDoubleSerializer.class)
   private Double rearWheelCircumference = null;
   @JsonProperty("speedSource")
   private SpeedSourceConfigurationEnum speedSource = null;
   @JsonProperty("speedSourceConfigurationCapability")
   private Boolean speedSourceConfigCapa = null;
   @JsonProperty("speedRegionTypeId")
   private String speedRegionTypeId = "";
   @JsonProperty("speedRegionTypeName")
   private String speedRegionTypeName = "";
   @JsonProperty("timeFormat")
   private TimeFormatEnum timeFormat = null;
   @JsonProperty("unit")
   private UnitEnum unit = null;

   static DecimalFormat getFormatter(String format) {
      DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance();
      decimalFormatSymbols.setDecimalSeparator('.');
      return new DecimalFormat(format, decimalFormatSymbols);
   }

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public void setAbsAssembled(Boolean absAssembled) {
      this.absAssembled = absAssembled;
   }

   public Boolean getAbsAssembled() {
      return this.absAssembled;
   }

   public void setAbsBikeCategory(BikeCategoryEnum absBikeCategory) {
      this.absBikeCategory = absBikeCategory;
   }

   public BikeCategoryEnum getAbsBikeCategory() {
      return this.absBikeCategory;
   }

   public void setAbsBrakeDiscSizeFront(Integer absBrakeDiscSizeFront) {
      this.absBrakeDiscSizeFront = absBrakeDiscSizeFront;
   }

   public Integer getAbsBrakeDiscSizeFront() {
      return this.absBrakeDiscSizeFront;
   }

   public void setAbsBrakeFoundFront(String absBrakeFoundFront) {
      this.absBrakeFoundFront = ObjectUtils.defaultIfNull(absBrakeFoundFront, "");
   }

   public String getAbsBrakeFoundFront() {
      return this.absBrakeFoundFront;
   }

   public void setAbsCalibrationType(String absCalibrationType) {
      this.absCalibrationType = ObjectUtils.defaultIfNull(absCalibrationType, "");
   }

   public String getAbsCalibrationType() {
      return this.absCalibrationType;
   }

   public Integer getAbsBrakeHoseLengthMaster() {
      return this.absBrakeHoseLengthMaster;
   }

   public void setAbsBrakeHoseLengthMaster(Integer absBrakeHoseLengthMaster) {
      this.absBrakeHoseLengthMaster = absBrakeHoseLengthMaster;
   }

   public void setAbsBrakeHoseLengthCaliper(Integer absBrakeHoseLengthCaliper) {
      this.absBrakeHoseLengthCaliper = absBrakeHoseLengthCaliper;
   }

   public Integer getAbsBrakeHoseLengthCaliper() {
      return this.absBrakeHoseLengthCaliper;
   }

   public Boolean getAssistModeConfigurationLocked() {
      return this.assistModeConfigurationLocked;
   }

   public void setAssistModeConfigurationLocked(Boolean assistModeConfigurationLocked) {
      this.assistModeConfigurationLocked = assistModeConfigurationLocked;
   }

   public void setAssistModesAvailBrc(String assistModesAvailBrc) {
      this.assistModesAvailBrc = ObjectUtils.defaultIfNull(assistModesAvailBrc, "");
   }

   public String getAssistModesAvailBrc() {
      return this.assistModesAvailBrc;
   }

   public void setAssistModesBdu(String assistModesBdu) {
      this.assistModesBdu = ObjectUtils.defaultIfNull(assistModesBdu, "");
   }

   public String getAssistModesBdu() {
      return this.assistModesBdu;
   }

   public void setBatLockKeyNo(String batLockKeyNo) {
      this.batLockKeyNo = ObjectUtils.defaultIfNull(batLockKeyNo, "");
   }

   public String getBatLockKeyNo() {
      return this.batLockKeyNo;
   }

   public void setConnectModuleReadiness(EConnectModuleReadiness connectModuleReadiness) {
      this.connectModuleReadiness = connectModuleReadiness;
   }

   public EConnectModuleReadiness getConnectModuleReadiness() {
      return this.connectModuleReadiness;
   }

   public Boolean getRangeExtenderReadiness() {
      return this.rangeExtenderReadiness;
   }

   public void setRangeExtenderReadiness(Boolean rangeExtenderReadiness) {
      this.rangeExtenderReadiness = rangeExtenderReadiness;
   }

   public void setSystemId(String systemId) {
      this.systemId = ObjectUtils.defaultIfNull(systemId, "");
   }

   public String getSystemId() {
      return this.systemId;
   }

   public void setFrontWheelCircumference(Double frontWheelCircumference) {
      this.frontWheelCircumference = frontWheelCircumference;
   }

   public Double getFrontWheelCircumference() {
      return this.frontWheelCircumference;
   }

   public void setGearRatio(Double gearRatio) {
      this.gearRatio = gearRatio;
   }

   public Double getGearRatio() {
      return this.gearRatio;
   }

   public void setGearSystemId(String gearSystemId) {
      this.gearSystemId = ObjectUtils.defaultIfNull(gearSystemId, "");
   }

   public String getGearSystemId() {
      return this.gearSystemId;
   }

   public String getGearSystemName() {
      return this.gearSystemName;
   }

   public void setGearSystemName(String gearSystemName) {
      this.gearSystemName = ObjectUtils.defaultIfNull(gearSystemName, "");
   }

   public void setHppConfiguration(Configuration.PowerPortStatus hppConfiguration) {
      this.hppConfiguration = hppConfiguration;
   }

   public Configuration.PowerPortStatus getHppConfiguration() {
      return this.hppConfiguration;
   }

   public void setHppConfigurationCapability(Boolean hppConfigurationCapability) {
      this.hppConfigurationCapability = hppConfigurationCapability;
   }

   public Boolean getHppConfigurationCapability() {
      return this.hppConfigurationCapability;
   }

   public void setLanguage(String language) {
      this.language = ObjectUtils.defaultIfNull(language, "");
   }

   public String getLanguage() {
      return this.language;
   }

   public void setLightAvailable(Boolean lightAvailable) {
      this.lightAvailable = lightAvailable;
   }

   public Boolean getLightAvailable() {
      return this.lightAvailable;
   }

   public void setLightConfiguration(BikeLightConfigurationEnum lightConfiguration) {
      this.lightConfiguration = lightConfiguration;
   }

   public BikeLightConfigurationEnum getLightConfiguration() {
      return this.lightConfiguration;
   }

   public void setLightConfigurationCapability(Boolean lightConfigurationCapability) {
      this.lightConfigurationCapability = lightConfigurationCapability;
   }

   public Boolean getLightConfigurationCapability() {
      return this.lightConfigurationCapability;
   }

   public void setLightPower(Double lightPower) {
      this.lightPower = lightPower;
   }

   public Double getLightPower() {
      return this.lightPower;
   }

   public void setLppConfiguration(Configuration.PowerPortStatus lppConfiguration) {
      this.lppConfiguration = lppConfiguration;
   }

   public Configuration.PowerPortStatus getLppConfiguration() {
      return this.lppConfiguration;
   }

   public void setLppConfigurationCapability(Boolean lppConfigurationCapability) {
      this.lppConfigurationCapability = lppConfigurationCapability;
   }

   public Boolean getLppConfigurationCapability() {
      return this.lppConfigurationCapability;
   }

   @Enumerated
   @Column(name = "multiPurposePortConfiguration")
   public MultiPurposePortStatus getMultiPurposePortConfiguration() {
      return this.multiPurposePortConfiguration;
   }

   public void setMultiPurposePortConfiguration(MultiPurposePortStatus multiPurposePortConfiguration) {
      this.multiPurposePortConfiguration = multiPurposePortConfiguration;
   }

   @Basic
   @Column(name = "multiPurposePortConfigurationCapability")
   public Boolean getMultiPurposePortConfigurationCapability() {
      return this.multiPurposePortConfigurationCapability;
   }

   public void setMultiPurposePortConfigurationCapability(Boolean multiPurposePortConfigurationCapability) {
      this.multiPurposePortConfigurationCapability = multiPurposePortConfigurationCapability;
   }

   public void setOemFreeTextField(String oemFreeTextField) {
      this.oemFreeTextField = ObjectUtils.defaultIfNull(oemFreeTextField, "");
   }

   public String getOemFreeTextField() {
      return this.oemFreeTextField;
   }

   public void setProductionDate(String productionDate) {
      this.productionDate = ObjectUtils.defaultIfNull(productionDate, "");
   }

   public String getProductionDate() {
      return this.productionDate;
   }

   public void setProductionLine(String productionLine) {
      this.productionLine = ObjectUtils.defaultIfNull(productionLine, "");
   }

   public String getProductionLine() {
      return this.productionLine;
   }

   public void setProductionSite(String productionSite) {
      this.productionSite = ObjectUtils.defaultIfNull(productionSite, "");
   }

   public String getProductionSite() {
      return this.productionSite;
   }

   public void setProductLineId(String productLineId) {
      this.productLineId = ObjectUtils.defaultIfNull(productLineId, "");
   }

   public String getProductLineId() {
      return this.productLineId;
   }

   public void setProductLineName(String productLineName) {
      this.productLineName = ObjectUtils.defaultIfNull(productLineName, "");
   }

   public String getProductLineName() {
      return this.productLineName;
   }

   public void setRearWheelCircumference(Double rearWheelCircumference) {
      this.rearWheelCircumference = rearWheelCircumference;
   }

   public Double getRearWheelCircumference() {
      return this.rearWheelCircumference;
   }

   public void setSecondSpeed(SpeedSourceConfigurationEnum secondSpeed) {
      this.secondSpeed = secondSpeed;
   }

   public SpeedSourceConfigurationEnum getSecondSpeed() {
      return this.secondSpeed;
   }

   public void setSpeedSource(SpeedSourceConfigurationEnum speedSource) {
      this.speedSource = speedSource;
   }

   public SpeedSourceConfigurationEnum getSpeedSource() {
      return this.speedSource;
   }

   public void setSpeedSourceConfigCapa(Boolean speedSourceConfigCapa) {
      this.speedSourceConfigCapa = speedSourceConfigCapa;
   }

   public Boolean getSpeedSourceConfigCapa() {
      return this.speedSourceConfigCapa;
   }

   public String getSpeedRegionTypeId() {
      return this.speedRegionTypeId;
   }

   public void setSpeedRegionTypeId(String speedRegionTypeId) {
      this.speedRegionTypeId = ObjectUtils.defaultIfNull(speedRegionTypeId, "");
   }

   public String getSpeedRegionTypeName() {
      return this.speedRegionTypeName;
   }

   public void setSpeedRegionTypeName(String speedRegionTypeName) {
      this.speedRegionTypeName = ObjectUtils.defaultIfNull(speedRegionTypeName, "");
   }

   public void setTimeFormat(TimeFormatEnum timeFormat) {
      this.timeFormat = timeFormat;
   }

   public TimeFormatEnum getTimeFormat() {
      return this.timeFormat;
   }

   public void setUnit(UnitEnum unit) {
      this.unit = unit;
   }

   public UnitEnum getUnit() {
      return this.unit;
   }

   @Override
   public String toString() {
      return "ManufactureConfiguration{secondSpeed='"
         + this.secondSpeed
         + "', absBikeCategory='"
         + this.absBikeCategory
         + "', absBrakeDiscSizeFront='"
         + this.absBrakeDiscSizeFront
         + "', absBrakeFoundFront='"
         + this.absBrakeFoundFront
         + "', absCalibrationType='"
         + this.absCalibrationType
         + "', absBrakeHoseLengthMaster='"
         + this.absBrakeHoseLengthMaster
         + "', absBrakeHoseLengthCaliper='"
         + this.absBrakeHoseLengthCaliper
         + "', absAssembled="
         + this.absAssembled
         + ", assistModesAvailBrc='"
         + this.assistModesAvailBrc
         + "', assistModeConfigurationLocked='"
         + this.assistModeConfigurationLocked
         + "', assistModesBdu='"
         + this.assistModesBdu
         + "', batLockKeyNo='"
         + this.batLockKeyNo
         + "', connectModuleReadiness='"
         + this.connectModuleReadiness
         + "', rangeExtenderReadiness='"
         + this.rangeExtenderReadiness
         + "', systemId='"
         + this.systemId
         + "', frontWheelCircumference='"
         + this.frontWheelCircumference
         + "', gearRatio='"
         + this.gearRatio
         + "', gearSystemId='"
         + this.gearSystemId
         + "', gearSystemName='"
         + this.gearSystemName
         + "', hppConfiguration='"
         + this.hppConfiguration
         + "', hppConfigurationCapability='"
         + this.hppConfigurationCapability
         + "', language='"
         + this.language
         + "', lightAvailable="
         + this.lightAvailable
         + ", lightConfiguration='"
         + this.lightConfiguration
         + "', lightConfigurationCapability='"
         + this.lightConfigurationCapability
         + "', lightPower='"
         + this.lightPower
         + "', lppConfiguration='"
         + this.lppConfiguration
         + "', lppConfigurationCapability='"
         + this.lppConfigurationCapability
         + "', oemFreeTextField='"
         + this.oemFreeTextField
         + "', productionDate='"
         + this.productionDate
         + "', productionLine='"
         + this.productionLine
         + "', productionSite='"
         + this.productionSite
         + "', productLineId='"
         + this.productLineId
         + "', productLineName='"
         + this.productLineName
         + "', rearWheelCircumference='"
         + this.rearWheelCircumference
         + "', speedSource='"
         + this.speedSource
         + "', speedSourceConfigCapa='"
         + this.speedSourceConfigCapa
         + "', speedRegionTypeId='"
         + this.speedRegionTypeId
         + "', speedRegionTypeName='"
         + this.speedRegionTypeName
         + "', timeFormat='"
         + this.timeFormat
         + "', unit='"
         + this.unit
         + "'}";
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof ManufactureConfiguration that)
            ? false
            : Objects.equals(this.getSecondSpeed(), that.getSecondSpeed())
               && Objects.equals(this.getAbsBikeCategory(), that.getAbsBikeCategory())
               && Objects.equals(this.getAbsBrakeDiscSizeFront(), that.getAbsBrakeDiscSizeFront())
               && Objects.equals(this.getAbsBrakeFoundFront(), that.getAbsBrakeFoundFront())
               && Objects.equals(this.getAbsCalibrationType(), that.getAbsCalibrationType())
               && Objects.equals(this.getAbsBrakeHoseLengthMaster(), that.getAbsBrakeHoseLengthMaster())
               && Objects.equals(this.getAbsBrakeHoseLengthCaliper(), that.getAbsBrakeHoseLengthCaliper())
               && Objects.equals(this.getAbsAssembled(), that.getAbsAssembled())
               && Objects.equals(this.getAssistModesAvailBrc(), that.getAssistModesAvailBrc())
               && Objects.equals(this.getAssistModeConfigurationLocked(), that.getAssistModeConfigurationLocked())
               && Objects.equals(this.getAssistModesBdu(), that.getAssistModesBdu())
               && Objects.equals(this.getBatLockKeyNo(), that.getBatLockKeyNo())
               && Objects.equals(this.getConnectModuleReadiness(), that.getConnectModuleReadiness())
               && Objects.equals(this.getRangeExtenderReadiness(), that.getRangeExtenderReadiness())
               && Objects.equals(this.getSystemId(), that.getSystemId())
               && Objects.equals(this.getFrontWheelCircumference(), that.getFrontWheelCircumference())
               && Objects.equals(this.getGearRatio(), that.getGearRatio())
               && Objects.equals(this.getGearSystemId(), that.getGearSystemId())
               && Objects.equals(this.getGearSystemName(), that.getGearSystemName())
               && Objects.equals(this.getHppConfiguration(), that.getHppConfiguration())
               && Objects.equals(this.getHppConfigurationCapability(), that.getHppConfigurationCapability())
               && Objects.equals(this.getLanguage(), that.getLanguage())
               && Objects.equals(this.getLightAvailable(), that.getLightAvailable())
               && Objects.equals(this.getLightConfiguration(), that.getLightConfiguration())
               && Objects.equals(this.getLightConfigurationCapability(), that.getLightConfigurationCapability())
               && Objects.equals(this.getLightPower(), that.getLightPower())
               && Objects.equals(this.getLppConfiguration(), that.getLppConfiguration())
               && Objects.equals(this.getLppConfigurationCapability(), that.getLppConfigurationCapability())
               && Objects.equals(this.getOemFreeTextField(), that.getOemFreeTextField())
               && Objects.equals(this.getProductionDate(), that.getProductionDate())
               && Objects.equals(this.getProductionLine(), that.getProductionLine())
               && Objects.equals(this.getProductionSite(), that.getProductionSite())
               && Objects.equals(this.getProductLineId(), that.getProductLineId())
               && Objects.equals(this.getProductLineName(), that.getProductLineName())
               && Objects.equals(this.getRearWheelCircumference(), that.getRearWheelCircumference())
               && Objects.equals(this.getSpeedSource(), that.getSpeedSource())
               && Objects.equals(this.getSpeedSourceConfigCapa(), that.getSpeedSourceConfigCapa())
               && Objects.equals(this.getSpeedRegionTypeId(), that.getSpeedRegionTypeId())
               && Objects.equals(this.getSpeedRegionTypeName(), that.getSpeedRegionTypeName())
               && Objects.equals(this.getTimeFormat(), that.getTimeFormat())
               && Objects.equals(this.getUnit(), that.getUnit());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.getSecondSpeed(),
         this.getAbsBikeCategory(),
         this.getAbsBrakeDiscSizeFront(),
         this.getAbsBrakeFoundFront(),
         this.getAbsCalibrationType(),
         this.getAbsBrakeHoseLengthMaster(),
         this.getAbsBrakeHoseLengthCaliper(),
         this.getAbsAssembled(),
         this.getAssistModesAvailBrc(),
         this.getAssistModeConfigurationLocked(),
         this.getAssistModesBdu(),
         this.getBatLockKeyNo(),
         this.getConnectModuleReadiness(),
         this.getRangeExtenderReadiness(),
         this.getSystemId(),
         this.getFrontWheelCircumference(),
         this.getGearRatio(),
         this.getGearSystemId(),
         this.getGearSystemName(),
         this.getHppConfiguration(),
         this.getHppConfigurationCapability(),
         this.getLanguage(),
         this.getLightAvailable(),
         this.getLightConfiguration(),
         this.getLightConfigurationCapability(),
         this.getLightPower(),
         this.getLppConfiguration(),
         this.getLppConfigurationCapability(),
         this.getOemFreeTextField(),
         this.getProductionDate(),
         this.getProductionLine(),
         this.getProductionSite(),
         this.getProductLineId(),
         this.getProductLineName(),
         this.getRearWheelCircumference(),
         this.getSpeedSource(),
         this.getSpeedSourceConfigCapa(),
         this.getSpeedRegionTypeId(),
         this.getSpeedRegionTypeName(),
         this.getTimeFormat(),
         this.getUnit()
      );
   }

   private static class OneDecimalDoubleSerializer extends JsonSerializer<Double> {
      DecimalFormat formatter = ManufactureConfiguration.getFormatter("#0.0");

      public void serialize(Double value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         if (null == value) {
            jgen.writeNull();
         } else {
            jgen.writeNumber(this.formatter.format(value));
         }
      }
   }

   private static class TwoDecimalDoubleSerializer extends JsonSerializer<Double> {
      DecimalFormat formatter = ManufactureConfiguration.getFormatter("#0.00");

      public void serialize(Double value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         if (null == value) {
            jgen.writeNull();
         } else {
            jgen.writeNumber(this.formatter.format(value));
         }
      }
   }
}
