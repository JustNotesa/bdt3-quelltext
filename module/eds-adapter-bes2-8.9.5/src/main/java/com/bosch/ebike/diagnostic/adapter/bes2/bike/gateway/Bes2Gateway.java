package com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataType;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.Bes2UdsAdapter;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UdsRequest;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2GatewayResource;
import com.google.inject.Singleton;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.StampedLock;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 :2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002:;B\u001f\b\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJM\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H\u00110\u000f\"\b\b\u0000\u0010\u0012*\u00020\u0013\"\b\b\u0001\u0010\u0011*\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00110\u00152\u0006\u0010\u0016\u001a\u0002H\u0012H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0017JM\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H\u00110\u000f\"\b\b\u0000\u0010\u0012*\u00020\u0013\"\b\b\u0001\u0010\u0011*\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00110\u00152\u0006\u0010\u0016\u001a\u0002H\u0012H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0017J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\u0014\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00130\u000fH\u0016J*\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0013H\u0002J*\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u0013H\u0002J7\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0013H\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b$\u0010%J5\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H'0\u000f\"\b\b\u0000\u0010'*\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H'0(H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010)J5\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H'0\u000f\"\b\b\u0000\u0010'*\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H'0(H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010)J\u001c\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001a0\u000f2\u0006\u0010,\u001a\u00020\u0013H\u0016JM\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H'0\u000f\"\u0004\b\u0000\u0010'2(\u0010.\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H'0\u000f00\u0012\u0006\u0012\u0004\u0018\u00010\u00130/H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00101J=\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001a0\u000f\"\b\b\u0000\u0010'*\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H'032\u0006\u0010\"\u001a\u0002H'H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00104J=\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001a0\u000f\"\b\b\u0000\u0010'*\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H'032\u0006\u0010\"\u001a\u0002H'H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00104J-\u00106\u001a\u000207\"\b\b\u0000\u0010'*\u00020\u0013*\f\u0012\u0004\u0012\u0002H'\u0012\u0002\b\u00030\u00152\u0006\u0010\"\u001a\u0002H'H\u0002\u00a2\u0006\u0002\u00108J\u0010\u00106\u001a\u000207*\u0006\u0012\u0002\b\u00030(H\u0002J)\u00106\u001a\u000207\"\b\b\u0000\u0010'*\u00020\u0013*\b\u0012\u0004\u0012\u0002H'032\u0006\u0010\"\u001a\u0002H'H\u0002\u00a2\u0006\u0002\u00109R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006<",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2GatewayResource;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2GatewayPriorityView;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2GatewaySharedView;",
         "udsApi",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapter;",
         "bes2DeSerializer",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2DeSerializer;",
         "dataExtractor",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/UdsCallResultTrimmer;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapter;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2DeSerializer;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/UdsCallResultTrimmer;)V",
         "mutex",
         "Ljava/util/concurrent/locks/StampedLock;",
         "call",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "R",
         "A",
         "",
         "dp",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ICallable;",
         "arg",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ICallable;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "callPriority",
         "doInit",
         "",
         "lockExclusive",
         "logMessage",
         "msg",
         "",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint;",
         "address",
         "",
         "value",
         "Lkotlin/UShort;",
         "logMessage-DZ5xr6s",
         "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint;SLjava/lang/Object;)V",
         "read",
         "T",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readPriority",
         "unlockExclusive",
         "stamp",
         "withLock",
         "actual",
         "Lkotlin/Function1;",
         "Lkotlin/coroutines/Continuation;",
         "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "write",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IWritable;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IWritable;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "writePriority",
         "toUdsRequest",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ICallable;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IWritable;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;",
         "Companion",
         "ExclusivelyLocked",
         "eds-adapter-bes2"
   }
)
public final class Bes2Gateway extends AbstractService implements Bes2GatewayResource, Bes2GatewayPriorityView, Bes2GatewaySharedView {
   @NotNull
   public static final Bes2Gateway.Companion Companion = new Bes2Gateway.Companion(null);
   @NotNull
   private final Bes2UdsAdapter udsApi;
   @NotNull
   private final Bes2DeSerializer bes2DeSerializer;
   @NotNull
   private final UdsCallResultTrimmer dataExtractor;
   @NotNull
   private final StampedLock mutex;
   private static final ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
   public static final int requestHeaderSize = 3;
   public static final byte readSid = 34;
   public static final byte writeSid = 46;
   private static final Marker logMarker = MarkerFactory.getMarker("BES2COMM");
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2Gateway.class);

   @Inject
   private Bes2Gateway(Bes2UdsAdapter udsApi, Bes2DeSerializer bes2DeSerializer, UdsCallResultTrimmer dataExtractor) {
      super(CollectionsKt.emptyList());
      this.udsApi = udsApi;
      this.bes2DeSerializer = bes2DeSerializer;
      this.dataExtractor = dataExtractor;
      this.mutex = new StampedLock();
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   @Override
   public Either<ErrorResult, Object> lockExclusive() {
      AbstractService this_$iv = this;

      Either lockResult;
      try {
         Either writeLockResult = Either.right(this.mutex.writeLockInterruptibly());
         Intrinsics.checkNotNullExpressionValue(writeLockResult, "right(actual())");
         lockResult = writeLockResult;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         lockResult = interruptedResult;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         lockResult = exceptionResult;
      }

      return lockResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> unlockExclusive(@NotNull Object stamp) {
      Intrinsics.checkNotNullParameter(stamp, "stamp");
      AbstractService this_$iv = this;

      Either unlockResult;
      try {
         this.mutex.unlockWrite((Long)stamp);
         Either unitResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(unitResult, "right(actual())");
         unlockResult = unitResult;
      } catch (Throwable e$iv$iv) {
 if (e$iv$iv instanceof InterruptedException) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         unlockResult = interruptedResult;
      } else {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         unlockResult = exceptionResult;
      }
}

      return unlockResult;
   }

   @Nullable
   @Override
   public <T> Object read(@NotNull Bes2UdsDataPoint.IReadable<T> dp, @NotNull Continuation<? super Either<ErrorResult, T>> $completion) {
      return this.withLock(
         (Function1<? super Continuation<? super Either<ErrorResult, T>>, ? extends Object>)(new Bes2Gateway.read$2<>(this, dp, null)), $completion
      );
   }

   private final void logMessage(String msg, Bes2UdsDataPoint dp, byte[] address, Object value) {
      String hexAddress = Hex.encodeHexString(address);
      Intrinsics.checkNotNullExpressionValue(hexAddress, "encodeHexString(address)");
      this.logMessage(msg, dp, hexAddress, value);
   }

   private final void logMessage$DZ5xr6s(String msg, Bes2UdsDataPoint dp, short address, Object value) {
      this.logMessage(msg, dp, Util.toHexString(address & 65535), value);
   }

   private final void logMessage(String msg, Bes2UdsDataPoint dp, String address, Object value) {
      Logger logger = LOGGER;
      Marker marker = logMarker;
      Object[] logArguments = new Object[]{msg, dp.getBes2ComponentAddresses().getName(), dp.getName(), address, value};
      logger.info(marker, "{} {}.{} (0x{}) -> {}", logArguments);
   }

   @Nullable
   @Override
   public <T> Object readPriority(@NotNull Bes2UdsDataPoint.IReadable<T> dp, @NotNull Continuation<? super Either<ErrorResult, T>> $completion) {
      Bes2Gateway.readPriority$1 $continuation;
      label20: {
         if ($completion instanceof Bes2Gateway.readPriority$1) {
            $continuation = (Bes2Gateway.readPriority$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new Bes2Gateway.readPriority$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object sendResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2UdsAdapter udsAdapter = this.udsApi;
            UdsRequest udsRequest = this.toUdsRequest(dp);
            $continuation.L$0 = this;
            $continuation.L$1 = dp;
            $continuation.label = 1;
            sendResult = udsAdapter.sendRequest(udsRequest, $continuation);
            if (sendResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            dp = (Bes2UdsDataPoint.IReadable)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            sendResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }
final var dp$f271 = dp;

      Either result = ((Either)sendResult).andThen(lp$0 -> Bes2Gateway.readPriority$lambda$2(this, dp$f271, (byte[])lp$0));
      final var dp$f273 = dp;
      result.handle(lp$0 -> Bes2Gateway.readPriority$lambda$3(this, dp$f273, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0), lp$0 -> Bes2Gateway.readPriority$lambda$4(this, dp$f273, lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "result");
      return result;
   }

   @Nullable
   @Override
   public <T> Object write(@NotNull Bes2UdsDataPoint.IWritable<T> dp, @NotNull T value, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return this.withLock(new Bes2Gateway.write$2(this, dp, value, null), $completion);
   }

   @Nullable
   @Override
   public <T> Object writePriority(@NotNull Bes2UdsDataPoint.IWritable<T> dp, @NotNull T value, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      Bes2Gateway.writePriority$1 $continuation;
      label20: {
         if ($completion instanceof Bes2Gateway.writePriority$1) {
            $continuation = (Bes2Gateway.writePriority$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new Bes2Gateway.writePriority$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object sendResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2UdsAdapter udsAdapter = this.udsApi;
            UdsRequest udsRequest = this.toUdsRequest(dp, value);
            $continuation.L$0 = this;
            $continuation.L$1 = dp;
            $continuation.label = 1;
            sendResult = udsAdapter.sendRequest(udsRequest, $continuation);
            if (sendResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            dp = (Bes2UdsDataPoint.IWritable)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            sendResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = ((Either)sendResult).discard();
      final var dp$f327 = dp;
      result.handle(lp$0 -> Bes2Gateway.writePriority$lambda$5(this, dp$f327, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0), lp$0 -> Bes2Gateway.writePriority$lambda$6(this, dp$f327, (kotlin.Unit)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "result");
      return result;
   }

   @Nullable
   @Override
   public <A, R> Object call(@NotNull Bes2UdsDataPoint.ICallable<A, R> dp, @NotNull A arg, @NotNull Continuation<? super Either<ErrorResult, R>> $completion) {
      return this.withLock(new Bes2Gateway.call$2<>(this, dp, arg, null), $completion);
   }

   @Nullable
   @Override
   public <A, R> Object callPriority(@NotNull Bes2UdsDataPoint.ICallable<A, R> dp, @NotNull A arg, @NotNull Continuation<? super Either<ErrorResult, R>> $completion) {
      Bes2Gateway.callPriority$1 $continuation;
      label20: {
         if ($completion instanceof Bes2Gateway.callPriority$1) {
            $continuation = (Bes2Gateway.callPriority$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new Bes2Gateway.callPriority$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object sendResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2UdsAdapter udsAdapter = this.udsApi;
            UdsRequest udsRequest = this.toUdsRequest(dp, arg);
            $continuation.L$0 = this;
            $continuation.L$1 = dp;
            $continuation.label = 1;
            sendResult = udsAdapter.sendRequest(udsRequest, $continuation);
            if (sendResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            dp = (Bes2UdsDataPoint.ICallable)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            sendResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }
final var dp$f379 = dp;

      Either result = ((Either)sendResult).andThen(lp$0 -> Bes2Gateway.callPriority$lambda$7(this, dp$f379, (byte[])lp$0));
      final var dp$f381 = dp;
      result.handle(lp$0 -> Bes2Gateway.callPriority$lambda$8(this, dp$f381, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0), lp$0 -> Bes2Gateway.callPriority$lambda$9(this, dp$f381, lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "result");
      return result;
   }

   // REKONSTRUIERT aus Bytecode. Kotlin-Quelle sinngemäß:
   //   safeWrap { val stamp = mutex.tryReadLock(); if (stamp == 0L) return left(ExclusivelyLocked)
   //              try { block() } finally { mutex.unlockRead(stamp) } }
   // Exception-Table: finally (any) um block.invoke bzw. throwOnFailure beim Fortsetzen; InterruptedException/Throwable
   // (safeWrap) um alles ab tryReadLock inkl. unlockRead. Bei Suspendierung wird die Sperre NICHT freigegeben (wie Original).
   private final <T> Object withLock(
      Function1<? super Continuation<? super Either<ErrorResult, T>>, ? extends Object> block, Continuation<? super Either<ErrorResult, T>> $completion
   ) {
      Bes2Gateway.withLock$1 $continuation;
      label20: {
         if ((Object)$completion instanceof Bes2Gateway.withLock$1) {
            $continuation = (Bes2Gateway.withLock$1)(Object)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new Bes2Gateway.withLock$1(this, (Continuation)$completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Bes2Gateway $this = this;
      Either lockResult;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            AbstractService this_$iv = (AbstractService)this;

            try {
               long stamp = $this.mutex.tryReadLock();
               if (stamp == 0L) {
                  Either exclusivelyLockedResult = Either.left(Bes2Gateway.ExclusivelyLocked.INSTANCE);
                  Intrinsics.checkNotNullExpressionValue(exclusivelyLockedResult, "left(ExclusivelyLocked)");
                  return exclusivelyLockedResult;
               }

               Object blockResult;
               try {
                  $continuation.L$0 = $this;
                  $continuation.J$0 = stamp;
                  $continuation.label = 1;
                  blockResult = ((Function1)block).invoke($continuation);
               } catch (Throwable blockThrowable) {
                  $this.mutex.unlockRead(stamp);
                  throw blockThrowable;
               }

               if (blockResult == coroutineSuspended) {
                  return coroutineSuspended;
               }

               $this.mutex.unlockRead(stamp);
               return blockResult;
            } catch (Throwable failure) {
               lockResult = withLock$handle(failure);
            }
            break;
         }
         case 1: {
            long stamp = $continuation.J$0;
            $this = (Bes2Gateway)$continuation.L$0;

            try {
               Object blockResult;
               try {
                  ResultKt.throwOnFailure($result);
                  blockResult = $result;
               } catch (Throwable blockThrowable) {
                  $this.mutex.unlockRead(stamp);
                  throw blockThrowable;
               }

               $this.mutex.unlockRead(stamp);
               return blockResult;
            } catch (Throwable failure) {
               lockResult = withLock$handle(failure);
            }
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return lockResult;
   }

   // Handler aus AbstractService.safeWrap (inline), wie im Bytecode von withLock (0xe8 InterruptedException, 0x11d Throwable)
   private static Either withLock$handle(Throwable throwable) {
      if (throwable instanceof InterruptedException) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, throwable);
         Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         return interruptedResult;
      } else {
         AbstractService.Companion.getLOGGER().error("call threw {}", throwable.getClass().getSimpleName(), throwable);
         Either exceptionResult = Either.left(new ExceptionThrown(throwable));
         Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         return exceptionResult;
      }
   }

   private final UdsRequest toUdsRequest(Bes2UdsDataPoint.IReadable<?> $this$toUdsRequest) {
      short txId = $this$toUdsRequest.getBes2ComponentAddresses().getTxId();
      short rxId = $this$toUdsRequest.getBes2ComponentAddresses().getRxId();
      byte[] requestBytes = ByteBuffer.allocate(3).order(byteOrder).put((byte)34).putShort($this$toUdsRequest.getAddress$Mh2AYeg()).array();
      Intrinsics.checkNotNullExpressionValue(requestBytes, "allocate(requestHeaderSi\u2026ddress.toShort()).array()");
      return new UdsRequest(txId, rxId, requestBytes);
   }

   private final <T> UdsRequest toUdsRequest(Bes2UdsDataPoint.IWritable<T> $this$toUdsRequest, T value) {
      byte[] valueBytes = this.bes2DeSerializer.serialize($this$toUdsRequest.getTypeEnum(), value);
      short txId = $this$toUdsRequest.getBes2ComponentAddresses().getTxId();
      short rxId = $this$toUdsRequest.getBes2ComponentAddresses().getRxId();
      byte[] requestBytes = ByteBuffer.allocate(3 + valueBytes.length)
         .order(byteOrder)
         .put((byte)46)
         .putShort($this$toUdsRequest.getAddress$Mh2AYeg())
         .put(valueBytes)
         .array();
      Intrinsics.checkNotNullExpressionValue(requestBytes, "allocate(requestHeaderSi\u2026alueBytes)\n      .array()");
      return new UdsRequest(txId, rxId, requestBytes);
   }

   private final <T> UdsRequest toUdsRequest(Bes2UdsDataPoint.ICallable<T, ?> $this$toUdsRequest, T value) {
      byte[] valueBytes = this.bes2DeSerializer.serialize($this$toUdsRequest.getArgTypeEnum(), value);
      short txId = $this$toUdsRequest.getBes2ComponentAddresses().getTxId();
      short rxId = $this$toUdsRequest.getBes2ComponentAddresses().getRxId();
      byte[] requestBytes = ByteBuffer.allocate($this$toUdsRequest.getAddress().length + valueBytes.length)
         .order(byteOrder)
         .put($this$toUdsRequest.getAddress())
         .put(valueBytes)
         .array();
      Intrinsics.checkNotNullExpressionValue(requestBytes, "allocate(this.address.si\u2026alueBytes)\n      .array()");
      return new UdsRequest(txId, rxId, requestBytes);
   }

   private static final Either readPriority$lambda$2(Bes2Gateway this$0, Bes2UdsDataPoint.IReadable $dp, byte[] it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($dp, "$dp");
      Bes2DeSerializer deserializer = this$0.bes2DeSerializer;
      Bes2UdsDataType dataType = $dp.getTypeEnum();
      Intrinsics.checkNotNullExpressionValue(it, "it");
      byte[] responseBytes = it;
      int responseHeaderSize = $dp.getResponseHeaderSize();
      int dataLength = it.length;
      return deserializer.deserialize(dataType, ArraysKt.copyOfRange((byte[])responseBytes, responseHeaderSize, dataLength));
   }

   private static final void readPriority$lambda$3(Bes2Gateway this$0, Bes2UdsDataPoint.IReadable $dp, ErrorResult it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($dp, "$dp");
      this$0.logMessage$DZ5xr6s("RECV/ERR", $dp, $dp.getAddress$Mh2AYeg(), it);
   }

   private static final void readPriority$lambda$4(Bes2Gateway this$0, Bes2UdsDataPoint.IReadable $dp, Object it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($dp, "$dp");
      this$0.logMessage$DZ5xr6s("RECV/ACC", $dp, $dp.getAddress$Mh2AYeg(), it);
   }

   private static final void writePriority$lambda$5(Bes2Gateway this$0, Bes2UdsDataPoint.IWritable $dp, ErrorResult it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($dp, "$dp");
      this$0.logMessage$DZ5xr6s("SEND/ERR", $dp, $dp.getAddress$Mh2AYeg(), it);
   }

   private static final void writePriority$lambda$6(Bes2Gateway this$0, Bes2UdsDataPoint.IWritable $dp, Unit it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($dp, "$dp");
      this$0.logMessage$DZ5xr6s("SEND/ACC", $dp, $dp.getAddress$Mh2AYeg(), it);
   }

   private static final Either callPriority$lambda$7(Bes2Gateway this$0, Bes2UdsDataPoint.ICallable $dp, byte[] it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($dp, "$dp");
      Bes2DeSerializer deserializer = this$0.bes2DeSerializer;
      Bes2UdsDataType retType = $dp.getRetTypeEnum();
      UdsCallResultTrimmer resultTrimmer = this$0.dataExtractor;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return deserializer.deserialize(retType, resultTrimmer.trimAnswer($dp, it));
   }

   private static final void callPriority$lambda$8(Bes2Gateway this$0, Bes2UdsDataPoint.ICallable $dp, ErrorResult it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($dp, "$dp");
      this$0.logMessage("CALL/ERR", $dp, $dp.getAddress(), it);
   }

   private static final void callPriority$lambda$9(Bes2Gateway this$0, Bes2UdsDataPoint.ICallable $dp, Object it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($dp, "$dp");
      this$0.logMessage("CALL/ACC", $dp, $dp.getAddress(), it);
   }

   public static final ByteOrder access$getByteOrder$cp() {
      return byteOrder;
   }

   public static final Object access$withLock(Bes2Gateway $this, Function1 actual, Continuation $completion) {
      return $this.withLock(actual, $completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00070\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\n \u0005*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "byteOrder",
            "Ljava/nio/ByteOrder;",
            "getByteOrder",
            "()Ljava/nio/ByteOrder;",
            "logMarker",
            "Lorg/slf4j/Marker;",
            "readSid",
            "",
            "requestHeaderSize",
            "",
            "writeSid",
            "eds-adapter-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public final ByteOrder getByteOrder() {
         return Bes2Gateway.access$getByteOrder$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$ExclusivelyLocked;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "eds-adapter-bes2"
      }
   )
   public static final class ExclusivelyLocked extends ErrorResult {
      @NotNull
      public static final Bes2Gateway.ExclusivelyLocked INSTANCE = new Bes2Gateway.ExclusivelyLocked();

      private ExclusivelyLocked() {
      }
   }

   @DebugMetadata(
      f = "Bes2Gateway.kt",
      l = 101,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2Gateway$call$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\b\b\u0000\u0010\u0004*\u00020\u0005\"\b\b\u0001\u0010\u0003*\u00020\u0005H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/common/common/either/Either;", "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;", "R", "A", ""}
   )
   static final class call$2<R, A> extends SuspendLambda implements Function1<Continuation<? super Either<ErrorResult, R>>, Object> {
      int label;
      final Bes2Gateway this$0;
      final Bes2UdsDataPoint.ICallable<A, R> $dp;
      final A $arg;

      call$2(Bes2Gateway $receiver, Bes2UdsDataPoint.ICallable $dp, Object $arg, Continuation $completion) {
         super(1, $completion);
         this.this$0 = $receiver;
         this.$dp = $dp;
         this.$arg = (A)$arg;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object callResult;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               callResult = this.this$0;
               Bes2UdsDataPoint.ICallable dataPoint = this.$dp;
               Object arg = this.$arg;
               Continuation continuation = this;
               this.label = 1;
               callResult = ((Bes2Gateway)callResult).callPriority(dataPoint, arg, continuation);
               if (callResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               callResult = (Bes2Gateway)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return callResult;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@NotNull Continuation<?> $completion) {
         return new Bes2Gateway.call$2(this.this$0, this.$dp, this.$arg, $completion);
      }

      @Nullable
      public final Object invoke(@Nullable Continuation<? super Either<ErrorResult, R>> p1) {
         return ((Bes2Gateway.call$2)(Object)this.create(p1)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2Gateway.kt",
      l = 107,
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "dp"},
      m = "callPriority",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2Gateway"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class callPriority$1<A, R> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2Gateway this$0;
      int label;

      callPriority$1(Bes2Gateway this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.callPriority(null, null, (Continuation<? super Either<ErrorResult, R>>)this);
      }
   }

   @DebugMetadata(
      f = "Bes2Gateway.kt",
      l = 59,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2Gateway$read$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/common/common/either/Either;", "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;", "T", ""}
   )
   static final class read$2<T> extends SuspendLambda implements Function1<Continuation<? super Either<ErrorResult, T>>, Object> {
      int label;
      final Bes2Gateway this$0;
      final Bes2UdsDataPoint.IReadable<T> $dp;

      read$2(Bes2Gateway $receiver, Bes2UdsDataPoint.IReadable $dp, Continuation $completion) {
         super(1, $completion);
         this.this$0 = $receiver;
         this.$dp = $dp;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object readResult;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               readResult = this.this$0;
               Bes2UdsDataPoint.IReadable dataPoint = this.$dp;
               Continuation continuation = this;
               this.label = 1;
               readResult = ((Bes2Gateway)readResult).readPriority(dataPoint, continuation);
               if (readResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               readResult = (Bes2Gateway)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return readResult;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@NotNull Continuation<?> $completion) {
         return new Bes2Gateway.read$2(this.this$0, this.$dp, $completion);
      }

      @Nullable
      public final Object invoke(@Nullable Continuation<? super Either<ErrorResult, T>> p1) {
         return ((Bes2Gateway.read$2)(Object)this.create(p1)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2Gateway.kt",
      l = 75,
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "dp"},
      m = "readPriority",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2Gateway"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readPriority$1<T> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2Gateway this$0;
      int label;

      readPriority$1(Bes2Gateway this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.readPriority(null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Gateway.kt",
      l = 124,
      i = {0, 0},
      s = {"L$0", "J$0"},
      n = {"this", "stamp"},
      m = "withLock",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2Gateway"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class withLock$1<T> extends ContinuationImpl {
      Object L$0;
      long J$0;
      Object result;
      final Bes2Gateway this$0;
      int label;

      withLock$1(Bes2Gateway this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Gateway.access$withLock(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Gateway.kt",
      l = 87,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2Gateway$write$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\b\b\u0000\u0010\u0004*\u00020\u0005H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/common/common/either/Either;", "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;", "", "T", ""}
   )
   static final class write$2<T> extends SuspendLambda implements Function1<Continuation<? super Either<ErrorResult, Unit>>, Object> {
      int label;
      final Bes2Gateway this$0;
      final Bes2UdsDataPoint.IWritable<T> $dp;
      final T $value;

      write$2(Bes2Gateway $receiver, Bes2UdsDataPoint.IWritable $dp, Object $value, Continuation $completion) {
         super(1, $completion);
         this.this$0 = $receiver;
         this.$dp = $dp;
         this.$value = (T)$value;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object writeResult;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               writeResult = this.this$0;
               Bes2UdsDataPoint.IWritable dataPoint = this.$dp;
               Object value = this.$value;
               Continuation continuation = this;
               this.label = 1;
               writeResult = ((Bes2Gateway)writeResult).writePriority(dataPoint, value, continuation);
               if (writeResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               writeResult = (Bes2Gateway)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return writeResult;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@NotNull Continuation<?> $completion) {
         return new Bes2Gateway.write$2(this.this$0, this.$dp, this.$value, $completion);
      }

      @Nullable
      public final Object invoke(@Nullable Continuation<? super Either<ErrorResult, Unit>> p1) {
         return ((Bes2Gateway.write$2)(Object)this.create(p1)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2Gateway.kt",
      l = 90,
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "dp"},
      m = "writePriority",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2Gateway"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class writePriority$1<T> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2Gateway this$0;
      int label;

      writePriority$1(Bes2Gateway this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.writePriority(null, null, this);
      }
   }
}
