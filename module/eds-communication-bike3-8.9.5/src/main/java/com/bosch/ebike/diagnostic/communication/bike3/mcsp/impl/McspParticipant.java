package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.mcsp.Mcsp;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspDataChannel;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/McspParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "delegate",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/McspServiceImpl;",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/McspServiceImpl;)V",
         "getDelegate",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/McspServiceImpl;",
         "doInit",
         "",
         "eds-communication-bike3"
   }
)
public final class McspParticipant extends LegacyParticipant {
   @NotNull
   private final McspServiceImpl delegate;

   @Inject
   private McspParticipant(McspServiceImpl delegate) {
      super(Mcsp.INSTANCE, CollectionsKt.listOf(Mcsp.DataPoints.BrcUsbVersion.INSTANCE));
      this.delegate = delegate;
   }

   @NotNull
   public final McspServiceImpl getDelegate() {
      return this.delegate;
   }

   @Override
   protected void doInit() {
      this.registerDataPoint(Mcsp.DataPoints.Connected.INSTANCE, false);
      this.afterInitialization(this.delegate, () -> McspParticipant.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(McspParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getConnected(), new McspParticipant.doInit$1$1(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getBrcUsbVersion(), new McspParticipant.doInit$1$2(this$0, null)), this$0.getScope());
      this$0.registerMethodWrapped(Mcsp.Methods.GetLbtpChannel.INSTANCE, new McspParticipant.doInit$1$3(this$0));
   }

   public static final void access$update(McspParticipant $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   @DebugMetadata(
      f = "McspParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.McspParticipant$doInit$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1$1 extends SuspendLambda implements Function2<Object, Object, Object> {  // Typargumente angepasst (Original generisch)
      int label;
      boolean Z$0;
      final McspParticipant this$0;

      doInit$1$1(McspParticipant $receiver, Continuation $completion) {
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
               McspParticipant.access$update(this.this$0, Mcsp.DataPoints.Connected.INSTANCE, Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         McspParticipant.doInit$1$1 continuation = new McspParticipant.doInit$1$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((McspParticipant.doInit$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue(), ((kotlin.coroutines.Continuation)p2));
      }
   }

   @DebugMetadata(
      f = "McspParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.McspParticipant$doInit$1$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1$2 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final McspParticipant this$0;

      doInit$1$2(McspParticipant $receiver, Continuation $completion) {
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
               Integer it = (Integer)this.L$0;
               McspParticipant.access$update(this.this$0, Mcsp.DataPoints.BrcUsbVersion.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         McspParticipant.doInit$1$2 continuation = new McspParticipant.doInit$1$2(this.this$0, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Integer p1, @Nullable Continuation<? super Unit> p2) {
         return ((McspParticipant.doInit$1$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspDataChannel;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspDataChannel;"
      }
   )
   static final class doInit$1$3 extends Lambda<McspDataChannel> implements Function1<Unit, McspDataChannel> {
      final McspParticipant this$0;

      doInit$1$3(McspParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final McspDataChannel invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate().getLbtpChannel();
      }
   }
}
