package com.bosch.ebike.diagnostic.feature.diagnostic.overview;

import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.SettableBikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.CanEShift;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyComponent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.PrimaryBattery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes3;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3;
import com.bosch.ebike.diagnostic.feature.util.Bes3FallbackTypeVariant;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BaseBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.Bes3ProductNameService;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 <2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001<B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J<\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020!2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020%0\u00130#2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0002J$\u0010)\u001a\u00020\u001d2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030*2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0002J\b\u0010+\u001a\u00020,H\u0014J\u0010\u0010-\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020/H\u0002J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u00101\u001a\u00020\u0003H\u0016J\u0010\u00102\u001a\u00020(2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0016\u00103\u001a\u00020(2\f\u00104\u001a\b\u0012\u0004\u0012\u00020(05H\u0002J\u0014\u00106\u001a\u00020(2\n\u00107\u001a\u0006\u0012\u0002\b\u00030*H\u0002J\b\u00108\u001a\u00020(H\u0002J*\u00109\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020/2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020%0\u00130#J\u000e\u0010:\u001a\u00020(*\u0004\u0018\u00010;H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006=",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSourceBes3;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSource;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentIdBes3;",
         "bes3Bike",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "productNameService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ProductNameService;",
         "releaseSetService",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes3;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ProductNameService;Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes3;)V",
         "getBes3Bike",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "configuredComponents",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "getConfiguredComponents",
         "()Lkotlinx/coroutines/flow/Flow;",
         "odometer",
         "",
         "getOdometer",
         "getProductNameService",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ProductNameService;",
         "createBleDevice",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/Bes3DiagnosticOverviewComponent;",
         "comp",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
         "createComponent",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "releaseSetInfo",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
         "removeAction",
         "Lkotlin/Function0;",
         "",
         "createThirdPartyDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
         "doInit",
         "",
         "fallbackTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "getOverviewFlow",
         "base",
         "removeBleDevice",
         "removeComponent",
         "wasSeen",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
         "removeThirdPartyComponent",
         "thirdPartyDevice",
         "resetBatteryCount",
         "toDiagnosticComponent",
         "isConnected",
         "Lcom/bosch/ebike/bes3/messagebus/BleConnectionStateEnumType$BleConnectionStateEnum;",
         "Companion",
         "bdp-feature"
   }
)
public final class DiagnosticOverviewSourceBes3 extends AbstractService implements DiagnosticOverviewSource<DiagnosticOverviewComponentIdBes3> {
   @NotNull
   public static final DiagnosticOverviewSourceBes3.Companion Companion = new DiagnosticOverviewSourceBes3.Companion(null);
   @NotNull
   private final Bes3BusBikeInformationService bes3Bike;
   @NotNull
   private final Bus bus;
   @NotNull
   private final Bes3ProductNameService productNameService;
   @NotNull
   private final ReleaseSetServiceBes3 releaseSetService;
   @NotNull
   private final Flow<List<DiagnosticOverviewComponent>> configuredComponents;
   private static final Logger LOGGER = LoggerFactory.getLogger(DiagnosticOverviewSourceBes3.class);

   @Inject
   public DiagnosticOverviewSourceBes3(
      @NotNull Bes3BusBikeInformationService bes3Bike,
      @NotNull Bus bus,
      @NotNull Bes3ProductNameService productNameService,
      @NotNull ReleaseSetServiceBes3 releaseSetService
   ) {
      super(CollectionsKt.listOf(bes3Bike));
      Intrinsics.checkNotNullParameter(bes3Bike, "bes3Bike");
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(productNameService, "productNameService");
      Intrinsics.checkNotNullParameter(releaseSetService, "releaseSetService");
      this.bes3Bike = bes3Bike;
      this.bus = bus;
      this.productNameService = productNameService;
      this.releaseSetService = releaseSetService;
      Flow $this$flatMapLatest$iv = this.bes3Bike.getConfiguredComponents();
      this.configuredComponents = FlowKt.transformLatest($this$flatMapLatest$iv, new DiagnosticOverviewSourceBes3$special$$inlined$flatMapLatest$1(null, this));
   }

