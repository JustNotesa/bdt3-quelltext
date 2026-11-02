package com.bosch.ebike.diagnostic.common.service;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KMutableProperty0;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J4\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/service/CoroutineUtils;",
         "",
         "()V",
         "LOGGER",
         "Lorg/slf4j/Logger;",
         "kotlin.jvm.PlatformType",
         "reinitializeJob",
         "",
         "mutex",
         "timeout",
         "",
         "job",
         "Lkotlin/reflect/KMutableProperty0;",
         "Lkotlinx/coroutines/CompletableJob;",
         "thenRun",
         "Lkotlin/Function0;",
         "eds-common-service"
   }
)
public final class CoroutineUtils {
   @NotNull
   public static final CoroutineUtils INSTANCE = new CoroutineUtils();
   private static final Logger LOGGER = LoggerFactory.getLogger(CoroutineUtils.class);

   private CoroutineUtils() {
   }

   // $VF: Extended synchronized range to monitorexit
   public final void reinitializeJob(@NotNull Object mutex, long timeout, @NotNull KMutableProperty0<CompletableJob> job, @NotNull Function0<Unit> thenRun) {
      Intrinsics.checkNotNullParameter(mutex, "mutex");
      Intrinsics.checkNotNullParameter(job, "job");
      Intrinsics.checkNotNullParameter(thenRun, "thenRun");
      synchronized (mutex) {
         KotlinBruecke.BuildersKt_runBlocking$default(null, new CoroutineUtils.reinitializeJob$2$1(timeout, job, null), 1, null);
         thenRun.invoke();
         Unit unitResult = Unit.INSTANCE;
      }
   }

   public static void reinitializeJob$default(CoroutineUtils this$0, Object mutex, long timeout, KMutableProperty0 job, Function0 thenRun, int mask, Object marker) {
      if ((mask & 8) != 0) {
         thenRun = CoroutineUtils.reinitializeJob$1.INSTANCE;
      }

      this$0.reinitializeJob(mutex, timeout, job, thenRun);
   }

   public static final Logger access$getLOGGER$p() {
      return LOGGER;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "", "invoke"}
   )
   static final class reinitializeJob$1 extends Lambda<Unit> implements Function0<Unit> {
      public static final CoroutineUtils.reinitializeJob$1 INSTANCE = new CoroutineUtils.reinitializeJob$1();

      reinitializeJob$1() {
         super(0);
      }

      // Original: void invoke() + Brücke Object invoke() -> Unit.INSTANCE; in Java nur als eine Methode möglich
      public final Unit invoke() {
         return Unit.INSTANCE;
      }
   }

   @DebugMetadata(
      f = "CoroutineUtils.kt",
      l = 34,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.common.service.CoroutineUtils$reinitializeJob$2$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class reinitializeJob$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final long $timeout;
      final KMutableProperty0<CompletableJob> $job;

      reinitializeJob$2$1(long $timeout, KMutableProperty0 $job, Continuation $completion) {
         super(2, $completion);
         this.$timeout = $timeout;
         this.$job = $job;
      }

      // Ablauf neu geschrieben nach Bytecode (Vineflower-Fassung war nicht übersetzbar), Verhalten identisch
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);

               Object timeoutResult;
               try {
                  long timeoutValue = this.$timeout;
                  Function2 block = new CoroutineUtils.reinitializeJob$2$1.$1(this.$job, null);
                  Continuation continuation = this;
                  this.label = 1;
                  timeoutResult = TimeoutKt.withTimeout(timeoutValue, block, continuation);
               } catch (TimeoutCancellationException caughtThrowable) {
                  CoroutineUtils.access$getLOGGER$p().error("Timeout waiting for cancelling of job collection! will continue anyway...");
                  break;
               }

               if (timeoutResult == suspended) {
                  return suspended;
               }
               break;
            case 1:
               try {
                  ResultKt.throwOnFailure($result);
               } catch (TimeoutCancellationException caughtThrowable) {
                  CoroutineUtils.access$getLOGGER$p().error("Timeout waiting for cancelling of job collection! will continue anyway...");
               }
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         this.$job.set(KotlinBruecke.JobKt_Job$default(null, 1, null));
         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new CoroutineUtils.reinitializeJob$2$1(this.$timeout, this.$job, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((CoroutineUtils.reinitializeJob$2$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "CoroutineUtils.kt",
         l = 35,
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.common.service.CoroutineUtils$reinitializeJob$2$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final KMutableProperty0<CompletableJob> $job;

         $1(KMutableProperty0 $job, Continuation $completion) {
            super(2, $completion);
            this.$job = $job;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Job jobValue = this.$job.get();
                  Continuation continuation = this;
                  this.label = 1;
                  if (JobKt.cancelAndJoin(jobValue, continuation) == suspended) {
                     return suspended;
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
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new CoroutineUtils.reinitializeJob$2$1.$1(this.$job, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((CoroutineUtils.reinitializeJob$2$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
