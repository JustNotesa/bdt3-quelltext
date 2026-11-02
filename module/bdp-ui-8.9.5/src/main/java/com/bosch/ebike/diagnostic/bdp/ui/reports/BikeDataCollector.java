package com.bosch.ebike.diagnostic.bdp.ui.reports;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.UUID;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\"\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/BikeDataCollector;",
         "",
         "mixin",
         "Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lkotlinx/coroutines/CoroutineScope;)V",
         "<set-?>",
         "",
         "lastBrandName",
         "getLastBrandName",
         "()Ljava/lang/String;",
         "lastOemBikeId",
         "getLastOemBikeId",
         "lastSystemIdAsString",
         "getLastSystemIdAsString",
         "getMixin",
         "()Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;",
         "getMotor",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "getScope",
         "()Lkotlinx/coroutines/CoroutineScope;",
         "subscribeToBes3DriveUnitConnection",
         "",
         "updateBes2CachedValues",
         "isConnected",
         "",
         "updateBes3CachedValues",
         "bdp-ui"
   }
)
public final class BikeDataCollector {
   @NotNull
   private final ParticipantMixin mixin;
   @NotNull
   private final Bes2MotorInformationService motor;
   @NotNull
   private final CoroutineScope scope;
   @Nullable
   private String lastOemBikeId;
   @Nullable
   private String lastBrandName;
   @Nullable
   private String lastSystemIdAsString;

   @Inject
   public BikeDataCollector(
      @NotNull ParticipantMixin mixin, @NotNull Bes2MotorInformationService motor, @Named("CoroutineScope_DefaultScope") @NotNull CoroutineScope scope
   ) {
      super();
      Intrinsics.checkNotNullParameter(mixin, "mixin");
      Intrinsics.checkNotNullParameter(motor, "motor");
      Intrinsics.checkNotNullParameter(scope, "scope");
      this.mixin = mixin;
      this.motor = motor;
      this.scope = scope;
      this.subscribeToBes3DriveUnitConnection();
      FlowKt.launchIn(FlowKt.onEach(this.motor.getComponentConnectedAndReadOut(), new BikeDataCollector.$1(this, null)), this.scope);
   }

   @NotNull
   public final ParticipantMixin getMixin() {
      return this.mixin;
   }

   @NotNull
   public final Bes2MotorInformationService getMotor() {
      return this.motor;
   }

   @NotNull
   public final CoroutineScope getScope() {
      return this.scope;
   }

   @Nullable
   public final String getLastOemBikeId() {
      return this.lastOemBikeId;
   }

   @Nullable
   public final String getLastBrandName() {
      return this.lastBrandName;
   }

   @Nullable
   public final String getLastSystemIdAsString() {
      return this.lastSystemIdAsString;
   }

   private final void subscribeToBes3DriveUnitConnection() {
      this.mixin
         .subscribeToDataPointAndRead(
            DriveUnit.INSTANCE.getDataPoints().getComponentConnectedAndFullyReadOut(),
            (Consumer<Boolean>) isConnected -> BikeDataCollector.subscribeToBes3DriveUnitConnection$lambda$0(this, isConnected)
         );
   }

   private final void updateBes3CachedValues(boolean isConnected) {
      if (isConnected) {
         this.lastOemBikeId = this.mixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemBikeId());
         this.lastBrandName = this.mixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemBrandName());
         UUID bikeId = this.mixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
         this.lastSystemIdAsString = bikeId != null ? bikeId.toString() : null;
      }
   }

   private final void updateBes2CachedValues(boolean isConnected) {
      if (isConnected) {
         this.lastOemBikeId = this.motor.getOemBikeId().getValue();
         this.lastBrandName = null;
         this.lastSystemIdAsString = null;
      }
   }

   private static final void subscribeToBes3DriveUnitConnection$lambda$0(BikeDataCollector this$0, Boolean isConnected) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.updateBes3CachedValues(isConnected != null ? isConnected : false);
   }

   public static final void access$updateBes2CachedValues(BikeDataCollector $this, boolean isConnected) {
      $this.updateBes2CachedValues(isConnected);
   }

   @DebugMetadata(
      f = "BikeDataCollector.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.reports.BikeDataCollector$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class $1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final BikeDataCollector this$0;

      $1(BikeDataCollector $receiver, Continuation $completion) {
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
               BikeDataCollector.access$updateBes2CachedValues(this.this$0, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeDataCollector.$1 continuation = new BikeDataCollector.$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeDataCollector.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Nullable
      @Override
      public final Object invoke(Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return this.invoke(p1.booleanValue(), p2);
      }
   }
}
