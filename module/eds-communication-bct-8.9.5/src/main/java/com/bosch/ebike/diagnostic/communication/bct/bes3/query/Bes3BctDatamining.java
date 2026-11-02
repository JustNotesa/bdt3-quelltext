package com.bosch.ebike.diagnostic.communication.bct.bes3.query;

import com.google.common.base.CaseFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/Bes3BctDatamining;",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;",
         "(Ljava/lang/String;I)V",
         "asBytes",
         "",
         "asInt",
         "",
         "asString",
         "",
         "TOTAL_OPERATION_TIME",
         "NUM_OF_SUCCESSFUL_FINISHED_DISCHARGE_CYCLES",
         "NUM_OF_SUCCESSFUL_FINISHED_MEASUREMENT_CYCLES",
         "NUM_OF_DISCHARGE_CYCLES_STOPPED",
         "NUM_OF_DISCHARGE_CYCLE_ERRORS",
         "NUM_OF_MEASUREMENT_CYCLES_STOPPED",
         "NUM_OF_MEASUREMENT_CYCLE_ERRORS",
         "MAX_BMS_CURRENT_EXT_ADC",
         "MIN_BMS_CURRENT_EXT_ADC",
         "MAX_BMS_CURRENT_INT_ADC",
         "MIN_BMS_CURRENT_INT_ADC",
         "MAX_BMS_VOLTAGE_EXT_ADC",
         "MAX_FAN_VOLTAGE_INT_ADC",
         "MAX_TEMP_SENSOR_1",
         "MIN_TEMP_SENSOR_1",
         "MAX_TEMP_SENSOR_2",
         "MIN_TEMP_SENSOR_2",
         "NUM_OF_STARTED_DISCHARGE_CYCLES",
         "NUM_OF_STARTED_MEASUREMENT_CYCLES",
         "NUM_OF_INTERRUPTED_DISCHARGE_CYCLES_BBP_DISCONNECT",
         "NUM_OF_INTERRUPTED_MEASUREMENT_CYCLES_BBP_DISCONNECT",
         "NUM_OF_MEASUREMENTS_SOC_ZERO_DISCH_VOLTAGE_HIGH",
         "NUM_OF_MEASUREMENTS_DISCH_VOLTAGE_REACHED_SOC_NOT_ZERO",
         "MAX_SOC_END_OF_DISCHARGE_VOLTAGE_REACHED",
         "MAX_VOLTAGE_SOC_ZERO_REACHED",
         "UNKNOWN",
         "eds-communication-bct"
   }
)
public enum Bes3BctDatamining implements QueryPayload {
   TOTAL_OPERATION_TIME,
   NUM_OF_SUCCESSFUL_FINISHED_DISCHARGE_CYCLES,
   NUM_OF_SUCCESSFUL_FINISHED_MEASUREMENT_CYCLES,
   NUM_OF_DISCHARGE_CYCLES_STOPPED,
   NUM_OF_DISCHARGE_CYCLE_ERRORS,
   NUM_OF_MEASUREMENT_CYCLES_STOPPED,
   NUM_OF_MEASUREMENT_CYCLE_ERRORS,
   MAX_BMS_CURRENT_EXT_ADC,
   MIN_BMS_CURRENT_EXT_ADC,
   MAX_BMS_CURRENT_INT_ADC,
   MIN_BMS_CURRENT_INT_ADC,
   MAX_BMS_VOLTAGE_EXT_ADC,
   MAX_FAN_VOLTAGE_INT_ADC,
   MAX_TEMP_SENSOR_1,
   MIN_TEMP_SENSOR_1,
   MAX_TEMP_SENSOR_2,
   MIN_TEMP_SENSOR_2,
   NUM_OF_STARTED_DISCHARGE_CYCLES,
   NUM_OF_STARTED_MEASUREMENT_CYCLES,
   NUM_OF_INTERRUPTED_DISCHARGE_CYCLES_BBP_DISCONNECT,
   NUM_OF_INTERRUPTED_MEASUREMENT_CYCLES_BBP_DISCONNECT,
   NUM_OF_MEASUREMENTS_SOC_ZERO_DISCH_VOLTAGE_HIGH,
   NUM_OF_MEASUREMENTS_DISCH_VOLTAGE_REACHED_SOC_NOT_ZERO,
   MAX_SOC_END_OF_DISCHARGE_VOLTAGE_REACHED,
   MAX_VOLTAGE_SOC_ZERO_REACHED,
   UNKNOWN;

   private static final Bes3BctDatamining[] $VALUES = $values();

   @Override
   public int asInt() {
      return this.ordinal();
   }

   @NotNull
   @Override
   public byte[] asBytes() {
      int index = 0;
      byte[] bytes = new byte[1];

      while (index < 1) {
         int storeIndex = index;
         bytes[storeIndex] = (byte)this.ordinal();
         index++;
      }

      return bytes;
   }

   @NotNull
   @Override
   public String asString() {
      String stringValue = CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, this.name());
      Intrinsics.checkNotNullExpressionValue(stringValue, "UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, name)");
      return stringValue;
   }

   @NotNull
   @Override
   public Object unwrap() {
      return QueryPayload.DefaultImpls.unwrap(this);
   }

   private static final Bes3BctDatamining[] $values() {
      return new Bes3BctDatamining[]{
         TOTAL_OPERATION_TIME,
         NUM_OF_SUCCESSFUL_FINISHED_DISCHARGE_CYCLES,
         NUM_OF_SUCCESSFUL_FINISHED_MEASUREMENT_CYCLES,
         NUM_OF_DISCHARGE_CYCLES_STOPPED,
         NUM_OF_DISCHARGE_CYCLE_ERRORS,
         NUM_OF_MEASUREMENT_CYCLES_STOPPED,
         NUM_OF_MEASUREMENT_CYCLE_ERRORS,
         MAX_BMS_CURRENT_EXT_ADC,
         MIN_BMS_CURRENT_EXT_ADC,
         MAX_BMS_CURRENT_INT_ADC,
         MIN_BMS_CURRENT_INT_ADC,
         MAX_BMS_VOLTAGE_EXT_ADC,
         MAX_FAN_VOLTAGE_INT_ADC,
         MAX_TEMP_SENSOR_1,
         MIN_TEMP_SENSOR_1,
         MAX_TEMP_SENSOR_2,
         MIN_TEMP_SENSOR_2,
         NUM_OF_STARTED_DISCHARGE_CYCLES,
         NUM_OF_STARTED_MEASUREMENT_CYCLES,
         NUM_OF_INTERRUPTED_DISCHARGE_CYCLES_BBP_DISCONNECT,
         NUM_OF_INTERRUPTED_MEASUREMENT_CYCLES_BBP_DISCONNECT,
         NUM_OF_MEASUREMENTS_SOC_ZERO_DISCH_VOLTAGE_HIGH,
         NUM_OF_MEASUREMENTS_DISCH_VOLTAGE_REACHED_SOC_NOT_ZERO,
         MAX_SOC_END_OF_DISCHARGE_VOLTAGE_REACHED,
         MAX_VOLTAGE_SOC_ZERO_REACHED,
         UNKNOWN
      };
   }
}
