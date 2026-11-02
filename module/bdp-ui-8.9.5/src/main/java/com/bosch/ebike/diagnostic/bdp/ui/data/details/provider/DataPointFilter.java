package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.usb.Bes2BikeConnectionState.DataPoints.Bes2Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3MultiPurposePortConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3OemPortConfiguration;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration;
import com.google.inject.Singleton;
import java.time.Instant;
import java.util.Set;
import java.util.function.Predicate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H0\u0012\u0004\u0012\u00020\b0\u0006\"\u0004\b\u0000\u00100J\u0018\u00101\u001a\u000e\u0012\u0004\u0012\u0002H0\u0012\u0004\u0012\u00020\b0\u0006\"\u0004\b\u0000\u00100J\u0018\u00102\u001a\u000e\u0012\u0004\u0012\u0002H0\u0012\u0004\u0012\u00020\b0\u0006\"\u0004\b\u0000\u00100J\u0012\u00103\u001a\b\u0012\u0004\u0012\u0002H00$\"\u0004\b\u0000\u00100J\u0012\u00104\u001a\b\u0012\u0004\u0012\u0002H00$\"\u0004\b\u0000\u00100R\u001f\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001f\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u001b\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\nR\u001b\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000fR\u001f\u0010\u001e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\nR\u001b\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u000fR\u0019\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001b\u0010(\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u000fR\u0019\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0$\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u001b\u0010-\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u000f\u00a8\u00066",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/DataPointFilter;",
         "",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "absHoseFilter",
         "Lkotlin/Function1;",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
         "getAbsHoseFilter",
         "()Lkotlin/jvm/functions/Function1;",
         "absHoseFilterDependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "getAbsHoseFilterDependencies",
         "()Ljava/util/Set;",
         "bduLockFilterDependencies",
         "getBduLockFilterDependencies",
         "blankFilter",
         "",
         "getBlankFilter",
         "brcLockFilterDependencies",
         "getBrcLockFilterDependencies",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "latestGnssTimestampFilter",
         "",
         "getLatestGnssTimestampFilter",
         "latestGnssTimestampFilterDependencies",
         "getLatestGnssTimestampFilterDependencies",
         "lightAvailableFilter",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfiguration;",
         "getLightAvailableFilter",
         "lightAvailableFilterDependencies",
         "getLightAvailableFilterDependencies",
         "lowHighPowerPortFilter",
         "Ljava/util/function/Predicate;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3OemPortConfiguration;",
         "getLowHighPowerPortFilter",
         "()Ljava/util/function/Predicate;",
         "lowHighPowerPortFilterOldDependencies",
         "getLowHighPowerPortFilterOldDependencies",
         "multiPurposePortFilter",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3MultiPurposePortConfiguration;",
         "getMultiPurposePortFilter",
         "multiPurposePortFilterOldDependencies",
         "getMultiPurposePortFilterOldDependencies",
         "getBduLockFilter",
         "T",
         "getBrcLockFilter",
         "getLightAvailableFilterOld",
         "getLowHighPowerPortFilterOld",
         "getMultiPurposePortFilterOld",
         "Companion",
         "bdp-ui"
   }
)
public final class DataPointFilter {
   @NotNull
   public static final DataPointFilter.Companion Companion = new DataPointFilter.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final Function1<String, FilterResult> blankFilter;
   @NotNull
   private final Function1<Bes3BikeLightConfiguration, FilterResult> lightAvailableFilter;
   @NotNull
   private final Set<DataPoint<?>> lightAvailableFilterDependencies;
   @NotNull
   private final Function1<Integer, FilterResult> absHoseFilter;
   @NotNull
   private final Set<DataPoint<?>> absHoseFilterDependencies;
   @NotNull
   private final Set<DataPoint<?>> bduLockFilterDependencies;
   @NotNull
   private final Set<DataPoint<?>> brcLockFilterDependencies;
   @NotNull
   private final Function1<Long, FilterResult> latestGnssTimestampFilter;
   @NotNull
   private final Set<DataPoint<?>> latestGnssTimestampFilterDependencies;
   @NotNull
   private final Set<DataPoint<?>> lowHighPowerPortFilterOldDependencies;
   @NotNull
   private final Predicate<Bes3OemPortConfiguration> lowHighPowerPortFilter;
   @NotNull
   private final Set<DataPoint<?>> multiPurposePortFilterOldDependencies;
   @NotNull
   private final Predicate<Bes3MultiPurposePortConfiguration> multiPurposePortFilter;
   @NotNull
   private static final Instant YEAR_2000;

