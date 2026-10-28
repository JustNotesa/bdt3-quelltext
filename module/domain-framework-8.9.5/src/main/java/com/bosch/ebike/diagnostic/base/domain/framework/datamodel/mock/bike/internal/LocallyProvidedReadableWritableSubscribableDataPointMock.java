package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal;

import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.messagebus.LocallyProvidedReadableSubscribableDataPoint;
import com.bosch.ebike.messagebus.ReadableSubscribableDataPointProvider;
import com.bosch.ebike.messagebus.ReadableWritableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableSubscribableDataPoint;
import com.bosch.ebike.messagebus.SubscribeCallback;
import com.bosch.ebike.messagebus.WritableSubscribableDataPoint;
import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.gateway.AppGateway;
import com.bosch.ebike.messagebus.gateway.Result;
import com.bosch.ebike.messagebus.gateway.Result.Failure;
import com.bosch.ebike.messagebus.gateway.Result.Success;
import com.bosch.ebike.messagebus.internal.Address;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u0000 A*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005:\u0001AB\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0010\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000eH\u0016J\u0019\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00028\u0000H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00028\u0000\u00a2\u0006\u0002\u0010%J/\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0096@\u00f8\u0001\u0001\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0004\b,\u0010-J\u000e\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0016J\u0016\u00100\u001a\u00020\u001e2\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016J\u001b\u00102\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00018\u0000H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010#J\u0015\u00103\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0002\u0010%J\u0015\u00104\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0002\u0010%J\u000e\u00105\u001a\b\u0012\u0004\u0012\u00028\u000006H\u0016J\b\u00107\u001a\u000208H\u0016J?\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000'2\u0006\u0010:\u001a\u00028\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010;\u001a\u00020<H\u0096@\u00f8\u0001\u0001\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0004\b=\u0010>J\u001b\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000/2\u0006\u0010:\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010@R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00018\u00002\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000@BX\u0086\u000e\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R3\u0010\u001a\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001c0\u001bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006B",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/mock/bike/internal/LocallyProvidedReadableWritableSubscribableDataPointMock;",
         "T",
         "Lcom/bosch/ebike/messagebus/LocallyProvidedReadableSubscribableDataPoint;",
         "Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;",
         "Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "Lcom/bosch/ebike/messagebus/WritableSubscribableDataPoint;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "appGateway",
         "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/messagebus/gateway/AppGateway;Lcom/bosch/ebike/messagebus/internal/Address;)V",
         "_provider",
         "Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPointProvider;",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "getAppGateway",
         "()Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "<set-?>",
         "lastValue",
         "getLastValue",
         "()Ljava/lang/Object;",
         "Ljava/lang/Object;",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "subscriptions",
         "",
         "Lkotlin/Function2;",
         "Lkotlin/coroutines/Continuation;",
         "",
         "",
         "getProvider",
         "notify",
         "t",
         "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "notifySync",
         "(Ljava/lang/Object;)V",
         "read",
         "Lcom/bosch/ebike/messagebus/gateway/Result;",
         "timeout",
         "Lkotlin/time/Duration;",
         "maxAttempts",
         "",
         "read-KLykuaI",
         "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readFuture",
         "Ljava/util/concurrent/CompletableFuture;",
         "setProvider",
         "provider",
         "setValue",
         "setValueSync",
         "setValueSyncForTestJava",
         "subscribe",
         "Lkotlinx/coroutines/flow/Flow;",
         "toString",
         "",
         "write",
         "value",
         "retryOnTimeout",
         "",
         "write-WPwdCS8",
         "(Ljava/lang/Object;JIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "writeFuture",
         "(Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;",
         "Companion",
         "domain-framework"
   }
)
@FlowPreview
@ExperimentalCoroutinesApi
public class LocallyProvidedReadableWritableSubscribableDataPointMock<T>
   implements LocallyProvidedReadableSubscribableDataPoint<T>,
   ReadableWritableDataPoint<T>,
   ReadableWritableSubscribableDataPoint<T>,
   WritableSubscribableDataPoint<T> {
   @NotNull
   public static final LocallyProvidedReadableWritableSubscribableDataPointMock.Companion Companion = new LocallyProvidedReadableWritableSubscribableDataPointMock.Companion(
      null
   );
   @NotNull
   private final Settings settings;
   @NotNull
   private final AppGateway appGateway;
   @NotNull
   private final Address address;
   @NotNull
   private final Set<Function2<T, Continuation<? super Unit>, Object>> subscriptions;
   @Nullable
   private T lastValue;
   @Nullable
   private ReadableSubscribableDataPointProvider<T> _provider;
   private static final Logger LOGGER = LoggerFactory.getLogger(LocallyProvidedReadableWritableSubscribableDataPointMock.class);

   public LocallyProvidedReadableWritableSubscribableDataPointMock(@NotNull Settings settings, @NotNull AppGateway appGateway, @NotNull Address address) {
      super();
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(appGateway, "appGateway");
      Intrinsics.checkNotNullParameter(address, "address");
      this.settings = settings;
      this.appGateway = appGateway;
      this.address = address;
      this.subscriptions = new LinkedHashSet<>();
   }

   @NotNull
   public final Settings getSettings() {
      return this.settings;
   }

   @NotNull
   @Override
   public AppGateway getAppGateway() {
      return this.appGateway;
   }

   @NotNull
   @Override
   public Address getAddress() {
      return this.address;
   }

   @Nullable
   public final T getLastValue() {
      return this.lastValue;
   }

   @Nullable
   @Override
   public ReadableSubscribableDataPointProvider<T> getProvider() {
      return this._provider;
   }

   @Override
   public void setProvider(@NotNull ReadableSubscribableDataPointProvider<T> provider) {
      Intrinsics.checkNotNullParameter(provider, "provider");
      this._provider = provider;
   }

   @Nullable
   @Override
   public Object write$WPwdCS8(T value, long timeout, int maxAttempts, boolean retryOnTimeout, @NotNull Continuation<? super Result<T>> $completion) {
      return write$WPwdCS8$suspendImpl(this, value, timeout, maxAttempts, retryOnTimeout, $completion);
   }

   static Object write$WPwdCS8$suspendImpl(
      LocallyProvidedReadableWritableSubscribableDataPointMock $this, Object value, long var2, int var4, boolean var5, Continuation var6
   ) {
      LocallyProvidedReadableWritableSubscribableDataPointMock.write$1 $continuation;
      label20: {
         if (var6 instanceof LocallyProvidedReadableWritableSubscribableDataPointMock.write$1) {
            $continuation = (LocallyProvidedReadableWritableSubscribableDataPointMock.write$1)var6;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new LocallyProvidedReadableWritableSubscribableDataPointMock.write$1($this, var6);
      }

      Object $result = $continuation.result;
      Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = value;
            $continuation.label = 1;
            if ($this.setValue(value, $continuation) == var9) {
               return var9;
            }
            break;
         case 1:
            value = $continuation.L$0;
            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return new Success<>(value);
   }

   @NotNull
   @Override
   public CompletableFuture<T> writeFuture(T value) {
      return ReadableWritableDataPoint.super.writeFuture((T)value);
   }

   @Nullable
   public final Object setValue(@Nullable T t, @NotNull Continuation<? super Unit> $completion) {
      if (t != null) {
         LOGGER.trace("sending: {}", t);
         this.lastValue = (T)t;
         Object var10000 = this.notify((T)t, $completion);
         return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
      } else {
         this.lastValue = null;
         return Unit.INSTANCE;
      }
   }

   public final void setValueSync(@Nullable T t) {
      Object var10000 = FieldUtils.readField(this.getAppGateway(), "scope", true);
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
      CoroutineScope scope = (CoroutineScope)var10000;
      BuildersKt.runBlocking(
         scope.getCoroutineContext(),
         (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>)(
            new LocallyProvidedReadableWritableSubscribableDataPointMock.setValueSync$1<>(this, (T)t, null)
         )
      );
   }

   public final void setValueSyncForTestJava(@Nullable T t) {
      KotlinBruecke.BuildersKt_runBlocking$default(
         null, new LocallyProvidedReadableWritableSubscribableDataPointMock.setValueSyncForTestJava$1<>(this, (T)t, null), 1, null
      );
   }

   // $VF: Extended synchronized range to monitorexit
   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   public final Object notify(T t, @NotNull Continuation<? super Unit> var2) {
      Continuation $continuation;
      label43: {
         if (var2 instanceof LocallyProvidedReadableWritableSubscribableDataPointMock.notify$1) {
            $continuation = (LocallyProvidedReadableWritableSubscribableDataPointMock.notify$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label43;
            }
         }

         $continuation = new LocallyProvidedReadableWritableSubscribableDataPointMock.notify$1<>(this, var2);
      }

      Object $result = $continuation.result;
      Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator $i$a$$synchronized$LocallyProvidedReadableWritableSubscribableDataPointMock$notify$2;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            LOGGER.trace("notifying: {}", t);
            HashSet var10000;
            synchronized (this.subscriptions) {
               int $i$a$$synchronized$LocallyProvidedReadableWritableSubscribableDataPointMock$notify$2x = 0;
               HashSet var16 = new HashSet<>(this.subscriptions);
               var10000 = var16;
            }

            Iterable $this$forEach$iv = var10000;
            int $i$f$forEach = 0;
            $i$a$$synchronized$LocallyProvidedReadableWritableSubscribableDataPointMock$notify$2 = $this$forEach$iv.iterator();
            break;
         case 1:
            int $i$f$forEach = 0;
            int $i$a$$forEach$LocallyProvidedReadableWritableSubscribableDataPointMock$notify$3 = 0;
            $i$a$$synchronized$LocallyProvidedReadableWritableSubscribableDataPointMock$notify$2 = (Iterator)$continuation.L$1;
            t = $continuation.L$0;
            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while ($i$a$$synchronized$LocallyProvidedReadableWritableSubscribableDataPointMock$notify$2.hasNext()) {
         Object element$iv = $i$a$$synchronized$LocallyProvidedReadableWritableSubscribableDataPointMock$notify$2.next();
         Function2 it = (Function2)element$iv;
         int $i$a$$forEach$LocallyProvidedReadableWritableSubscribableDataPointMock$notify$3 = 0;
         $continuation.L$0 = t;
         $continuation.L$1 = $i$a$$synchronized$LocallyProvidedReadableWritableSubscribableDataPointMock$notify$2;
         $continuation.label = 1;
         if (it.invoke(t, $continuation) == var11) {
            return var11;
         }
      }

      return Unit.INSTANCE;
   }

   public final void notifySync(T t) {
      Object var10000 = FieldUtils.readField(this.getAppGateway(), "scope", true);
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
      CoroutineScope scope = (CoroutineScope)var10000;
      BuildersKt.runBlocking(
         scope.getCoroutineContext(),
         (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>)(
            new LocallyProvidedReadableWritableSubscribableDataPointMock.notifySync$1<>(this, (T)t, null)
         )
      );
   }

   @Nullable
   @Override
   public Object read$KLykuaI(long timeout, int maxAttempts, @NotNull Continuation<? super Result<T>> $completion) {
      return read$KLykuaI$suspendImpl(this, timeout, maxAttempts, $completion);
   }

   static Object read$KLykuaI$suspendImpl(
      LocallyProvidedReadableWritableSubscribableDataPointMock $this, long timeout, int maxAttempts, Continuation $completion
   ) {
      Result var10000;
      if ($this.lastValue != null) {
         Object it = $this.lastValue;
         int $i$a$$let$LocallyProvidedReadableWritableSubscribableDataPointMock$read$2 = 0;
         var10000 = new Success<>(it);
      } else {
         var10000 = new Failure(ResponseMessageStatusCode.NOT_READY);
      }

      return var10000;
   }

   @NotNull
   @Override
   public CompletableFuture<T> readFuture() {
      if (this.lastValue != null) {
         CompletableFuture var3 = this.lastValue;
         Intrinsics.checkNotNull(this.lastValue);
         var3 = CompletableFuture.completedFuture(var3);
         Intrinsics.checkNotNullExpressionValue(var3, "completedFuture(lastValue!!)");
         return var3;
      } else {
         CompletableFuture result = new CompletableFuture();
         LocallyProvidedReadableWritableSubscribableDataPointMock.readFuture$callback$1 callback = new LocallyProvidedReadableWritableSubscribableDataPointMock.readFuture$callback$1(
            result
         );
         this.subscribeWithCallback(callback);
         CompletableFuture var10000 = result.orTimeout(this.settings.get(Setting.TimeoutReadMockMs).longValue(), TimeUnit.MILLISECONDS)
            .whenComplete(LocallyProvidedReadableWritableSubscribableDataPointMock::readFuture$lambda$3);
         Intrinsics.checkNotNullExpressionValue(var10000, "result.orTimeout(setting\u2026ancelSubscription()\n    }");
         return var10000;
      }
   }

   @NotNull
   @Override
   public Flow<T> subscribe() {
      return FlowKt.callbackFlow(
         (Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object>)(
            new LocallyProvidedReadableWritableSubscribableDataPointMock.subscribe$1<>(this, null)
         )
      );
   }

   @NotNull
   @Override
   public String toString() {
      int addressAsInt = this.getAddress().build$Mh2AYeg() & '\uffff';
      return "DataPointMock(address=0x" + Integer.toHexString(addressAsInt) + "/" + addressAsInt + ")";
   }

   private static final void readFuture$lambda$3(
      LocallyProvidedReadableWritableSubscribableDataPointMock.readFuture$callback$1 $callback, Object var1, Throwable var2
   ) {
      Intrinsics.checkNotNullParameter($callback, "$callback");
      $callback.cancelSubscription();
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   public static final Set access$getSubscriptions$p(LocallyProvidedReadableWritableSubscribableDataPointMock $this) {
      return $this.subscriptions;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/mock/bike/internal/LocallyProvidedReadableWritableSubscribableDataPointMock$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "domain-framework"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public final Logger getLOGGER() {
         return LocallyProvidedReadableWritableSubscribableDataPointMock.access$getLOGGER$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "LocallyProvidedReadableWritableSubscribeDataPointImpl.kt",
      l = 98,
      i = 0,
      s = "L$0",
      n = "t",
      m = "notify",
      c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.LocallyProvidedReadableWritableSubscribableDataPointMock"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class notify$1<T> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final LocallyProvidedReadableWritableSubscribableDataPointMock<T> this$0;
      int label;

      notify$1(
         LocallyProvidedReadableWritableSubscribableDataPointMock<T> this$0,
         Continuation<? super LocallyProvidedReadableWritableSubscribableDataPointMock.notify$1> $completion
      ) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.notify(null, this);
      }
   }

   @DebugMetadata(
      f = "LocallyProvidedReadableWritableSubscribeDataPointImpl.kt",
      l = 104,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.LocallyProvidedReadableWritableSubscribableDataPointMock$notifySync$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class notifySync$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final LocallyProvidedReadableWritableSubscribableDataPointMock<T> this$0;
      final T $t;

      notifySync$1(
         LocallyProvidedReadableWritableSubscribableDataPointMock<T> $receiver,
         T $t,
         Continuation<? super LocallyProvidedReadableWritableSubscribableDataPointMock.notifySync$1> $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$t = (T)$t;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               LocallyProvidedReadableWritableSubscribableDataPointMock var10000 = this.this$0;
               Object var10001 = this.$t;
               Continuation var10002 = this;
               this.label = 1;
               if (var10000.notify(var10001, var10002) == var2) {
                  return var2;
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
         return new LocallyProvidedReadableWritableSubscribableDataPointMock.notifySync$1<>(this.this$0, this.$t, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((LocallyProvidedReadableWritableSubscribableDataPointMock.notifySync$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0015\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/datamodel/mock/bike/internal/LocallyProvidedReadableWritableSubscribableDataPointMock$readFuture$callback$1",
            "Lcom/bosch/ebike/messagebus/SubscribeCallback;",
            "onValue",
            "",
            "newValue",
            "(Ljava/lang/Object;)V",
            "domain-framework"
      }
   )
   public static final class readFuture$callback$1<T> extends SubscribeCallback<T> {
      final CompletableFuture<T> $result;

      readFuture$callback$1(CompletableFuture<T> $result) {
         this.$result = $result;
      }

      @Override
      public void onValue(T newValue) {
         this.$result.complete((T)newValue);
         this.cancelSubscription();
      }
   }

   @DebugMetadata(
      f = "LocallyProvidedReadableWritableSubscribeDataPointImpl.kt",
      l = 83,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.LocallyProvidedReadableWritableSubscribableDataPointMock$setValueSync$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class setValueSync$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final LocallyProvidedReadableWritableSubscribableDataPointMock<T> this$0;
      final T $t;

      setValueSync$1(
         LocallyProvidedReadableWritableSubscribableDataPointMock<T> $receiver,
         T $t,
         Continuation<? super LocallyProvidedReadableWritableSubscribableDataPointMock.setValueSync$1> $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$t = (T)$t;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               LocallyProvidedReadableWritableSubscribableDataPointMock var10000 = this.this$0;
               Object var10001 = this.$t;
               Continuation var10002 = this;
               this.label = 1;
               if (var10000.setValue(var10001, var10002) == var2) {
                  return var2;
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
         return new LocallyProvidedReadableWritableSubscribableDataPointMock.setValueSync$1<>(this.this$0, this.$t, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((LocallyProvidedReadableWritableSubscribableDataPointMock.setValueSync$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "LocallyProvidedReadableWritableSubscribeDataPointImpl.kt",
      l = 90,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.LocallyProvidedReadableWritableSubscribableDataPointMock$setValueSyncForTestJava$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class setValueSyncForTestJava$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final LocallyProvidedReadableWritableSubscribableDataPointMock<T> this$0;
      final T $t;

      setValueSyncForTestJava$1(
         LocallyProvidedReadableWritableSubscribableDataPointMock<T> $receiver,
         T $t,
         Continuation<? super LocallyProvidedReadableWritableSubscribableDataPointMock.setValueSyncForTestJava$1> $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$t = (T)$t;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               LocallyProvidedReadableWritableSubscribableDataPointMock var10000 = this.this$0;
               Object var10001 = this.$t;
               Continuation var10002 = this;
               this.label = 1;
               if (var10000.setValue(var10001, var10002) == var2) {
                  return var2;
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
         return new LocallyProvidedReadableWritableSubscribableDataPointMock.setValueSyncForTestJava$1<>(this.this$0, this.$t, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((LocallyProvidedReadableWritableSubscribableDataPointMock.setValueSyncForTestJava$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "LocallyProvidedReadableWritableSubscribeDataPointImpl.kt",
      l = 137,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.LocallyProvidedReadableWritableSubscribableDataPointMock$subscribe$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/channels/ProducerScope;"}
   )
   static final class subscribe$1<T> extends SuspendLambda implements Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final LocallyProvidedReadableWritableSubscribableDataPointMock<T> this$0;

      subscribe$1(
         LocallyProvidedReadableWritableSubscribableDataPointMock<T> $receiver,
         Continuation<? super LocallyProvidedReadableWritableSubscribableDataPointMock.subscribe$1> $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      // $VF: Extended synchronized range to monitorexit
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ProducerScope $this$callbackFlow = (ProducerScope)this.L$0;
               Function2 callback = new LocallyProvidedReadableWritableSubscribableDataPointMock.subscribe$1.callback$1($this$callbackFlow, null);
               Set var4 = LocallyProvidedReadableWritableSubscribableDataPointMock.access$getSubscriptions$p(this.this$0);
               LocallyProvidedReadableWritableSubscribableDataPointMock var5 = this.this$0;
               synchronized (var4) {
                  int $i$a$$synchronized$LocallyProvidedReadableWritableSubscribableDataPointMock$subscribe$1$1 = 0;
                  LocallyProvidedReadableWritableSubscribableDataPointMock.access$getSubscriptions$p(var5).add(callback);
                  Unit var10 = Unit.INSTANCE;
               }

               Function0 var10001 = new LocallyProvidedReadableWritableSubscribableDataPointMock.subscribe$1.$2<>(this.this$0, callback);
               Continuation var10002 = this;
               this.label = 1;
               if (ProduceKt.awaitClose($this$callbackFlow, var10001, var10002) == var8) {
                  return var8;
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
         LocallyProvidedReadableWritableSubscribableDataPointMock.subscribe$1 var3 = new LocallyProvidedReadableWritableSubscribableDataPointMock.subscribe$1<>(
            this.this$0, $completion
         );
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull ProducerScope<? super T> p1, @Nullable Continuation<? super Unit> p2) {
         return ((LocallyProvidedReadableWritableSubscribableDataPointMock.subscribe$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n\u00a2\u0006\u0002\b\u0003",
         d2 = {"<anonymous>", "", "T", "invoke"}
      )
      static final class $2<T> extends Lambda implements Function0<Unit> {
         final LocallyProvidedReadableWritableSubscribableDataPointMock<T> this$0;
         final Function2<T, Continuation<? super Unit>, Object> $callback;

         $2(
            LocallyProvidedReadableWritableSubscribableDataPointMock<T> $receiver,
            Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> $callback
         ) {
            super(0);
            this.this$0 = $receiver;
            this.$callback = $callback;
         }

         // $VF: Extended synchronized range to monitorexit
         public final void invoke() {
            Set var1 = LocallyProvidedReadableWritableSubscribableDataPointMock.access$getSubscriptions$p(this.this$0);
            LocallyProvidedReadableWritableSubscribableDataPointMock var2 = this.this$0;
            Function2 var3 = this.$callback;
            synchronized (var1) {
               int $i$a$$synchronized$LocallyProvidedReadableWritableSubscribableDataPointMock$subscribe$1$2$1 = 0;
               LocallyProvidedReadableWritableSubscribableDataPointMock.access$getSubscriptions$p(var2).remove(var3);
               Unit var7 = Unit.INSTANCE;
            }
         }
      }

      @DebugMetadata(
         f = "LocallyProvidedReadableWritableSubscribeDataPointImpl.kt",
         l = 132,
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.LocallyProvidedReadableWritableSubscribableDataPointMock$subscribe$1$callback$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@",
         d2 = {"<anonymous>", "", "T", "it"}
      )
      static final class callback$1<T> extends SuspendLambda implements Function2<T, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final ProducerScope<T> $$this$callbackFlow;

         callback$1(
            ProducerScope<? super T> $$this$callbackFlow,
            Continuation<? super LocallyProvidedReadableWritableSubscribableDataPointMock.subscribe$1.callback$1> $completion
         ) {
            super(2, $completion);
            this.$$this$callbackFlow = $$this$callbackFlow;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Object it = this.L$0;
                  ProducerScope var10000 = this.$$this$callbackFlow;
                  Continuation var10002 = this;
                  this.label = 1;
                  if (var10000.send(it, var10002) == var3) {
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
            LocallyProvidedReadableWritableSubscribableDataPointMock.subscribe$1.callback$1 var3 = new LocallyProvidedReadableWritableSubscribableDataPointMock.subscribe$1.callback$1<>(
               this.$$this$callbackFlow, $completion
            );
            var3.L$0 = value;
            return var3;
         }

         @Nullable
         public final Object invoke(T p1, @Nullable Continuation<? super Unit> p2) {
            return ((LocallyProvidedReadableWritableSubscribableDataPointMock.subscribe$1.callback$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "LocallyProvidedReadableWritableSubscribeDataPointImpl.kt",
      l = 63,
      i = 0,
      s = "L$0",
      n = "value",
      m = "write-WPwdCS8$suspendImpl",
      c = "com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.LocallyProvidedReadableWritableSubscribableDataPointMock"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class write$1<T> extends ContinuationImpl {
      Object L$0;
      Object result;
      final LocallyProvidedReadableWritableSubscribableDataPointMock<T> this$0;
      int label;

      write$1(
         LocallyProvidedReadableWritableSubscribableDataPointMock<T> this$0,
         Continuation<? super LocallyProvidedReadableWritableSubscribableDataPointMock.write$1> $completion
      ) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return LocallyProvidedReadableWritableSubscribableDataPointMock.write$WPwdCS8$suspendImpl(this.this$0, null, 0L, 0, false, this);
      }
   }
}
