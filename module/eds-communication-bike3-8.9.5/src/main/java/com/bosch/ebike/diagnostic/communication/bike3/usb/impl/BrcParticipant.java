package com.bosch.ebike.diagnostic.communication.bike3.usb.impl;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.communication.bike3.usb.api.Brc;
import com.bosch.ebike.diagnostic.communication.bike3.usb.api.BrcService;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.List;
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
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/impl/BrcParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "delegate",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/BrcService;",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/BrcService;)V",
         "getDelegate$eds_communication_bike3",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/BrcService;",
         "doInit",
         "",
         "eds-communication-bike3"
   }
)
public final class BrcParticipant extends LegacyParticipant {
   @NotNull
   private final BrcService delegate;

   @Inject
   private BrcParticipant(BrcService delegate) {
      super(
         Brc.INSTANCE,
         CollectionsKt.<DataPoint<?>>listOf(
            Brc.DataPoints.BrcCount.INSTANCE,
            Brc.DataPoints.BrcCountApplication.INSTANCE,
            Brc.DataPoints.BrcCountBootloader.INSTANCE,
            Brc.DataPoints.BrcBootloaders.INSTANCE
         )
      );
      this.delegate = delegate;
   }

   @NotNull
   public final BrcService getDelegate$eds_communication_bike3() {
      return this.delegate;
   }

   @Override
   protected void doInit() {
      this.update(Brc.DataPoints.BrcCount.INSTANCE, 0);
      this.update(Brc.DataPoints.BrcCountApplication.INSTANCE, 0);
      this.update(Brc.DataPoints.BrcCountBootloader.INSTANCE, 0);
      this.update(Brc.DataPoints.BrcBootloaders.INSTANCE, new ArrayList<>());
      this.afterInitialization(this.delegate, () -> BrcParticipant.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(BrcParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getBrcCount(), new BrcParticipant.doInit$1$1(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getBrcCountApplication(), new BrcParticipant.doInit$1$2(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getBrcCountBootloader(), new BrcParticipant.doInit$1$3(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getBrcBootloaders(), new BrcParticipant.doInit$1$4(this$0, null)), this$0.getScope());
      FlowKt.launchIn(FlowKt.onEach(this$0.delegate.getUsbChange(), new BrcParticipant.doInit$1$5(this$0, null)), this$0.getScope());
   }

   public static final void access$update(BrcParticipant $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   @DebugMetadata(
      f = "BrcParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.usb.impl.BrcParticipant$doInit$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1$1 extends SuspendLambda implements Function2<Object, Object, Object> {  // Typargumente angepasst (Original generisch)
      int label;
      int I$0;
      final BrcParticipant this$0;

      doInit$1$1(BrcParticipant $receiver, Continuation $completion) {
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
               int it = this.I$0;
               BrcParticipant.access$update(this.this$0, Brc.DataPoints.BrcCount.INSTANCE, Boxing.boxInt(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BrcParticipant.doInit$1$1 continuation = new BrcParticipant.doInit$1$1(this.this$0, $completion);
         continuation.I$0 = ((Number)value).intValue();
         return continuation;
      }

      @Nullable
      public final Object invoke(int p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcParticipant.doInit$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((java.lang.Number)p1).intValue(), ((kotlin.coroutines.Continuation)p2));
      }
   }

   @DebugMetadata(
      f = "BrcParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.usb.impl.BrcParticipant$doInit$1$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1$2 extends SuspendLambda implements Function2<Object, Object, Object> {  // Typargumente angepasst (Original generisch)
      int label;
      int I$0;
      final BrcParticipant this$0;

      doInit$1$2(BrcParticipant $receiver, Continuation $completion) {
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
               int it = this.I$0;
               BrcParticipant.access$update(this.this$0, Brc.DataPoints.BrcCountApplication.INSTANCE, Boxing.boxInt(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BrcParticipant.doInit$1$2 continuation = new BrcParticipant.doInit$1$2(this.this$0, $completion);
         continuation.I$0 = ((Number)value).intValue();
         return continuation;
      }

      @Nullable
      public final Object invoke(int p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcParticipant.doInit$1$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((java.lang.Number)p1).intValue(), ((kotlin.coroutines.Continuation)p2));
      }
   }

   @DebugMetadata(
      f = "BrcParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.usb.impl.BrcParticipant$doInit$1$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1$3 extends SuspendLambda implements Function2<Object, Object, Object> {  // Typargumente angepasst (Original generisch)
      int label;
      int I$0;
      final BrcParticipant this$0;

      doInit$1$3(BrcParticipant $receiver, Continuation $completion) {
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
               int it = this.I$0;
               BrcParticipant.access$update(this.this$0, Brc.DataPoints.BrcCountBootloader.INSTANCE, Boxing.boxInt(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BrcParticipant.doInit$1$3 continuation = new BrcParticipant.doInit$1$3(this.this$0, $completion);
         continuation.I$0 = ((Number)value).intValue();
         return continuation;
      }

      @Nullable
      public final Object invoke(int p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcParticipant.doInit$1$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((java.lang.Number)p1).intValue(), ((kotlin.coroutines.Continuation)p2));
      }
   }

   @DebugMetadata(
      f = "BrcParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.usb.impl.BrcParticipant$doInit$1$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "", ""}
   )
   static final class doInit$1$4 extends SuspendLambda implements Function2<Object, Object, Object> {  // Typargumente angepasst (Original generisch)
      int label;
      Object L$0;
      final BrcParticipant this$0;

      doInit$1$4(BrcParticipant $receiver, Continuation $completion) {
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
               List it = (List)this.L$0;
               BrcParticipant.access$update(this.this$0, Brc.DataPoints.BrcBootloaders.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BrcParticipant.doInit$1$4 continuation = new BrcParticipant.doInit$1$4(this.this$0, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(@NotNull List<Integer> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcParticipant.doInit$1$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((java.util.List)p1), ((kotlin.coroutines.Continuation)p2));
      }
   }

   @DebugMetadata(
      f = "BrcParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.usb.impl.BrcParticipant$doInit$1$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$BrcUsbEventType;"}
   )
   static final class doInit$1$5 extends SuspendLambda implements Function2<Brc.BrcUsbEventType, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BrcParticipant this$0;

      doInit$1$5(BrcParticipant $receiver, Continuation $completion) {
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
               Brc.BrcUsbEventType it = (Brc.BrcUsbEventType)this.L$0;
               this.this$0.getBus().publish(Brc.Events.UsbChange.INSTANCE, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BrcParticipant.doInit$1$5 continuation = new BrcParticipant.doInit$1$5(this.this$0, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Brc.BrcUsbEventType p1, @Nullable Continuation<? super Unit> p2) {
         return ((BrcParticipant.doInit$1$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
