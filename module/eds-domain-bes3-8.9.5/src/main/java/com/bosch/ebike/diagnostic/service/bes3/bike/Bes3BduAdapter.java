package com.bosch.ebike.diagnostic.service.bes3.bike;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BduApplicationWithName;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BduAssistMode;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.OemSpeedSourceConfiguration;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.PowerPortsConfigurable;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfigurationEnum;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3OemBikeLightConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R\u001a\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0006R\u001a\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u0006R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u0006R\u0018\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0006R\u001a\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b!\u0010\u0006R\u0018\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b#\u0010\u0006R\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u0006R\u001a\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b'\u0010\u0006R\u0018\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b)\u0010\u0006R\u001a\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b,\u0010\u0006R\u001a\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b/\u0010\u0006R\u001a\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b1\u0010\u0006R\u001a\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b3\u0010\u0006R\u001a\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b6\u0010\u0006R\u001a\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b9\u0010\u0006R\u001a\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b;\u0010\u0006R\u0018\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b=\u0010\u0006R\u001a\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b?\u0010\u0006R\u001a\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bA\u0010\u0006\u00a8\u0006B",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BduAdapter;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3ComponentAdapter;",
         "addingAssistModesLocked",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "",
         "getAddingAssistModesLocked",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "assistModes",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BduAssistMode;",
         "getAssistModes",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "bikeCategory",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeCategory;",
         "getBikeCategory",
         "bikeLightAvailable",
         "getBikeLightAvailable",
         "bikeLightConfiguration",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;",
         "getBikeLightConfiguration",
         "bikeLightConfigurationOem",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3OemBikeLightConfiguration;",
         "getBikeLightConfigurationOem",
         "bikeLightPower",
         "",
         "getBikeLightPower",
         "connectModuleReady",
         "getConnectModuleReady",
         "frontAntiLockBrakeSystemConfigured",
         "getFrontAntiLockBrakeSystemConfigured",
         "gearshiftApplicationAvailable",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BduApplicationWithName;",
         "getGearshiftApplicationAvailable",
         "highPowerPortActive",
         "getHighPowerPortActive",
         "lowPowerPortActive",
         "getLowPowerPortActive",
         "maximumGearRatio",
         "getMaximumGearRatio",
         "multiPurposePortConfigurableIbd",
         "getMultiPurposePortConfigurableIbd",
         "multiPurposePortStatus",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;",
         "getMultiPurposePortStatus",
         "oemBrandIdentifier",
         "",
         "getOemBrandIdentifier",
         "oemBrandName",
         "getOemBrandName",
         "oemManufacturingLocation",
         "getOemManufacturingLocation",
         "oemSpeedSourceConfiguration",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/OemSpeedSourceConfiguration;",
         "getOemSpeedSourceConfiguration",
         "powerPortsConfigurable",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/PowerPortsConfigurable;",
         "getPowerPortsConfigurable",
         "productApplicationAvailable",
         "getProductApplicationAvailable",
         "rangeExtenderReady",
         "getRangeExtenderReady",
         "rearWheelCircumferenceOem",
         "getRearWheelCircumferenceOem",
         "regioSpeedApplicationAvailable",
         "getRegioSpeedApplicationAvailable",
         "eds-domain-bes3"
   }
)
public interface Bes3BduAdapter extends Bes3ComponentAdapter {
   @NotNull
   BikeState<Boolean> getFrontAntiLockBrakeSystemConfigured();

   @NotNull
   BikeState<Boolean> getConnectModuleReady();

   @NotNull
   BikeState<Boolean> getRangeExtenderReady();

   @NotNull
   BikeState<Double> getMaximumGearRatio();

   @NotNull
   BikeState<OemSpeedSourceConfiguration> getOemSpeedSourceConfiguration();

   @NotNull
   BikeState<Bes3BikeCategory> getBikeCategory();

   @NotNull
   BikeState<BduApplicationWithName> getProductApplicationAvailable();

   @NotNull
   BikeState<BduApplicationWithName> getRegioSpeedApplicationAvailable();

   @NotNull
   BikeState<BduApplicationWithName> getGearshiftApplicationAvailable();

   @NotNull
   StateFlow<List<BduAssistMode>> getAssistModes();

   @NotNull
   BikeState<Boolean> getAddingAssistModesLocked();

   @NotNull
   BikeState<Bes3OemBikeLightConfiguration> getBikeLightConfigurationOem();

   @NotNull
   BikeState<Bes3BikeLightConfigurationEnum> getBikeLightConfiguration();

   @NotNull
   BikeState<Boolean> getBikeLightAvailable();

   @NotNull
   BikeState<Double> getBikeLightPower();

   @NotNull
   BikeState<String> getOemManufacturingLocation();

   @NotNull
   BikeState<String> getOemBrandIdentifier();

   @NotNull
   BikeState<String> getOemBrandName();

   @NotNull
   BikeState<Double> getRearWheelCircumferenceOem();

   @NotNull
   BikeState<Boolean> getMultiPurposePortConfigurableIbd();

   @NotNull
   BikeState<MultiPurposePortStatus> getMultiPurposePortStatus();

   @NotNull
   BikeState<Boolean> getLowPowerPortActive();

   @NotNull
   BikeState<Boolean> getHighPowerPortActive();

   @NotNull
   BikeState<PowerPortsConfigurable> getPowerPortsConfigurable();
}