   @NotNull
   public final Bes3BusBikeInformationService getBes3Bike() {
      return this.bes3Bike;
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final Bes3ProductNameService getProductNameService() {
      return this.productNameService;
   }

   @NotNull
   @Override
   public Flow<List<DiagnosticOverviewComponent>> getConfiguredComponents() {
      return this.configuredComponents;
   }

   @NotNull
   public final DiagnosticOverviewComponent toDiagnosticComponent(
      @NotNull Diagnosable comp, @NotNull Either<ComponentUpdateCheckStatus, ? extends List<? extends IbdUpdateReleaseSetInfo>> releaseSetInfo
   ) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      Intrinsics.checkNotNullParameter(releaseSetInfo, "releaseSetInfo");
      Diagnosable compValue = comp;
      if (compValue instanceof Component) {
         Diagnosable component = comp;
         return Intrinsics.areEqual(component, HeadUnit.INSTANCE)
            ? this.createComponent((Component)comp, releaseSetInfo, new DiagnosticOverviewSourceBes3.toDiagnosticComponent$1(this))
            : (
               Intrinsics.areEqual(component, ConnectModule.INSTANCE)
                  ? this.createComponent((Component)comp, releaseSetInfo, new DiagnosticOverviewSourceBes3.toDiagnosticComponent$2(this))
                  : (
                     Intrinsics.areEqual(component, PrimaryBattery.INSTANCE)
                        ? this.createComponent((Component)comp, releaseSetInfo, null)
                        : (
                           component instanceof Battery
                              ? this.createComponent((Component)comp, releaseSetInfo, new DiagnosticOverviewSourceBes3.toDiagnosticComponent$3(this))
                              : this.createComponent((Component)comp, releaseSetInfo, null)
                        )
                  )
            );
      }

      if (compValue instanceof BleDevice) {
         return this.createBleDevice((BleDevice)comp);
      }

      if (compValue instanceof ThirdPartyComponent) {
         return this.createThirdPartyDevice((ThirdPartyComponent<?>)comp, new DiagnosticOverviewSourceBes3.toDiagnosticComponent$4(this, comp));
      }

      String notImplementedMessage = "implement this diagnosable: " + comp;
      throw new NotImplementedError("An operation is not implemented: " + notImplementedMessage);
   }

   private final boolean removeThirdPartyComponent(ThirdPartyComponent<?> thirdPartyDevice) {
      Either rpcResult;
      try {
         rpcResult = this.bus
            .rpcAsyncNative(thirdPartyDevice.getMethods().getRemove(), Unit.INSTANCE)
            .get()
            .mapRight(DiagnosticOverviewSourceBes3::removeThirdPartyComponent$lambda$2);
      } catch (InterruptedException e) {
         rpcResult = Either.left(new Interrupted(null));
      } catch (ExecutionException e) {
         // Kotlin kennt keine gepruefften Ausnahmen: die ExecutionException aus
         // CompletableFuture.get() wird im Original-Bytecode unveraendert weitergereicht
         // (Exception-Tabelle enthaelt dort nur InterruptedException).
         throw DiagnosticOverviewSourceBes3.<RuntimeException>sneakyThrow(e);
      }

      Either result = rpcResult;
      Object removeResult = result.observeLeft(EitherUtils.log(LOGGER, "Error removing component (" + thirdPartyDevice + ")")).orElse(false);
      Intrinsics.checkNotNullExpressionValue(removeResult, "result.observeLeft(Eithe\u2026yDevice)\")).orElse(false)");
      return (Boolean)removeResult;
   }

   private final boolean removeComponent(SettableBikeDataPoint<Boolean> wasSeen) {
      Either rpcResult;
      try {
         rpcResult = this.bus.<Boolean, Boolean>rpcAsyncNative(wasSeen.getSet(), false).get().mapRight(DiagnosticOverviewSourceBes3::removeComponent$lambda$3);
      } catch (InterruptedException e) {
         rpcResult = Either.left(new Interrupted(null));
      } catch (ExecutionException e) {
         // Kotlin kennt keine gepruefften Ausnahmen: die ExecutionException aus
         // CompletableFuture.get() wird im Original-Bytecode unveraendert weitergereicht
         // (Exception-Tabelle enthaelt dort nur InterruptedException).
         throw DiagnosticOverviewSourceBes3.<RuntimeException>sneakyThrow(e);
      }

      Either result = rpcResult;
      Object removeResult = result.observeLeft(EitherUtils.log(LOGGER, "Error removing component (" + wasSeen + ")")).orElse(false);
      Intrinsics.checkNotNullExpressionValue(removeResult, "result.observeLeft(Eithe\u2026wasSeen)\")).orElse(false)");
      return (Boolean)removeResult;
   }

