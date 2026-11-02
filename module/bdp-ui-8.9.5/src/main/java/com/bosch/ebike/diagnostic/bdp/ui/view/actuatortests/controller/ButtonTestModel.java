package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BleDeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.service.bes3.actuatortest.ButtonTestService;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Button;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.inject.Inject;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001cRE\u0010\u0007\u001a6\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b \n*\u001a\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\b0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/actuatortests/controller/ButtonTestModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "buttonTestService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/actuatortest/ButtonTestService;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;Lcom/bosch/ebike/diagnostic/service/bes3/actuatortest/ButtonTestService;)V",
         "brcButtonDeviceToDeviceIdCache",
         "Lcom/google/common/cache/LoadingCache;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;",
         "kotlin.jvm.PlatformType",
         "",
         "getBrcButtonDeviceToDeviceIdCache",
         "()Lcom/google/common/cache/LoadingCache;",
         "<set-?>",
         "Lkotlinx/coroutines/Job;",
         "job",
         "getJob",
         "()Lkotlinx/coroutines/Job;",
         "pressedButtonProperty",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Button;",
         "getPressedButtonProperty",
         "()Ljavafx/beans/property/ObjectProperty;",
         "getDeviceId",
         "deviceIdentifier",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "startPolling",
         "",
         "isBle",
         "",
         "stopPolling",
         "Companion",
         "bdp-ui"
   }
)
public final class ButtonTestModel extends BdModel {
   @NotNull
   public static final ButtonTestModel.Companion Companion = new ButtonTestModel.Companion(null);
   @NotNull
   private final UiParticipantMixin uiParticipantMixin;
   @NotNull
   private final ButtonTestService buttonTestService;
   @NotNull
   private final ObjectProperty<Button> pressedButtonProperty;
   @Nullable
   private Job job;
   private final LoadingCache<ButtonDevice, Integer> brcButtonDeviceToDeviceIdCache;
   private static final Logger LOGGER = LoggerFactory.getLogger(ButtonTestModel.class);
   private static final long RPC_UPDATE_DATA_PERIOD_TIME_MS = 50L;
   private static final int DEFAULT_DEVICE_ID = 99;

   @Inject
   private ButtonTestModel(UiParticipantMixin uiParticipantMixin, ButtonTestService buttonTestService) {
      this.uiParticipantMixin = uiParticipantMixin;
      this.buttonTestService = buttonTestService;
      this.pressedButtonProperty = new SimpleObjectProperty<>();
      this.brcButtonDeviceToDeviceIdCache = CacheBuilder.newBuilder().build(new ButtonTestModel.brcButtonDeviceToDeviceIdCache$1(this));
   }

   @NotNull
   public final ObjectProperty<Button> getPressedButtonProperty() {
      return this.pressedButtonProperty;
   }

   @Nullable
   public final Job getJob() {
      return this.job;
   }

   public final LoadingCache<ButtonDevice, Integer> getBrcButtonDeviceToDeviceIdCache() {
      return this.brcButtonDeviceToDeviceIdCache;
   }

   public final void startPolling(@NotNull DeviceIdentifier deviceIdentifier, boolean isBle) {
      Intrinsics.checkNotNullParameter(deviceIdentifier, "deviceIdentifier");
      LOGGER.info("Start polling for pressed buttons");
      Flow $this$map$iv = FlowKt.distinctUntilChanged(FlowKt.flow(new ButtonTestModel.startPolling$1(this, null)));
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      this.job = FlowKt.launchIn(
         FlowKt.flowOn(
            FlowKt.onEach(
               FlowKt.flowOn(new ButtonTestModel$startPolling$$inlined$map$1($this$unsafeTransform$iv$iv, isBle, this, deviceIdentifier), this.getIo()),
               new ButtonTestModel.startPolling$3(this, null)
            ),
            this.getJavaFx()
         ),
         this.getScope()
      );
   }

   public final void stopPolling() {
      LOGGER.info("Stop polling for pressed buttons");
      if (this.job != null) {
         KotlinBruecke.Job_DefaultImpls_cancel$default(this.job, null, 1, null);
      }

      this.pressedButtonProperty.set(null);
      this.brcButtonDeviceToDeviceIdCache.invalidateAll();
   }

