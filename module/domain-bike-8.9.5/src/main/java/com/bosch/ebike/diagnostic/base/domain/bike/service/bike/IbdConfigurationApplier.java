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
         double percentFactor = 100;
         Double walkAssistSpeed = config.getWalkAssistanceSpeed();
         Intrinsics.checkNotNull(walkAssistSpeed);
         walkAssistConfig.setMaximumSpeed((int)(percentFactor * walkAssistSpeed));
      }

      boolean hasMpp = Bike.hasMultiPurposePort(this.bus.read(duDps.getProductCode()));
      CompletableFuture[] result = new CompletableFuture[14];
      CompletableFuture[] onlyIfArray = result;
      byte onlyIfIndex = 0;
      boolean condition$iv = !hasMpp && Intrinsics.areEqual(config.getLowPowerPortConfigurableIbd(), true);
      CompletableFuture onlyIfFuture;
      if (condition$iv) {
         byte lowPowerPortIndex = 0;
         CompletableFuture[] lowPowerPortFutures = result;
         Bus lowPowerPortBus = this.bus;
         Method lowPowerPortSetMethod = duDps.getLowPowerPortActive().getSet();
         var lowPowerPortStatus = config.getLowPowerPortStatus();
         Intrinsics.checkNotNull(lowPowerPortStatus);
         CompletableFuture lowPowerPortFuture = lowPowerPortBus.rpcAsyncNative(lowPowerPortSetMethod, lowPowerPortStatus.getValue());
         onlyIfArray = lowPowerPortFutures;
         onlyIfIndex = lowPowerPortIndex;
         onlyIfFuture = lowPowerPortFuture;
      } else {
         onlyIfFuture = CompletableFuture.<Either>completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(onlyIfFuture, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      onlyIfArray[onlyIfIndex] = onlyIfFuture;
      onlyIfArray = result;
      onlyIfIndex = 1;
      condition$iv = !hasMpp && Intrinsics.areEqual(config.getHighPowerPortConfigurableIbd(), true);
      if (condition$iv) {
         byte highPowerPortIndex = 1;
         CompletableFuture[] highPowerPortFutures = result;
         Bus highPowerPortBus = this.bus;
         Method highPowerPortSetMethod = duDps.getHighPowerPortActive().getSet();
         var highPowerPortStatus = config.getHighPowerPortStatus();
         Intrinsics.checkNotNull(highPowerPortStatus);
         CompletableFuture highPowerPortFuture = highPowerPortBus.rpcAsyncNative(highPowerPortSetMethod, highPowerPortStatus.getValue());
         onlyIfArray = highPowerPortFutures;
         onlyIfIndex = highPowerPortIndex;
         onlyIfFuture = highPowerPortFuture;
      } else {
         onlyIfFuture = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(onlyIfFuture, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      onlyIfArray[onlyIfIndex] = onlyIfFuture;
      onlyIfArray = result;
      onlyIfIndex = 2;
      condition$iv = hasMpp && Intrinsics.areEqual(config.getMultiPurposePortConfigurableIbd(), true);
      if (condition$iv) {
         byte multiPurposePortIndex = 2;
         CompletableFuture[] multiPurposePortFutures = result;
         Bus multiPurposePortBus = this.bus;
         Method multiPurposePortSetMethod = duDps.getMultiPurposePortStatus().getSet();
         MultiPurposePortStatus multiPurposePortStatus = config.getMultiPurposePortStatus();
         Intrinsics.checkNotNull(multiPurposePortStatus);
         CompletableFuture multiPurposePortFuture = multiPurposePortBus.rpcAsyncNative(multiPurposePortSetMethod, multiPurposePortStatus.getMbValue());
         onlyIfArray = multiPurposePortFutures;
         onlyIfIndex = multiPurposePortIndex;
         onlyIfFuture = multiPurposePortFuture;
      } else {
         onlyIfFuture = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(onlyIfFuture, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      onlyIfArray[onlyIfIndex] = onlyIfFuture;
      onlyIfArray = result;
      onlyIfIndex = 3;
      condition$iv = Intrinsics.areEqual(config.getLightConfigurableIbd(), true);
      if (condition$iv) {
         byte bikeLightAvailableIndex = 3;
         CompletableFuture[] bikeLightAvailableFutures = result;
         CompletableFuture bikeLightAvailableFuture = this.bus.rpcAsyncNative(duDps.getBikeLightAvailable().getSet(), Intrinsics.areEqual(config.getLightAttached(), true));
         onlyIfArray = bikeLightAvailableFutures;
         onlyIfIndex = bikeLightAvailableIndex;
         onlyIfFuture = bikeLightAvailableFuture;
      } else {
         onlyIfFuture = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(onlyIfFuture, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      onlyIfArray[onlyIfIndex] = onlyIfFuture;
      onlyIfArray = result;
      onlyIfIndex = 4;
      condition$iv = Intrinsics.areEqual(config.getLightConfigurableIbd(), true) && Intrinsics.areEqual(config.getLightAttached(), true);
      if (condition$iv) {
         byte bikeLightConfigurationIndex = 4;
         CompletableFuture[] bikeLightConfigurationFutures = result;
         Bus bikeLightConfigurationBus = this.bus;
         Method bikeLightConfigurationSetMethod = duDps.getBikeLightConfiguration().getSet();
         BikeLightConfigurationEnum lightStatus = config.getLightStatus();
         Intrinsics.checkNotNull(lightStatus);
         CompletableFuture bikeLightConfigurationFuture = bikeLightConfigurationBus.rpcAsyncNative(bikeLightConfigurationSetMethod, lightStatus);
         onlyIfArray = bikeLightConfigurationFutures;
         onlyIfIndex = bikeLightConfigurationIndex;
         onlyIfFuture = bikeLightConfigurationFuture;
      } else {
         onlyIfFuture = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(onlyIfFuture, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      onlyIfArray[onlyIfIndex] = onlyIfFuture;
      onlyIfArray = result;
      onlyIfIndex = 5;
      condition$iv = Intrinsics.areEqual(config.getLightConfigurableIbd(), true) && Intrinsics.areEqual(config.getLightAttached(), true);
      if (condition$iv) {
         byte bikeLightPowerIndex = 5;
         CompletableFuture[] bikeLightPowerFutures = result;
         Bus bikeLightPowerBus = this.bus;
         Method bikeLightPowerSetMethod = duDps.getBikeLightPower().getSet();
         Double lightPower = config.getLightPower();
         Intrinsics.checkNotNull(lightPower);
         CompletableFuture bikeLightPowerFuture = bikeLightPowerBus.rpcAsyncNative(bikeLightPowerSetMethod, lightPower);
         onlyIfArray = bikeLightPowerFutures;
         onlyIfIndex = bikeLightPowerIndex;
         onlyIfFuture = bikeLightPowerFuture;
      } else {
         onlyIfFuture = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(onlyIfFuture, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      onlyIfArray[onlyIfIndex] = onlyIfFuture;
      condition$iv = true;
      byte futureIndex = 6;
      CompletableFuture[] futuresArray = result;
      Bus languageBus = this.bus;
      Method languageSetMethod = brcDps.getLanguage().getSet();
      String displayLanguage = config.getDisplayLanguage();
      Intrinsics.checkNotNull(displayLanguage);
      CompletableFuture currentFuture = languageBus.rpcAsyncNative(languageSetMethod, displayLanguage);
      futuresArray[futureIndex] = currentFuture;
      condition$iv = true;
      futureIndex = 7;
      futuresArray = result;
      Bus timeFormatBus = this.bus;
      Method timeFormatSetMethod = brcDps.getTimeFormat().getSet();
      TimeFormatEnum timeFormat = config.getTimeFormat();
      Intrinsics.checkNotNull(timeFormat);
      currentFuture = timeFormatBus.rpcAsyncNative(timeFormatSetMethod, timeFormat);
      futuresArray[futureIndex] = currentFuture;
      condition$iv = true;
      futureIndex = 8;
      futuresArray = result;
      Bus unitsBus = this.bus;
      Method unitsSetMethod = brcDps.getUnits().getSet();
      UnitEnum lengthUnit = config.getLengthUnit();
      Intrinsics.checkNotNull(lengthUnit);
      currentFuture = unitsBus.rpcAsyncNative(unitsSetMethod, lengthUnit);
      futuresArray[futureIndex] = currentFuture;
      condition$iv = true;
      futureIndex = 9;
      futuresArray = result;
      Bus batteryKeyLockNumberBus = this.bus;
      Method batteryKeyLockNumberSetMethod = duDps.getBatteryKeyLockNumber().getSet();
      String batteryKeyLockNumber = config.getBatteryKeyLockNumber();
      Intrinsics.checkNotNull(batteryKeyLockNumber);
      currentFuture = batteryKeyLockNumberBus.rpcAsyncNative(batteryKeyLockNumberSetMethod, batteryKeyLockNumber);
      futuresArray[futureIndex] = currentFuture;
      onlyIfArray = result;
      onlyIfIndex = 10;
      condition$iv = Intrinsics.areEqual(config.getWalkAssistanceAllowed(), true);
      if (condition$iv) {
         futureIndex = 10;
         futuresArray = result;
         Bus walkAssistConfigurationBus = this.bus;
         Method walkAssistConfigurationSetMethod = duDps.getWalkAssistConfiguration().getSet();
         WalkAssistConfiguration walkAssistConfiguration = walkAssistConfig.build();
         Intrinsics.checkNotNullExpressionValue(walkAssistConfiguration, "walkAssistConfig.build()");
         currentFuture = walkAssistConfigurationBus.rpcAsyncNative(walkAssistConfigurationSetMethod, walkAssistConfiguration);
         onlyIfArray = futuresArray;
         onlyIfIndex = futureIndex;
         onlyIfFuture = currentFuture;
      } else {
         onlyIfFuture = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(onlyIfFuture, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      onlyIfArray[onlyIfIndex] = onlyIfFuture;
      condition$iv = true;
      futureIndex = 11;
      futuresArray = result;
      Bus rearWheelCircumferenceBus = this.bus;
      Method rearWheelCircumferenceSetMethod = duDps.getRearWheelCircumferenceUser().getSet();
      Double adjustedWheelCircumference = config.getCurAdjustedWheelCircumference();
      Intrinsics.checkNotNull(adjustedWheelCircumference);
      currentFuture = rearWheelCircumferenceBus.rpcAsyncNative(rearWheelCircumferenceSetMethod, adjustedWheelCircumference);
      futuresArray[futureIndex] = currentFuture;
      onlyIfArray = result;
      onlyIfIndex = 12;
      condition$iv = Intrinsics.areEqual(config.getStartupAssistModeConfigurable(), true);
      if (condition$iv) {
         futureIndex = 12;
         futuresArray = result;
         Bus startAssistModeBus = this.bus;
         Method startAssistModeSetMethod = duDps.getStartAssistModeConfiguration().getSet();
         StartAssistModePositionEnum startupAssistMode = config.getStartupAssistMode();
         Intrinsics.checkNotNull(startupAssistMode);
         currentFuture = startAssistModeBus.rpcAsyncNative(startAssistModeSetMethod, startupAssistMode);
         onlyIfArray = futuresArray;
         onlyIfIndex = futureIndex;
         onlyIfFuture = currentFuture;
      } else {
         onlyIfFuture = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(onlyIfFuture, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      onlyIfArray[onlyIfIndex] = onlyIfFuture;
      condition$iv = true;
      futureIndex = 13;
      futuresArray = result;
      Bus assistModesBus = this.bus;
      Method assistModesSetMethod = duDps.getActiveAssistModes().getSet();
      Stream var$stream = config.getAssistModes().stream();
      KMutableProperty1 var$tmp0 = (KMutableProperty1)IbdConfigurationApplier.configureBike$futures$14$future$1.INSTANCE;
      Stream var$filtered = var$stream.filter(x$0 -> IbdConfigurationApplier.configureBike$lambda$17$lambda$13(var$tmp0, (IbdAssistModeMut)x$0));
      KProperty1 var$tmp1 = (KProperty1)IbdConfigurationApplier.configureBike$futures$14$future$2.INSTANCE;
      Object assistModeIds = var$filtered
         .map(x$0 -> IbdConfigurationApplier.configureBike$lambda$17$lambda$14(var$tmp1, (IbdAssistModeMut)x$0))
         .collect(Collectors.toSet());
      Intrinsics.checkNotNullExpressionValue(assistModeIds, "config.assistModes\n     \u2026llect(Collectors.toSet())");
      CompletableFuture future = assistModesBus.rpcAsyncNative(assistModesSetMethod, assistModeIds);
      CompletableFuture assistModesFuture = future.thenCompose(x$0 -> IbdConfigurationApplier.configureBike$lambda$17$lambda$16(this, (Either)x$0));
      Intrinsics.checkNotNullExpressionValue(assistModesFuture, "future.thenCompose {\n   \u2026se)\n          }\n        }");
      currentFuture = assistModesFuture;
      futuresArray[futureIndex] = currentFuture;
      List futures = CollectionsKt.listOf(result);
      SubscribableProgress resultx = new SubscribableProgress();
      double progressPerFuture = 0.99 / futures.size();
      Iterable $this$forEach$iv = futures;

      for (Object element$iv : $this$forEach$iv) {
         CompletableFuture futurex = (CompletableFuture)element$iv;
         futurex.whenComplete((x$0, x$1) -> IbdConfigurationApplier.configureBike$lambda$20$lambda$19(resultx, progressPerFuture, (Either)x$0, (Throwable)x$1));
      }

      Collection $this$toTypedArray$iv = futures;
      Collection thisCollection$iv = $this$toTypedArray$iv;
      CompletableFuture[] futureArray = (CompletableFuture[])thisCollection$iv.toArray(new CompletableFuture[0]);
      CompletableFuture.allOf(Arrays.copyOf(futureArray, futureArray.length)).whenComplete((x$0, x$1) -> IbdConfigurationApplier.configureBike$lambda$21(resultx, (Void)x$0, (Throwable)x$1));
      return new WithTimeout(this.taskFactory, resultx, this.settings.get(Setting.TimeoutIbdConfiguration).longValue());
   }

   private final CompletableFuture<? extends Either<ErrorResult, ?>> onlyIf(
      boolean condition, Function0<? extends CompletableFuture<? extends Either<ErrorResult, ?>>> f
   ) {
      CompletableFuture resultFuture;
      if (condition) {
         resultFuture = (CompletableFuture)f.invoke();
      } else {
         resultFuture = CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(resultFuture, "{\n      CompletableFutur\u2026Either.right(Unit))\n    }");
      }

      return resultFuture;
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

   private static final void configureBike$lambda$20$lambda$19(SubscribableProgress $result, double $progressPerFuture, Either r, Throwable throwable) {
      Intrinsics.checkNotNullParameter($result, "$result");
      r.handle(
         x$0 -> IbdConfigurationApplier.configureBike$lambda$20$lambda$19$lambda$18($result, (ErrorResult)x$0), new IbdConfigurationApplier.configureBike$1$1$2($result, $progressPerFuture)
      );
   }

   private static final void configureBike$lambda$21(SubscribableProgress $result, Void value, Throwable throwable) {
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
