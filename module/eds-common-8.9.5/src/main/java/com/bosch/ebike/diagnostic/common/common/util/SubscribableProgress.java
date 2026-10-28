package com.bosch.ebike.diagnostic.common.common.util;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.apache.log4j.Level;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SubscribableProgress {
   private static final Logger LOGGER = LoggerFactory.getLogger(SubscribableProgress.class);
   private final List<DoubleConsumer> progressSubscribers = Collections.synchronizedList(new ArrayList<>());
   private final List<Consumer<Boolean>> completedSubscribers = Collections.synchronizedList(new ArrayList<>());
   private final List<Consumer<ErrorResult>> abortedSubscribers = Collections.synchronizedList(new ArrayList<>());
   private boolean completed = false;
   private double progress = 0.0;
   protected ErrorResult abortedReason = null;

   public static SubscribableProgress fromFuture(CompletableFuture<?> future) {
      return fromEitherFuture(future.thenApply(Either::right));
   }

   public static <T> SubscribableProgress fromEitherFuture(CompletableFuture<Either<ErrorResult, T>> future) {
      var result = new SubscribableProgress() {
         volatile Object reference = null;
      };
      result.reference = future.whenComplete((o, throwable) -> {
         if (o != null) {
            o.handle(result::setAbortedReason, it -> result.setCompleted(true));
         } else {
            result.setAbortedReason(new ErrorResult.ExceptionThrown(throwable));
         }

         result.reference = null;
      });
      return result;
   }

   public static SubscribableProgress flatten(CompletableFuture<Either<ErrorResult, SubscribableProgress>> future, double futurePart) {
      SubscribableProgress firstProgress = new SubscribableProgress();
      future.whenComplete((r, t) -> firstProgress.setCompleted(true));
      return new SubscribableProgress.SubscribableProgressChain(
         firstProgress,
         futurePart,
         () -> {
            Either<SubscribableProgress, SubscribableProgress> actualOrFailedProgress = future.getNow(
                  Either.left(new ErrorResult.Interrupted("future was not done but we got here anyway???"))
               )
               .observeLeft(EitherUtils.log(LOGGER, "future call resulted in left", Level.DEBUG))
               .mapLeft(SubscribableProgress::failed);
            return Either.fromEither(actualOrFailedProgress);
         }
      );
   }

   public static SubscribableProgress failed() {
      return failed(SubscribableProgress.Cancelled.INSTANCE);
   }

   public static SubscribableProgress failed(ErrorResult e) {
      SubscribableProgress result = new SubscribableProgress();
      result.setAbortedReason(e);
      return result;
   }

   public static SubscribableProgress completed() {
      SubscribableProgress result = new SubscribableProgress();
      result.setCompleted(true);
      return result;
   }

   public static SubscribableProgress chainDirect(List<SubscribableProgress> progresses) {
      return chain(progresses.stream().map(it -> (Supplier<SubscribableProgress>)(() -> it)).collect(Collectors.toList()));
   }

   public static SubscribableProgress chain(List<Supplier<SubscribableProgress>> progresses) {
      SubscribableProgress result = completed();
      if (progresses.isEmpty()) {
         return result;
      }

      double percentPerProgress = 1.0 / progresses.size();
      int runningPercentage = 0;

      for (Supplier<SubscribableProgress> progress : progresses) {
         result = new SubscribableProgress.SubscribableProgressChain(result, runningPercentage, progress);
         runningPercentage = (int)(runningPercentage + percentPerProgress);
      }

      return result;
   }

   public void init() {
   }

   public void cancel() {
      this.progressSubscribers.clear();
      this.completedSubscribers.clear();
      this.abortedSubscribers.clear();
   }

   public ErrorResult getAbortedReason() {
      return this.abortedReason;
   }

   public void subscribeAndReadAborted(Consumer<ErrorResult> subscription) {
      this.getAbortedSubscribers().add(subscription);
      subscription.accept(this.getAbortedReason());
   }

   public boolean isAborted() {
      return this.abortedReason != null;
   }

   public void abort() {
      if (!this.isAborted()) {
         this.setAbortedReason(SubscribableProgress.Cancelled.INSTANCE);
      }
   }

   public void setAbortedReason(ErrorResult abortedReason) {
      if (!Objects.equals(this.abortedReason, abortedReason)) {
         this.abortedReason = abortedReason;
         this.getAbortedSubscribers().forEach(it -> it.accept(abortedReason));
      }
   }

   public void subscribeAndReadCompleted(Consumer<Boolean> subscription) {
      this.getCompletedSubscribers().add(subscription);
      subscription.accept(this.isCompleted());
   }

   public boolean isCompleted() {
      return this.completed;
   }

   public void setCompleted(boolean completed) {
      if (this.completed != completed) {
         this.completed = completed;
         this.getCompletedSubscribers().forEach(it -> it.accept(completed));
         if (completed) {
            this.setProgress(1.0);
         }
      }
   }

   public void subscribeAndReadProgress(DoubleConsumer subscription) {
      this.getProgressSubscribers().add(subscription);
      subscription.accept(this.getProgress());
   }

   public double getProgress() {
      return this.progress;
   }

   public void setProgress(double newProgress) {
      newProgress = Math.min(newProgress, 1.0);
      if (this.progress < newProgress) {
         this.progress = newProgress;
         this.getProgressSubscribers().forEach(it -> it.accept(this.progress));
      }
   }

   public void bumpProgress(double by) {
      this.setProgress(this.getProgress() + by);
   }

   protected List<DoubleConsumer> getProgressSubscribers() {
      return this.progressSubscribers;
   }

   protected List<Consumer<Boolean>> getCompletedSubscribers() {
      return this.completedSubscribers;
   }

   protected List<Consumer<ErrorResult>> getAbortedSubscribers() {
      return this.abortedSubscribers;
   }

   public static class Cancelled extends ErrorResult {
      public static final SubscribableProgress.Cancelled INSTANCE = new SubscribableProgress.Cancelled();

      private Cancelled() {
      }
   }

   public static class SubscribableProgressChain extends SubscribableProgress {
      protected final double completeIsReallyThisManyPercent;
      protected final SubscribableProgress first;
      protected final Supplier<SubscribableProgress> whenComplete;
      protected SubscribableProgress second = null;

      public SubscribableProgressChain(SubscribableProgress first, double completeIsReallyThisMuch, Supplier<SubscribableProgress> whenComplete) {
         this.completeIsReallyThisManyPercent = completeIsReallyThisMuch;
         this.first = first;
         this.whenComplete = whenComplete;
         first.subscribeAndReadAborted(this::setAbortedReason);
         first.subscribeAndReadCompleted(firstCompleted -> {
            if (firstCompleted && !this.isAborted()) {
               SubscribableProgress next = whenComplete.get();
               next.subscribeAndReadCompleted(this::setCompleted);
               next.subscribeAndReadAborted(this::setAbortedReason);
               next.subscribeAndReadProgress(p -> {
                  double scaledProgress = p / 1.0 * (1.0 - this.completeIsReallyThisManyPercent);
                  double realProgress = scaledProgress + this.completeIsReallyThisManyPercent;
                  this.setProgress(realProgress);
               });
            }
         });
         first.subscribeAndReadProgress(p -> this.setProgress(p / 1.0 * this.completeIsReallyThisManyPercent));
      }

      @Override
      public void setAbortedReason(ErrorResult abortedReason) {
         if (abortedReason != null && !this.isAborted()) {
            this.first.setAbortedReason(abortedReason);
            if (this.second != null) {
               this.second.setAbortedReason(abortedReason);
            }
         }

         super.setAbortedReason(abortedReason);
      }
   }

   public static class WithTimeout extends SubscribableProgress {
      protected final TaskFactory taskFactory;
      protected final SubscribableProgress delegate;
      protected final long timeoutMs;
      protected Task<Void> timeoutTask;

      public WithTimeout(TaskFactory taskFactory, SubscribableProgress delegate, long timeoutMs) {
         this.taskFactory = taskFactory;
         this.delegate = delegate;
         this.timeoutMs = timeoutMs;
      }

      @Override
      public void init() {
         super.init();
         this.delegate.init();
         this.timeoutTask = this.taskFactory.create(() -> {
            if (!this.isCompleted()) {
               this.setAbortedReason(SubscribableProgress.Cancelled.INSTANCE);
            }
         }).executeWithDelay(this.timeoutMs);
         this.delegate.subscribeAndReadCompleted(c -> {
            if (c != null && c && this.timeoutTask != null) {
               this.timeoutTask.cancelNow();
               this.timeoutTask = null;
            }
         });
      }

      @Override
      public void cancel() {
         super.cancel();
         this.delegate.cancel();
         if (this.timeoutTask != null) {
            this.timeoutTask.cancelNow();
            this.timeoutTask = null;
         }
      }

      @Override
      public void setCompleted(boolean completed) {
         this.delegate.setCompleted(completed);
         if (completed && this.timeoutTask != null) {
            this.timeoutTask.cancelNow();
            this.timeoutTask = null;
         }
      }

      @Override
      public boolean isAborted() {
         return this.delegate.isAborted();
      }

      @Override
      public void setAbortedReason(ErrorResult abortedReason) {
         this.delegate.setAbortedReason(abortedReason);
      }

      @Override
      public ErrorResult getAbortedReason() {
         return this.delegate.getAbortedReason();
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
      public void subscribeAndReadAborted(Consumer<ErrorResult> subscription) {
         this.delegate.subscribeAndReadAborted(subscription);
      }

      @Override
      public void subscribeAndReadCompleted(Consumer<Boolean> subscription) {
         this.delegate.subscribeAndReadCompleted(subscription);
      }

      @Override
      public void subscribeAndReadProgress(DoubleConsumer subscription) {
         this.delegate.subscribeAndReadProgress(subscription);
      }

      @Override
      public List<DoubleConsumer> getProgressSubscribers() {
         return this.delegate.getProgressSubscribers();
      }

      @Override
      public List<Consumer<Boolean>> getCompletedSubscribers() {
         return this.delegate.getCompletedSubscribers();
      }

      @Override
      public List<Consumer<ErrorResult>> getAbortedSubscribers() {
         return this.delegate.getAbortedSubscribers();
      }
   }
}
