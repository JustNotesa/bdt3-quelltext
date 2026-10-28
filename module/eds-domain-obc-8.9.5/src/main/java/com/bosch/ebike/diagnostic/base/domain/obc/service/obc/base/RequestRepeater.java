package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingSupplier;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004",
   d2 = {"Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/RequestRepeater;", "", "()V", "Companion", "eds-domain-obc"}
)
public final class RequestRepeater {
   @NotNull
   public static final RequestRepeater.Companion Companion = new RequestRepeater.Companion(null);
   @NotNull
   private static final Logger LOGGER;

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(RequestRepeater.class);
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(RequestRepeater::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JX\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u0006\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\b2\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u00060\n2\u0016\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u0002H\u0007\u0012\u0002\b\u00030\u00060\n2\u0006\u0010\f\u001a\u00020\rJ,\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002H\b0\u00060\n\"\u0004\b\u0000\u0010\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\b0\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/RequestRepeater$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "retryTimes",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "E",
            "T",
            "supplier",
            "Ljava/util/function/Supplier;",
            "fixExceptionCause",
            "numberOfRetries",
            "",
            "wrapIntoEither",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "f",
            "Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingSupplier;",
            "eds-domain-obc"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final <E, T> Either<E, T> retryTimes(
         @NotNull Supplier<Either<E, T>> supplier, @NotNull Supplier<Either<E, ?>> fixExceptionCause, int numberOfRetries
      ) {
         Intrinsics.checkNotNullParameter(supplier, "supplier");
         Intrinsics.checkNotNullParameter(fixExceptionCause, "fixExceptionCause");
         Object var10000 = supplier.get();
         Intrinsics.checkNotNullExpressionValue(var10000, "supplier.get()");
         Either resultingEither = (Either)var10000;
         if (!resultingEither.isLeft()) {
            return resultingEither;
         }

         Iterable $this$map$iv = new IntRange(0, numberOfRetries);
         int $i$f$map = 0;
         Iterable accumulator$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;
         Iterator a = accumulator$iv.iterator();

         while (a.hasNext()) {
            int item$iv$iv = ((IntIterator)a).nextInt();
            Collection var14 = destination$iv$iv;
            int $i$a$$map$RequestRepeater$Companion$retryTimes$1 = 0;
            var14.add(supplier);
         }

         $this$map$iv = (Iterable & List)destination$iv$iv;
         $i$f$map = 0;
         Object accumulator$ivx = resultingEither;

         for (Object element$iv : $this$map$iv) {
            Supplier var20 = (Supplier)element$iv;
            Either acc = (Either)accumulator$ivx;
            int $i$a$$fold$RequestRepeater$Companion$retryTimes$2 = 0;
            Either var22 = acc.orElseTry(() -> RequestRepeater.Companion.retryTimes$lambda$2$lambda$1(fixExceptionCause, var20));
            Intrinsics.checkNotNullExpressionValue(var22, "acc.orElseTry { fixExcep\u2026Cause.get().sequence(a) }");
            accumulator$ivx = var22;
         }

         return (Either<E, T>)accumulator$ivx;
      }

      @NotNull
      public final <T> Supplier<Either<ErrorResult, T>> wrapIntoEither(@NotNull ThrowingSupplier<T> f) {
         Intrinsics.checkNotNullParameter(f, "f");
         return () -> RequestRepeater.Companion.wrapIntoEither$lambda$3(f);
      }

      private static final Either retryTimes$lambda$2$lambda$1(Supplier $fixExceptionCause, Supplier $a) {
         Intrinsics.checkNotNullParameter($fixExceptionCause, "$fixExceptionCause");
         Intrinsics.checkNotNullParameter($a, "$a");
         return ((Either)$fixExceptionCause.get()).sequence($a);
      }

      private static final Either wrapIntoEither$lambda$3(ThrowingSupplier $f) {
         Intrinsics.checkNotNullParameter($f, "$f");

         Either var1;
         try {
            var1 = Either.right($f.get());
         } catch (Exception e) {
            RequestRepeater.access$getLOGGER$cp().error("Call was unsuccessful: {}", e.getMessage(), e);
            var1 = Either.left(new ExceptionThrown(e));
         }

         return var1;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