   @Inject
   public DataPointFilter(@NotNull Bus bus) {
      super();
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.bus = bus;
      this.blankFilter = DataPointFilter.blankFilter$1.INSTANCE;
      this.lightAvailableFilter = DataPointFilter.lightAvailableFilter$1.INSTANCE;
      DataPoint[] lightAvailableDataPoints = new DataPoint[]{DriveUnit.INSTANCE.getDataPoints().getBikeLightAvailable(), Bes2Bike.INSTANCE};
      this.lightAvailableFilterDependencies = SetsKt.setOf(lightAvailableDataPoints);
      this.absHoseFilter = new DataPointFilter.absHoseFilter$1(this);
      this.absHoseFilterDependencies = SetsKt.setOf(AntiLockBrakeSystem.INSTANCE.getDataPoints().getAbsCalibrationType());
      this.bduLockFilterDependencies = SetsKt.setOf(DriveUnit.INSTANCE.getDataPoints().getFeaturePropertiesRelease1());
      this.brcLockFilterDependencies = SetsKt.setOf(RemoteControl.INSTANCE.getDataPoints().getFeaturePropertiesRelease2());
      this.latestGnssTimestampFilter = DataPointFilter.latestGnssTimestampFilter$1.INSTANCE;
      this.latestGnssTimestampFilterDependencies = SetsKt.emptySet();
      this.lowHighPowerPortFilterOldDependencies = SetsKt.setOf(DriveUnit.INSTANCE.getDataPoints().getProductCode());
      this.lowHighPowerPortFilter = DataPointFilter::lowHighPowerPortFilter$lambda$1;
      this.multiPurposePortFilterOldDependencies = SetsKt.setOf(DriveUnit.INSTANCE.getDataPoints().getProductCode());
      this.multiPurposePortFilter = DataPointFilter::multiPurposePortFilter$lambda$3;
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final Function1<String, FilterResult> getBlankFilter() {
      return this.blankFilter;
   }

   @NotNull
   public final <T> Function1<T, FilterResult> getLightAvailableFilterOld() {
      return (Function1<T, FilterResult>)(new DataPointFilter.getLightAvailableFilterOld$1<>(this));
   }

   @NotNull
   public final Function1<Bes3BikeLightConfiguration, FilterResult> getLightAvailableFilter() {
      return this.lightAvailableFilter;
   }

   @NotNull
   public final Set<DataPoint<?>> getLightAvailableFilterDependencies() {
      return this.lightAvailableFilterDependencies;
   }

   @NotNull
   public final Function1<Integer, FilterResult> getAbsHoseFilter() {
      return this.absHoseFilter;
   }

   @NotNull
   public final Set<DataPoint<?>> getAbsHoseFilterDependencies() {
      return this.absHoseFilterDependencies;
   }

   @NotNull
   public final <T> Function1<T, FilterResult> getBduLockFilter() {
      return (Function1<T, FilterResult>)(new DataPointFilter.getBduLockFilter$1<>(this));
   }

   @NotNull
   public final Set<DataPoint<?>> getBduLockFilterDependencies() {
      return this.bduLockFilterDependencies;
   }

   @NotNull
   public final <T> Function1<T, FilterResult> getBrcLockFilter() {
      return (Function1<T, FilterResult>)(new DataPointFilter.getBrcLockFilter$1<>(this));
   }

   @NotNull
   public final Set<DataPoint<?>> getBrcLockFilterDependencies() {
      return this.brcLockFilterDependencies;
   }

   @NotNull
   public final Function1<Long, FilterResult> getLatestGnssTimestampFilter() {
      return this.latestGnssTimestampFilter;
   }

   @NotNull
   public final Set<DataPoint<?>> getLatestGnssTimestampFilterDependencies() {
      return this.latestGnssTimestampFilterDependencies;
   }

   @NotNull
   public final <T> Predicate<T> getLowHighPowerPortFilterOld() {
      return it -> DataPointFilter.getLowHighPowerPortFilterOld$lambda$0(this, it);
   }

   @NotNull
   public final Set<DataPoint<?>> getLowHighPowerPortFilterOldDependencies() {
      return this.lowHighPowerPortFilterOldDependencies;
   }

   @NotNull
   public final Predicate<Bes3OemPortConfiguration> getLowHighPowerPortFilter() {
      return this.lowHighPowerPortFilter;
   }

   @NotNull
   public final <T> Predicate<T> getMultiPurposePortFilterOld() {
      return it -> DataPointFilter.getMultiPurposePortFilterOld$lambda$2(this, it);
   }

   @NotNull
   public final Set<DataPoint<?>> getMultiPurposePortFilterOldDependencies() {
      return this.multiPurposePortFilterOldDependencies;
   }

   @NotNull
   public final Predicate<Bes3MultiPurposePortConfiguration> getMultiPurposePortFilter() {
      return this.multiPurposePortFilter;
   }

   private static final boolean getLowHighPowerPortFilterOld$lambda$0(DataPointFilter this$0, Object it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return !Bike.hasMultiPurposePort(this$0.bus.read(DriveUnit.INSTANCE.getDataPoints().getProductCode()));
   }

   private static final boolean lowHighPowerPortFilter$lambda$1(Bes3OemPortConfiguration it) {
      return !Bike.hasMultiPurposePort(it != null ? it.getProductCode() : null);
   }

   private static final boolean getMultiPurposePortFilterOld$lambda$2(DataPointFilter this$0, Object it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return Bike.hasMultiPurposePort(this$0.bus.read(DriveUnit.INSTANCE.getDataPoints().getProductCode()));
   }

   private static final boolean multiPurposePortFilter$lambda$3(Bes3MultiPurposePortConfiguration it) {
      return Bike.hasMultiPurposePort(it != null ? it.getProductCode() : null);
   }

   public static final Instant access$getYEAR_2000$cp() {
      return YEAR_2000;
   }

   static {
      Instant year2000Instant = Instant.ofEpochSecond(946684800L);
      Intrinsics.checkNotNullExpressionValue(year2000Instant, "ofEpochSecond(946684800)");
      YEAR_2000 = year2000Instant;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/DataPointFilter$Companion;",
            "",
            "()V",
            "YEAR_2000",
            "Ljava/time/Instant;",
            "getYEAR_2000",
            "()Ljava/time/Instant;",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Instant getYEAR_2000() {
         return DataPointFilter.access$getYEAR_2000$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
            "it",
            "",
            "invoke",
            "(Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;"
      }
   )
   static final class absHoseFilter$1 extends Lambda<FilterResult> implements Function1<Integer, FilterResult> {
      final DataPointFilter this$0;

      absHoseFilter$1(DataPointFilter $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final FilterResult invoke(@Nullable Integer it) {
         String absCalibrationType = this.this$0.getBus().read(AntiLockBrakeSystem.INSTANCE.getDataPoints().getAbsCalibrationType());
         return CalibrationType.hasBrakeHoses(absCalibrationType) ? FilterResult.PASSED : FilterResult.NOT_APPLICABLE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;", "str", "", "invoke"}
   )
   static final class blankFilter$1 extends Lambda<FilterResult> implements Function1<String, FilterResult> {
      public static final DataPointFilter.blankFilter$1 INSTANCE = new DataPointFilter.blankFilter$1();

      blankFilter$1() {
         super(1);
      }

      @NotNull
      public final FilterResult invoke(@Nullable String str) {
         return StringUtils.isBlank(str) ? FilterResult.NOT_AVAILABLE : FilterResult.PASSED;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
            "T",
            "it",
            "invoke",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;"
      }
   )
   static final class getBduLockFilter$1<T> extends Lambda<FilterResult> implements Function1<T, FilterResult> {
      final DataPointFilter this$0;

      getBduLockFilter$1(DataPointFilter $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final FilterResult invoke(T it) {
         DriveUnitFeaturePropertiesRelease1 duFeatureProperties = this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getFeaturePropertiesRelease1());
         return duFeatureProperties != null && duFeatureProperties.getComponentLockingSupport() ? FilterResult.PASSED : FilterResult.NOT_AVAILABLE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
            "T",
            "it",
            "invoke",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;"
      }
   )
   static final class getBrcLockFilter$1<T> extends Lambda<FilterResult> implements Function1<T, FilterResult> {
      final DataPointFilter this$0;

      getBrcLockFilter$1(DataPointFilter $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final FilterResult invoke(T it) {
         RemoteControlFeaturePropertiesRelease2 duFeatureProperties = this.this$0
            .getBus()
            .read(RemoteControl.INSTANCE.getDataPoints().getFeaturePropertiesRelease2());
         return duFeatureProperties != null && duFeatureProperties.getSystemLocking() ? FilterResult.PASSED : FilterResult.NOT_AVAILABLE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
            "T",
            "it",
            "invoke",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;"
      }
   )
   static final class getLightAvailableFilterOld$1<T> extends Lambda<FilterResult> implements Function1<T, FilterResult> {
      final DataPointFilter this$0;

      getLightAvailableFilterOld$1(DataPointFilter $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final FilterResult invoke(T it) {
         FilterResult filterResult;
         if (Boolean.valueOf(true).equals(this.this$0.getBus().read(Bes2Bike.INSTANCE))) {
            filterResult = FilterResult.PASSED;
         } else {
            Boolean lightAvailable = this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getBikeLightAvailable());
            filterResult = Intrinsics.areEqual(true, lightAvailable) ? FilterResult.PASSED : FilterResult.NOT_APPLICABLE;
         }

         return filterResult;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
            "value",
            "",
            "invoke",
            "(Ljava/lang/Long;)Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;"
      }
   )
   static final class latestGnssTimestampFilter$1 extends Lambda<FilterResult> implements Function1<Long, FilterResult> {
      public static final DataPointFilter.latestGnssTimestampFilter$1 INSTANCE = new DataPointFilter.latestGnssTimestampFilter$1();

      latestGnssTimestampFilter$1() {
         super(1);
      }

      @NotNull
      public final FilterResult invoke(@Nullable Long value) {
         if (value == null) {
            return FilterResult.NOT_AVAILABLE;
         }

         Instant instant = Instant.ofEpochSecond(value, 0L);
         return instant.isBefore(DataPointFilter.Companion.getYEAR_2000()) ? FilterResult.NOT_AVAILABLE : FilterResult.PASSED;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/FilterResult;",
            "it",
            "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfiguration;",
            "invoke"
      }
   )
   static final class lightAvailableFilter$1 extends Lambda<FilterResult> implements Function1<Bes3BikeLightConfiguration, FilterResult> {
      public static final DataPointFilter.lightAvailableFilter$1 INSTANCE = new DataPointFilter.lightAvailableFilter$1();

      lightAvailableFilter$1() {
         super(1);
      }

      @NotNull
      public final FilterResult invoke(@Nullable Bes3BikeLightConfiguration it) {
         Boolean lightAvailable = it != null ? it.getLightAvailable() : null;
         return Intrinsics.areEqual(true, lightAvailable) ? FilterResult.PASSED : FilterResult.NOT_APPLICABLE;
      }
   }
}
