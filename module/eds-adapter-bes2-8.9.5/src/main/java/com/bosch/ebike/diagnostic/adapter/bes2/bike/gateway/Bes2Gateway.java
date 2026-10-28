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
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var7;
      try {
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$Bes2Gateway$lockExclusive$1 = 0;
         Either var12 = Either.right(this.mutex.writeLockInterruptibly());
         Intrinsics.checkNotNullExpressionValue(var12, "right(actual())");
         var7 = var12;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either var11 = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var11, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var7 = var11;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var7 = var10000;
      }

      return var7;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> unlockExclusive(@NotNull Object stamp) {
      Intrinsics.checkNotNullParameter(stamp, "stamp");
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var8;
      try {
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$Bes2Gateway$unlockExclusive$1 = 0;
         this.mutex.unlockWrite((Long)stamp);
         Either var13 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var13, "right(actual())");
         var8 = var13;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either var12 = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var12, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var8 = var12;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var8 = var10000;
      }

      return var8;
   }

   @Nullable
   @Override
   public <T> Object read(@NotNull Bes2UdsDataPoint.IReadable<T> dp, @NotNull Continuation<? super Either<ErrorResult, T>> $completion) {
      return this.withLock(
         (Function1<? super Continuation<? super Either<ErrorResult, T>>, ? extends Object>)(new Bes2Gateway.read$2<>(this, dp, null)), $completion
      );
   }

   private final void logMessage(String msg, Bes2UdsDataPoint dp, byte[] address, Object value) {
      String var10003 = Hex.encodeHexString(address);
      Intrinsics.checkNotNullExpressionValue(var10003, "encodeHexString(address)");
      this.logMessage(msg, dp, var10003, value);
   }

   private final void logMessage$DZ5xr6s(String msg, Bes2UdsDataPoint dp, short address, Object value) {
      this.logMessage(msg, dp, Util.toHexString(address & 65535), value);
   }

   private final void logMessage(String msg, Bes2UdsDataPoint dp, String address, Object value) {
      Logger var10000 = LOGGER;
      Marker var10001 = logMarker;
      Object[] var5 = new Object[]{msg, dp.getBes2ComponentAddresses().getName(), dp.getName(), address, value};
      var10000.info(var10001, "{} {}.{} (0x{}) -> {}", var5);
   }

   @Nullable
   @Override
   public <T> Object readPriority(@NotNull Bes2UdsDataPoint.IReadable<T> dp, @NotNull Continuation<? super Either<ErrorResult, T>> var2) {
      Bes2Gateway.readPriority$1 $continuation;
      label20: {
         if (var2 instanceof Bes2Gateway.readPriority$1) {
            $continuation = (Bes2Gateway.readPriority$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new Bes2Gateway.readPriority$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2UdsAdapter var7 = this.udsApi;
            UdsRequest var10001 = this.toUdsRequest(dp);
            $continuation.L$0 = this;
            $continuation.L$1 = dp;
            $continuation.label = 1;
            var10000 = var7.sendRequest(var10001, $continuation);
            if (var10000 == var6) {
               return var6;
            }
            break;
         case 1:
            dp = (Bes2UdsDataPoint.IReadable)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = ((Either)var10000).andThen(Bes2Gateway::readPriority$lambda$2);
      result.handle(Bes2Gateway::readPriority$lambda$3, Bes2Gateway::readPriority$lambda$4);
      Intrinsics.checkNotNullExpressionValue(result, "result");
      return result;
   }

   @Nullable
   @Override
   public <T> Object write(@NotNull Bes2UdsDataPoint.IWritable<T> dp, @NotNull T value, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return this.withLock(
         (Function1<? super Continuation<? super Either<ErrorResult, Unit>>, ? extends Object>)(new Bes2Gateway.write$2<>(this, dp, value, null)), $completion
      );
   }

   @Nullable
   @Override
   public <T> Object writePriority(@NotNull Bes2UdsDataPoint.IWritable<T> dp, @NotNull T value, @NotNull Continuation<? super Either<ErrorResult, Unit>> var3) {
      Bes2Gateway.writePriority$1 $continuation;
      label20: {
         if (var3 instanceof Bes2Gateway.writePriority$1) {
            $continuation = (Bes2Gateway.writePriority$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new Bes2Gateway.writePriority$1(this, var3);
      }

      Object $result = $continuation.result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2UdsAdapter var8 = this.udsApi;
            UdsRequest var10001 = this.toUdsRequest(dp, value);
            $continuation.L$0 = this;
            $continuation.L$1 = dp;
            $continuation.label = 1;
            var10000 = var8.sendRequest(var10001, $continuation);
            if (var10000 == var7) {
               return var7;
            }
            break;
         case 1:
            dp = (Bes2UdsDataPoint.IWritable)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = ((Either)var10000).discard();
      result.handle(Bes2Gateway::writePriority$lambda$5, Bes2Gateway::writePriority$lambda$6);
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
   public <A, R> Object callPriority(@NotNull Bes2UdsDataPoint.ICallable<A, R> dp, @NotNull A arg, @NotNull Continuation<? super Either<ErrorResult, R>> var3) {
      Bes2Gateway.callPriority$1 $continuation;
      label20: {
         if (var3 instanceof Bes2Gateway.callPriority$1) {
            $continuation = (Bes2Gateway.callPriority$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new Bes2Gateway.callPriority$1(this, var3);
      }

      Object $result = $continuation.result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2UdsAdapter var8 = this.udsApi;
            UdsRequest var10001 = this.toUdsRequest(dp, arg);
            $continuation.L$0 = this;
            $continuation.L$1 = dp;
            $continuation.label = 1;
            var10000 = var8.sendRequest(var10001, $continuation);
            if (var10000 == var7) {
               return var7;
            }
            break;
         case 1:
            dp = (Bes2UdsDataPoint.ICallable)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = ((Either)var10000).andThen(Bes2Gateway::callPriority$lambda$7);
      result.handle(Bes2Gateway::callPriority$lambda$8, Bes2Gateway::callPriority$lambda$9);
      Intrinsics.checkNotNullExpressionValue(result, "result");
      return result;
   }

   private final <T> Object withLock(
      Function1<? super Continuation<? super Either<ErrorResult, T>>, ? extends Object> param1, Continuation<? super Either<ErrorResult, T>> param2
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 2
      // 001: instanceof com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1
      // 004: ifeq 029
      // 007: aload 2
      // 008: checkcast com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1
      // 00b: astore 12
      // 00d: aload 12
      // 00f: getfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1.label I
      // 012: ldc_w -2147483648
      // 015: iand
      // 016: ifeq 029
      // 019: aload 12
      // 01b: dup
      // 01c: getfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1.label I
      // 01f: ldc_w -2147483648
      // 022: isub
      // 023: putfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1.label I
      // 026: goto 034
      // 029: new com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1
      // 02c: dup
      // 02d: aload 0
      // 02e: aload 2
      // 02f: invokespecial com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1.<init> (Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway;Lkotlin/coroutines/Continuation;)V
      // 032: astore 12
      // 034: aload 12
      // 036: getfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1.result Ljava/lang/Object;
      // 039: astore 11
      // 03b: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03e: astore 13
      // 040: aload 12
      // 042: getfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1.label I
      // 045: tableswitch 265 0 1 23 106
      // 05c: aload 11
      // 05e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 061: aload 0
      // 062: checkcast com/bosch/ebike/diagnostic/common/service/AbstractService
      // 065: pop
      // 066: bipush 0
      // 067: istore 3
      // 068: nop
      // 069: bipush 0
      // 06a: istore 4
      // 06c: aload 0
      // 06d: getfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway.mutex Ljava/util/concurrent/locks/StampedLock;
      // 070: invokevirtual java/util/concurrent/locks/StampedLock.tryReadLock ()J
      // 073: lstore 5
      // 075: lload 5
      // 077: lconst_0
      // 078: lcmp
      // 079: ifne 08a
      // 07c: getstatic com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$ExclusivelyLocked.INSTANCE Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$ExclusivelyLocked;
      // 07f: invokestatic com/bosch/ebike/diagnostic/common/common/either/Either.left (Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;
      // 082: dup
      // 083: ldc_w "left(ExclusivelyLocked)"
      // 086: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 089: areturn
      // 08a: nop
      // 08b: aload 1
      // 08c: aload 12
      // 08e: aload 12
      // 090: aload 0
      // 091: putfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1.L$0 Ljava/lang/Object;
      // 094: aload 12
      // 096: lload 5
      // 098: putfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1.J$0 J
      // 09b: aload 12
      // 09d: bipush 1
      // 09e: putfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1.label I
      // 0a1: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0a6: dup
      // 0a7: aload 13
      // 0a9: if_acmpne 0cc
      // 0ac: aload 13
      // 0ae: areturn
      // 0af: bipush 0
      // 0b0: istore 3
      // 0b1: bipush 0
      // 0b2: istore 4
      // 0b4: aload 12
      // 0b6: getfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1.J$0 J
      // 0b9: lstore 5
      // 0bb: aload 12
      // 0bd: getfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway$withLock$1.L$0 Ljava/lang/Object;
      // 0c0: checkcast com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway
      // 0c3: astore 0
      // 0c4: nop
      // 0c5: aload 11
      // 0c7: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 0ca: aload 11
      // 0cc: astore 7
      // 0ce: aload 0
      // 0cf: getfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway.mutex Ljava/util/concurrent/locks/StampedLock;
      // 0d2: lload 5
      // 0d4: invokevirtual java/util/concurrent/locks/StampedLock.unlockRead (J)V
      // 0d7: aload 7
      // 0d9: areturn
      // 0da: astore 8
      // 0dc: aload 0
      // 0dd: getfield com/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2Gateway.mutex Ljava/util/concurrent/locks/StampedLock;
      // 0e0: lload 5
      // 0e2: invokevirtual java/util/concurrent/locks/StampedLock.unlockRead (J)V
      // 0e5: aload 8
      // 0e7: athrow
      // 0e8: astore 10
      // 0ea: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 0ed: invokevirtual java/lang/Thread.interrupt ()V
      // 0f0: ldc "call was interrupted"
      // 0f2: astore 4
      // 0f4: getstatic com/bosch/ebike/diagnostic/common/service/AbstractService.Companion Lcom/bosch/ebike/diagnostic/common/service/AbstractService$Companion;
      // 0f7: invokevirtual com/bosch/ebike/diagnostic/common/service/AbstractService$Companion.getLOGGER ()Lorg/slf4j/Logger;
      // 0fa: aload 4
      // 0fc: aload 10
      // 0fe: checkcast java/lang/Throwable
      // 101: invokeinterface org/slf4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
      // 106: new com/bosch/ebike/diagnostic/common/common/ErrorResult$Interrupted
      // 109: dup
      // 10a: aload 4
      // 10c: invokespecial com/bosch/ebike/diagnostic/common/common/ErrorResult$Interrupted.<init> (Ljava/lang/String;)V
      // 10f: invokestatic com/bosch/ebike/diagnostic/common/common/either/Either.left (Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;
      // 112: dup
      // 113: ldc "{\n    Thread.currentThre…ult.Interrupted(msg))\n  }"
      // 115: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 118: astore 9
      // 11a: goto 14a
      // 11d: astore 10
      // 11f: getstatic com/bosch/ebike/diagnostic/common/service/AbstractService.Companion Lcom/bosch/ebike/diagnostic/common/service/AbstractService$Companion;
      // 122: invokevirtual com/bosch/ebike/diagnostic/common/service/AbstractService$Companion.getLOGGER ()Lorg/slf4j/Logger;
      // 125: ldc "call threw {}"
      // 127: aload 10
      // 129: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 12c: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 12f: aload 10
      // 131: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V 4
      // 136: new com/bosch/ebike/diagnostic/common/common/ErrorResult$ExceptionThrown
      // 139: dup
      // 13a: aload 10
      // 13c: invokespecial com/bosch/ebike/diagnostic/common/common/ErrorResult$ExceptionThrown.<init> (Ljava/lang/Throwable;)V
      // 13f: invokestatic com/bosch/ebike/diagnostic/common/common/either/Either.left (Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;
      // 142: dup
      // 143: ldc "{\n    LOGGER.error(\"call…t.ExceptionThrown(e))\n  }"
      // 145: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 148: astore 9
      // 14a: aload 9
      // 14c: nop
      // 14d: areturn
      // 14e: new java/lang/IllegalStateException
      // 151: dup
      // 152: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 155: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 158: athrow
      // try (56 -> 69): 96 null
      // try (85 -> 90): 96 null
      // try (96 -> 97): 96 null
      // try (39 -> 69): 103 java/lang/InterruptedException
      // try (85 -> 103): 103 java/lang/InterruptedException
      // try (39 -> 69): 124 java/lang/Throwable
      // try (85 -> 103): 124 java/lang/Throwable
   }

   private final UdsRequest toUdsRequest(Bes2UdsDataPoint.IReadable<?> $this$toUdsRequest) {
      short var10002 = $this$toUdsRequest.getBes2ComponentAddresses().getTxId();
      short var10003 = $this$toUdsRequest.getBes2ComponentAddresses().getRxId();
      byte[] var10004 = ByteBuffer.allocate(3).order(byteOrder).put((byte)34).putShort($this$toUdsRequest.getAddress$Mh2AYeg()).array();
      Intrinsics.checkNotNullExpressionValue(var10004, "allocate(requestHeaderSi\u2026ddress.toShort()).array()");
      return new UdsRequest(var10002, var10003, var10004);
   }

   private final <T> UdsRequest toUdsRequest(Bes2UdsDataPoint.IWritable<T> $this$toUdsRequest, T value) {
      byte[] valueBytes = this.bes2DeSerializer.serialize($this$toUdsRequest.getTypeEnum(), value);
      short var10002 = $this$toUdsRequest.getBes2ComponentAddresses().getTxId();
      short var10003 = $this$toUdsRequest.getBes2ComponentAddresses().getRxId();
      byte[] var10004 = ByteBuffer.allocate(3 + valueBytes.length)
         .order(byteOrder)
         .put((byte)46)
         .putShort($this$toUdsRequest.getAddress$Mh2AYeg())
         .put(valueBytes)
         .array();
      Intrinsics.checkNotNullExpressionValue(var10004, "allocate(requestHeaderSi\u2026alueBytes)\n      .array()");
      return new UdsRequest(var10002, var10003, var10004);
   }

   private final <T> UdsRequest toUdsRequest(Bes2UdsDataPoint.ICallable<T, ?> $this$toUdsRequest, T value) {
      byte[] valueBytes = this.bes2DeSerializer.serialize($this$toUdsRequest.getArgTypeEnum(), value);
      short var10002 = $this$toUdsRequest.getBes2ComponentAddresses().getTxId();
      short var10003 = $this$toUdsRequest.getBes2ComponentAddresses().getRxId();
      byte[] var10004 = ByteBuffer.allocate($this$toUdsRequest.getAddress().length + valueBytes.length)
         .order(byteOrder)
         .put($this$toUdsRequest.getAddress())
         .put(valueBytes)
         .array();
      Intrinsics.checkNotNullExpressionValue(var10004, "allocate(this.address.si\u2026alueBytes)\n      .array()");
      return new UdsRequest(var10002, var10003, var10004);
   }

   private static final Either readPriority$lambda$2(Bes2Gateway this$0, Bes2UdsDataPoint.IReadable $dp, byte[] it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($dp, "$dp");
      Bes2DeSerializer var10000 = this$0.bes2DeSerializer;
      Bes2UdsDataType var10001 = $dp.getTypeEnum();
      Intrinsics.checkNotNullExpressionValue(it, "it");
      byte[] var3 = it;
      int var4 = $dp.getResponseHeaderSize();
      int var5 = it.length;
      return var10000.deserialize(var10001, ArraysKt.copyOfRange((byte[])var3, var4, var5));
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
      Bes2DeSerializer var10000 = this$0.bes2DeSerializer;
      Bes2UdsDataType var10001 = $dp.getRetTypeEnum();
      UdsCallResultTrimmer var10002 = this$0.dataExtractor;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return var10000.deserialize(var10001, var10002.trimAnswer($dp, it));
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

      call$2(Bes2Gateway $receiver, Bes2UdsDataPoint.ICallable<A, R> $dp, A $arg, Continuation<? super Bes2Gateway.call$2> $completion) {
         super(1, $completion);
         this.this$0 = $receiver;
         this.$dp = $dp;
         this.$arg = (A)$arg;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               var10000 = this.this$0;
               Bes2UdsDataPoint.ICallable var10001 = this.$dp;
               Object var10002 = this.$arg;
               Continuation var10003 = this;
               this.label = 1;
               var10000 = (Bes2Gateway)var10000.callPriority(var10001, var10002, var10003);
               if (var10000 == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = (Bes2Gateway)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return var10000;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@NotNull Continuation<?> $completion) {
         return new Bes2Gateway.call$2<>(this.this$0, this.$dp, this.$arg, $completion);
      }

      @Nullable
      public final Object invoke(@Nullable Continuation<? super Either<ErrorResult, R>> p1) {
         return ((Bes2Gateway.call$2)this.create(p1)).invokeSuspend(Unit.INSTANCE);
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

      callPriority$1(Bes2Gateway this$0, Continuation<? super Bes2Gateway.callPriority$1> $completion) {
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

      read$2(Bes2Gateway $receiver, Bes2UdsDataPoint.IReadable<T> $dp, Continuation<? super Bes2Gateway.read$2> $completion) {
         super(1, $completion);
         this.this$0 = $receiver;
         this.$dp = $dp;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               var10000 = this.this$0;
               Bes2UdsDataPoint.IReadable var10001 = this.$dp;
               Continuation var10002 = this;
               this.label = 1;
               var10000 = (Bes2Gateway)var10000.readPriority(var10001, var10002);
               if (var10000 == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = (Bes2Gateway)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return var10000;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@NotNull Continuation<?> $completion) {
         return new Bes2Gateway.read$2<>(this.this$0, this.$dp, $completion);
      }

      @Nullable
      public final Object invoke(@Nullable Continuation<? super Either<ErrorResult, T>> p1) {
         return ((Bes2Gateway.read$2)this.create(p1)).invokeSuspend(Unit.INSTANCE);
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

      readPriority$1(Bes2Gateway this$0, Continuation<? super Bes2Gateway.readPriority$1> $completion) {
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

      withLock$1(Bes2Gateway this$0, Continuation<? super Bes2Gateway.withLock$1> $completion) {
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

      write$2(Bes2Gateway $receiver, Bes2UdsDataPoint.IWritable<T> $dp, T $value, Continuation<? super Bes2Gateway.write$2> $completion) {
         super(1, $completion);
         this.this$0 = $receiver;
         this.$dp = $dp;
         this.$value = (T)$value;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               var10000 = this.this$0;
               Bes2UdsDataPoint.IWritable var10001 = this.$dp;
               Object var10002 = this.$value;
               Continuation var10003 = this;
               this.label = 1;
               var10000 = (Bes2Gateway)var10000.writePriority(var10001, var10002, var10003);
               if (var10000 == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = (Bes2Gateway)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return var10000;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@NotNull Continuation<?> $completion) {
         return new Bes2Gateway.write$2<>(this.this$0, this.$dp, this.$value, $completion);
      }

      @Nullable
      public final Object invoke(@Nullable Continuation<? super Either<ErrorResult, Unit>> p1) {
         return ((Bes2Gateway.write$2)this.create(p1)).invokeSuspend(Unit.INSTANCE);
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

      writePriority$1(Bes2Gateway this$0, Continuation<? super Bes2Gateway.writePriority$1> $completion) {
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