   private final boolean resetBatteryCount() {
      Either rpcResult;
      try {
         rpcResult = this.bus
            .rpcAsyncNative(RemoteControl.INSTANCE.getDataPoints().getMaximumBatteriesAvailableAtSomePoint().getSet(), 0)
            .get()
            .mapRight(DiagnosticOverviewSourceBes3::resetBatteryCount$lambda$4);
      } catch (InterruptedException e) {
         rpcResult = Either.left(new Interrupted(null));
      } catch (ExecutionException e) {
         // Kotlin kennt keine gepruefften Ausnahmen: die ExecutionException aus
         // CompletableFuture.get() wird im Original-Bytecode unveraendert weitergereicht
         // (Exception-Tabelle enthaelt dort nur InterruptedException).
         throw DiagnosticOverviewSourceBes3.<RuntimeException>sneakyThrow(e);
      }

      Either result = rpcResult;
      Object resetResult = result.observeLeft(EitherUtils.log(LOGGER, "Error resetting battery count")).orElse(false);
      Intrinsics.checkNotNullExpressionValue(resetResult, "result.observeLeft(Eithe\u2026ry count\")).orElse(false)");
      return (Boolean)resetResult;
   }

   private final boolean removeBleDevice(BleDevice comp) {
      Either result = this.bus.rpcSync(comp.getMethods().getUnbookmark()).mapRight(DiagnosticOverviewSourceBes3::removeBleDevice$lambda$5);
      Object removeResult = result.observeLeft(EitherUtils.log(LOGGER, "Error removing bleDevice " + comp)).orElse(false);
      Intrinsics.checkNotNullExpressionValue(removeResult, "result.observeLeft(Eithe\u2026ce $comp\")).orElse(false)");
      return (Boolean)removeResult;
   }

   private final Bes3DiagnosticOverviewComponent createComponent(
      Component comp, Either<ComponentUpdateCheckStatus, ? extends List<? extends IbdUpdateReleaseSetInfo>> releaseSetInfo, Function0<Boolean> removeAction
   ) {
      Bes3DiagnosticOverviewComponent component;
      Diagnosable base = comp;
      TYPE_VARIANT type = this.bus.read(comp.getDataPoints().getTypeVariant());
      if (type == null) {
         type = this.fallbackTypeVariant(comp);
      }

      List runtimeStates;
      boolean connected;
      String productCode;
      ProductName productName;
      label22: {
         connected = EConnectedState.Companion.isConnected(this.bus.read(comp.getDataPoints().getConnectedState()));
         productCode = this.bus.read(comp.getDataPoints().getProductCode());
         productName = this.productNameService.getProductNameNow(comp);
         Set runtimeStatesSet = this.bus.read(comp.getDataPoints().getRuntimeStates());
         if (runtimeStatesSet != null) {
            runtimeStates = CollectionsKt.toList(runtimeStatesSet);
            if (runtimeStates != null) {
               break label22;
            }
         }

         runtimeStates = CollectionsKt.emptyList();
      }

      List issues = this.bus.read(comp.getDataPoints().getIssues());
      if (issues == null) {
         issues = CollectionsKt.emptyList();
      }

      boolean updateAvailable = Companion.isUpdateAvailable(releaseSetInfo, comp);
      String serialNumber = this.bus.read(comp.getDataPoints().getSerialNumber());
      if (serialNumber == null) {
         serialNumber = "";
      }

      component = new Bes3DiagnosticOverviewComponent(
         base, type, connected, removeAction, productCode, productName, runtimeStates, issues, updateAvailable, serialNumber
      );
      return component;
   }

