package com.bosch.ebike.diagnostic.bdp.domain.service.manufacturelog.logentry.serialize;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.BikeComponent;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import com.fasterxml.jackson.dataformat.csv.CsvSchema.Builder;
import com.fasterxml.jackson.dataformat.csv.CsvSchema.Column;
import java.util.Comparator;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class CsvSchemaProvider {
   public static final char COLUMN_SEPARATOR = ';';
   private CsvSchema schemaWithTitle;
   private CsvSchema schemaWithoutTitle;

   public CsvSchema getManufactureLogSchema(boolean withTitleLine) {
      if (withTitleLine) {
         if (Objects.isNull(this.schemaWithTitle)) {
            this.schemaWithTitle = this.createManufactureLogSchemaAction(true);
         }

         return this.schemaWithTitle;
      } else {
         if (Objects.isNull(this.schemaWithoutTitle)) {
            this.schemaWithoutTitle = this.createManufactureLogSchemaAction(false);
         }

         return this.schemaWithoutTitle;
      }
   }

   public String getHeaderWithNewline() {
      CsvSchema schema = this.getManufactureLogSchema(false);
      return StreamSupport.stream(schema.spliterator(), false)
         .sorted(Comparator.comparing(Column::getIndex))
         .map(Column::getName)
         .collect(Collectors.joining(String.valueOf(';'), "", System.lineSeparator()));
   }

   private CsvSchema createManufactureLogSchemaAction(boolean withTitleLine) {
      Builder builder = CsvSchema.builder();
      this.addNonComponentColumns(builder);
      this.addComponentColumns(builder, BikeComponent.REMOTE_CONTROL.name());
      this.addComponentColumns(builder, BikeComponent.DRIVE_UNIT.name());
      this.addComponentColumns(builder, BikeComponent.BATTERY_1.name());
      this.addComponentColumns(builder, BikeComponent.BATTERY_2.name());
      this.addComponentColumns(builder, BikeComponent.BATTERY_3.name());
      this.addComponentColumns(builder, BikeComponent.DISPLAY.name());
      this.addComponentColumns(builder, BikeComponent.ANTI_LOCK_BRAKE_SYSTEM.name());
      builder.addColumn("absAssembled")
         .addColumn("absBrakeHoseLengthMaster")
         .addColumn("absBrakeHoseLengthCaliper")
         .addColumn("frontWheelSpeedSensorAssemblyTest")
         .addColumn("rearWheelSpeedSensorAssemblyTest")
         .addColumn("connectModuleReadiness");
      this.addComponentColumns(builder, BikeComponent.CONNECT_MODULE.name());
      builder.addColumn("rangeExtenderReadiness");
      builder.addColumn("production");
      builder.addColumn("connectedBleDevices");
      builder.addColumn("oemBikeModelId");
      builder.addColumn("multiPurposePortConfiguration");
      builder.addColumn("multiPurposePortConfigurationCapability");
      builder.addColumn("installationMethod");
      return builder.setUseHeader(withTitleLine).setColumnSeparator(';').setNullValue("").build();
   }

   private void addNonComponentColumns(Builder builder) {
      builder.addColumn("signature")
         .addColumn("sha256")
         .addColumn("timestamp")
         .addColumn("flashResult")
         .addColumn("systemId")
         .addColumn("eBikeId")
         .addColumn("batteryLockKeyNumber")
         .addColumn("oemFreeTextField")
         .addColumn("releaseSetId")
         .addColumn("releaseSetName")
         .addColumn("containerBrandId")
         .addColumn("containerBrandName")
         .addColumn("configurationName")
         .addColumn("datasetId")
         .addColumn("isConfigurationModified")
         .addColumn("productionSite")
         .addColumn("productionLine")
         .addColumn("productionDate")
         .addColumn("productLineName")
         .addColumn("productLineId")
         .addColumn("bikeCategory")
         .addColumn("gearingSystemName")
         .addColumn("gearingSystemId")
         .addColumn("speedRegionTypeName")
         .addColumn("speedRegionTypeId")
         .addColumn("rearWheelCircumference")
         .addColumn("gearRatio")
         .addColumn("speedSource")
         .addColumn("2ndSpeedSourceForSPedelec")
         .addColumn("speedSourceConfigurationCapability")
         .addColumn("lowPowerPortConfiguration")
         .addColumn("lowPowerPortConfigurationCapability")
         .addColumn("highPowerPortConfiguration")
         .addColumn("highPowerPortConfigurationCapability")
         .addColumn("lightAvailable")
         .addColumn("lightConfiguration")
         .addColumn("lightConfigurationCapability")
         .addColumn("lightPower")
         .addColumn("language")
         .addColumn("timeFormat")
         .addColumn("unit")
         .addColumn("frontWheelCircumference")
         .addColumn("absCalibrationType")
         .addColumn("absBrakeFoundationFront")
         .addColumn("absBrakeDiscSizeFront")
         .addColumn("assistanceModeConfigurationLocked")
         .addColumn("assistanceModesInBdu")
         .addColumn("assistanceModesAvailableAtBrc")
         .addColumn("hsmId");
   }

   private void addComponentColumns(Builder builder, String component) {
      builder.addColumn(component + ".productName")
         .addColumn(component + ".partNumber")
         .addColumn(component + ".productCode")
         .addColumn(component + ".serialNumber")
         .addColumn(component + ".dateOfManufacture")
         .addColumn(component + ".hardwareVersion")
         .addColumn(component + ".hardwareSoftwareVersion")
         .addColumn(component + ".softwareVersion")
         .addColumn(component + ".bootloaderSwVersion");
   }
}
