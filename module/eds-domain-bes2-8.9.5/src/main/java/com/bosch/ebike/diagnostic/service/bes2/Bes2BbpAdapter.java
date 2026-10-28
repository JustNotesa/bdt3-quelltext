package com.bosch.ebike.diagnostic.service.bes2;

import kotlin.Metadata;
import kotlin.UInt;
import kotlin.UShort;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0006R\u001a\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0006R\u001a\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0006R\u001a\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006R\u001a\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u0006R\u001d\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b \u0010\u0006R\u001a\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0006R\u001d\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u0006R\u001a\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b(\u0010\u0006R\u001a\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b*\u0010\u0006R\u001a\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b,\u0010\u0006R\u001a\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b.\u0010\u0006R\u001a\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b0\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u00061",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
         "batteryCode",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getBatteryCode",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "batteryDeactivation",
         "",
         "getBatteryDeactivation",
         "bmsCellDebalanceThresholdVoltage",
         "",
         "getBmsCellDebalanceThresholdVoltage",
         "chargeCycleCountOff",
         "getChargeCycleCountOff",
         "chargeCycleCountOn",
         "getChargeCycleCountOn",
         "externalStateOfCharge",
         "",
         "getExternalStateOfCharge",
         "internalBatteryVoltage",
         "getInternalBatteryVoltage",
         "maxChargeCurrentMarketingValue",
         "getMaxChargeCurrentMarketingValue",
         "maxPackTemperatureKelvin",
         "getMaxPackTemperatureKelvin",
         "minCellVoltagePowerCycle",
         "getMinCellVoltagePowerCycle",
         "minPackTemperatureKelvin",
         "getMinPackTemperatureKelvin",
         "nominalMarketingEnergyValue",
         "Lkotlin/UShort;",
         "getNominalMarketingEnergyValue",
         "packTemperatureKelvin",
         "getPackTemperatureKelvin",
         "packThermalProtectionDuration",
         "Lkotlin/UInt;",
         "getPackThermalProtectionDuration",
         "partNumber12Digits",
         "",
         "getPartNumber12Digits",
         "providedChargeTotal",
         "getProvidedChargeTotal",
         "providedChargeTotalV2",
         "getProvidedChargeTotalV2",
         "serialNumberLabel",
         "getSerialNumberLabel",
         "stateOfCharge",
         "getStateOfCharge",
         "eds-domain-bes2"
   }
)
public interface Bes2BbpAdapter extends Bes2ComponentAdapter {
   @NotNull
   StateFlow<String> getPartNumber12Digits();

   @NotNull
   StateFlow<String> getSerialNumberLabel();

   @NotNull
   StateFlow<Double> getChargeCycleCountOff();

   @NotNull
   StateFlow<Double> getChargeCycleCountOn();

   @NotNull
   StateFlow<Double> getMaxPackTemperatureKelvin();

   @NotNull
   StateFlow<Double> getMinPackTemperatureKelvin();

   @NotNull
   StateFlow<UInt> getPackThermalProtectionDuration();

   @NotNull
   StateFlow<byte[]> getBatteryCode();

   @NotNull
   StateFlow<Double> getProvidedChargeTotal();

   @NotNull
   StateFlow<Double> getProvidedChargeTotalV2();

   @NotNull
   StateFlow<Double> getInternalBatteryVoltage();

   @NotNull
   StateFlow<Double> getMinCellVoltagePowerCycle();

   @NotNull
   StateFlow<Double> getPackTemperatureKelvin();

   @NotNull
   StateFlow<Byte> getStateOfCharge();

   @NotNull
   StateFlow<Byte> getExternalStateOfCharge();

   @NotNull
   StateFlow<Boolean> getBatteryDeactivation();

   @NotNull
   StateFlow<Double> getBmsCellDebalanceThresholdVoltage();

   @NotNull
   StateFlow<Double> getMaxChargeCurrentMarketingValue();

   @NotNull
   StateFlow<UShort> getNominalMarketingEnergyValue();
}