   private final Bes3DiagnosticOverviewComponent createBleDevice(BleDevice comp) {
      Diagnosable base = comp;
      TYPE_VARIANT type = this.bus.read(comp.getDataPoints().getTypeVariant());
      if (type == null) {
         type = this.fallbackTypeVariant(comp);
      }

      boolean connected = this.isConnected(this.bus.read(comp.getDataPoints().getConnectionState()));
      Function0 removeAction = new DiagnosticOverviewSourceBes3.createBleDevice$1(this, comp);
      String productCode;
      if ((comp instanceof BoschBleDevice ? (BoschBleDevice)comp : null) != null) {
         Function0 removeActionTemp = removeAction;
         boolean connectedTemp = connected;
         TYPE_VARIANT typeTemp = type;
         Diagnosable baseTemp = base;
         String boschProductCode = this.bus.read(((BoschBleDevice)comp).getDataPoints().getProductCode());
         base = baseTemp;
         type = typeTemp;
         connected = connectedTemp;
         removeAction = removeActionTemp;
         productCode = boschProductCode;
      } else {
         productCode = null;
      }

      List runtimeStates;
      ProductName productName;
      label26: {
         productName = this.productNameService.getProductNameNow(comp);
         Set runtimeStatesSet = this.bus.read(comp.getDataPoints().getRuntimeStates());
         if (runtimeStatesSet != null) {
            runtimeStates = CollectionsKt.toList(runtimeStatesSet);
            if (runtimeStates != null) {
               break label26;
            }
         }

         runtimeStates = CollectionsKt.emptyList();
      }

      List issues = CollectionsKt.emptyList();
      String serialNumber = this.bus.read(comp.getDataPoints().getSerialNumber());
      if (serialNumber == null) {
         serialNumber = "";
      }

      String serialNumberValue = serialNumber;
      boolean updateAvailableValue = false;
      List issuesValue = issues;
      List runtimeStatesValue = runtimeStates;
      ProductName productNameValue = productName;
      String productCodeValue = productCode;
      Function0 removeActionValue = removeAction;
      boolean connectedValue = connected;
      TYPE_VARIANT typeValue = type;
      Diagnosable baseValue = base;
      return new Bes3DiagnosticOverviewComponent(baseValue, typeValue, connectedValue, removeActionValue, productCodeValue, productNameValue, runtimeStatesValue, issuesValue, updateAvailableValue, serialNumberValue);
   }

   private final Bes3DiagnosticOverviewComponent createThirdPartyDevice(ThirdPartyComponent<?> comp, Function0<Boolean> removeAction) {
      Bes3DiagnosticOverviewComponent component;
      Diagnosable base = comp;
      TYPE_VARIANT type = this.bus.read(comp.getDataPoints().getTypeVariant());
      if (type == null) {
         type = TYPE_VARIANT.THIRD_PARTY_DEVICE_UNKNOWN;
      }

      boolean connected;
      List runtimeStates;
      ProductName productName;
      label21: {
         Boolean isConnectedValue = this.bus.read(comp.getDataPoints().getIsConnected());
         connected = isConnectedValue != null ? isConnectedValue : false;
         productName = this.productNameService.getProductNameNow(comp);
         Set runtimeStatesSet = this.bus.read(comp.getDataPoints().getRuntimeStates());
         if (runtimeStatesSet != null) {
            runtimeStates = CollectionsKt.toList(runtimeStatesSet);
            if (runtimeStates != null) {
               break label21;
            }
         }

         runtimeStates = CollectionsKt.emptyList();
      }

      List issues = CollectionsKt.emptyList();
      String serialNumber = this.bus.read(comp.getDataPoints().getSerialNumber());
      if (serialNumber == null) {
         serialNumber = "";
      }

      component = new Bes3DiagnosticOverviewComponent(base, type, connected, removeAction, null, productName, runtimeStates, issues, false, serialNumber);
      return component;
   }

   private final boolean isConnected(BleConnectionStateEnum $this$isConnected) {
      return $this$isConnected == BleConnectionStateEnum.BLE_CONNECTED;
   }

   private final TYPE_VARIANT fallbackTypeVariant(Diagnosable comp) {
      return Bes3FallbackTypeVariant.INSTANCE.getFallbackTypeVariant(comp);
   }

   @NotNull
   public Flow<DiagnosticOverviewComponent> getOverviewFlow(@NotNull DiagnosticOverviewComponentIdBes3 base) {
      Intrinsics.checkNotNullParameter(base, "base");
      List dataPointsToSubscribe = CollectionsKt.toMutableList(
         CollectionsKt.plus(Companion.getConnectedDps(base.getBase()), base.getBase().getDataPoints().getRuntimeStates())
      );
      return FlowKt.flowCombine(
         BusFlowKt.busFlow(this.bus, dataPointsToSubscribe, new DiagnosticOverviewSourceBes3.getOverviewFlow$1(null)),
         this.releaseSetService.getAvailableReleaseSets(),
         new DiagnosticOverviewSourceBes3.getOverviewFlow$2(this, base, null)
      );
   }

   @NotNull
   @Override
   public Flow<Long> getOdometer() {
      return BusFlowKt.busFlow(
         this.bus, CollectionsKt.listOf(DriveUnit.INSTANCE.getDataPoints().getOdometer()), new DiagnosticOverviewSourceBes3.odometer$1(this, null)
      );
   }

   @Override
   protected void doInit() {
   }

