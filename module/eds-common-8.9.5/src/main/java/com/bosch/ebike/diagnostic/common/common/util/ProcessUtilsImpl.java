package com.bosch.ebike.diagnostic.common.common.util;

import com.google.inject.Inject;
import com.google.inject.name.Named;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001e\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\r\b\u0001\u0010\u0004\u001a\u00070\u0005\u00a2\u0006\u0002\b\u0006\u00a2\u0006\u0002\u0010\u0007J'\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u00070\u0005\u00a2\u0006\u0002\b\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/util/ProcessUtilsImpl;",
         "Lcom/bosch/ebike/diagnostic/common/common/util/ProcessUtils;",
         "appUtils",
         "Lcom/bosch/ebike/diagnostic/common/common/util/AppUtils;",
         "io",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "Lorg/jetbrains/annotations/BlockingExecutor;",
         "(Lcom/bosch/ebike/diagnostic/common/common/util/AppUtils;Lkotlinx/coroutines/CoroutineDispatcher;)V",
         "runCommand",
         "Lcom/bosch/ebike/diagnostic/common/common/util/Execution;",
         "timeoutMs",
         "",
         "args",
         "",
         "",
         "(J[Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "eds-common"
   }
)
public final class ProcessUtilsImpl implements ProcessUtils {
   @NotNull
   public static final ProcessUtilsImpl.Companion Companion = new ProcessUtilsImpl.Companion(null);
   @NotNull
   private final AppUtils appUtils;
   @NotNull
   private final CoroutineDispatcher io;
   private static final Logger LOGGER = LoggerFactory.getLogger(ProcessUtilsImpl.class);

   @Inject
   private ProcessUtilsImpl(AppUtils appUtils, @Named("Dispatcher_IO") CoroutineDispatcher io) {
      this.appUtils = appUtils;
      this.io = io;
   }

   @Nullable
   @Override
   public Object runCommand(long timeoutMs, @NotNull String[] args, @NotNull Continuation<? super Execution> $completion) {
      ProcessUtilsImpl.runCommand$1 $continuation;
      label25: {
         if ($completion instanceof ProcessUtilsImpl.runCommand$1) {
            $continuation = (ProcessUtilsImpl.runCommand$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new ProcessUtilsImpl.runCommand$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Process p;
      Object queryFinishedValue;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            try {
               p = this.appUtils.exec(args);
            } catch (java.io.IOException $e) {
               throw ProcessUtilsImpl.<RuntimeException>$sneakyThrow($e);
            }
            CoroutineContext context = this.io;
            Function2 block = new ProcessUtilsImpl.runCommand$queryFinished$1(p, timeoutMs, null);
            $continuation.L$0 = p;
            $continuation.label = 1;
            queryFinishedValue = BuildersKt.withContext(context, block, $continuation);
            if (queryFinishedValue == suspended) {
               return suspended;
            }
            break;
         case 1:
            p = (Process)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            queryFinishedValue = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      boolean queryFinished = (Boolean)queryFinishedValue;
      int rawExitValue;
      if (!queryFinished) {
         LOGGER.error("Timeout running command");
         p.destroyForcibly();
         rawExitValue = -1;
      } else {
         rawExitValue = p.exitValue();
      }

      int exitValue = rawExitValue;
      List output = new BufferedReader(new InputStreamReader(p.getInputStream(), Charset.defaultCharset())).lines().toList();
      List error = new BufferedReader(new InputStreamReader(p.getErrorStream(), Charset.defaultCharset())).lines().toList();
      Intrinsics.checkNotNullExpressionValue(output, "output");
      Intrinsics.checkNotNullExpressionValue(error, "error");
      return new Execution(exitValue, output, error);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/util/ProcessUtilsImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-common"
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
      f = "ProcessUtilsImpl.kt",
      l = 35,
      i = 0,
      s = "L$0",
      n = "p",
      m = "runCommand",
      c = "com.bosch.ebike.diagnostic.common.common.util.ProcessUtilsImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class runCommand$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final ProcessUtilsImpl this$0;
      int label;

      runCommand$1(ProcessUtilsImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.runCommand(0L, null, this);
      }
   }

   @DebugMetadata(
      f = "ProcessUtilsImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.common.common.util.ProcessUtilsImpl$runCommand$queryFinished$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class runCommand$queryFinished$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
      int label;
      final Process $p;
      final long $timeoutMs;

      runCommand$queryFinished$1(Process $p, long $timeoutMs, Continuation $completion) {
         super(2, $completion);
         this.$p = $p;
         this.$timeoutMs = $timeoutMs;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               try {
                  return Boxing.boxBoolean(this.$p.waitFor(this.$timeoutMs, TimeUnit.MILLISECONDS));
               } catch (InterruptedException $e) {
                  throw ProcessUtilsImpl.<RuntimeException>$sneakyThrow($e);
               }
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new ProcessUtilsImpl.runCommand$queryFinished$1(this.$p, this.$timeoutMs, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Boolean> p2) {
         return ((ProcessUtilsImpl.runCommand$queryFinished$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t; // Kotlin kennt keine geprüften Ausnahmen: unverändert weiterwerfen
   }
}
