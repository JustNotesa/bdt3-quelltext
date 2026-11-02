package com.bosch.ebike.diagnostic.adapter.bes2.bike;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2UdsComponentAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.UdsDataPointMapping;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BasAdapter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsSpeedCounter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsWssTestData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduAbsVariantData;
import com.google.inject.Singleton;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00014B\u000f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0011\u0010+\u001a\u00020,H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010-J\u0011\u0010.\u001a\u00020,H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010-J\b\u0010/\u001a\u00020,H\u0014J\u0012\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\rH\u0014J\b\u00103\u001a\u00020,H\u0016R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00178VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0019R\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010\u0019R\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0019R\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u0019R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b&\u0010\u0019R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b(\u0010\u0019R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b*\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u00065",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BasAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2UdsComponentAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BAS;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasAdapter;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "(Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;)V",
         "_absVariant",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduAbsVariantData;",
         "_numberOfSoftwareUpdates",
         "Lkotlin/UShort;",
         "_partNumberHydraulicUnit",
         "",
         "_partNumberKit",
         "_silaOffOccured",
         "",
         "_speedEventCounter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSpeedCounter;",
         "_wssMountingTestResult",
         "_wssTestStatus",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsWssTestData;",
         "absVariant",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getAbsVariant",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "base",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BAS;",
         "numberOfSoftwareUpdates",
         "getNumberOfSoftwareUpdates",
         "partNumberHydraulicUnit",
         "getPartNumberHydraulicUnit",
         "partNumberKit",
         "getPartNumberKit",
         "silaOffOccurred",
         "getSilaOffOccurred",
         "speedEventCounter",
         "getSpeedEventCounter",
         "wssMountingTestResult",
         "getWssMountingTestResult",
         "wssTestStatus",
         "getWssTestStatus",
         "doFblIdentificationReading",
         "",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "doFblInitialization",
         "doInit",
         "getObcDeviceType",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;",
         "productCode",
         "logComponentInformation",
         "Companion",
         "eds-adapter-bes2"
   }
)
public final class Bes2BasAdapterImpl extends AbstractBes2UdsComponentAdapter<Bes2Uds.BAS> implements Bes2BasAdapter {
   @NotNull
   public static final Bes2BasAdapterImpl.Companion Companion = new Bes2BasAdapterImpl.Companion(null);
   @NotNull
   private final Bes2Uds.BAS base;
   @NotNull
   private final MutableStateFlow<String> _partNumberKit;
   @NotNull
   private final MutableStateFlow<String> _partNumberHydraulicUnit;
   @NotNull
   private final MutableStateFlow<Bes2AbsSpeedCounter> _speedEventCounter;
   @NotNull
   private final MutableStateFlow<Boolean> _silaOffOccured;
   @NotNull
   private final MutableStateFlow<Boolean> _wssMountingTestResult;
   @NotNull
   private final MutableStateFlow<UShort> _numberOfSoftwareUpdates;
   @NotNull
   private final MutableStateFlow<Bes2BduAbsVariantData> _absVariant;
   @NotNull
   private final MutableStateFlow<Bes2AbsWssTestData> _wssTestStatus;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2BasAdapterImpl.class);

   @Inject
   public Bes2BasAdapterImpl(@NotNull SystemStateService systemStateService) {
      super(systemStateService, CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      this.base = Bes2Uds.BAS.INSTANCE;
      this._partNumberKit = AbstractService.Companion.state();
      this._partNumberHydraulicUnit = AbstractService.Companion.state();
      this._speedEventCounter = AbstractService.Companion.state();
      this._silaOffOccured = AbstractService.Companion.state();
      this._wssMountingTestResult = AbstractService.Companion.state();
      this._numberOfSoftwareUpdates = AbstractService.Companion.state();
      this._absVariant = AbstractService.Companion.state();
      this._wssTestStatus = AbstractService.Companion.state();
   }

   @NotNull
   public Bes2Uds.BAS getBase() {
      return this.base;
   }

   @NotNull
   @Override
   public StateFlow<String> getPartNumberKit() {
      return FlowKt.asStateFlow(this._partNumberKit);
   }

   @NotNull
   @Override
   public StateFlow<String> getPartNumberHydraulicUnit() {
      return FlowKt.asStateFlow(this._partNumberHydraulicUnit);
   }

   @NotNull
   @Override
   public StateFlow<Bes2AbsSpeedCounter> getSpeedEventCounter() {
      return FlowKt.asStateFlow(this._speedEventCounter);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getSilaOffOccurred() {
      return FlowKt.asStateFlow(this._silaOffOccured);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getWssMountingTestResult() {
      return FlowKt.asStateFlow(this._wssMountingTestResult);
   }

   @NotNull
   @Override
   public StateFlow<UShort> getNumberOfSoftwareUpdates() {
      return FlowKt.asStateFlow(this._numberOfSoftwareUpdates);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BduAbsVariantData> getAbsVariant() {
      return FlowKt.asStateFlow(this._absVariant);
   }

   @NotNull
   @Override
   public StateFlow<Bes2AbsWssTestData> getWssTestStatus() {
      return FlowKt.asStateFlow(this._wssTestStatus);
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerDataPoint(new UdsDataPointMapping(this._partNumberKit, this.getBase().getPartNumberKit(), null, 4, null));
      this.registerDataPoint(new UdsDataPointMapping(this._partNumberHydraulicUnit, this.getBase().getPartNumberHydraulicUnit(), null, 4, null));
      this.registerDataPoint(new UdsDataPointMapping(this._speedEventCounter, this.getBase().getEventCounterSpeed(), null, 4, null));
      this.registerDataPoint(new UdsDataPointMapping(this._silaOffOccured, this.getBase().getSilaOffOccurred(), null, 4, null));
      this.registerDataPoint(new UdsDataPointMapping(this._wssMountingTestResult, this.getBase().getWssMountingTestResult(), null, 4, null));
      this.registerDataPoint(new UdsDataPointMapping(this._numberOfSoftwareUpdates, this.getBase().getNumberOfSoftwareUpdates(), null, 4, null));
      this.registerDataPoint(new UdsDataPointMapping(this._absVariant, this.getBase().getAbsVariant(), null, 4, null));
      this.registerDataPoint(new UdsDataPointMapping(this._wssTestStatus, this.getBase().getWssTestStatus(), null, 4, null));
   }

   @Override
   public void logComponentInformation() {
      LOGGER.info("BAS: {} | {}", this.getSerialNumber().getValue(), this.getProductCode().getValue());
   }

   @NotNull
   @Override
   protected Bes2Device getObcDeviceType(@Nullable String productCode) {
      return Bes2Device.BAS;
   }

   @Nullable
   @Override
   protected Object doFblInitialization(@NotNull Continuation<? super Unit> $completion) {
      return Unit.INSTANCE;
   }

   @Nullable
   @Override
   protected Object doFblIdentificationReading(@NotNull Continuation<? super Unit> $completion) {
      Bes2BasAdapterImpl.doFblIdentificationReading$1 $continuation;
      label39: {
         if ($completion instanceof Bes2BasAdapterImpl.doFblIdentificationReading$1) {
            $continuation = (Bes2BasAdapterImpl.doFblIdentificationReading$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label39;
            }
         }

         $continuation = new Bes2BasAdapterImpl.doFblIdentificationReading$1(this, $completion);
      }

      Object coroutineSuspended;
      label31: {
         Object $result = $continuation.result;
         coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               UdsDataPointMapping componentTypeMapping = this.getComponentTypeMapping();
               $continuation.L$0 = this;
               $continuation.label = 1;
               if (this.readUdsDataPoint(componentTypeMapping, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:

               ResultKt.throwOnFailure($result);
               break;
            case 2:

               ResultKt.throwOnFailure($result);
               break label31;
            case 3:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         UdsDataPointMapping hardwareVersionMapping = this.getHardwareVersionMapping();
         $continuation.L$0 = this;
         $continuation.label = 2;
         if (this.readUdsDataPoint(hardwareVersionMapping, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      UdsDataPointMapping softwareVersionMapping = this.getSoftwareVersionMapping();
      $continuation.L$0 = null;
      $continuation.label = 3;
      return this.readUdsDataPoint(softwareVersionMapping, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BasAdapterImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-adapter-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "Bes2BasAdapterImpl.kt",
      l = {89, 90, 91},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "this"},
      m = "doFblIdentificationReading",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BasAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doFblIdentificationReading$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BasAdapterImpl this$0;
      int label;

      doFblIdentificationReading$1(Bes2BasAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.doFblIdentificationReading(this);
      }
   }
}
