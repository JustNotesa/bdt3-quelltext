package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.usb.Bes2BikeConnectionState;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "delegate",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService;)V",
         "getDelegate",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService;",
         "doInit",
         "",
         "eds-domain-bes2"
   }
)
public final class Bes2BikeConnectionStateParticipant extends LegacyParticipant {
   @NotNull
   private final Bes2BikeConnectionStateService delegate;

   @Inject
   private Bes2BikeConnectionStateParticipant(Bes2BikeConnectionStateService delegate) {
      super(
         Bes2BikeConnectionState.INSTANCE,
         (java.util.List)CollectionsKt.listOf(
            new Bes2BikeConnectionState.DataPoints[]{Bes2BikeConnectionState.DataPoints.Bes2Bike.INSTANCE, Bes2BikeConnectionState.DataPoints.Bes2Pid.INSTANCE}
         )
      );
      this.delegate = delegate;
   }

   @NotNull
   public final Bes2BikeConnectionStateService getDelegate() {
      return this.delegate;
   }

   @Override
   protected void doInit() {
      this.afterInitialization(this.delegate, () -> Bes2BikeConnectionStateParticipant.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(Bes2BikeConnectionStateParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getBes2Pid(), new Bes2BikeConnectionStateParticipant.doInit$1$1(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getBes2Bike(), new Bes2BikeConnectionStateParticipant.doInit$1$2(this$0, null)), this$0.getScope());
      KotlinBruecke.FlowKt_buffer$default(this$0.delegate.getBes2Pid(), 0, null, 3, null);
   }

   public static final void access$update(Bes2BikeConnectionStateParticipant $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   @DebugMetadata(
      f = "Bes2BikeConnectionStateParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BikeConnectionStateParticipant$doInit$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\n\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1$1 extends SuspendLambda implements Function2<Short, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2BikeConnectionStateParticipant this$0;

      doInit$1$1(Bes2BikeConnectionStateParticipant $receiver, Continuation $completion) {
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
               Short it = (Short)this.L$0;
               Bes2BikeConnectionStateParticipant.access$update(this.this$0, Bes2BikeConnectionState.DataPoints.Bes2Pid.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BikeConnectionStateParticipant.doInit$1$1 continuation = new Bes2BikeConnectionStateParticipant.doInit$1$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Short p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BikeConnectionStateParticipant.doInit$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeConnectionStateParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BikeConnectionStateParticipant$doInit$1$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Object invoke(Boolean p1, Continuation<? super Unit> p2) {
         return this.invoke(p1.booleanValue(), p2);
      }

      int label;
      boolean Z$0;
      final Bes2BikeConnectionStateParticipant this$0;

      doInit$1$2(Bes2BikeConnectionStateParticipant $receiver, Continuation $completion) {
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
               Bes2BikeConnectionStateParticipant.access$update(this.this$0, Bes2BikeConnectionState.DataPoints.Bes2Bike.INSTANCE, Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BikeConnectionStateParticipant.doInit$1$2 continuation = new Bes2BikeConnectionStateParticipant.doInit$1$2(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BikeConnectionStateParticipant.doInit$1$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
