package com.bosch.ebike.diagnostic.base.domain.bike.service.bike;

import org.jetbrains.annotations.Nullable;
import java.util.stream.Stream;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration.Builder;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistModeMut;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress.WithTimeout;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javax.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty1;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012JC\u0010\u0013\u001a\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0004\u0012\u00020\u0016\u0012\u0002\b\u00030\u00150\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u001e\u0010\u0019\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0004\u0012\u00020\u0016\u0012\u0002\b\u00030\u00150\u00140\u001aH\u0082\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/IbdConfigurationApplier;",
         "",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "taskFactory",
         "Lcom/bosch/ebike/diagnostic/common/common/concurrent/TaskFactory;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/common/common/concurrent/TaskFactory;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "getTaskFactory",
         "()Lcom/bosch/ebike/diagnostic/common/common/concurrent/TaskFactory;",
         "configureBike",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BikeConfigurationData;",
         "onlyIf",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "condition",
         "",
         "f",
         "Lkotlin/Function0;",
         "domain-bike"
   }
)
@ExperimentalUnsignedTypes
public final class IbdConfigurationApplier {
   @NotNull
   private final Bus bus;
   @NotNull
   private final TaskFactory taskFactory;
   @NotNull
   private final Settings settings;

   @Inject
   public IbdConfigurationApplier(@NotNull Bus bus, @NotNull TaskFactory taskFactory, @NotNull Settings settings) {
      super();
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(taskFactory, "taskFactory");
      Intrinsics.checkNotNullParameter(settings, "settings");
      this.bus = bus;
      this.taskFactory = taskFactory;
      this.settings = settings;
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final TaskFactory getTaskFactory() {
      return this.taskFactory;
   }

   @NotNull
   public final Settings getSettings() {
      return this.settings;
   }

   @NotNull
   public final SubscribableProgress configureBike(@NotNull BikeConfigurationData config) throws NullPointerException {
      Intrinsics.checkNotNullParameter(config, "config");
      DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
      RemoteControlDataPoints brcDps = RemoteControl.INSTANCE.getDataPoints();
      Builder walkAssistConfig = WalkAssistConfiguration.newBuilder();
      walkAssistConfig.setEnabled(Intrinsics.areEqual(config.getWalkAssistanceEnabled(), true));
      if (config.getWalkAssistanceSpeed() != null && Intrinsics.areEqual(config.getWalkAssistanceEnabled(), true)) {
         double var10001 = 100;
         Double var10002 = config.getWalkAssistanceSpeed();
         Intrinsics.checkNotNull(var10002);
         walkAssistConfig.setMaximumSpeed((int)(var10001 * var10002));
      }

      boolean hasMpp = Bike.hasMultiPurposePort(this.bus.read(duDps.getProductCode()));
      CompletableFuture[] result = new CompletableFuture[14];
      CompletableFuture[] var10000 = result;
      byte var126 = 0;
      boolean condition$iv = !hasMpp && Intrinsics.areEqual(config.getLowPowerPortConfigurableIbd(), true);
      int $i$f$onlyIf = 0;
      CompletableFuture var148;
      if (condition$iv) {
         byte var17 = 0;
         CompletableFuture[] var16 = result;
         int $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$1 = 0;
         Bus var105 = this.bus;
         Method var127 = duDps.getLowPowerPortActive().getSet();
         var var148$s = config.getLowPowerPortStatus();
         Intrinsics.checkNotNull(var148$s);
         CompletableFuture var18 = var105.rpcAsyncNative(var127, var148$s.getValue());
         var10000 = var16;
         var126 = var17;
         var148 = var18;
      } else {
         var148 = CompletableFuture.<Either>completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(var148, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      var10000[var126] = var148;
      var10000 = result;
      var126 = 1;
      condition$iv = !hasMpp && Intrinsics.areEqual(config.getHighPowerPortConfigurableIbd(), true);
      $i$f$onlyIf = 0;
      if (condition$iv) {
         byte var79 = 1;
         CompletableFuture[] var66 = result;
         int $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$2 = 0;
         Bus var107 = this.bus;
         Method var129 = duDps.getHighPowerPortActive().getSet();
         var var148$s = config.getHighPowerPortStatus();
         Intrinsics.checkNotNull(var148$s);
         CompletableFuture var92 = var107.rpcAsyncNative(var129, var148$s.getValue());
         var10000 = var66;
         var126 = var79;
         var148 = var92;
      } else {
         var148 = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(var148, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      var10000[var126] = var148;
      var10000 = result;
      var126 = 2;
      condition$iv = hasMpp && Intrinsics.areEqual(config.getMultiPurposePortConfigurableIbd(), true);
      $i$f$onlyIf = 0;
      if (condition$iv) {
         byte var80 = 2;
         CompletableFuture[] var67 = result;
         int $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$3 = 0;
         Bus var109 = this.bus;
         Method var131 = duDps.getMultiPurposePortStatus().getSet();
         MultiPurposePortStatus var151 = config.getMultiPurposePortStatus();
         Intrinsics.checkNotNull(var151);
         CompletableFuture var93 = var109.rpcAsyncNative(var131, var151.getMbValue());
         var10000 = var67;
         var126 = var80;
         var148 = var93;
      } else {
         var148 = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(var148, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      var10000[var126] = var148;
      var10000 = result;
      var126 = 3;
      condition$iv = Intrinsics.areEqual(config.getLightConfigurableIbd(), true);
      $i$f$onlyIf = 0;
      if (condition$iv) {
         byte var81 = 3;
         CompletableFuture[] var68 = result;
         int $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$4 = 0;
         CompletableFuture var94 = this.bus.rpcAsyncNative(duDps.getBikeLightAvailable().getSet(), Intrinsics.areEqual(config.getLightAttached(), true));
         var10000 = var68;
         var126 = var81;
         var148 = var94;
      } else {
         var148 = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(var148, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      var10000[var126] = var148;
      var10000 = result;
      var126 = 4;
      condition$iv = Intrinsics.areEqual(config.getLightConfigurableIbd(), true) && Intrinsics.areEqual(config.getLightAttached(), true);
      $i$f$onlyIf = 0;
      if (condition$iv) {
         byte var82 = 4;
         CompletableFuture[] var69 = result;
         int $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$5 = 0;
         Bus var112 = this.bus;
         Method var134 = duDps.getBikeLightConfiguration().getSet();
         BikeLightConfigurationEnum var154 = config.getLightStatus();
         Intrinsics.checkNotNull(var154);
         CompletableFuture var95 = var112.rpcAsyncNative(var134, var154);
         var10000 = var69;
         var126 = var82;
         var148 = var95;
      } else {
         var148 = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(var148, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      var10000[var126] = var148;
      var10000 = result;
      var126 = 5;
      condition$iv = Intrinsics.areEqual(config.getLightConfigurableIbd(), true) && Intrinsics.areEqual(config.getLightAttached(), true);
      $i$f$onlyIf = 0;
      if (condition$iv) {
         byte var83 = 5;
         CompletableFuture[] var70 = result;
         int $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$6 = 0;
         Bus var114 = this.bus;
         Method var136 = duDps.getBikeLightPower().getSet();
         Double var156 = config.getLightPower();
         Intrinsics.checkNotNull(var156);
         CompletableFuture var96 = var114.rpcAsyncNative(var136, var156);
         var10000 = var70;
         var126 = var83;
         var148 = var96;
      } else {
         var148 = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(var148, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      var10000[var126] = var148;
      condition$iv = true;
      $i$f$onlyIf = 0;
      byte var84 = 6;
      CompletableFuture[] var71 = result;
      int $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$7 = 0;
      Bus var115 = this.bus;
      Method var137 = brcDps.getLanguage().getSet();
      String var158 = config.getDisplayLanguage();
      Intrinsics.checkNotNull(var158);
      CompletableFuture var97 = var115.rpcAsyncNative(var137, var158);
      var71[var84] = var97;
      condition$iv = true;
      $i$f$onlyIf = 0;
      var84 = 7;
      var71 = result;
      $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$7 = 0;
      Bus var116 = this.bus;
      Method var138 = brcDps.getTimeFormat().getSet();
      TimeFormatEnum var159 = config.getTimeFormat();
      Intrinsics.checkNotNull(var159);
      var97 = var116.rpcAsyncNative(var138, var159);
      var71[var84] = var97;
      condition$iv = true;
      $i$f$onlyIf = 0;
      var84 = 8;
      var71 = result;
      $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$7 = 0;
      Bus var117 = this.bus;
      Method var139 = brcDps.getUnits().getSet();
      UnitEnum var160 = config.getLengthUnit();
      Intrinsics.checkNotNull(var160);
      var97 = var117.rpcAsyncNative(var139, var160);
      var71[var84] = var97;
      condition$iv = true;
      $i$f$onlyIf = 0;
      var84 = 9;
      var71 = result;
      $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$7 = 0;
      Bus var118 = this.bus;
      Method var140 = duDps.getBatteryKeyLockNumber().getSet();
      String var161 = config.getBatteryKeyLockNumber();
      Intrinsics.checkNotNull(var161);
      var97 = var118.rpcAsyncNative(var140, var161);
      var71[var84] = var97;
      var10000 = result;
      var126 = 10;
      condition$iv = Intrinsics.areEqual(config.getWalkAssistanceAllowed(), true);
      $i$f$onlyIf = 0;
      if (condition$iv) {
         var84 = 10;
         var71 = result;
         $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$7 = 0;
         Bus var120 = this.bus;
         Method var142 = duDps.getWalkAssistConfiguration().getSet();
         WalkAssistConfiguration var162 = walkAssistConfig.build();
         Intrinsics.checkNotNullExpressionValue(var162, "walkAssistConfig.build()");
         var97 = var120.rpcAsyncNative(var142, var162);
         var10000 = var71;
         var126 = var84;
         var148 = var97;
      } else {
         var148 = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(var148, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      var10000[var126] = var148;
      condition$iv = true;
      $i$f$onlyIf = 0;
      var84 = 11;
      var71 = result;
      $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$7 = 0;
      Bus var121 = this.bus;
      Method var143 = duDps.getRearWheelCircumferenceUser().getSet();
      Double var164 = config.getCurAdjustedWheelCircumference();
      Intrinsics.checkNotNull(var164);
      var97 = var121.rpcAsyncNative(var143, var164);
      var71[var84] = var97;
      var10000 = result;
      var126 = 12;
      condition$iv = Intrinsics.areEqual(config.getStartupAssistModeConfigurable(), true);
      $i$f$onlyIf = 0;
      if (condition$iv) {
         var84 = 12;
         var71 = result;
         $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$7 = 0;
         Bus var123 = this.bus;
         Method var145 = duDps.getStartAssistModeConfiguration().getSet();
         StartAssistModePositionEnum var165 = config.getStartupAssistMode();
         Intrinsics.checkNotNull(var165);
         var97 = var123.rpcAsyncNative(var145, var165);
         var10000 = var71;
         var126 = var84;
         var148 = var97;
      } else {
         var148 = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(var148, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      var10000[var126] = var148;
      condition$iv = true;
      $i$f$onlyIf = 0;
      var84 = 13;
      var71 = result;
      $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$7 = 0;
      Bus var124 = this.bus;
      Method var146 = duDps.getActiveAssistModes().getSet();
      Stream var$stream = config.getAssistModes().stream();
      KMutableProperty1 var$tmp0 = (KMutableProperty1)IbdConfigurationApplier.configureBike$futures$14$future$1.INSTANCE;
      Stream var$filtered = var$stream.filter(x$0 -> IbdConfigurationApplier.configureBike$lambda$17$lambda$13(var$tmp0, (IbdAssistModeMut)x$0));
      KProperty1 var$tmp1 = (KProperty1)IbdConfigurationApplier.configureBike$futures$14$future$2.INSTANCE;
      Object var148$set = var$filtered
         .map(x$0 -> IbdConfigurationApplier.configureBike$lambda$17$lambda$14(var$tmp1, (IbdAssistModeMut)x$0))
         .collect(Collectors.toSet());
      Intrinsics.checkNotNullExpressionValue(var148$set, "config.assistModes\n     \u2026llect(Collectors.toSet())");
      CompletableFuture future = var124.rpcAsyncNative(var146, var148$set);
      CompletableFuture var125 = future.thenCompose(x$0 -> IbdConfigurationApplier.configureBike$lambda$17$lambda$16(this, (Either)x$0));
      Intrinsics.checkNotNullExpressionValue(var125, "future.thenCompose {\n   \u2026se)\n          }\n        }");
      var97 = var125;
      var71[var84] = var97;
      List futures = CollectionsKt.listOf(result);
      SubscribableProgress resultx = new SubscribableProgress();
      double progressPerFuture = 0.99 / futures.size();
      Iterable $this$forEach$iv = futures;
      $i$a$$onlyIf$IbdConfigurationApplier$configureBike$futures$7 = 0;

      for (Object element$iv : $this$forEach$iv) {
         CompletableFuture futurex = (CompletableFuture)element$iv;
         int $i$a$$forEach$IbdConfigurationApplier$configureBike$1 = 0;
         futurex.whenComplete((x$0, x$1) -> IbdConfigurationApplier.configureBike$lambda$20$lambda$19(resultx, progressPerFuture, (Either)x$0, (Throwable)x$1));
      }

      Collection $this$toTypedArray$iv = futures;
      int $i$f$toTypedArray = 0;
      Collection thisCollection$iv = $this$toTypedArray$iv;
      CompletableFuture[] var47 = (CompletableFuture[])thisCollection$iv.toArray(new CompletableFuture[0]);
      CompletableFuture.allOf(Arrays.copyOf(var47, var47.length)).whenComplete((x$0, x$1) -> IbdConfigurationApplier.configureBike$lambda$21(resultx, (Void)x$0, (Throwable)x$1));
      return new WithTimeout(this.taskFactory, resultx, this.settings.get(Setting.TimeoutIbdConfiguration).longValue());
   }

   private final CompletableFuture<? extends Either<ErrorResult, ?>> onlyIf(
      boolean condition, Function0<? extends CompletableFuture<? extends Either<ErrorResult, ?>>> f
   ) {
      int $i$f$onlyIf = 0;
      CompletableFuture var10000;
      if (condition) {
         var10000 = (CompletableFuture)f.invoke();
      } else {
         var10000 = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      return var10000;
   }

   private static final boolean configureBike$lambda$17$lambda$13(KMutableProperty1 $tmp0, IbdAssistModeMut p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (Boolean)$tmp0.invoke(p0);
   }

   private static final String configureBike$lambda$17$lambda$14(KProperty1 $tmp0, IbdAssistModeMut p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (String)$tmp0.invoke(p0);
   }

   private static final CompletableFuture configureBike$lambda$17$lambda$16$lambda$15(IbdConfigurationApplier this$0, Set it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return this$0.bus.rpcAsyncNative(DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation().getForceUpdate().getNativeAsync(), false);
   }

   private static final CompletionStage configureBike$lambda$17$lambda$16(IbdConfigurationApplier this$0, Either it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return it.andThenAsync(x$0 -> IbdConfigurationApplier.configureBike$lambda$17$lambda$16$lambda$15(this$0, (Set)x$0));
   }

   private static final void configureBike$lambda$20$lambda$19$lambda$18(SubscribableProgress $result, ErrorResult abortedReason) {
      Intrinsics.checkNotNullParameter($result, "$result");
      $result.setAbortedReason(abortedReason);
   }

   private static final void configureBike$lambda$20$lambda$19(SubscribableProgress $result, double $progressPerFuture, Either r, Throwable var4) {
      Intrinsics.checkNotNullParameter($result, "$result");
      r.handle(
         x$0 -> IbdConfigurationApplier.configureBike$lambda$20$lambda$19$lambda$18($result, (ErrorResult)x$0), new IbdConfigurationApplier.configureBike$1$1$2($result, $progressPerFuture)
      );
   }

   private static final void configureBike$lambda$21(SubscribableProgress $result, Void var1, Throwable var2) {
      Intrinsics.checkNotNullParameter($result, "$result");
      if (!$result.isAborted()) {
         $result.setCompleted(true);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}
   )
   static final class configureBike$1$1$2<T> implements Consumer {
      final SubscribableProgress $result;
      final double $progressPerFuture;

      configureBike$1$1$2(SubscribableProgress $result, double $progressPerFuture) {
         this.$result = $result;
         this.$progressPerFuture = $progressPerFuture;
      }

      @Override
      public final void accept(Object it) {
         this.$result.bumpProgress(this.$progressPerFuture);
      }
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Property-Referenz IbdAssistModeMut::active (von Vineflower weggelassen)
   static final class configureBike$futures$14$future$1 extends MutablePropertyReference1Impl {
      public static final IbdConfigurationApplier.configureBike$futures$14$future$1 INSTANCE = new IbdConfigurationApplier.configureBike$futures$14$future$1();

      configureBike$futures$14$future$1() {
         super(IbdAssistModeMut.class, "active", "getActive()Z", 0);
      }

      @Nullable
      @Override
      public Object get(@Nullable Object receiver0) {
         return Boolean.valueOf(((IbdAssistModeMut)receiver0).getActive());
      }

      @Override
      public void set(@Nullable Object receiver0, @Nullable Object value) {
         ((IbdAssistModeMut)receiver0).setActive(((Boolean)value).booleanValue());
      }
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Property-Referenz IbdAssistModeMut::id (von Vineflower weggelassen)
   static final class configureBike$futures$14$future$2 extends PropertyReference1Impl {
      public static final IbdConfigurationApplier.configureBike$futures$14$future$2 INSTANCE = new IbdConfigurationApplier.configureBike$futures$14$future$2();

      configureBike$futures$14$future$2() {
         super(IbdAssistModeMut.class, "id", "getId()Ljava/lang/String;", 0);
      }

      @Nullable
      @Override
      public Object get(@Nullable Object receiver0) {
         return ((IbdAssistModeMut)receiver0).getId();
      }
   }
}
