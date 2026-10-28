package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog;

import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
import java.io.Serializable;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import kotlin.Pair;
import org.apache.commons.lang3.ObjectUtils;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class LogEntry extends DatabaseObject implements Serializable {
   private static final long serialVersionUID = -7806736433970165603L;
   protected static final String DEFAULT_STRING = "";
   public static final String TABLE_NAME = "logentry";
   public static final Field<LogEntry, Boolean> _locallyExported = new Field<>("locallyExported");
   public static final Field<LogEntry, Boolean> _cloudlyExported = new Field<>("cloudlyExported");
   public static final Field<LogEntry, Short> _brakeHoseLengthMaster = new Field<>("absBrakeHoseLengthMaster");
   public static final Field<LogEntry, Short> _brakeHoseLengthCaliper = new Field<>("absBrakeHoseLengthCaliper");
   public static final Field<LogEntry, Boolean> _absAssembled = new Field<>("absAssembled");
   public static final Field<LogEntry, TestResultEnum> _frontWheelSensorTest = new Field<>("frontWheelSpeedSensorAssemblyTest");
   public static final Field<LogEntry, TestResultEnum> _rearWheelSensorTest = new Field<>("rearWheelSpeedSensorAssemblyTest");
   public static final Field<LogEntry, EConnectModuleReadiness> _connectModuleReadiness = new Field<>("connectModuleReadiness");
   public static final Field<LogEntry, ManufactureComponent> _connectModuleComponentData_dbId = new Field<>("connectModuleComponentData_dbId");
   public static final Field<LogEntry, Long> _systemId = new Field<>("systemId");
   public static final Field<LogEntry, Boolean> _flashedFromProduction = new Field<>("flashedFromProduction");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   @JsonIgnore
   private boolean locallyExported = false;
   @JsonIgnore
   private boolean cloudlyExported = false;
   @JsonProperty("signature")
   private String signature = "";
   @JsonProperty("sha256")
   private String sha256 = "";
   @JsonProperty("timestamp")
   private String timestamp = "";
   @JsonProperty("flashResult")
   private String flashResult = "";
   @JsonProperty("production")
   private Boolean flashedFromProduction;
   @JsonUnwrapped
   @JsonProperty("bikeData")
   private ManufactureData data = new ManufactureData();
   @JsonUnwrapped
   @JsonProperty
   private ManufactureConfiguration configuration = new ManufactureConfiguration();
   @JsonIgnore
   private ManufactureComponent remoteControlComponentData = null;
   @JsonIgnore
   private ManufactureComponent driveUnitComponentData = null;
   @JsonIgnore
   private ManufactureComponent battery1ComponentData = null;
   @JsonIgnore
   private ManufactureComponent battery2ComponentData = null;
   @JsonIgnore
   private ManufactureComponent battery3ComponentData = null;
   @JsonIgnore
   private ManufactureComponent displayComponentData = null;
   @JsonIgnore
   private ManufactureComponent antiLockBrakeSystemComponentData = null;
   @JsonIgnore
   private ManufactureComponent connectModuleComponentData = null;
   @JsonIgnore
   private Long systemId = null;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public String getSignature() {
      return this.signature;
   }

   public void setSignature(String signature) {
      this.signature = ObjectUtils.defaultIfNull(signature, "");
   }

   public String getSha256() {
      return this.sha256;
   }

   public void setSha256(String sha256) {
      this.sha256 = ObjectUtils.defaultIfNull(sha256, "");
   }

   public boolean isLocallyExported() {
      return this.locallyExported;
   }

   public void setLocallyExported(boolean locallyExported) {
      this.locallyExported = locallyExported;
   }

   public boolean isCloudlyExported() {
      return this.cloudlyExported;
   }

   public void setCloudlyExported(boolean cloudlyExported) {
      this.cloudlyExported = cloudlyExported;
   }

   public String getTimestamp() {
      return this.timestamp;
   }

   public void setTimestamp(String timestamp) {
      this.timestamp = ObjectUtils.defaultIfNull(timestamp, "");
   }

   public Boolean getFlashedFromProduction() {
      return this.flashedFromProduction;
   }

   public void setFlashedFromProduction(Boolean flashedFromProduction) {
      this.flashedFromProduction = flashedFromProduction;
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   public ManufactureData getData() {
      return this.data;
   }

   public void setData(ManufactureData data) {
      if (Objects.isNull(data)) {
         this.data = new ManufactureData();
      } else {
         this.data = data;
      }
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   public ManufactureConfiguration getConfiguration() {
      return this.configuration;
   }

   public void setConfiguration(ManufactureConfiguration configuration) {
      if (Objects.isNull(configuration)) {
         this.configuration = new ManufactureConfiguration();
      } else {
         this.configuration = configuration;
      }
   }

   public String getFlashResult() {
      return this.flashResult;
   }

   public void setFlashResult(String flashResult) {
      this.flashResult = ObjectUtils.defaultIfNull(flashResult, "");
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   public ManufactureComponent getRemoteControlComponentData() {
      return this.remoteControlComponentData;
   }

   public void setRemoteControlComponentData(ManufactureComponent remoteControlComponentData) {
      this.remoteControlComponentData = remoteControlComponentData;
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   public ManufactureComponent getDriveUnitComponentData() {
      return this.driveUnitComponentData;
   }

   public void setDriveUnitComponentData(ManufactureComponent driveUnitComponentData) {
      this.driveUnitComponentData = driveUnitComponentData;
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   public ManufactureComponent getBattery1ComponentData() {
      return this.battery1ComponentData;
   }

   public void setBattery1ComponentData(ManufactureComponent battery1ComponentData) {
      this.battery1ComponentData = battery1ComponentData;
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   public ManufactureComponent getBattery2ComponentData() {
      return this.battery2ComponentData;
   }

   public void setBattery2ComponentData(ManufactureComponent battery2ComponentData) {
      this.battery2ComponentData = battery2ComponentData;
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   public ManufactureComponent getBattery3ComponentData() {
      return this.battery3ComponentData;
   }

   public void setBattery3ComponentData(ManufactureComponent battery3ComponentData) {
      this.battery3ComponentData = battery3ComponentData;
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   public ManufactureComponent getDisplayComponentData() {
      return this.displayComponentData;
   }

   public void setDisplayComponentData(ManufactureComponent displayComponentData) {
      this.displayComponentData = displayComponentData;
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   public ManufactureComponent getAntiLockBrakeSystemComponentData() {
      return this.antiLockBrakeSystemComponentData;
   }

   public void setAntiLockBrakeSystemComponentData(ManufactureComponent antiLockBrakeSystemComponentData) {
      this.antiLockBrakeSystemComponentData = antiLockBrakeSystemComponentData;
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   public ManufactureComponent getConnectModuleComponentData() {
      return this.connectModuleComponentData;
   }

   public void setConnectModuleComponentData(ManufactureComponent connectModuleComponentData) {
      this.connectModuleComponentData = connectModuleComponentData;
   }

   @JsonIgnore
   public Long getSystemId() {
      return this.systemId;
   }

   public void setSystemId(Long systemId) {
      this.systemId = systemId;
   }

   @Transient
   @JsonIgnore
   public ManufactureComponent getComponentData(BikeComponent component) {
      switch (component) {
         case REMOTE_CONTROL:
            return this.remoteControlComponentData;
         case DRIVE_UNIT:
            return this.driveUnitComponentData;
         case BATTERY_1:
            return this.battery1ComponentData;
         case BATTERY_2:
            return this.battery2ComponentData;
         case BATTERY_3:
            return this.battery3ComponentData;
         case DISPLAY:
            return this.displayComponentData;
         case ANTI_LOCK_BRAKE_SYSTEM:
            return this.antiLockBrakeSystemComponentData;
         case CONNECT_MODULE:
            return this.connectModuleComponentData;
         default:
            throw new IllegalArgumentException("Unknown enum member: " + component.name());
      }
   }

   @Transient
   @JsonUnwrapped
   @JsonProperty
   public Map<BikeComponent, ManufactureComponent> getComponents() {
      EnumMap<BikeComponent, ManufactureComponent> result = new EnumMap<>(BikeComponent.class);
      Arrays.stream(BikeComponent.values())
         .map(it -> new Pair<>(it, this.getComponentData(it)))
         .filter(it -> it.getSecond() != null)
         .forEach(it -> result.put(it.getFirst(), it.getSecond()));
      return result;
   }

   public void setComponentData(BikeComponent component, ManufactureComponent data) {
      switch (component) {
         case REMOTE_CONTROL:
            this.remoteControlComponentData = data;
            break;
         case DRIVE_UNIT:
            this.driveUnitComponentData = data;
            break;
         case BATTERY_1:
            this.battery1ComponentData = data;
            break;
         case BATTERY_2:
            this.battery2ComponentData = data;
            break;
         case BATTERY_3:
            this.battery3ComponentData = data;
            break;
         case DISPLAY:
            this.displayComponentData = data;
            break;
         case ANTI_LOCK_BRAKE_SYSTEM:
            this.antiLockBrakeSystemComponentData = data;
            break;
         case CONNECT_MODULE:
            this.connectModuleComponentData = data;
            break;
         default:
            throw new IllegalArgumentException("Unknown enum member: " + component.name());
      }
   }

   protected static ObjectMapper mkChecksumCalculator() {
      ObjectMapper result = DatabaseObject.mkChecksumCalculator();
      result.addMixIn(LogEntry.class, LogEntry.IgnoreComponents.class);
      return result;
   }

   @Override
   public String toString() {
      return new StringJoiner(", ", LogEntry.class.getSimpleName() + "[", "]")
         .add("locallyExported=" + this.locallyExported)
         .add("cloudlyExported=" + this.cloudlyExported)
         .add("signature='" + this.signature + "'")
         .add("sha256='" + this.sha256 + "'")
         .add("timestamp='" + this.timestamp + "'")
         .add("flashResult='" + this.flashResult + "'")
         .add("data=" + this.data)
         .add("configuration=" + this.configuration)
         .add("remoteControlComponentData=" + this.remoteControlComponentData)
         .add("driveUnitComponentData=" + this.driveUnitComponentData)
         .add("battery1ComponentData=" + this.battery1ComponentData)
         .add("battery2ComponentData=" + this.battery2ComponentData)
         .add("battery3ComponentData=" + this.battery3ComponentData)
         .add("displayComponentData=" + this.displayComponentData)
         .add("antiLockBrakeSystemComponentData=" + this.antiLockBrakeSystemComponentData)
         .add("connectModuleComponentData=" + this.connectModuleComponentData)
         .add("flashedFromProduction=" + this.flashedFromProduction)
         .toString();
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof LogEntry logEntry)
            ? false
            : this.isLocallyExported() == logEntry.isLocallyExported()
               && this.isCloudlyExported() == logEntry.isCloudlyExported()
               && Objects.equals(this.getSignature(), logEntry.getSignature())
               && Objects.equals(this.getSha256(), logEntry.getSha256())
               && Objects.equals(this.getTimestamp(), logEntry.getTimestamp())
               && Objects.equals(this.getFlashResult(), logEntry.getFlashResult())
               && Objects.equals(this.getData(), logEntry.getData())
               && Objects.equals(this.getConfiguration(), logEntry.getConfiguration())
               && Objects.equals(this.getRemoteControlComponentData(), logEntry.getRemoteControlComponentData())
               && Objects.equals(this.getDriveUnitComponentData(), logEntry.getDriveUnitComponentData())
               && Objects.equals(this.getBattery1ComponentData(), logEntry.getBattery1ComponentData())
               && Objects.equals(this.getBattery2ComponentData(), logEntry.getBattery2ComponentData())
               && Objects.equals(this.getBattery3ComponentData(), logEntry.getBattery3ComponentData())
               && Objects.equals(this.getDisplayComponentData(), logEntry.getDisplayComponentData())
               && Objects.equals(this.getAntiLockBrakeSystemComponentData(), logEntry.getAntiLockBrakeSystemComponentData())
               && Objects.equals(this.getConnectModuleComponentData(), logEntry.getConnectModuleComponentData())
               && Objects.equals(this.getFlashedFromProduction(), logEntry.getFlashedFromProduction());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.isLocallyExported(),
         this.isCloudlyExported(),
         this.getSignature(),
         this.getSha256(),
         this.getTimestamp(),
         this.getFlashResult(),
         this.getData(),
         this.getConfiguration(),
         this.getRemoteControlComponentData(),
         this.getDriveUnitComponentData(),
         this.getBattery1ComponentData(),
         this.getBattery2ComponentData(),
         this.getBattery3ComponentData(),
         this.getDisplayComponentData(),
         this.getAntiLockBrakeSystemComponentData(),
         this.getConnectModuleComponentData(),
         this.getFlashedFromProduction()
      );
   }

   private interface IgnoreComponents {
      @JsonIgnore
      Map<BikeComponent, ManufactureComponent> getComponents();
   }
}
