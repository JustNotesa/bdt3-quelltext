package com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.RequestSuspend.WriteRequest;
import com.bosch.ebike.messagebus.WritableDataPoint;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001a*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003:\u0001\u001aB7\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u000b\u00a2\u0006\u0002\u0010\fJ-\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u000e2\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0019R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R<\u0010\r\u001a$\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000f\u0012\u0002\b\u00030\u000e0\u000bX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateWriterImpl;",
         "K",
         "T",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateWriter;",
         "singleThreadedScheduler",
         "Lkotlin/coroutines/CoroutineContext;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "dp",
         "Lcom/bosch/ebike/messagebus/WritableDataPoint;",
         "writeTransformer",
         "Lkotlin/Function1;",
         "(Lkotlin/coroutines/CoroutineContext;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lcom/bosch/ebike/messagebus/WritableDataPoint;Lkotlin/jvm/functions/Function1;)V",
         "onNewValue",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "getOnNewValue",
         "()Lkotlin/jvm/functions/Function1;",
         "setOnNewValue",
         "(Lkotlin/jvm/functions/Function1;)V",
         "write",
         "",
         "newValue",
         "inForeground",
         "",
         "(Ljava/lang/Object;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "eds-adapter-bes3"
   }
)
public final class BikeStateWriterImpl<K, T> implements BikeStateWriter<T> {
   @NotNull
   public static final BikeStateWriterImpl.Companion Companion = new BikeStateWriterImpl.Companion(null);
   @NotNull
   private final CoroutineContext singleThreadedScheduler;
   @NotNull
   private final MessageBusSchedulerService messageBusScheduler;
   @NotNull
   private final WritableDataPoint<K> dp;
   @NotNull
   private final Function1<T, K> writeTransformer;
   public Function1<? super Either<ErrorResult, K>, ? extends Either<ErrorResult, ?>> onNewValue;
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeStateWriterImpl.class);

   public BikeStateWriterImpl(
      @NotNull CoroutineContext singleThreadedScheduler,
      @NotNull MessageBusSchedulerService messageBusScheduler,
      @NotNull WritableDataPoint<K> dp,
      @NotNull Function1<? super T, ? extends K> writeTransformer
   ) {
      super();
      Intrinsics.checkNotNullParameter(singleThreadedScheduler, "singleThreadedScheduler");
      Intrinsics.checkNotNullParameter(messageBusScheduler, "messageBusScheduler");
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(writeTransformer, "writeTransformer");
      this.singleThreadedScheduler = singleThreadedScheduler;
      this.messageBusScheduler = messageBusScheduler;
      this.dp = dp;
      this.writeTransformer = writeTransformer;
   }

   @NotNull
   public final Function1<Either<ErrorResult, K>, Either<ErrorResult, ?>> getOnNewValue() {
      if (this.onNewValue != null) {
         return (Function1<Either<ErrorResult, K>, Either<ErrorResult, ?>>)this.onNewValue;
      }

      Intrinsics.throwUninitializedPropertyAccessException("onNewValue");
      return null;
   }

   public final void setOnNewValue(@NotNull Function1<? super Either<ErrorResult, K>, ? extends Either<ErrorResult, ?>> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.onNewValue = $set$$$;
   }

   @Nullable
   @Override
   public Object write(T newValue, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      Continuation var4 = $completion;
      SafeContinuation var5 = new SafeContinuation(IntrinsicsKt.intercepted(var4));
      Continuation cont = var5;
      int $i$a$$suspendCoroutine$BikeStateWriterImpl$write$2 = 0;
      Object bikeValue = this.writeTransformer.invoke((T)newValue);
      this.messageBusScheduler
         .receiveRequest(
            new WriteRequest<>(
               inForeground,
               this.dp,
               (K)bikeValue,
               (Function2<? super Either<ErrorResult, K>, ? super Continuation<? super Unit>, ? extends Object>)(
                  new BikeStateWriterImpl.write$2$1<>(this, cont, null)
               )
            )
         )
         .handleLeft(new BikeStateWriterImpl.write$2$2<>(cont));
      Object var10000 = var5.getOrThrow();
      if (var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended($completion);
      }

      return var10000;
   }

   public static final CoroutineContext access$getSingleThreadedScheduler$p(BikeStateWriterImpl $this) {
      return $this.singleThreadedScheduler;
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateWriterImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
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

   @DebugMetadata(
      f = "BikeStateWriterImpl.kt",
      l = 40,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateWriterImpl$write$2$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00020\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "K",
            "T",
            "writeResult",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;"
      }
   )
   static final class write$2$1<K, T> extends SuspendLambda implements Function2<Either<ErrorResult, K>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BikeStateWriterImpl<K, T> this$0;
      final Continuation<Either<ErrorResult, Unit>> $cont;

      write$2$1(
         BikeStateWriterImpl<K, T> $receiver,
         Continuation<? super Either<ErrorResult, Unit>> $cont,
         Continuation<? super BikeStateWriterImpl.write$2$1> $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$cont = $cont;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Either writeResult = (Either)this.L$0;
               CoroutineContext var10000 = BikeStateWriterImpl.access$getSingleThreadedScheduler$p(this.this$0);
               Function2 var10001 = new BikeStateWriterImpl.write$2$1.$1<>(this.this$0, writeResult, this.$cont, null);
               Continuation var10002 = this;
               this.label = 1;
               if (BuildersKt.withContext(var10000, var10001, var10002) == var3) {
                  return var3;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeStateWriterImpl.write$2$1 var3 = new BikeStateWriterImpl.write$2$1<>(this.this$0, this.$cont, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull Either<ErrorResult, K> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeStateWriterImpl.write$2$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BikeStateWriterImpl.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateWriterImpl$write$2$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H\u008a@",
         d2 = {"<anonymous>", "", "K", "T", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1<K, T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BikeStateWriterImpl<K, T> this$0;
         final Either<ErrorResult, K> $writeResult;
         final Continuation<Either<ErrorResult, Unit>> $cont;

         $1(
            BikeStateWriterImpl<K, T> $receiver,
            Either<ErrorResult, K> $writeResult,
            Continuation<? super Either<ErrorResult, Unit>> $cont,
            Continuation<? super BikeStateWriterImpl.write$2$1.$1> $completion
         ) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$writeResult = $writeResult;
            this.$cont = $cont;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Either result = this.this$0.getOnNewValue().invoke(this.$writeResult);
                  this.$cont.resumeWith(KotlinBruecke.Result_constructor$impl(result.discard()));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new BikeStateWriterImpl.write$2$1.$1<>(this.this$0, this.$writeResult, this.$cont, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BikeStateWriterImpl.write$2$1.$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {"<anonymous>", "", "K", "T", "e", "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;", "kotlin.jvm.PlatformType", "accept"}
   )
   static final class write$2$2<T> implements Consumer {
      final Continuation<Either<ErrorResult, Unit>> $cont;

      write$2$2(Continuation<? super Either<ErrorResult, Unit>> $cont) {
         this.$cont = $cont;
      }

      public final void accept(ErrorResult e) {
         EitherUtils.log(BikeStateWriterImpl.access$getLOGGER$cp(), e, "Error submitting request");
         this.$cont.resumeWith(KotlinBruecke.Result_constructor$impl(Either.left(e)));
      }
   }
}
