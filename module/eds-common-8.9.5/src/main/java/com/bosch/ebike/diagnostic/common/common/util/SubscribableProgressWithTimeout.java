package com.bosch.ebike.diagnostic.common.common.util;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0014\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00130\u0012H\u0016J\u0014\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00130\u0012H\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0012H\u0016J\b\u0010\u0019\u001a\u00020\u000bH\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\u0012\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\rH\u0016J\u001a\u0010\"\u001a\u00020\u000b2\u0010\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0013H\u0016J\u001a\u0010$\u001a\u00020\u000b2\u0010\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0013H\u0016J\u0012\u0010%\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0018H\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgressWithTimeout;",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "delegate",
         "timeoutMs",
         "",
         "(Lkotlinx/coroutines/CoroutineScope;Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;J)V",
         "timeoutTask",
         "Lkotlinx/coroutines/Job;",
         "bumpProgress",
         "",
         "by",
         "",
         "cancel",
         "getAbortedReason",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "getAbortedSubscribers",
         "",
         "Ljava/util/function/Consumer;",
         "getCompletedSubscribers",
         "",
         "getProgress",
         "getProgressSubscribers",
         "Ljava/util/function/DoubleConsumer;",
         "init",
         "isAborted",
         "isCompleted",
         "setAbortedReason",
         "abortedReason",
         "setCompleted",
         "completed",
         "setProgress",
         "newProgress",
         "subscribeAndReadAborted",
         "subscription",
         "subscribeAndReadCompleted",
         "subscribeAndReadProgress",
         "eds-common"
   }
)
public final class SubscribableProgressWithTimeout extends SubscribableProgress {
   @NotNull
   private final CoroutineScope scope;
   @NotNull
   private final SubscribableProgress delegate;
   private final long timeoutMs;
   @Nullable
   private Job timeoutTask;

   public SubscribableProgressWithTimeout(@NotNull CoroutineScope scope, @NotNull SubscribableProgress delegate, long timeoutMs) {
      super();
      Intrinsics.checkNotNullParameter(scope, "scope");
      Intrinsics.checkNotNullParameter(delegate, "delegate");
      this.scope = scope;
      this.delegate = delegate;
      this.timeoutMs = timeoutMs;
   }

   @Override
   public void init() {
      super.init();
      this.delegate.init();
      this.timeoutTask = KotlinBruecke.BuildersKt_launch$default(this.scope, null, null, new SubscribableProgressWithTimeout.init$1(this, null), 3, null);
      this.delegate.subscribeAndReadCompleted(c -> SubscribableProgressWithTimeout.init$lambda$0(this, c));
   }

   @Override
   public void cancel() {
      super.cancel();
      this.delegate.cancel();
      if (this.timeoutTask != null) {
         if (this.timeoutTask != null) {
            KotlinBruecke.Job_DefaultImpls_cancel$default(this.timeoutTask, null, 1, null);
         }

         this.timeoutTask = null;
      }
   }

   @Override
   public void setCompleted(boolean completed) {
      this.delegate.setCompleted(completed);
      if (completed && this.timeoutTask != null) {
         if (this.timeoutTask != null) {
            KotlinBruecke.Job_DefaultImpls_cancel$default(this.timeoutTask, null, 1, null);
         }

         this.timeoutTask = null;
      }
   }

   @Override
   public boolean isAborted() {
      return this.delegate.isAborted();
   }

   @Override
   public void setAbortedReason(@Nullable ErrorResult abortedReason) {
      this.delegate.setAbortedReason(abortedReason);
   }

   @NotNull
   @Override
   public ErrorResult getAbortedReason() {
      ErrorResult abortedReason = this.delegate.getAbortedReason();
      Intrinsics.checkNotNullExpressionValue(abortedReason, "delegate.getAbortedReason()");
      return abortedReason;
   }

   @Override
   public boolean isCompleted() {
      return this.delegate.isCompleted();
   }

   @Override
   public double getProgress() {
      return this.delegate.getProgress();
   }

   @Override
   public void setProgress(double newProgress) {
      this.delegate.setProgress(newProgress);
   }

   @Override
   public void bumpProgress(double by) {
      this.delegate.bumpProgress(by);
   }

   @Override
   public void subscribeAndReadAborted(@Nullable Consumer<ErrorResult> subscription) {
      this.delegate.subscribeAndReadAborted(subscription);
   }

   @Override
   public void subscribeAndReadCompleted(@Nullable Consumer<Boolean> subscription) {
      this.delegate.subscribeAndReadCompleted(subscription);
   }

   @Override
   public void subscribeAndReadProgress(@Nullable DoubleConsumer subscription) {
      this.delegate.subscribeAndReadProgress(subscription);
   }

   @NotNull
   @Override
   public List<DoubleConsumer> getProgressSubscribers() {
      List progressSubscribers = this.delegate.getProgressSubscribers();
      Intrinsics.checkNotNullExpressionValue(progressSubscribers, "delegate.progressSubscribers");
      return progressSubscribers;
   }

   @NotNull
   @Override
   public List<Consumer<Boolean>> getCompletedSubscribers() {
      List completedSubscribers = this.delegate.getCompletedSubscribers();
      Intrinsics.checkNotNullExpressionValue(completedSubscribers, "delegate.completedSubscribers");
      return completedSubscribers;
   }

   @NotNull
   @Override
   public List<Consumer<ErrorResult>> getAbortedSubscribers() {
      List abortedSubscribers = this.delegate.getAbortedSubscribers();
      Intrinsics.checkNotNullExpressionValue(abortedSubscribers, "delegate.abortedSubscribers");
      return abortedSubscribers;
   }

   private static final void init$lambda$0(SubscribableProgressWithTimeout this$0, Boolean c) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (c != null && c && this$0.timeoutTask != null) {
         if (this$0.timeoutTask != null) {
            KotlinBruecke.Job_DefaultImpls_cancel$default(this$0.timeoutTask, null, 1, null);
         }

         this$0.timeoutTask = null;
      }
   }

   public static final long access$getTimeoutMs$p(SubscribableProgressWithTimeout $this) {
      return $this.timeoutMs;
   }

   @DebugMetadata(
      f = "SubscribableProgressWithTimeout.kt",
      l = 28,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.common.common.util.SubscribableProgressWithTimeout$init$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final SubscribableProgressWithTimeout this$0;

      init$1(SubscribableProgressWithTimeout $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               long timeoutMs = SubscribableProgressWithTimeout.access$getTimeoutMs$p(this.this$0);
               Continuation continuation = this;
               this.label = 1;
               if (DelayKt.delay(timeoutMs, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         if (!this.this$0.isCompleted()) {
            this.this$0.setAbortedReason(SubscribableProgress.Cancelled.INSTANCE);
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new SubscribableProgressWithTimeout.init$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((SubscribableProgressWithTimeout.init$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
