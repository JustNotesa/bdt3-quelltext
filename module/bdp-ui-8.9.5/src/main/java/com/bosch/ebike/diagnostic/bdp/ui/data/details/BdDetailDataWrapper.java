package com.bosch.ebike.diagnostic.bdp.ui.data.details;

import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemPortConfiguration;
import com.bosch.ebike.bes3.messagebus.SpeedManipulationStatus;
import com.bosch.ebike.bes3.messagebus.TimeZone;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfigurationOem;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView.DetailBundle;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailManager;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoList;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.google.inject.Inject;
import com.google.inject.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javafx.beans.property.BooleanProperty;
import kotlin.Pair;

public class BdDetailDataWrapper {
   @Inject
   private Provider<BdDetailManager> detailManagerProvider;
   @Inject
   private BdDetailInfoList detailInfoList;
   @Inject
   private Bus bus;

   private <T> void addWhen(List<BdDetail<?>> bdDetailList, BdDetailManager detailManager, BdDetailInfo<T, ?> detail, boolean condition) {
      if (condition) {
         bdDetailList.add(detailManager.addDataPointWithValue(detail, this.bus.read(detail.getDataPoint())));
      }
   }

   public Pair<List<BdDetail<?>>, BdDetailManager> getBdDetailsList(BooleanProperty isBoschSystemIdErroneous, RoleType currentRole, boolean isCustomerReport) {
      BdDetailManager detailManager = this.detailManagerProvider.get();
      BdDetailInfo<String, String> oemBikeId = this.detailInfoList.getOemBikeId();
      BdDetailInfo<String, String> oemBikeModelId = this.detailInfoList.getOemBikeModelId();
      BdDetailInfo<String, String> oemBrandIdentifier = this.detailInfoList.getOemBrandName();
      BdDetailInfo<DateDDMMYYYY, String> oemManufacturingDate = this.detailInfoList.getOemManufacturingDateOld();
      BdDetailInfo<String, String> oemManufacturingLocation = this.detailInfoList.getOemManufacturingLocation();
      BdDetailInfo<String, String> oemManufacturingLine = this.detailInfoList.getOemManufacturingLine();
      BdDetailInfo<UUID, UUID> systemId = this.detailInfoList.getBikeIdBdu();
      BdDetailInfo<String, String> batteryLockKeyNumber = this.detailInfoList.getBatteryKeyLockNumber();
      BdDetailInfo<SpeedManipulationStatus, BooleanText> tuningFlag = this.detailInfoList.getSpeedManipulationOld();
      BdDetailInfo<Double, Double> frontWheelCircumference = this.detailInfoList.getFrontWheelCircumference();
      BdDetailInfo<Double, Double> rearWheelCircumference = this.detailInfoList.getRearWheelCircumferenceOem();
      BdDetailInfo<Double, Double> rearWheelCircumferenceUser = this.detailInfoList.getRearWheelCircumferenceUser();
      BdDetailInfo<Double, Double> maxGearRatio = this.detailInfoList.getMaximumGearRatio();
      BdDetailInfo<IdentifierAvailableApplication, String> applicationGearshiftCurrent = this.detailInfoList.getApplicationGearshiftCurrentNameOld();
      BdDetailInfo<IdentifierAvailableApplication, String> applicationGearshiftCurrentId = this.detailInfoList.getApplicationGearshiftCurrentIdOld();
      BdDetailInfo<WalkAssistConfigurationOem, BooleanText> walkAssistConfigurableIbd = this.detailInfoList.getWalkAssistConfigurableIbdOld();
      BdDetailInfo<WalkAssistConfiguration, BooleanText> walkAssistEnabledIbd = this.detailInfoList.getWalkAssistEnabledOld();
      BdDetailInfo<WalkAssistConfiguration, Double> maxAssistanceSpeed = this.detailInfoList.getWalkAssistConfigurationMaximumSpeedOld();
      BdDetailInfo<String, String> oemFreeTextField = this.detailInfoList.getOemFreeTextField();
      BdDetailInfo<IdentifierAvailableApplication, String> productLine = this.detailInfoList.getApplicationProductCurrentNameOld();
      BdDetailInfo<IdentifierAvailableApplication, String> applicationProductCurrent = this.detailInfoList.getApplicationProductCurrentIdOld();
      BdDetailInfo<BikeCategoryEnum, String> bikeCategory = this.detailInfoList.getBikeCategoryOld();
      BdDetailInfo<IdentifierAvailableApplication, String> applicationRegioSpeedCurrent = this.detailInfoList.getApplicationRegioSpeedCurrentNameOld();
      BdDetailInfo<IdentifierAvailableApplication, String> applicationRegioSpeedCurrentId = this.detailInfoList.getApplicationRegioSpeedCurrentIdOld();
      BdDetailInfo<String, String> language = this.detailInfoList.getLanguage();
      BdDetailInfo<Timestamp, String> time = this.detailInfoList.getTimeBrcOld();
      BdDetailInfo<TimeFormatEnum, String> timeFormat = this.detailInfoList.getTimeFormatOld();
      BdDetailInfo<TimeZone, String> timeZone = this.detailInfoList.getTimeZoneOld();
      BdDetailInfo<UnitEnum, String> units = this.detailInfoList.getUnitsOld();
      BdDetailInfo<OemPortConfiguration, BooleanText> highPowerPortConfigurableByIbd = this.detailInfoList.getHighPowerPortConfigurableByIbdOld();
      BdDetailInfo<OemPortConfiguration, BooleanText> lowPowerPortConfigurableByIbd = this.detailInfoList.getLowPowerPortConfigurableByIbdOld();
      BdDetailInfo<OemMultiPurposePortConfiguration, BooleanText> multiPurposePortConfigurableByIbd = this.detailInfoList
         .getMultiPurposePortConfigurableByIbdOld();
      BdDetailInfo<Boolean, BooleanText> bikeLightAvailable = this.detailInfoList.getBikeLightAvailable();
      BdDetailInfo<BikeLightConfigurationEnum, String> bikeLightConfiguration = this.detailInfoList.getBikeLightConfigurationOld();
      BdDetailInfo<Double, Double> bikeLightPower = this.detailInfoList.getBikeLightPower();
      BdDetailInfo<BikeLightConfigurationOem, BooleanText> bikeLightConfigurationOem = this.detailInfoList.getBikeLightConfigurableIbdOld();
      BdDetailInfo<Boolean, BooleanText> connectModuleReady = this.detailInfoList.getConnectModuleReady(isCustomerReport, currentRole.isIbd());
      BdDetailInfo<Boolean, BooleanText> rangeExtenderReady = this.detailInfoList.getRangeExtenderReady();
      BdDetailInfo<Boolean, BooleanText> isLockFeatureEnabled = this.detailInfoList.getSystemLockFeatureEnabled();
      BdDetailInfo<Boolean, BooleanText> isLocked = this.detailInfoList.getSystemLocked();
      boolean REPORT_AND_DIAGNOSTIC = true;
      boolean DIAGNOSTIC_ONLY = !isCustomerReport;
      boolean DIAGNOSTIC_OEM_ONLY = DIAGNOSTIC_ONLY
         && (RoleType.OEM == currentRole || RoleType.OEM_OFFLINE == currentRole || RoleType.OEM_WORKER == currentRole);
      ArrayList<BdDetail<?>> bdDetailList = new ArrayList<>();
      this.addWhen(bdDetailList, detailManager, oemBikeId, true);
      this.addWhen(bdDetailList, detailManager, oemBrandIdentifier, true);
      this.addWhen(bdDetailList, detailManager, oemManufacturingDate, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, oemManufacturingLocation, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, oemManufacturingLine, DIAGNOSTIC_OEM_ONLY);
      BdDetail<UUID> systemIdDetail = detailManager.addDataPointWithValue(systemId, this.bus.read(systemId.getDataPoint()));
      systemIdDetail.valueMaxLinesProperty().set(2);
      systemIdDetail.valuePreferNoWordSplitProperty().set(false);
      if (isBoschSystemIdErroneous != null) {
         systemIdDetail.erroneousProperty().bind(isBoschSystemIdErroneous);
      }

      bdDetailList.add(systemIdDetail);
      this.addWhen(bdDetailList, detailManager, oemBikeModelId, true);
      this.addWhen(bdDetailList, detailManager, batteryLockKeyNumber, true);
      this.addWhen(bdDetailList, detailManager, tuningFlag, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, frontWheelCircumference, true);
      this.addWhen(bdDetailList, detailManager, rearWheelCircumference, true);
      this.addWhen(bdDetailList, detailManager, rearWheelCircumferenceUser, true);
      this.addWhen(bdDetailList, detailManager, maxGearRatio, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, applicationGearshiftCurrent, true);
      this.addWhen(bdDetailList, detailManager, applicationGearshiftCurrentId, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, walkAssistConfigurableIbd, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, maxAssistanceSpeed, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, walkAssistEnabledIbd, true);
      this.addWhen(bdDetailList, detailManager, oemFreeTextField, DIAGNOSTIC_OEM_ONLY);
      this.addWhen(bdDetailList, detailManager, productLine, true);
      this.addWhen(bdDetailList, detailManager, applicationProductCurrent, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, bikeCategory, true);
      this.addWhen(bdDetailList, detailManager, applicationRegioSpeedCurrent, true);
      this.addWhen(bdDetailList, detailManager, applicationRegioSpeedCurrentId, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, language, true);
      this.addWhen(bdDetailList, detailManager, time, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, timeFormat, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, timeZone, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, units, true);
      this.addWhen(bdDetailList, detailManager, highPowerPortConfigurableByIbd, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, lowPowerPortConfigurableByIbd, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, multiPurposePortConfigurableByIbd, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, bikeLightAvailable, true);
      this.addWhen(bdDetailList, detailManager, bikeLightConfiguration, true);
      this.addWhen(bdDetailList, detailManager, bikeLightPower, true);
      this.addWhen(bdDetailList, detailManager, bikeLightConfigurationOem, DIAGNOSTIC_ONLY);
      this.addWhen(bdDetailList, detailManager, connectModuleReady, true);
      this.addWhen(bdDetailList, detailManager, rangeExtenderReady, true);
      this.addWhen(bdDetailList, detailManager, isLockFeatureEnabled, true);
      this.addWhen(bdDetailList, detailManager, isLocked, true);
      return new Pair<>(bdDetailList, detailManager);
   }

   public DetailBundle createBundleFromBdDetails(List<BdDetail<?>> bdDetailList) {
      DetailBundle bundle = new DetailBundle();
      bundle.getDetailList().addAll(bdDetailList);
      return bundle;
   }
}