   private static final Boolean removeThirdPartyComponent$lambda$2(Unit it) {
      return true;
   }

   private static final Boolean removeComponent$lambda$3(Boolean it) {
      return true;
   }

   private static final Boolean resetBatteryCount$lambda$4(Integer it) {
      return true;
   }

   private static final Boolean removeBleDevice$lambda$5(Unit it) {
      return true;
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   private static Logger access$getLOGGER$cp$DiagnosticOverviewSourceBes3() {
      return LOGGER;
   }

   public static final boolean access$removeComponent(DiagnosticOverviewSourceBes3 $this, SettableBikeDataPoint wasSeen) {
      return $this.removeComponent(wasSeen);
   }

   public static final boolean access$resetBatteryCount(DiagnosticOverviewSourceBes3 $this) {
      return $this.resetBatteryCount();
   }

   public static final boolean access$removeThirdPartyComponent(DiagnosticOverviewSourceBes3 $this, ThirdPartyComponent thirdPartyDevice) {
      return $this.removeThirdPartyComponent(thirdPartyDevice);
   }

   public static final boolean access$removeBleDevice(DiagnosticOverviewSourceBes3 $this, BleDevice comp) {
      return $this.removeBleDevice(comp);
   }

   public static final ReleaseSetServiceBes3 access$getReleaseSetService$p(DiagnosticOverviewSourceBes3 $this) {
      return $this.releaseSetService;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00072\u0006\u0010\t\u001a\u00020\nJ*\u0010\u000b\u001a\u00020\f2\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00100\u00070\u000e2\u0006\u0010\u0011\u001a\u00020\u0012R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSourceBes3$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "getConnectedDps",
            "",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
            "isUpdateAvailable",
            "",
            "releaseSetInfo",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
            "component",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "bdp-feature"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final List<DataPoint<?>> getConnectedDps(@NotNull Diagnosable base) {
         Intrinsics.checkNotNullParameter(base, "base");
         Diagnosable baseValue = base;
         List connectedDps;
         if (baseValue instanceof Component) {
            DataPoint[] componentDataPoints = new DataPoint[]{
               ((Component)base).getDataPoints().getComponentConnectedAndFullyReadOut(), ((Component)base).getDataPoints().getIssuesReadOut()
            };
            connectedDps = CollectionsKt.listOf(componentDataPoints);
         } else if (baseValue instanceof BleDevice) {
            DataPoint[] bleDeviceDataPoints = new DataPoint[]{
               ((BleDevice)base).getDataPoints().getReadingDataFromDevice(), ((BleDevice)base).getDataPoints().getConnectionState()
            };
            connectedDps = CollectionsKt.listOf(bleDeviceDataPoints);
         } else {
            connectedDps = baseValue instanceof CanEShift ? CollectionsKt.listOf(((CanEShift)base).getDataPoints().getFullInfo()) : CollectionsKt.emptyList();
         }

         return connectedDps;
      }

      public final boolean isUpdateAvailable(
         @NotNull Either<ComponentUpdateCheckStatus, ? extends List<? extends IbdUpdateReleaseSetInfo>> releaseSetInfo, @NotNull Component component
      ) {
         Intrinsics.checkNotNullParameter(releaseSetInfo, "releaseSetInfo");
         Intrinsics.checkNotNullParameter(component, "component");
         Object updateAvailableValue = releaseSetInfo
            .<Boolean>mapRight(($a0) -> isUpdateAvailable$lambda$0(new isUpdateAvailable$1(component), $a0))
            .observeLeft(($a0) -> isUpdateAvailable$lambda$1((ComponentUpdateCheckStatus)$a0))
            .orElse(false);
         Intrinsics.checkNotNullExpressionValue(updateAvailableValue, "component: Component): B\u2026it)\n      }.orElse(false)");
         return (Boolean)updateAvailableValue;
      }

      private static final Boolean isUpdateAvailable$lambda$0(Function1 $tmp0, Object p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return (Boolean)$tmp0.invoke(p0);
      }

      private static final void isUpdateAvailable$lambda$1(ComponentUpdateCheckStatus it) {
         DiagnosticOverviewSourceBes3.access$getLOGGER$cp$DiagnosticOverviewSourceBes3().debug("Could not check for available bes3 component updates. ComponentUpdateCheckStatus: {}", it);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005 \u0002*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
         d2 = {
               "<anonymous>",
               "",
               "kotlin.jvm.PlatformType",
               "ibdUpdateInfos",
               "",
               "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
               "invoke",
               "(Ljava/util/List;)Ljava/lang/Boolean;"
         }
      )
      static final class isUpdateAvailable$1 extends Lambda<Boolean> implements Function1<List<? extends IbdUpdateReleaseSetInfo>, Boolean> {
         final Component $component;

         isUpdateAvailable$1(Component $component) {
            super(1);
            this.$component = $component;
         }

         public final Boolean invoke(List<? extends IbdUpdateReleaseSetInfo> ibdUpdateInfos) {
            Intrinsics.checkNotNullExpressionValue(ibdUpdateInfos, "ibdUpdateInfos");
            var $this$any$iv = ibdUpdateInfos;
            Component component = this.$component;
            boolean updateAvailable;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
               updateAvailable = false;
            } else {
               Iterator iterator = $this$any$iv.iterator();

               while (true) {
                  if (!iterator.hasNext()) {
                     updateAvailable = false;
                     break;
                  }

                  Object element$iv = iterator.next();
                  IbdUpdateReleaseSetInfo ibdUpdateReleaseSetInfo = (IbdUpdateReleaseSetInfo)element$iv;
                  Either withoutUnknownApplications = ibdUpdateReleaseSetInfo.getWithoutUnknownApplications();
                  Either withoutSamegrades = withoutUnknownApplications.andThen(
                     (java.util.function.Function)new DiagnosticOverviewSourceBes3.sam$java_util_function_Function$0(isUpdateAvailable$1.$1$1.INSTANCE)
                  );
                  Object updateAvailableValue = withoutSamegrades
                     .andThen((java.util.function.Function)new DiagnosticOverviewSourceBes3.sam$java_util_function_Function$0(isUpdateAvailable$1.$1$2.INSTANCE))
                     .mapRight((java.util.function.Function)($a0) -> new isUpdateAvailable$1.$1$3(this.$component).invoke((Map)$a0))
                     .observeLeft(EitherUtils.log(DiagnosticOverviewSourceBes3.access$getLOGGER$cp$DiagnosticOverviewSourceBes3(), "Could not resolve release set info"))
                     .orElse(false);
                  Intrinsics.checkNotNullExpressionValue(updateAvailableValue, "component: Component): B\u2026           .orElse(false)");
                  if ((Boolean)updateAvailableValue) {
                     updateAvailable = true;
                     break;
                  }
               }
            }

            return updateAvailable;
         }

         private static final Boolean invoke$lambda$1$lambda$0(Function1 $tmp0, Object p0) {
            Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
            return (Boolean)$tmp0.invoke(p0);
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001aF\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003*\"\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0005\u001a\n \u0003*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0006",
            d2 = {
                  "<anonymous>",
                  "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
                  "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
                  "kotlin.jvm.PlatformType",
                  "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
                  "it",
                  "invoke"
            }
         )
         static final class $1$1
            extends Lambda<Either<ErrorResult, ? extends IbdUpdateReleaseSetInfo>>
            implements Function1<IbdUpdateReleaseSetInfo, Either<ErrorResult, ? extends IbdUpdateReleaseSetInfo>> {
            public static final DiagnosticOverviewSourceBes3.Companion.isUpdateAvailable$1.$1$1 INSTANCE = new DiagnosticOverviewSourceBes3.Companion.isUpdateAvailable$1.$1$1();

            $1$1() {
               super(1);
            }

            public final Either<ErrorResult, ? extends IbdUpdateReleaseSetInfo> invoke(IbdUpdateReleaseSetInfo it) {
               return it.getWithoutSamegradesExceptComponentInBootloaderMode();
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u008e\u0001\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u00122\b\u0001\u0012.\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006 \u0003*\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00040\u0004 \u0003*F\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u00122\b\u0001\u0012.\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006 \u0003*\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00040\u0004\u0018\u00010\u00010\u00012\u000e\u0010\b\u001a\n \u0003*\u0004\u0018\u00010\t0\tH\n\u00a2\u0006\u0002\b\n",
            d2 = {
                  "<anonymous>",
                  "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
                  "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
                  "kotlin.jvm.PlatformType",
                  "",
                  "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
                  "",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
                  "it",
                  "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
                  "invoke"
            }
         )
         static final class $1$2
            extends Lambda<Either<ErrorResult, ? extends Map<IbdUpdateComponentId, ? extends List<? extends IbdVersionInfo>>>>
            implements Function1<IbdUpdateReleaseSetInfo, Either<ErrorResult, ? extends Map<IbdUpdateComponentId, ? extends List<? extends IbdVersionInfo>>>> {
            public static final DiagnosticOverviewSourceBes3.Companion.isUpdateAvailable$1.$1$2 INSTANCE = new DiagnosticOverviewSourceBes3.Companion.isUpdateAvailable$1.$1$2();

            $1$2() {
               super(1);
            }

            public final Either<ErrorResult, ? extends Map<IbdUpdateComponentId, List<IbdVersionInfo>>> invoke(IbdUpdateReleaseSetInfo it) {
               return it.getComponentClassification(false);
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u000122\u0010\u0003\u001a.\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006 \u0002*\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0004\b\b\u0010\t",
            d2 = {
                  "<anonymous>",
                  "",
                  "kotlin.jvm.PlatformType",
                  "it",
                  "",
                  "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
                  "",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
                  "invoke",
                  "(Ljava/util/Map;)Ljava/lang/Boolean;"
            }
         )
         static final class $1$3 extends Lambda<Boolean> implements Function1<Map<IbdUpdateComponentId, ? extends List<? extends IbdVersionInfo>>, Boolean> {
            final Component $component;

            $1$3(Component $component) {
               super(1);
               this.$component = $component;
            }

            public final Boolean invoke(Map<IbdUpdateComponentId, ? extends List<? extends IbdVersionInfo>> it) {
               List versionInfos = (List)it.get(new IbdUpdateComponentIdBes3(Bes3BaseBikeInformationService.Companion.toBes3Component(this.$component)));
               return versionInfos != null ? !versionInfos.isEmpty() : false;
            }
         }
      }
   }

   // Kotlin-SAM-Adapter: kotlinc erzeugt diese Klasse, um eine Kotlin-Funktion1 als
   // java.util.function.Function weiterzureichen. Im Original-Bytecode wird sie in den
   // beiden andThen-Aufrufen von isUpdateAvailable$1 benutzt.
   static final class sam$java_util_function_Function$0 implements java.util.function.Function {
      private final Function1 function;

      sam$java_util_function_Function$0(Function1 function) {
         this.function = function;
      }

      @Override
      public final Object apply(Object it) {
         return this.function.invoke(it);
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewSourceBes3$configuredComponents$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class configuredComponents$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;

      configuredComponents$1$1(Continuation $completion) {
         super(2, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new DiagnosticOverviewSourceBes3.configuredComponents$1$1($completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewSourceBes3.configuredComponents$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewSourceBes3$configuredComponents$1$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00010\u00042\u0006\u0010\u0007\u001a\u00020\bH\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
            "releaseSetInfo",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;",
            "<anonymous parameter 1>",
            ""
      }
   )
   static final class configuredComponents$1$2
      extends SuspendLambda
      implements Function3<Either<ComponentUpdateCheckStatus, List<? extends IbdUpdateReleaseSetInfoBes3>>, Unit, Continuation<? super List<? extends DiagnosticOverviewComponent>>, Object> {
      int label;
      Object L$0;
      final List<Diagnosable> $diagnosables;
      final DiagnosticOverviewSourceBes3 this$0;

      configuredComponents$1$2(List $diagnosables, DiagnosticOverviewSourceBes3 $receiver, Continuation $completion) {
         super(3, $completion);
         this.$diagnosables = $diagnosables;
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Either releaseSetInfo = (Either)this.L$0;
               Iterable $this$map$iv = this.$diagnosables;
               DiagnosticOverviewSourceBes3 source = this.this$0;
               Iterable $this$mapTo$iv$iv = $this$map$iv;
               var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

               for (Object item$iv$iv : $this$mapTo$iv$iv) {
                  Diagnosable it = (Diagnosable)item$iv$iv;
                  Collection components = destination$iv$iv;
                  components.add(source.toDiagnosticComponent(it, releaseSetInfo));
               }

               return (List)destination$iv$iv;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @NotNull Either<ComponentUpdateCheckStatus, List<? extends IbdUpdateReleaseSetInfoBes3>> p1,
         @NotNull Unit p2,
         @Nullable Continuation<? super List<? extends DiagnosticOverviewComponent>> p3
      ) {
         DiagnosticOverviewSourceBes3.configuredComponents$1$2 lambda = new DiagnosticOverviewSourceBes3.configuredComponents$1$2(
            this.$diagnosables, this.this$0, p3
         );
         lambda.L$0 = p1;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003",
      d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}
   )
   static final class createBleDevice$1 extends Lambda<Boolean> implements Function0<Boolean> {
      final DiagnosticOverviewSourceBes3 this$0;
      final BleDevice $comp;

      createBleDevice$1(DiagnosticOverviewSourceBes3 $receiver, BleDevice $comp) {
         super(0);
         this.this$0 = $receiver;
         this.$comp = $comp;
      }

      @NotNull
      public final Boolean invoke() {
         return DiagnosticOverviewSourceBes3.access$removeBleDevice(this.this$0, this.$comp);
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewSourceBes3$getOverviewFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class getOverviewFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;

      getOverviewFlow$1(Continuation $completion) {
         super(2, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new DiagnosticOverviewSourceBes3.getOverviewFlow$1($completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewSourceBes3.getOverviewFlow$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewSourceBes3$getOverviewFlow$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
            "<anonymous parameter 0>",
            "",
            "releaseSetInfo",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;"
      }
   )
   static final class getOverviewFlow$2
      extends SuspendLambda
      implements Function3<Unit, Either<ComponentUpdateCheckStatus, List<? extends IbdUpdateReleaseSetInfoBes3>>, Continuation<? super DiagnosticOverviewComponent>, Object> {
      int label;
      Object L$0;
      final DiagnosticOverviewSourceBes3 this$0;
      final DiagnosticOverviewComponentIdBes3 $base;

      getOverviewFlow$2(DiagnosticOverviewSourceBes3 $receiver, DiagnosticOverviewComponentIdBes3 $base, Continuation $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
         this.$base = $base;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Either releaseSetInfo = (Either)this.L$0;
               return this.this$0.toDiagnosticComponent(this.$base.getBase(), releaseSetInfo);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @NotNull Unit p1,
         @NotNull Either<ComponentUpdateCheckStatus, List<? extends IbdUpdateReleaseSetInfoBes3>> p2,
         @Nullable Continuation<? super DiagnosticOverviewComponent> p3
      ) {
         DiagnosticOverviewSourceBes3.getOverviewFlow$2 lambda = new DiagnosticOverviewSourceBes3.getOverviewFlow$2(this.this$0, this.$base, p3);
         lambda.L$0 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewSourceBes3$odometer$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class odometer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
      int label;
      final DiagnosticOverviewSourceBes3 this$0;

      odometer$1(DiagnosticOverviewSourceBes3 $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOdometer());
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new DiagnosticOverviewSourceBes3.odometer$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Long> p2) {
         return ((DiagnosticOverviewSourceBes3.odometer$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003",
      d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}
   )
   static final class toDiagnosticComponent$1 extends Lambda<Boolean> implements Function0<Boolean> {
      final DiagnosticOverviewSourceBes3 this$0;

      toDiagnosticComponent$1(DiagnosticOverviewSourceBes3 $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Boolean invoke() {
         return DiagnosticOverviewSourceBes3.access$removeComponent(this.this$0, RemoteControl.INSTANCE.getDataPoints().getHeadUnitAvailableAtSomePoint());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003",
      d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}
   )
   static final class toDiagnosticComponent$2 extends Lambda<Boolean> implements Function0<Boolean> {
      final DiagnosticOverviewSourceBes3 this$0;

      toDiagnosticComponent$2(DiagnosticOverviewSourceBes3 $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Boolean invoke() {
         return DiagnosticOverviewSourceBes3.access$removeComponent(this.this$0, RemoteControl.INSTANCE.getDataPoints().getConnectModuleAvailableAtSomePoint());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003",
      d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}
   )
   static final class toDiagnosticComponent$3 extends Lambda<Boolean> implements Function0<Boolean> {
      final DiagnosticOverviewSourceBes3 this$0;

      toDiagnosticComponent$3(DiagnosticOverviewSourceBes3 $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Boolean invoke() {
         return DiagnosticOverviewSourceBes3.access$resetBatteryCount(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003",
      d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}
   )
   static final class toDiagnosticComponent$4 extends Lambda<Boolean> implements Function0<Boolean> {
      final DiagnosticOverviewSourceBes3 this$0;
      final Diagnosable $comp;

      toDiagnosticComponent$4(DiagnosticOverviewSourceBes3 $receiver, Diagnosable $comp) {
         super(0);
         this.this$0 = $receiver;
         this.$comp = $comp;
      }

      @NotNull
      public final Boolean invoke() {
         return DiagnosticOverviewSourceBes3.access$removeThirdPartyComponent(this.this$0, (ThirdPartyComponent)this.$comp);
      }
   }
}
