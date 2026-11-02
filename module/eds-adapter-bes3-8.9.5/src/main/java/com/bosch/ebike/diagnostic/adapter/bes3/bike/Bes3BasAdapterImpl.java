package com.bosch.ebike.diagnostic.adapter.bes3.bike;

import com.bosch.ebike.bes3.messagebus.SafeShortString;
import com.bosch.ebike.bes3.messagebus.SafeUint16;
import com.bosch.ebike.bes3.messagebus.SafeUint16NormFactor10;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.AntiLockBrakeSystemMessageBusWrapper;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BasAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.AntiLockBrakeSystem;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineDispatcher;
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
   d1 = "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001.B9\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\b\u0010,\u001a\u00020-H\u0014R\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0011X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0011X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0011X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u0011X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0014\u0010%\u001a\u00020&X\u0090\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u00118TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b+\u0010\u0014\u00a8\u0006/",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BasAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3SubAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BasAdapter;",
         "messageBusWrapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/AntiLockBrakeSystemMessageBusWrapper;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "singleThreadedDispatcher",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "dataPointCacheManagerFactory",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;",
         "brcAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;",
         "bduAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BduAdapterImpl;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/AntiLockBrakeSystemMessageBusWrapper;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BduAdapterImpl;)V",
         "absCalibration",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "",
         "getAbsCalibration",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "brakeHoseLengthFromFrontAbsToCaliper",
         "",
         "getBrakeHoseLengthFromFrontAbsToCaliper",
         "brakeHoseLengthFromMasterCylinderToFrontAbs",
         "getBrakeHoseLengthFromMasterCylinderToFrontAbs",
         "componentId",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$AntiLockBrakeSystem;",
         "getComponentId",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$AntiLockBrakeSystem;",
         "frontBrakeDiscDiameter",
         "getFrontBrakeDiscDiameter",
         "frontBrakeFoundation",
         "getFrontBrakeFoundation",
         "frontWheelCircumference",
         "",
         "getFrontWheelCircumference",
         "messageBusSchedulerComponent",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "getMessageBusSchedulerComponent$eds_adapter_bes3",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "udsIdentificationData",
         "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
         "getUdsIdentificationData",
         "doInit",
         "",
         "Companion",
         "eds-adapter-bes3"
   }
)
public final class Bes3BasAdapterImpl extends Bes3SubAdapterImpl implements Bes3BasAdapter {
   @NotNull
   public static final Bes3BasAdapterImpl.Companion Companion = new Bes3BasAdapterImpl.Companion(null);
   @NotNull
   private final Bes3BrcAdapterImpl brcAdapter;
   @NotNull
   private final Bes3BduAdapterImpl bduAdapter;
   @NotNull
   private final AntiLockBrakeSystem componentId;
   @NotNull
   private final MessageBusSchedulerComponent messageBusSchedulerComponent;
   @NotNull
   private final BikeState<String> absCalibration;
   @NotNull
   private final BikeState<String> frontBrakeFoundation;
   @NotNull
   private final BikeState<Integer> frontBrakeDiscDiameter;
   @NotNull
   private final BikeState<Double> frontWheelCircumference;
   @NotNull
   private final BikeState<Integer> brakeHoseLengthFromFrontAbsToCaliper;
   @NotNull
   private final BikeState<Integer> brakeHoseLengthFromMasterCylinderToFrontAbs;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes3BasAdapterImpl.class);
   @NotNull
   private static final Set<MainUseCase> diagnosisAndConfig;

   @Inject
   private Bes3BasAdapterImpl(
      AntiLockBrakeSystemMessageBusWrapper messageBusWrapper,
      MessageBusSchedulerService messageBusScheduler,
      @Named("Dispatcher_SingleThreaded") CoroutineDispatcher singleThreadedDispatcher,
      DataPointCacheManager.Factory dataPointCacheManagerFactory,
      Bes3BrcAdapterImpl brcAdapter,
      Bes3BduAdapterImpl bduAdapter
   ) {
      super(messageBusWrapper, messageBusScheduler, singleThreadedDispatcher, dataPointCacheManagerFactory, brcAdapter, CollectionsKt.listOf(bduAdapter));
      this.brcAdapter = brcAdapter;
      this.bduAdapter = bduAdapter;
      this.componentId = AntiLockBrakeSystem.INSTANCE;
      this.messageBusSchedulerComponent = MessageBusSchedulerComponent.AntiLockBrakeSystem;
      this.absCalibration = (BikeState<String>)this.bikeState(
         messageBusWrapper.getAbsCalibrationType(), null, diagnosisAndConfig, Bes3BasAdapterImpl.absCalibration$1.INSTANCE
      );
      this.frontBrakeFoundation = (BikeState<String>)this.bikeState(
         messageBusWrapper.getFrontBrakeFoundation(), null, diagnosisAndConfig, Bes3BasAdapterImpl.frontBrakeFoundation$1.INSTANCE
      );
      this.frontBrakeDiscDiameter = (BikeState<Integer>)this.bikeState(
         messageBusWrapper.getFrontBrakeDiscSize(), null, diagnosisAndConfig, Bes3BasAdapterImpl.frontBrakeDiscDiameter$1.INSTANCE
      );
      this.frontWheelCircumference = (BikeState<Double>)this.bikeState(
         messageBusWrapper.getFrontWheelCircumference(), null, diagnosisAndConfig, Bes3BasAdapterImpl.frontWheelCircumference$1.INSTANCE
      );
      this.brakeHoseLengthFromFrontAbsToCaliper = (BikeState<Integer>)this.bikeState(
         messageBusWrapper.getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper(),
         null,
         diagnosisAndConfig,
         Bes3BasAdapterImpl.brakeHoseLengthFromFrontAbsToCaliper$1.INSTANCE
      );
      this.brakeHoseLengthFromMasterCylinderToFrontAbs = (BikeState<Integer>)this.bikeState(
         messageBusWrapper.getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem(),
         null,
         diagnosisAndConfig,
         Bes3BasAdapterImpl.brakeHoseLengthFromMasterCylinderToFrontAbs$1.INSTANCE
      );
   }

   @NotNull
   public AntiLockBrakeSystem getComponentId() {
      return this.componentId;
   }

   @NotNull
   @Override
   public MessageBusSchedulerComponent getMessageBusSchedulerComponent$eds_adapter_bes3() {
      return this.messageBusSchedulerComponent;
   }

   @NotNull
   @Override
   protected BikeState<UdsIdentificationData> getUdsIdentificationData() {
      return (BikeState<UdsIdentificationData>)this.brcAdapter.getAntiLockBrakeSystemUdsIdentificationData();
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(FlowKt.onEach(this.bduAdapter.getFrontAntiLockBrakeSystemConfigured(), new Bes3BasAdapterImpl.doInit$1(this, null)), this.getScope());
   }

   @NotNull
   @Override
   public BikeState<String> getAbsCalibration() {
      return this.absCalibration;
   }

   @NotNull
   @Override
   public BikeState<String> getFrontBrakeFoundation() {
      return this.frontBrakeFoundation;
   }

   @NotNull
   @Override
   public BikeState<Integer> getFrontBrakeDiscDiameter() {
      return this.frontBrakeDiscDiameter;
   }

   @NotNull
   @Override
   public BikeState<Double> getFrontWheelCircumference() {
      return this.frontWheelCircumference;
   }

   @NotNull
   @Override
   public BikeState<Integer> getBrakeHoseLengthFromFrontAbsToCaliper() {
      return this.brakeHoseLengthFromFrontAbsToCaliper;
   }

   @NotNull
   @Override
   public BikeState<Integer> getBrakeHoseLengthFromMasterCylinderToFrontAbs() {
      return this.brakeHoseLengthFromMasterCylinderToFrontAbs;
   }

   static {
      MainUseCase[] mainUseCases = new MainUseCase[]{MainUseCase.DIAGNOSIS, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      diagnosisAndConfig = SetsKt.setOf(mainUseCases);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BasAdapterImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "diagnosisAndConfig",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
            "eds-adapter-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/SafeShortString;", "invoke"}
   )
   static final class absCalibration$1 extends Lambda<String> implements Function1<SafeShortString, String> {
      public static final Bes3BasAdapterImpl.absCalibration$1 INSTANCE = new Bes3BasAdapterImpl.absCalibration$1();

      absCalibration$1() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull SafeShortString it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getType();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/SafeUint16;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/SafeUint16;)Ljava/lang/Integer;"
      }
   )
   static final class brakeHoseLengthFromFrontAbsToCaliper$1 extends Lambda<Integer> implements Function1<SafeUint16, Integer> {
      public static final Bes3BasAdapterImpl.brakeHoseLengthFromFrontAbsToCaliper$1 INSTANCE = new Bes3BasAdapterImpl.brakeHoseLengthFromFrontAbsToCaliper$1();

      brakeHoseLengthFromFrontAbsToCaliper$1() {
         super(1);
      }

      @Nullable
      public final Integer invoke(@NotNull SafeUint16 it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/SafeUint16;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/SafeUint16;)Ljava/lang/Integer;"
      }
   )
   static final class brakeHoseLengthFromMasterCylinderToFrontAbs$1 extends Lambda<Integer> implements Function1<SafeUint16, Integer> {
      public static final Bes3BasAdapterImpl.brakeHoseLengthFromMasterCylinderToFrontAbs$1 INSTANCE = new Bes3BasAdapterImpl.brakeHoseLengthFromMasterCylinderToFrontAbs$1();

      brakeHoseLengthFromMasterCylinderToFrontAbs$1() {
         super(1);
      }

      @Nullable
      public final Integer invoke(@NotNull SafeUint16 it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @DebugMetadata(
      f = "Bes3BasAdapterImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BasAdapterImpl$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Object, Object, Object> {
      int label;
      boolean Z$0;
      final Bes3BasAdapterImpl this$0;

      doInit$1(Bes3BasAdapterImpl $receiver, Continuation $completion) {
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
               boolean it = this.Z$0;
               this.this$0.get_availableAtSomePoint().setValue(Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes3BasAdapterImpl.doInit$1 continuation = new Bes3BasAdapterImpl.doInit$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes3BasAdapterImpl.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1, java.lang.Object p2) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue(), ((kotlin.coroutines.Continuation)p2));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/SafeUint16;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/SafeUint16;)Ljava/lang/Integer;"
      }
   )
   static final class frontBrakeDiscDiameter$1 extends Lambda<Integer> implements Function1<SafeUint16, Integer> {
      public static final Bes3BasAdapterImpl.frontBrakeDiscDiameter$1 INSTANCE = new Bes3BasAdapterImpl.frontBrakeDiscDiameter$1();

      frontBrakeDiscDiameter$1() {
         super(1);
      }

      @Nullable
      public final Integer invoke(@NotNull SafeUint16 it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/SafeShortString;", "invoke"}
   )
   static final class frontBrakeFoundation$1 extends Lambda<String> implements Function1<SafeShortString, String> {
      public static final Bes3BasAdapterImpl.frontBrakeFoundation$1 INSTANCE = new Bes3BasAdapterImpl.frontBrakeFoundation$1();

      frontBrakeFoundation$1() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull SafeShortString it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getType();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/SafeUint16NormFactor10;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/SafeUint16NormFactor10;)Ljava/lang/Double;"
      }
   )
   static final class frontWheelCircumference$1 extends Lambda<Double> implements Function1<SafeUint16NormFactor10, Double> {
      public static final Bes3BasAdapterImpl.frontWheelCircumference$1 INSTANCE = new Bes3BasAdapterImpl.frontWheelCircumference$1();

      frontWheelCircumference$1() {
         super(1);
      }

      @Nullable
      public final Double invoke(@NotNull SafeUint16NormFactor10 it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return com.bosch.ebike.messagebus.MessageBus.AntiLockBrakeSystem.Companion.normalizeSafeUint16NormFactor10Value(it.getValue());
      }
   }
}
