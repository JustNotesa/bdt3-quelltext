package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDateDisplayMode;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDateTime;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDistanceUnit;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiLanguage;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiPurionBatteryChargeState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiTimeDisplayMode;
import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.UInt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R\u001a\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u001a\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u001a\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006R\u001a\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0006R\u001a\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b!\u0010\u0006R\u001a\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u0006R\u001a\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b&\u0010\u0006R\u001d\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b)\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006*",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BuiAdapter;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
         "dateDisplayMode",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDateDisplayMode;",
         "getDateDisplayMode",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "dateTime",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDateTime;",
         "getDateTime",
         "distanceUnit2xx",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDistanceUnit;",
         "getDistanceUnit2xx",
         "distanceUnit3xx",
         "getDistanceUnit3xx",
         "frontendSoftwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "getFrontendSoftwareVersion",
         "language2xx",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;",
         "getLanguage2xx",
         "language3xx",
         "getLanguage3xx",
         "mapSoftwareVersion",
         "getMapSoftwareVersion",
         "maxSpeed",
         "",
         "getMaxSpeed",
         "nyonBatteryChargeValue",
         "",
         "getNyonBatteryChargeValue",
         "purionBatteryChargeState",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiPurionBatteryChargeState;",
         "getPurionBatteryChargeState",
         "timeDisplayMode",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiTimeDisplayMode;",
         "getTimeDisplayMode",
         "tripDistance",
         "getTripDistance",
         "tripTime",
         "Lkotlin/UInt;",
         "getTripTime",
         "eds-domain-bes2"
   }
)
public interface Bes2BuiAdapter extends Bes2ComponentAdapter {
   @NotNull
   StateFlow<Bes2BuiDistanceUnit> getDistanceUnit2xx();

   @NotNull
   StateFlow<Bes2BuiDistanceUnit> getDistanceUnit3xx();

   @NotNull
   StateFlow<Bes2BuiLanguage> getLanguage2xx();

   @NotNull
   StateFlow<Bes2BuiLanguage> getLanguage3xx();

   @NotNull
   StateFlow<Bes2BuiDateTime> getDateTime();

   @NotNull
   StateFlow<Bes2BuiDateDisplayMode> getDateDisplayMode();

   @NotNull
   StateFlow<Bes2BuiTimeDisplayMode> getTimeDisplayMode();

   @NotNull
   StateFlow<Bes2BuiPurionBatteryChargeState> getPurionBatteryChargeState();

   @NotNull
   StateFlow<Byte> getNyonBatteryChargeValue();

   @NotNull
   StateFlow<Semver> getFrontendSoftwareVersion();

   @NotNull
   StateFlow<Semver> getMapSoftwareVersion();

   @NotNull
   StateFlow<UInt> getTripTime();

   @NotNull
   StateFlow<Double> getTripDistance();

   @NotNull
   StateFlow<Double> getMaxSpeed();
}