   public final int getDeviceId(@NotNull DeviceIdentifier deviceIdentifier) {
      Intrinsics.checkNotNullParameter(deviceIdentifier, "deviceIdentifier");
      int deviceId = DEFAULT_DEVICE_ID;
      if (deviceIdentifier instanceof BleDeviceIdentifier) {
         Object deviceIdValue = this.uiParticipantMixin
            .getBus()
            .rpcSync(RemoteControl.INSTANCE.getMethods().getBleIdentifierForDevice(), (BleDeviceIdentifier)deviceIdentifier)
            .orElse(DEFAULT_DEVICE_ID);
         Intrinsics.checkNotNullExpressionValue(deviceIdValue, "uiParticipantMixin.bus\n \u2026orElse(DEFAULT_DEVICE_ID)");
         deviceId = ((Number)deviceIdValue).intValue();
      }

      return deviceId;
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   public static final Logger access$getLOGGER$cp$ButtonTestModel() {
      return LOGGER;
   }

   public static final long access$getRPC_UPDATE_DATA_PERIOD_TIME_MS$cp() {
      return RPC_UPDATE_DATA_PERIOD_TIME_MS;
   }

   public static final int access$getDEFAULT_DEVICE_ID$cp() {
      return DEFAULT_DEVICE_ID;
   }

   public static final ButtonTestService access$getButtonTestService$p(ButtonTestModel $this) {
      return $this.buttonTestService;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/actuatortests/controller/ButtonTestModel$Companion;",
            "",
            "()V",
            "DEFAULT_DEVICE_ID",
            "",
            "getDEFAULT_DEVICE_ID",
            "()I",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "RPC_UPDATE_DATA_PERIOD_TIME_MS",
            "",
            "getRPC_UPDATE_DATA_PERIOD_TIME_MS",
            "()J",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public final Logger getLOGGER() {
         return ButtonTestModel.access$getLOGGER$cp$ButtonTestModel();
      }

      public final long getRPC_UPDATE_DATA_PERIOD_TIME_MS() {
         return ButtonTestModel.access$getRPC_UPDATE_DATA_PERIOD_TIME_MS$cp();
      }

      public final int getDEFAULT_DEVICE_ID() {
         return ButtonTestModel.access$getDEFAULT_DEVICE_ID$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001J\u0015\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/ui/view/actuatortests/controller/ButtonTestModel$brcButtonDeviceToDeviceIdCache$1",
            "Lcom/google/common/cache/CacheLoader;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;",
            "",
            "load",
            "deviceId",
            "(Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;)Ljava/lang/Integer;",
            "bdp-ui"
      }
   )
   public static final class brcButtonDeviceToDeviceIdCache$1 extends CacheLoader<ButtonDevice, Integer> {
      final ButtonTestModel this$0;

      brcButtonDeviceToDeviceIdCache$1(ButtonTestModel $receiver) {
         this.this$0 = $receiver;
      }

      @NotNull
      public Integer load(@NotNull ButtonDevice deviceId) throws Exception {
         Intrinsics.checkNotNullParameter(deviceId, "deviceId");
         int deviceIdValue;
         if (deviceId == ButtonDevice.REMOTE_CONTROL) {
            deviceIdValue = ButtonTestModel.Companion.getDEFAULT_DEVICE_ID();
         } else {
            Object deviceIdRaw = KotlinBruecke.BuildersKt_runBlocking$default(
               null, new ButtonTestModel.brcButtonDeviceToDeviceIdCache$1.load$1(this.this$0, deviceId, null), 1, null
            );
            Intrinsics.checkNotNullExpressionValue(deviceIdRaw, "load");
            deviceIdValue = ((Number)deviceIdRaw).intValue();
         }

         return deviceIdValue;
      }

      @DebugMetadata(
         f = "ButtonTestModel.kt",
         l = 64,
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.ButtonTestModel$brcButtonDeviceToDeviceIdCache$1$load$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\u008a@",
         d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class load$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
         int label;
         final ButtonTestModel this$0;
         final ButtonDevice $deviceId;

         load$1(ButtonTestModel $receiver, ButtonDevice $deviceId, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$deviceId = $deviceId;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object peripheralResult;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  ButtonTestService buttonTestService = ButtonTestModel.access$getButtonTestService$p(this.this$0);
                  ButtonDevice deviceId = this.$deviceId;
                  Continuation continuation = this;
                  this.label = 1;
                  peripheralResult = ButtonTestService.getPeripheralForButtonDevice$default(buttonTestService, deviceId, false, continuation, 2, null);
                  if (peripheralResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  peripheralResult = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return ((Either)peripheralResult)
               .observeLeft(EitherUtils.log(ButtonTestModel.Companion.getLOGGER(), "Error on getBleCentralGetPeripheralForButtonDevice {}"))
               .getRight();
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new ButtonTestModel.brcButtonDeviceToDeviceIdCache$1.load$1(this.this$0, this.$deviceId, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Integer> p2) {
            return ((ButtonTestModel.brcButtonDeviceToDeviceIdCache$1.load$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ButtonTestModel.kt",
      l = {78, 80, 82, 84},
      i = {0, 1, 2, 3},
      s = {"L$0", "L$0", "L$0", "L$0"},
      n = {"$this$flow", "$this$flow", "$this$flow", "$this$flow"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.ButtonTestModel$startPolling$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Button;"}
   )
   static final class startPolling$1
      extends SuspendLambda
      implements Function2<FlowCollector<? super List<? extends Button>>, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final ButtonTestModel this$0;

      startPolling$1(ButtonTestModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         FlowCollector $this$flow;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$flow = (FlowCollector)this.L$0;
               break;
            case 1:
               $this$flow = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure($result);
               Either $this$handleKt$iv = (Either)$result;
               boolean handleKtResult = false;
               if ($this$handleKt$iv.isLeft()) {
                  ErrorResult it = (ErrorResult)$this$handleKt$iv.getLeft();
                  boolean errorHandlerResult = false;
                  EitherUtils.log(ButtonTestModel.Companion.getLOGGER(), it, "error reading pressed buttons of remote control");
                  this.L$0 = $this$flow;
                  this.label = 2;
                  if ($this$flow.emit(null, this) == coroutineSuspended) {
                     return coroutineSuspended;
                  }
               } else {
                  List pressedButtons = (List)$this$handleKt$iv.getRight();
                  boolean successHandlerResult = false;
                  this.L$0 = $this$flow;
                  this.label = 3;
                  if ($this$flow.emit(pressedButtons, this) == coroutineSuspended) {
                     return coroutineSuspended;
                  }
               }

               long updateDelay1 = ButtonTestModel.Companion.getRPC_UPDATE_DATA_PERIOD_TIME_MS();
               Continuation delayContinuation1 = this;
               this.L$0 = $this$flow;
               this.label = 4;
               if (DelayKt.delay(updateDelay1, delayContinuation1) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 2:
               $this$flow = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure($result);
               long updateDelay2 = ButtonTestModel.Companion.getRPC_UPDATE_DATA_PERIOD_TIME_MS();
               Continuation delayContinuation2 = this;
               this.L$0 = $this$flow;
               this.label = 4;
               if (DelayKt.delay(updateDelay2, delayContinuation2) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 3:
               $this$flow = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure($result);
               long updateDelay3 = ButtonTestModel.Companion.getRPC_UPDATE_DATA_PERIOD_TIME_MS();
               Continuation delayContinuation3 = this;
               this.L$0 = $this$flow;
               this.label = 4;
               if (DelayKt.delay(updateDelay3, delayContinuation3) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 4:
               $this$flow = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         long updateDelay;
         Continuation delayContinuation;
         do {
            BikeState bikeState = ButtonTestModel.access$getButtonTestService$p(this.this$0).getPressedButtons();
            Continuation forceUpdateContinuation = this;
            this.L$0 = $this$flow;
            this.label = 1;
            Object pressedButtonsResult = bikeState.forceUpdate(false, forceUpdateContinuation);
            if (pressedButtonsResult == coroutineSuspended) {
               return coroutineSuspended;
            }

            Either $this$handleKt$iv = (Either)pressedButtonsResult;
            if ($this$handleKt$iv.isLeft()) {
               ErrorResult it = (ErrorResult)$this$handleKt$iv.getLeft();
               EitherUtils.log(ButtonTestModel.Companion.getLOGGER(), it, "error reading pressed buttons of remote control");
               this.L$0 = $this$flow;
               this.label = 2;
               if ($this$flow.emit(null, this) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            } else {
               List it = (List)$this$handleKt$iv.getRight();
               this.L$0 = $this$flow;
               this.label = 3;
               if ($this$flow.emit(it, this) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            updateDelay = ButtonTestModel.Companion.getRPC_UPDATE_DATA_PERIOD_TIME_MS();
            delayContinuation = this;
            this.L$0 = $this$flow;
            this.label = 4;
         } while (DelayKt.delay(updateDelay, delayContinuation) != coroutineSuspended);

         return coroutineSuspended;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ButtonTestModel.startPolling$1 continuation = new ButtonTestModel.startPolling$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object) continuation;
      }

      @Nullable
      public final Object invoke(@NotNull FlowCollector<? super List<? extends Button>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ButtonTestModel.startPolling$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ButtonTestModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.ButtonTestModel$startPolling$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Button;"}
   )
   static final class startPolling$3 extends SuspendLambda implements Function2<Button, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ButtonTestModel this$0;

      startPolling$3(ButtonTestModel $receiver, Continuation $completion) {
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
               Button it = (Button)this.L$0;
               ButtonTestModel.Companion.getLOGGER().info("Debounced button press event: " + it);
               this.this$0.getPressedButtonProperty().setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ButtonTestModel.startPolling$3 continuation = new ButtonTestModel.startPolling$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object) continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Button p1, @Nullable Continuation<? super Unit> p2) {
         return ((ButtonTestModel.startPolling$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
