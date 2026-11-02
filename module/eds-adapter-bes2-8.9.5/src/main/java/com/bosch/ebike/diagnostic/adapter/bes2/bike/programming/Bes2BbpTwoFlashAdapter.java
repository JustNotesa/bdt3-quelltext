package com.bosch.ebike.diagnostic.adapter.bes2.bike.programming;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewayPriorityView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB\u0005\u00a2\u0006\u0002\u0010\u0003J\u0011\u0010\u0007\u001a\u00020\bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BbpTwoFlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2UdsFlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP2;",
         "()V",
         "base",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP2;",
         "restartAfterProgramming",
         "",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "Provider",
         "eds-adapter-bes2"
   }
)
public final class Bes2BbpTwoFlashAdapter extends Bes2UdsFlashAdapter<Bes2Uds.BBP2> {
   @NotNull
   public static final Bes2BbpTwoFlashAdapter.Companion Companion = new Bes2BbpTwoFlashAdapter.Companion(null);
   @NotNull
   private final Bes2Uds.BBP2 base = Bes2Uds.BBP2.INSTANCE;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2BbpTwoFlashAdapter.class);
   private static final long DELAY_AFTER_RESET_MS = 2000L;

   @NotNull
   public Bes2Uds.BBP2 getBase() {
      return this.base;
   }

   @Nullable
   @Override
   public Object restartAfterProgramming(@NotNull Continuation<? super Unit> $completion) {
      Bes2BbpTwoFlashAdapter.restartAfterProgramming$1 $continuation;
      label57: {
         if ($completion instanceof Bes2BbpTwoFlashAdapter.restartAfterProgramming$1) {
            $continuation = (Bes2BbpTwoFlashAdapter.restartAfterProgramming$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label57;
            }
         }

         $continuation = new Bes2BbpTwoFlashAdapter.restartAfterProgramming$1(this, $completion);
      }

      Object coroutineSuspended;
      label66: {
         label46: {
            label45: {
               Object $result = $continuation.result;
               coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     LOGGER.info("BBP1 - Hard reset");
                     Bes2GatewayPriorityView bbp1ResetGateway = this.getGateway();
                     Bes2UdsDataPoint.ICallable bbp1ResetPoint = Bes2Uds.BBP1.INSTANCE.getHardReset();
                     Unit unitArg = Unit.INSTANCE;
                     $continuation.L$0 = this;
                     $continuation.label = 1;
                     if (bbp1ResetGateway.callPriority(bbp1ResetPoint, unitArg, $continuation) == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                     break;
                  case 1:

                     ResultKt.throwOnFailure($result);
                     break;
                  case 2:

                     ResultKt.throwOnFailure($result);
                     break label45;
                  case 3:

                     ResultKt.throwOnFailure($result);
                     break label46;
                  case 4:

                     ResultKt.throwOnFailure($result);
                     break label66;
                  case 5:
                     ResultKt.throwOnFailure($result);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               LOGGER.info("BBP2 - Hard reset");
               Bes2GatewayPriorityView bbp2ResetGateway = this.getGateway();
               Bes2UdsDataPoint.ICallable bbp2ResetPoint = Bes2Uds.BBP2.INSTANCE.getHardReset();
               Unit unitArg = Unit.INSTANCE;
               $continuation.L$0 = this;
               $continuation.label = 2;
               if (bbp2ResetGateway.callPriority(bbp2ResetPoint, unitArg, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            $continuation.L$0 = this;
            $continuation.label = 3;
            if (DelayKt.delay(2000L, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         LOGGER.info("BBP1 - Start extended session");
         Bes2GatewayPriorityView bbp1SessionGateway = this.getGateway();
         Bes2UdsDataPoint.ICallable bbp1EnterSessionPoint = Bes2Uds.BBP1.INSTANCE.getEnterSession();
         UdsSession bbp1Session = UdsSession.EXTENDED_SESSION;
         $continuation.L$0 = this;
         $continuation.label = 4;
         if (bbp1SessionGateway.callPriority(bbp1EnterSessionPoint, bbp1Session, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      LOGGER.info("BBP2 - Start extended session");
      Bes2GatewayPriorityView bbp2SessionGateway = this.getGateway();
      Bes2UdsDataPoint.ICallable bbp2EnterSessionPoint = Bes2Uds.BBP2.INSTANCE.getEnterSession();
      UdsSession bbp2Session = UdsSession.EXTENDED_SESSION;
      $continuation.L$0 = null;
      $continuation.label = 5;
      return bbp2SessionGateway.callPriority(bbp2EnterSessionPoint, bbp2Session, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BbpTwoFlashAdapter$Companion;",
            "",
            "()V",
            "DELAY_AFTER_RESET_MS",
            "",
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

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BbpTwoFlashAdapter$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BbpTwoFlashAdapter;",
            "base",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP2;",
            "eds-adapter-bes2"
      }
   )
   public interface Provider {
      @NotNull
      Bes2BbpTwoFlashAdapter get(@NotNull Bes2Uds.BBP2 base);
   }

   @DebugMetadata(
      f = "Bes2BbpTwoFlashAdapter.kt",
      l = {36, 38, 39, 41, 43},
      i = {0, 1, 2, 3},
      s = {"L$0", "L$0", "L$0", "L$0"},
      n = {"this", "this", "this", "this"},
      m = "restartAfterProgramming",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BbpTwoFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class restartAfterProgramming$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BbpTwoFlashAdapter this$0;
      int label;

      restartAfterProgramming$1(Bes2BbpTwoFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.restartAfterProgramming(this);
      }
   }
}
