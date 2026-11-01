package com.bosch.ebike.messagebus.gateway;

import com.bosch.ebike.messagebus.Broker;
import com.bosch.ebike.messagebus.CallableDataPointProvider;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.DataPointExtensionsKt;
import com.bosch.ebike.messagebus.DataPointProvider;
import com.bosch.ebike.messagebus.InvocationResult;
import com.bosch.ebike.messagebus.ReadableDataPointProvider;
import com.bosch.ebike.messagebus.SubscribableDataPointProvider;
import com.bosch.ebike.messagebus.WritableDataPointProvider;
import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.logging.Logger;
import com.bosch.ebike.messagebus.logging.PrintLogger;
import com.bosch.ebike.messagebus.message.Message;
import com.bosch.ebike.messagebus.message.NotifyMessage;
import com.bosch.ebike.messagebus.message.ReadMessage;
import com.bosch.ebike.messagebus.message.ReadResponseMessage;
import com.bosch.ebike.messagebus.message.RequestMessage;
import com.bosch.ebike.messagebus.message.ResponseMessage;
import com.bosch.ebike.messagebus.message.RpcCallMessage;
import com.bosch.ebike.messagebus.message.RpcResponseMessage;
import com.bosch.ebike.messagebus.message.SendAndAwaitResponseWithRetryKt;
import com.bosch.ebike.messagebus.message.SubscribeMessage;
import com.bosch.ebike.messagebus.message.SubscribeResponseMessage;
import com.bosch.ebike.messagebus.message.UnSubscribeMessage;
import com.bosch.ebike.messagebus.message.UnSubscribeResponseMessage;
import com.bosch.ebike.messagebus.message.WriteMessage;
import com.bosch.ebike.messagebus.message.WriteResponseMessage;
import com.bosch.ebike.messagebus.tracking.NoOpRequestTracker;
import com.bosch.ebike.messagebus.tracking.RequestTracker;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00c0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010$\u001a\u00020\u001b2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030&H\u0002J)\u0010'\u001a\n\u0012\u0004\u0012\u0002H(\u0018\u00010\u0014\"\u0004\b\u0000\u0010(2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H(0&H\u0000\u00a2\u0006\u0002\b)J\u0014\u0010*\u001a\u00020!2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030&H\u0002J\u0019\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010.J\u0019\u0010/\u001a\u00020\u001b2\u0006\u0010,\u001a\u000200H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00101J+\u00102\u001a\u00020\u001b\"\u0004\b\u0000\u00103\"\u0004\b\u0001\u001042\f\u0010,\u001a\b\u0012\u0004\u0012\u0002H305H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J\u0019\u00107\u001a\u00020\u001b2\u0006\u0010,\u001a\u000208H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00109J\u0019\u0010:\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020;H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010<J%\u0010=\u001a\u00020\u001b\"\u0004\b\u0000\u0010(2\f\u0010,\u001a\b\u0012\u0004\u0012\u0002H(0>H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010?J\u0014\u0010@\u001a\u00020\u001b2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030&H\u0002J/\u0010A\u001a\u00020\u001b\"\u0004\b\u0000\u0010(2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H(0&2\f\u0010B\u001a\b\u0012\u0004\u0012\u0002H(0\u0014H\u0000\u00a2\u0006\u0002\bCJE\u0010D\u001a\b\u0012\u0004\u0012\u0002H(0E\"\u0004\b\u0000\u0010(2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H(0&2\u0006\u0010F\u001a\u00020G2\b\b\u0002\u0010H\u001a\u00020!H\u0080@\u00f8\u0001\u0001\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0004\bI\u0010JJ[\u0010K\u001a\b\u0012\u0004\u0012\u0002H40E\"\u0004\b\u0000\u00103\"\u0004\b\u0001\u001042\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H40&2\u0006\u0010L\u001a\u0002H32\u0006\u0010F\u001a\u00020G2\b\b\u0002\u0010H\u001a\u00020!2\u0006\u0010M\u001a\u00020NH\u0080@\u00f8\u0001\u0001\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0004\bO\u0010PJ'\u0010Q\u001a\b\u0012\u0004\u0012\u0002H(0R\"\u0004\b\u0000\u0010(2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H(0&H\u0000\u00a2\u0006\u0002\bSJ%\u0010T\u001a\u00020\u001b\"\u0004\b\u0000\u0010(2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H(0&H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010UJU\u0010V\u001a\b\u0012\u0004\u0012\u0002H(0E\"\u0004\b\u0000\u0010(2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H(0&2\u0006\u0010W\u001a\u0002H(2\u0006\u0010F\u001a\u00020G2\b\b\u0002\u0010H\u001a\u00020!2\u0006\u0010M\u001a\u00020NH\u0080@\u00f8\u0001\u0001\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0004\bX\u0010PR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00140\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R7\u0010\u0016\u001a(\u0012$\u0012\"\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00180\u0017X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R3\u0010\u001c\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00180\u0017X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020!0\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006Y",
   d2 = {
         "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "Lcom/bosch/ebike/messagebus/gateway/Gateway;",
         "broker",
         "Lcom/bosch/ebike/messagebus/Broker;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "sequenceNumberStore",
         "Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore;",
         "log",
         "Lcom/bosch/ebike/messagebus/logging/Logger;",
         "incomingRequestTracker",
         "Lcom/bosch/ebike/messagebus/tracking/RequestTracker;",
         "outgoingrequestTracker",
         "(Lcom/bosch/ebike/messagebus/Broker;Lkotlinx/coroutines/CoroutineScope;Lcom/bosch/ebike/messagebus/internal/Address;Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore;Lcom/bosch/ebike/messagebus/logging/Logger;Lcom/bosch/ebike/messagebus/tracking/RequestTracker;Lcom/bosch/ebike/messagebus/tracking/RequestTracker;)V",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "dataProviders",
         "",
         "Lcom/bosch/ebike/messagebus/DataPointProvider;",
         "",
         "notificationCallbacks",
         "",
         "Lkotlin/Function2;",
         "Lcom/bosch/ebike/messagebus/message/NotifyMessage;",
         "Lkotlin/coroutines/Continuation;",
         "",
         "responseCallbacks",
         "Lcom/bosch/ebike/messagebus/message/ResponseMessage;",
         "getScope$MessageBus",
         "()Lkotlinx/coroutines/CoroutineScope;",
         "subscriptionCounts",
         "",
         "tag",
         "",
         "decrementSubscriptionCount",
         "dataPoint",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "getProvider",
         "T",
         "getProvider$MessageBus",
         "getSubscriptionCount",
         "handleMessageFromBroker",
         "message",
         "Lcom/bosch/ebike/messagebus/message/Message;",
         "(Lcom/bosch/ebike/messagebus/message/Message;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "handleReadMessage",
         "Lcom/bosch/ebike/messagebus/message/ReadMessage;",
         "(Lcom/bosch/ebike/messagebus/message/ReadMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "handleRpcMessage",
         "A",
         "R",
         "Lcom/bosch/ebike/messagebus/message/RpcCallMessage;",
         "(Lcom/bosch/ebike/messagebus/message/RpcCallMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "handleSubscribeMessage",
         "Lcom/bosch/ebike/messagebus/message/SubscribeMessage;",
         "(Lcom/bosch/ebike/messagebus/message/SubscribeMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "handleUnSubscribeMessage",
         "Lcom/bosch/ebike/messagebus/message/UnSubscribeMessage;",
         "(Lcom/bosch/ebike/messagebus/message/UnSubscribeMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "handleWriteMessage",
         "Lcom/bosch/ebike/messagebus/message/WriteMessage;",
         "(Lcom/bosch/ebike/messagebus/message/WriteMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "incrementSubscriptionCount",
         "registerProvider",
         "provider",
         "registerProvider$MessageBus",
         "sendReadRequest",
         "Lcom/bosch/ebike/messagebus/gateway/Result;",
         "timeout",
         "Lkotlin/time/Duration;",
         "maxAttempts",
         "sendReadRequest-dWUq8MI$MessageBus",
         "(Lcom/bosch/ebike/messagebus/DataPoint;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "sendRpcRequest",
         "argument",
         "autoRetry",
         "",
         "sendRpcRequest-WPi__2c$MessageBus",
         "(Lcom/bosch/ebike/messagebus/DataPoint;Ljava/lang/Object;JIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "sendSubscribeRequest",
         "Lkotlinx/coroutines/flow/Flow;",
         "sendSubscribeRequest$MessageBus",
         "sendUnsubscribeRequestIfNecessary",
         "(Lcom/bosch/ebike/messagebus/DataPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "sendWriteRequest",
         "value",
         "sendWriteRequest-WPi__2c$MessageBus",
         "MessageBus"
   }
)
public final class AppGateway implements Gateway {
   @NotNull
   private final Broker broker;
   @NotNull
   private final CoroutineScope scope;
   @NotNull
   private final Address address;
   @NotNull
   private final SequenceNumberStore sequenceNumberStore;
   @NotNull
   private final Logger log;
   @NotNull
   private final RequestTracker incomingRequestTracker;
   @NotNull
   private final RequestTracker outgoingrequestTracker;
   @NotNull
   private final Map<Address, DataPointProvider<Object>> dataProviders;
   @NotNull
   private final Map<Address, Integer> subscriptionCounts;
   @NotNull
   private final Set<Function2<ResponseMessage, Continuation<? super Unit>, Object>> responseCallbacks;
   @NotNull
   private final Set<Function2<NotifyMessage<?>, Continuation<? super Unit>, Object>> notificationCallbacks;
   @NotNull
   private final String tag;

   public AppGateway(
      @NotNull Broker broker,
      @NotNull CoroutineScope scope,
      @NotNull Address address,
      @NotNull SequenceNumberStore sequenceNumberStore,
      @NotNull Logger log,
      @NotNull RequestTracker incomingRequestTracker,
      @NotNull RequestTracker outgoingrequestTracker
   ) {
      super();
      Intrinsics.checkNotNullParameter(broker, "broker");
      Intrinsics.checkNotNullParameter(scope, "scope");
      Intrinsics.checkNotNullParameter(address, "address");
      Intrinsics.checkNotNullParameter(sequenceNumberStore, "sequenceNumberStore");
      Intrinsics.checkNotNullParameter(log, "log");
      Intrinsics.checkNotNullParameter(incomingRequestTracker, "incomingRequestTracker");
      Intrinsics.checkNotNullParameter(outgoingrequestTracker, "outgoingrequestTracker");
      this.broker = broker;
      this.scope = scope;
      this.address = address;
      this.sequenceNumberStore = sequenceNumberStore;
      this.log = log;
      this.incomingRequestTracker = incomingRequestTracker;
      this.outgoingrequestTracker = outgoingrequestTracker;
      this.dataProviders = new LinkedHashMap<>();
      this.subscriptionCounts = new LinkedHashMap<>();
      KeySetView var10001 = ConcurrentHashMap.newKeySet();
      Intrinsics.checkNotNullExpressionValue(var10001, "newKeySet<ResponseCallback>()");
      this.responseCallbacks = var10001;
      var10001 = ConcurrentHashMap.newKeySet();
      Intrinsics.checkNotNullExpressionValue(var10001, "newKeySet<NotificationCallback>()");
      this.notificationCallbacks = var10001;
      int $i$f$getTAG = 0;
      String var11 = AppGateway.class.getSimpleName();
      Intrinsics.checkNotNullExpressionValue(var11, "T::class.java.simpleName");
      this.tag = var11;
      ((AppGateway)this).broker.registerGateway((Gateway)this);
   }

   public AppGateway(
      Broker var1,
      CoroutineScope var2,
      Address var3,
      SequenceNumberStore var4,
      Logger var5,
      RequestTracker var6,
      RequestTracker var7,
      int var8,
      DefaultConstructorMarker var9
   ) {
      // Kotlin-Standardargumente in den Aufruf gezogen (Java verlangt this/super zuerst)
      this(var1, var2, var3, ((var8 & 8) != 0 ? new SequenceNumberStore() : var4), ((var8 & 16) != 0 ? new PrintLogger() : var5), ((var8 & 32) != 0 ? new NoOpRequestTracker() : var6), ((var8 & 64) != 0 ? new NoOpRequestTracker() : var7));
   }

   @NotNull
   public final CoroutineScope getScope$MessageBus() {
      return this.scope;
   }

   @NotNull
   @Override
   public Address getAddress() {
      return this.address;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   @Override
   public Object handleMessageFromBroker(@NotNull Message message, @NotNull Continuation<? super Unit> var2) {
      AppGateway.handleMessageFromBroker$1 $continuation;
      label123: {
         if (var2 instanceof AppGateway.handleMessageFromBroker$1) {
            $continuation = (AppGateway.handleMessageFromBroker$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label123;
            }
         }

         $continuation = new AppGateway.handleMessageFromBroker$1(this, var2);
      }

      label131: {
         Object var12;
         Iterator var17;
         label132: {
            Object $result = $continuation.result;
            var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0: {
                  ResultKt.throwOnFailure($result);
                  this.log.d(this.tag, "Received message from broker: " + message.toString(this.log.getLogSensitiveInformation()));
                  Message var3 = message;
                  if (var3 instanceof ReadMessage) {
                     ReadMessage var26 = (ReadMessage)message;
                     $continuation.label = 1;
                     if (this.handleReadMessage(var26, $continuation) == var12) {
                        return var12;
                     }

                     return Unit.INSTANCE;
                  }

                  if (var3 instanceof WriteMessage) {
                     Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.bosch.ebike.messagebus.message.WriteMessage<kotlin.Any?>");
                     WriteMessage var25 = (WriteMessage)message;
                     $continuation.label = 2;
                     if (this.handleWriteMessage(var25, $continuation) == var12) {
                        return var12;
                     }

                     return Unit.INSTANCE;
                  }

                  if (var3 instanceof SubscribeMessage) {
                     SubscribeMessage var24 = (SubscribeMessage)message;
                     $continuation.label = 3;
                     if (this.handleSubscribeMessage(var24, $continuation) == var12) {
                        return var12;
                     }

                     return Unit.INSTANCE;
                  }

                  if (var3 instanceof UnSubscribeMessage) {
                     UnSubscribeMessage var23 = (UnSubscribeMessage)message;
                     $continuation.label = 4;
                     if (this.handleUnSubscribeMessage(var23, $continuation) == var12) {
                        return var12;
                     }

                     return Unit.INSTANCE;
                  }

                  if (var3 instanceof RpcCallMessage) {
                     Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.bosch.ebike.messagebus.message.RpcCallMessage<kotlin.Any?>");
                     RpcCallMessage var10001 = (RpcCallMessage)message;
                     $continuation.label = 5;
                     if (this.handleRpcMessage(var10001, $continuation) == var12) {
                        return var12;
                     }

                     return Unit.INSTANCE;
                  }

                  if (var3 instanceof ResponseMessage) {
                     Iterable $this$forEach$iv = this.responseCallbacks;
                     int $i$f$forEachx = 0;
                     var17 = $this$forEach$iv.iterator();
                     break label132;
                  }

                  if (!(var3 instanceof NotifyMessage)) {
                     return Unit.INSTANCE;
                  }

                  Iterable $this$forEach$iv = this.notificationCallbacks;
                  int $i$f$forEach = 0;
                  var17 = $this$forEach$iv.iterator();
                  break;
               }
               case 1:
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               case 2:
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               case 3:
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               case 4:
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               case 5:
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               case 6: {
                  int $i$f$forEach = 0;
                  int $i$a$$forEach$AppGateway$handleMessageFromBroker$2 = 0;
                  var17 = (Iterator)$continuation.L$1;
                  message = (Message)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break label132;
               }
               case 7: {
                  int $i$f$forEach = 0;
                  int $i$a$$forEach$AppGateway$handleMessageFromBroker$3 = 0;
                  var17 = (Iterator)$continuation.L$1;
                  message = (Message)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while (var17.hasNext()) {
               Object element$iv = var17.next();
               Function2 it = (Function2)element$iv;
               int $i$a$$forEach$AppGateway$handleMessageFromBroker$3 = 0;
               $continuation.L$0 = message;
               $continuation.L$1 = var17;
               $continuation.label = 7;
               if (it.invoke(message, $continuation) == var12) {
                  return var12;
               }
            }
            break label131;
         }

         while (var17.hasNext()) {
            Object element$iv = var17.next();
            Function2 it = (Function2)element$iv;
            int $i$a$$forEach$AppGateway$handleMessageFromBroker$2 = 0;
            $continuation.L$0 = message;
            $continuation.L$1 = var17;
            $continuation.label = 6;
            if (it.invoke(message, $continuation) == var12) {
               return var12;
            }
         }
      }

      return Unit.INSTANCE;
   }

   @Nullable
   public final <T> Object sendReadRequest$dWUq8MI$MessageBus(
      @NotNull DataPoint<T> dataPoint, long timeout, int maxAttempts, @NotNull Continuation<? super Result<T>> $completion
   ) {
      return BuildersKt.withContext(
         this.scope.getCoroutineContext().plus(NonCancellable.INSTANCE),
         (Function2<? super CoroutineScope, ? super Continuation<? super Result<T>>, ? extends Object>)(
            new AppGateway.sendReadRequest$2<>(this, dataPoint, timeout, maxAttempts, null)
         ),
         $completion
      );
   }

   public static Object sendReadRequest$dWUq8MI$MessageBus$default(
      AppGateway var0, DataPoint var1, long var2, int var4, Continuation var5, int var6, Object var7
   ) {
      if ((var6 & 4) != 0) {
         var4 = 3;
      }

      return var0.sendReadRequest$dWUq8MI$MessageBus(var1, var2, var4, var5);
   }

   @Nullable
   public final <T> Object sendWriteRequest$WPi__2c$MessageBus(
      @NotNull DataPoint<T> dataPoint, T value, long timeout, int maxAttempts, boolean autoRetry, @NotNull Continuation<? super Result<T>> $completion
   ) {
      return BuildersKt.withContext(
         this.scope.getCoroutineContext().plus(NonCancellable.INSTANCE),
         (Function2<? super CoroutineScope, ? super Continuation<? super Result<T>>, ? extends Object>)(
            new AppGateway.sendWriteRequest$2<>(this, dataPoint, value, autoRetry, timeout, maxAttempts, null)
         ),
         $completion
      );
   }

   public static Object sendWriteRequest$WPi__2c$MessageBus$default(
      AppGateway var0, DataPoint var1, Object var2, long var3, int var5, boolean var6, Continuation var7, int var8, Object var9
   ) {
      if ((var8 & 8) != 0) {
         var5 = 3;
      }

      return var0.sendWriteRequest$WPi__2c$MessageBus(var1, var2, var3, var5, var6, var7);
   }

   @NotNull
   public final <T> Flow<T> sendSubscribeRequest$MessageBus(@NotNull DataPoint<T> dataPoint) {
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      Flow $this$map$iv = FlowKt.onCompletion(
         FlowKt.callbackFlow(new AppGateway.sendSubscribeRequest$1(this, dataPoint, null)), new AppGateway.sendSubscribeRequest$2(this, dataPoint, null)
      );
      int $i$f$filterIsInstance = 0;
      Flow $this$filter$iv$iv = $this$map$iv;
      int $i$f$filter = 0;
      Flow $this$unsafeTransform$iv$iv$iv = $this$filter$iv$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      $this$map$iv = new AppGateway$sendSubscribeRequest$$inlined$filterIsInstance$1($this$unsafeTransform$iv$iv$iv);
      $i$f$filterIsInstance = 0;
      $this$filter$iv$iv = $this$map$iv;
      $i$f$filter = 0;
      int $i$f$unsafeFlowx = 0;
      $this$map$iv = FlowKt.onEach(
         new AppGateway$sendSubscribeRequest$$inlined$filter$1<>($this$filter$iv$iv, dataPoint),
         (Function2<? super NotifyMessage<T>, ? super Continuation<? super Unit>, ? extends Object>)(
            new AppGateway.sendSubscribeRequest$4<T>(this, dataPoint, null)
         )
      );
      $i$f$filterIsInstance = 0;
      $this$filter$iv$iv = $this$map$iv;
      $i$f$filter = 0;
      int $i$f$unsafeFlowxx = 0;
      return KotlinBruecke.FlowKt_buffer$default(new AppGateway$sendSubscribeRequest$$inlined$map$1($this$filter$iv$iv), Integer.MAX_VALUE, null, 2, null);
   }

   private final <T> Object sendUnsubscribeRequestIfNecessary(DataPoint<T> dataPoint, Continuation<? super Unit> var2) {
      AppGateway.sendUnsubscribeRequestIfNecessary$1 $continuation;
      label45: {
         if (var2 instanceof AppGateway.sendUnsubscribeRequestIfNecessary$1) {
            $continuation = (AppGateway.sendUnsubscribeRequestIfNecessary$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label45;
            }
         }

         $continuation = new AppGateway.sendUnsubscribeRequestIfNecessary$1(this, var2);
      }

      UnSubscribeMessage unsubscribeMessage;
      label37: {
         Object var11;
         label36: {
            Object $result = $continuation.result;
            var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Address var4;
            Object var10000;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  if (this.getSubscriptionCount(dataPoint) != 0) {
                     return Unit.INSTANCE;
                  }

                  this.log.d(this.tag, "Sending unsubscribe request for " + DataPointExtensionsKt.getName(dataPoint));
                  var4 = dataPoint.getAddress();
                  SequenceNumberStore var12 = this.sequenceNumberStore;
                  Address var10001 = dataPoint.getAddress();
                  $continuation.L$0 = this;
                  $continuation.L$1 = dataPoint;
                  $continuation.L$2 = var4;
                  $continuation.label = 1;
                  var10000 = var12.getFreeSequenceNumber(var10001, $continuation);
                  if (var10000 == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  var4 = (Address)$continuation.L$2;
                  dataPoint = (DataPoint)$continuation.L$1;

                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               case 2:
                  unsubscribeMessage = (UnSubscribeMessage)$continuation.L$2;
                  dataPoint = (DataPoint)$continuation.L$1;

                  ResultKt.throwOnFailure($result);
                  break label36;
               case 3:
                  unsubscribeMessage = (UnSubscribeMessage)$continuation.L$1;

                  ResultKt.throwOnFailure($result);
                  break label37;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            byte var15 = KotlinBruecke.UByte_constructor$impl((byte)((Number)var10000).intValue());
            Address var10002 = this.getAddress();
            Object var7 = null;
            Address var8 = var10002;
            byte var9 = var15;
            Address var10 = var4;
            unsubscribeMessage = new UnSubscribeMessage(var10, (byte)var9, var8, (DefaultConstructorMarker)var7);
            this.outgoingrequestTracker.opened(unsubscribeMessage.getDestination());
            Broker var13 = this.broker;
            Message var16 = unsubscribeMessage;
            $continuation.L$0 = this;
            $continuation.L$1 = dataPoint;
            $continuation.L$2 = unsubscribeMessage;
            $continuation.label = 2;
            if (var13.handleMessageFromGateway(var16, $continuation) == var11) {
               return var11;
            }
         }

         SequenceNumberStore var14 = this.sequenceNumberStore;
         Address var17 = dataPoint.getAddress();
         int var18 = unsubscribeMessage.getSequenceNumber$w2LRezQ() & 255;
         $continuation.L$0 = this;
         $continuation.L$1 = unsubscribeMessage;
         $continuation.L$2 = null;
         $continuation.label = 3;
         if (var14.releaseSequenceNumber(var17, var18, $continuation) == var11) {
            return var11;
         }
      }

      this.outgoingrequestTracker.closed(unsubscribeMessage.getDestination(), ResponseMessageStatusCode.SUCCESS);
      return Unit.INSTANCE;
   }

   private final synchronized int getSubscriptionCount(DataPoint<?> dataPoint) {
      Map $this$getOrPut$iv = this.subscriptionCounts;
      Object key$iv = dataPoint.getAddress();
      int $i$f$getOrPut = 0;
      Object value$iv = $this$getOrPut$iv.get(key$iv);
      Object var10000;
      if (value$iv == null) {
         int $i$a$$getOrPut$AppGateway$getSubscriptionCount$1 = 0;
         Object answer$iv = 0;
         $this$getOrPut$iv.put(key$iv, answer$iv);
         var10000 = answer$iv;
      } else {
         var10000 = value$iv;
      }

      return ((Number)var10000).intValue();
   }

   private final synchronized void incrementSubscriptionCount(DataPoint<?> dataPoint) {
      this.subscriptionCounts.put(dataPoint.getAddress(), this.getSubscriptionCount(dataPoint) + 1);
   }

   private final synchronized void decrementSubscriptionCount(DataPoint<?> dataPoint) {
      this.subscriptionCounts.put(dataPoint.getAddress(), this.getSubscriptionCount(dataPoint) + -1);
   }

   @Nullable
   public final <A, R> Object sendRpcRequest$WPi__2c$MessageBus(
      @NotNull DataPoint<R> dataPoint, A argument, long timeout, int maxAttempts, boolean autoRetry, @NotNull Continuation<? super Result<R>> $completion
   ) {
      return BuildersKt.withContext(
         this.scope.getCoroutineContext().plus(NonCancellable.INSTANCE),
         (Function2<? super CoroutineScope, ? super Continuation<? super Result<R>>, ? extends Object>)(
            new AppGateway.sendRpcRequest$2<>(this, dataPoint, argument, autoRetry, timeout, maxAttempts, null)
         ),
         $completion
      );
   }

   public static Object sendRpcRequest$WPi__2c$MessageBus$default(
      AppGateway var0, DataPoint var1, Object var2, long var3, int var5, boolean var6, Continuation var7, int var8, Object var9
   ) {
      if ((var8 & 8) != 0) {
         var5 = 3;
      }

      return var0.sendRpcRequest$WPi__2c$MessageBus(var1, var2, var3, var5, var6, var7);
   }

   public final <T> void registerProvider$MessageBus(@NotNull DataPoint<T> dataPoint, @NotNull DataPointProvider<T> provider) {
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      Intrinsics.checkNotNullParameter(provider, "provider");
      this.log.i(this.tag, "Registered provider for " + DataPointExtensionsKt.getName(dataPoint));
      if (this.dataProviders.get(dataPoint.getAddress()) != null) {
         int $i$a$$check$AppGateway$registerProvider$1 = 0;
         String var4 = "Only one provider can be registered for datapoint " + DataPointExtensionsKt.getName(dataPoint) + ".";
         throw new IllegalStateException(var4.toString());
      }

      this.dataProviders.put(dataPoint.getAddress(), (DataPointProvider<Object>)(Object)provider);
      if (provider instanceof SubscribableDataPointProvider) {
         KotlinBruecke.BuildersKt_launch$default(
            this.scope,
            new CoroutineName("Value change handler for " + DataPointExtensionsKt.getName(dataPoint)),
            null,
            new AppGateway.registerProvider$2(provider, dataPoint, this, null),
            2,
            null
         );
      }
   }

   @Nullable
   public final <T> DataPointProvider<T> getProvider$MessageBus(@NotNull DataPoint<T> dataPoint) {
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      return (DataPointProvider<T>)this.dataProviders.get(dataPoint.getAddress());
   }

   private final Object handleReadMessage(ReadMessage message, Continuation<? super Unit> var2) {
      AppGateway.handleReadMessage$1 $continuation;
      label36: {
         if (var2 instanceof AppGateway.handleReadMessage$1) {
            $continuation = (AppGateway.handleReadMessage$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label36;
            }
         }

         $continuation = new AppGateway.handleReadMessage$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      DataPointProvider provider;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            this.incomingRequestTracker.opened(message.getDestination());
            provider = this.dataProviders.get(message.getDestination());
            var10000 = (ReadableDataPointProvider)provider;
            if ((ReadableDataPointProvider)provider != null) {
               $continuation.L$0 = this;
               $continuation.L$1 = message;
               $continuation.L$2 = provider;
               $continuation.label = 1;
               var10000 = ((ReadableDataPointProvider)var10000).getValue($continuation);
               if (var10000 == var9) {
                  return var9;
               }
            } else {
               var10000 = null;
            }
            break;
         case 1:
            provider = (DataPointProvider)$continuation.L$2;
            message = (ReadMessage)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            // REKONSTRUIERT aus Bytecode: der wiederaufgenommene Wert ist der Datenwert des
            // Providers, KEIN ReadableDataPointProvider (Original handleReadMessage:
            // 202: aload 7; 209: goto 214; 214: astore 4 - kein checkcast).
            var10000 = $result;
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Object value = var10000;
      ResponseMessageStatusCode statusCode = provider == null ? ResponseMessageStatusCode.UNSUPPORTED : ResponseMessageStatusCode.SUCCESS;
      ReadResponseMessage readResponse = message.createResponse(statusCode, value);
      this.incomingRequestTracker.closed(message.getSource(), readResponse.getStatusCode());
      this.log.d(this.tag, "Handled " + message.toString(this.log.getLogSensitiveInformation()) + ", response is: " + readResponse.getStatusCode());
      Broker var11 = this.broker;
      Message var10001 = readResponse;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.L$2 = null;
      $continuation.label = 2;
      return var11.handleMessageFromGateway(var10001, $continuation) == var9 ? var9 : Unit.INSTANCE;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private final <T> Object handleWriteMessage(WriteMessage<T> message, Continuation<? super Unit> var2) {
      AppGateway.handleWriteMessage$1 $continuation;
      label88: {
         if (var2 instanceof AppGateway.handleWriteMessage$1) {
            $continuation = (AppGateway.handleWriteMessage$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label88;
            }
         }

         $continuation = new AppGateway.handleWriteMessage$1(this, var2);
      }

      DataPointProvider provider;
      Object var11;
      ResponseMessageStatusCode var21;
      label80: {
         ResponseMessageStatusCode var7;
         label79: {
            Object $result = $continuation.result;
            var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.incomingRequestTracker.opened(message.getDestination());
                  provider = this.dataProviders.get(message.getDestination());
                  if (provider == null ? false : !(provider instanceof WritableDataPointProvider)) {
                     String var18 = "Check failed.";
                     throw new IllegalStateException(var18.toString());
                  }

                  if ((WritableDataPointProvider)provider == null) {
                     var21 = null;
                     break label80;
                  }

                  int $i$a$$run$AppGateway$handleWriteMessage$statusCode$1 = 0;

                  try {
                     WritableDataPointProvider var20 = (WritableDataPointProvider)provider;
                     Object var10001 = message.getPayload();
                     $continuation.L$0 = this;
                     $continuation.L$1 = message;
                     $continuation.L$2 = provider;
                     $continuation.label = 1;
                     var10000 = var20.onWrite(var10001, $continuation);
                  } catch (NullPointerException var14) {
                     this.log
                        .w(
                           this.tag,
                           "Could not handle "
                              + message.toString(this.log.getLogSensitiveInformation())
                              + " because payload was null but a non-null payload was expected.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                        );
                     var7 = ResponseMessageStatusCode.MALFORMED;
                     break label79;
                  } catch (ClassCastException var15) {
                     this.log
                        .w(
                           this.tag,
                           "Could not handle "
                              + message.toString(this.log.getLogSensitiveInformation())
                              + " because the payload did not match the expected payload type.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                        );
                     var7 = ResponseMessageStatusCode.MALFORMED;
                     break label79;
                  }

                  if (var10000 == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  int $i$a$$run$AppGateway$handleWriteMessage$statusCode$1$1 = 0;
                  provider = (DataPointProvider)$continuation.L$2;
                  message = (WriteMessage)$continuation.L$1;


                  try {
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break;
                  } catch (NullPointerException var16) {
                     this.log
                        .w(
                           this.tag,
                           "Could not handle "
                              + message.toString(this.log.getLogSensitiveInformation())
                              + " because payload was null but a non-null payload was expected.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                        );
                     var7 = ResponseMessageStatusCode.MALFORMED;
                  } catch (ClassCastException var17) {
                     this.log
                        .w(
                           this.tag,
                           "Could not handle "
                              + message.toString(this.log.getLogSensitiveInformation())
                              + " because the payload did not match the expected payload type.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                        );
                     var7 = ResponseMessageStatusCode.MALFORMED;
                  }
                  break label79;
               case 2:
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               var7 = (Boolean)var10000 ? ResponseMessageStatusCode.SUCCESS : ResponseMessageStatusCode.INVALID_VALUE;
            } catch (NullPointerException var12) {
               this.log
                  .w(
                     this.tag,
                     "Could not handle "
                        + message.toString(this.log.getLogSensitiveInformation())
                        + " because payload was null but a non-null payload was expected.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                  );
               var7 = ResponseMessageStatusCode.MALFORMED;
            } catch (ClassCastException var13) {
               this.log
                  .w(
                     this.tag,
                     "Could not handle "
                        + message.toString(this.log.getLogSensitiveInformation())
                        + " because the payload did not match the expected payload type.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                  );
               var7 = ResponseMessageStatusCode.MALFORMED;
            }
         }

         var21 = var7;
      }

      ResponseMessageStatusCode statusCode = var21;
      ResponseMessageStatusCode var23 = statusCode;
      if (statusCode == null) {
         var23 = ResponseMessageStatusCode.UNSUPPORTED;
      }

      WriteResponseMessage writeResponse = message.createResponse(var23);
      this.incomingRequestTracker.closed(message.getSource(), writeResponse.getStatusCode());
      this.log.d(this.tag, "Handled " + message.toString(this.log.getLogSensitiveInformation()) + ", response is " + writeResponse.getStatusCode());
      if (provider instanceof SubscribableDataPointProvider && statusCode == ResponseMessageStatusCode.SUCCESS) {
         ((SubscribableDataPointProvider)provider).updateValue(message.getPayload());
      }

      Broker var22 = this.broker;
      Message var24 = writeResponse;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.L$2 = null;
      $continuation.label = 2;
      return var22.handleMessageFromGateway(var24, $continuation) == var11 ? var11 : Unit.INSTANCE;
   }

   private final Object handleSubscribeMessage(SubscribeMessage message, Continuation<? super Unit> var2) {
      AppGateway.handleSubscribeMessage$1 $continuation;
      label54: {
         if (var2 instanceof AppGateway.handleSubscribeMessage$1) {
            $continuation = (AppGateway.handleSubscribeMessage$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label54;
            }
         }

         $continuation = new AppGateway.handleSubscribeMessage$1(this, var2);
      }

      Object var11;
      Broker var10000;
      // REKONSTRUIERT aus Bytecode: der Wert des ReadableDataPointProvider wird in einem eigenen
      // Object gehalten (Original handleSubscribeMessage: 325: invokeinterface getValue;
      // 330: dup; 331: aload 11; 333: if_acmpne 364 - kein checkcast; 368: astore 5).
      Object var10003;
      label58: {
         Object $result = $continuation.result;
         var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         DataPointProvider provider;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               this.incomingRequestTracker.opened(message.getDestination());
               provider = this.dataProviders.get(message.getDestination());
               SubscribeResponseMessage subscribeResponse = message.createResponse(
                  provider != null ? ResponseMessageStatusCode.SUCCESS : ResponseMessageStatusCode.UNSUPPORTED
               );
               this.incomingRequestTracker.closed(message.getSource(), subscribeResponse.getStatusCode());
               this.log
                  .d(this.tag, "Handled " + message.toString(this.log.getLogSensitiveInformation()) + ", response is " + subscribeResponse.getStatusCode());
               var10000 = this.broker;
               Message var10001 = subscribeResponse;
               $continuation.L$0 = this;
               $continuation.L$1 = message;
               $continuation.L$2 = provider;
               $continuation.label = 1;
               if (var10000.handleMessageFromGateway(var10001, $continuation) == var11) {
                  return var11;
               }
               break;
            case 1:
               provider = (DataPointProvider)$continuation.L$2;
               message = (SubscribeMessage)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               break;
            case 2:
               message = (SubscribeMessage)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               // REKONSTRUIERT aus Bytecode: der wiederaufgenommene Wert ist der Datenwert des
               // Providers, KEIN Broker (Original: 362: aload 9; 364: dup; 365: ifnull 481;
               // 368: astore 5 - kein checkcast).
               var10003 = $result;
               break label58;
            case 3:
               int $i$a$$run$AppGateway$handleSubscribeMessage$2 = 0;
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         if (!(provider instanceof ReadableDataPointProvider)) {
            return Unit.INSTANCE;
         }

         ReadableDataPointProvider var14 = (ReadableDataPointProvider)provider;
         $continuation.L$0 = this;
         $continuation.L$1 = message;
         $continuation.L$2 = null;
         $continuation.label = 2;
         // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT gecastet
         // (Original: 325: invokeinterface getValue; 330: dup; 331: aload 11; 333: if_acmpne 364).
         var10003 = var14.getValue($continuation);
         if (var10003 == var11) {
            return var11;
         }
      }

      if (var10003 != null) {
         Object $this$handleSubscribeMessage_u24lambda_u247 = var10003;
         int $i$a$$run$AppGateway$handleSubscribeMessage$2 = 0;
         Address var7 = message.getDestination();
         NotifyMessage notifyMessage = new NotifyMessage<>($this$handleSubscribeMessage_u24lambda_u247, var7);
         this.log.v(this.tag, "Sending initial value with " + notifyMessage.toString(this.log.getLogSensitiveInformation()));
         var10000 = this.broker;
         Message var16 = notifyMessage;
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.label = 3;
         if (var10000.handleMessageFromGateway(var16, $continuation) == var11) {
            return var11;
         }
      }

      return Unit.INSTANCE;
   }

   private final Object handleUnSubscribeMessage(UnSubscribeMessage message, Continuation<? super Unit> $completion) {
      this.incomingRequestTracker.opened(message.getDestination());
      DataPointProvider provider = this.dataProviders.get(message.getDestination());
      UnSubscribeResponseMessage subscribeResponse = message.createResponse(
         provider != null ? ResponseMessageStatusCode.SUCCESS : ResponseMessageStatusCode.UNSUPPORTED
      );
      this.incomingRequestTracker.closed(message.getSource(), subscribeResponse.getStatusCode());
      Object var10000 = this.broker.handleMessageFromGateway(subscribeResponse, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private final <A, R> Object handleRpcMessage(RpcCallMessage<A> message, Continuation<? super Unit> var2) {
      AppGateway.handleRpcMessage$1 $continuation;
      label65: {
         if (var2 instanceof AppGateway.handleRpcMessage$1) {
            $continuation = (AppGateway.handleRpcMessage$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label65;
            }
         }

         $continuation = new AppGateway.handleRpcMessage$1(this, var2);
      }

      ResponseMessageStatusCode statusCode;
      Object returnValue;
      Object var9;
      label57: {
         Object $result = $continuation.result;
         var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               this.incomingRequestTracker.opened(message.getDestination());
               CallableDataPointProvider provider = (CallableDataPointProvider)this.dataProviders.get(message.getDestination());
               returnValue = null;
               if (provider == null) {
                  statusCode = ResponseMessageStatusCode.UNSUPPORTED;
                  returnValue = null;
                  break label57;
               }

               try {
                  Object var10001 = message.getPayload();
                  $continuation.L$0 = this;
                  $continuation.L$1 = message;
                  $continuation.label = 1;
                  var10000 = provider.onInvoke(var10001, $continuation);
               } catch (NullPointerException var12) {
                  this.log
                     .w(
                        this.tag,
                        "Could not handle "
                           + message.toString(this.log.getLogSensitiveInformation())
                           + " because payload was null but a non-null payload was expected.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                     );
                  statusCode = ResponseMessageStatusCode.MALFORMED;
                  returnValue = null;
                  break label57;
               } catch (ClassCastException var13) {
                  this.log
                     .w(
                        this.tag,
                        "Could not handle "
                           + message.toString(this.log.getLogSensitiveInformation())
                           + " because the payload did not match the expected payload type.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                     );
                  statusCode = ResponseMessageStatusCode.MALFORMED;
                  returnValue = null;
                  break label57;
               }

               if (var10000 == var9) {
                  return var9;
               }
               break;
            case 1:
               message = (RpcCallMessage)$continuation.L$1;


               try {
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               } catch (NullPointerException var14) {
                  this.log
                     .w(
                        this.tag,
                        "Could not handle "
                           + message.toString(this.log.getLogSensitiveInformation())
                           + " because payload was null but a non-null payload was expected.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                     );
                  statusCode = ResponseMessageStatusCode.MALFORMED;
                  returnValue = null;
               } catch (ClassCastException var15) {
                  this.log
                     .w(
                        this.tag,
                        "Could not handle "
                           + message.toString(this.log.getLogSensitiveInformation())
                           + " because the payload did not match the expected payload type.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                     );
                  statusCode = ResponseMessageStatusCode.MALFORMED;
                  returnValue = null;
               }
               break label57;
            case 2:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            InvocationResult result = (InvocationResult)var10000;
            if (result instanceof InvocationResult.Success) {
               statusCode = ResponseMessageStatusCode.SUCCESS;
               returnValue = ((InvocationResult.Success)result).getValue();
            } else {
               if (!(result instanceof InvocationResult.Failure)) {
                  throw new NoWhenBranchMatchedException();
               }

               statusCode = ((InvocationResult.Failure)result).getStatusCode();
               returnValue = null;
            }
         } catch (NullPointerException var10) {
            this.log
               .w(
                  this.tag,
                  "Could not handle "
                     + message.toString(this.log.getLogSensitiveInformation())
                     + " because payload was null but a non-null payload was expected.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
               );
            statusCode = ResponseMessageStatusCode.MALFORMED;
            returnValue = null;
         } catch (ClassCastException var11) {
            this.log
               .w(
                  this.tag,
                  "Could not handle "
                     + message.toString(this.log.getLogSensitiveInformation())
                     + " because the payload did not match the expected payload type.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
               );
            statusCode = ResponseMessageStatusCode.MALFORMED;
            returnValue = null;
         }
      }

      RpcResponseMessage rpcResponseMessage = message.createResponse(statusCode, returnValue);
      this.incomingRequestTracker.closed(message.getSource(), rpcResponseMessage.getStatusCode());
      this.log.d(this.tag, "Handled " + message.toString(this.log.getLogSensitiveInformation()) + ", response is " + rpcResponseMessage.getStatusCode());
      Broker var18 = this.broker;
      Message var19 = rpcResponseMessage;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      return var18.handleMessageFromGateway(var19, $continuation) == var9 ? var9 : Unit.INSTANCE;
   }

   public static final Logger access$getLog$p(AppGateway $this) {
      return $this.log;
   }

   public static final String access$getTag$p(AppGateway $this) {
      return $this.tag;
   }

   public static final SequenceNumberStore access$getSequenceNumberStore$p(AppGateway $this) {
      return $this.sequenceNumberStore;
   }

   public static final RequestTracker access$getOutgoingrequestTracker$p(AppGateway $this) {
      return $this.outgoingrequestTracker;
   }

   public static final Set access$getResponseCallbacks$p(AppGateway $this) {
      return $this.responseCallbacks;
   }

   public static final Broker access$getBroker$p(AppGateway $this) {
      return $this.broker;
   }

   public static final Set access$getNotificationCallbacks$p(AppGateway $this) {
      return $this.notificationCallbacks;
   }

   public static final void access$incrementSubscriptionCount(AppGateway $this, DataPoint dataPoint) {
      $this.incrementSubscriptionCount(dataPoint);
   }

   public static final void access$decrementSubscriptionCount(AppGateway $this, DataPoint dataPoint) {
      $this.decrementSubscriptionCount(dataPoint);
   }

   public static final Object access$sendUnsubscribeRequestIfNecessary(AppGateway $this, DataPoint dataPoint, Continuation $completion) {
      return $this.sendUnsubscribeRequestIfNecessary(dataPoint, $completion);
   }

   public static final Object access$handleReadMessage(AppGateway $this, ReadMessage message, Continuation $completion) {
      return $this.handleReadMessage(message, $completion);
   }

   public static final Object access$handleWriteMessage(AppGateway $this, WriteMessage message, Continuation $completion) {
      return $this.handleWriteMessage(message, $completion);
   }

   public static final Object access$handleSubscribeMessage(AppGateway $this, SubscribeMessage message, Continuation $completion) {
      return $this.handleSubscribeMessage(message, $completion);
   }

   public static final Object access$handleUnSubscribeMessage(AppGateway $this, UnSubscribeMessage message, Continuation $completion) {
      return $this.handleUnSubscribeMessage(message, $completion);
   }

   public static final Object access$handleRpcMessage(AppGateway $this, RpcCallMessage message, Continuation $completion) {
      return $this.handleRpcMessage(message, $completion);
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = {95, 96, 97, 98, 99, 100, 101},
      i = {5, 6},
      s = {"L$0", "L$0"},
      n = {"message", "message"},
      m = "handleMessageFromBroker",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class handleMessageFromBroker$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final AppGateway this$0;
      int label;

      handleMessageFromBroker$1(AppGateway this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.handleMessageFromBroker(null, this);
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = {328, 337},
      i = {0, 0, 0},
      s = {"L$0", "L$1", "L$2"},
      n = {"this", "message", "provider"},
      m = "handleReadMessage",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class handleReadMessage$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final AppGateway this$0;
      int label;

      handleReadMessage$1(AppGateway this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AppGateway.access$handleReadMessage(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = {437, 470},
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "message"},
      m = "handleRpcMessage",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class handleRpcMessage$1<A, R> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final AppGateway this$0;
      int label;

      handleRpcMessage$1(AppGateway this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AppGateway.access$handleRpcMessage(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = {394, 399, 405},
      i = {0, 0, 0, 1, 1},
      s = {"L$0", "L$1", "L$2", "L$0", "L$1"},
      n = {"this", "message", "provider", "this", "message"},
      m = "handleSubscribeMessage",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class handleSubscribeMessage$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final AppGateway this$0;
      int label;

      handleSubscribeMessage$1(AppGateway this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AppGateway.access$handleSubscribeMessage(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = {348, 379},
      i = {0, 0, 0},
      s = {"L$0", "L$1", "L$2"},
      n = {"this", "message", "provider"},
      m = "handleWriteMessage",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class handleWriteMessage$1<T> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final AppGateway this$0;
      int label;

      handleWriteMessage$1(AppGateway this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AppGateway.access$handleWriteMessage(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = 304,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway$registerProvider$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class registerProvider$2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final DataPointProvider<T> $provider;
      final DataPoint<T> $dataPoint;
      final AppGateway this$0;

      registerProvider$2(DataPointProvider $provider, DataPoint $dataPoint, AppGateway $receiver, Continuation $completion) {
         super(2, $completion);
         this.$provider = $provider;
         this.$dataPoint = $dataPoint;
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Flow var10000 = ((SubscribableDataPointProvider)this.$provider).getValuePublisher();
               FlowCollector var10001 = new AppGateway.registerProvider$2.$1(this.$dataPoint, this.this$0);
               Continuation var10002 = this;
               this.label = 1;
               if (var10000.collect(var10001, var10002) == var2) {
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
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new AppGateway.registerProvider$2(this.$provider, this.$dataPoint, this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((AppGateway.registerProvider$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "", "T", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}
      )
      static final class $1<T> implements FlowCollector<T> {
         final DataPoint<T> $dataPoint;
         final AppGateway this$0;

         $1(DataPoint $dataPoint, AppGateway $receiver) {
            this.$dataPoint = $dataPoint;
            this.this$0 = $receiver;
         }

         @Nullable
         @Override
         public final Object emit(T value, @NotNull Continuation<? super Unit> $completion) {
            NotifyMessage notifyMessage = new NotifyMessage<>(value, this.$dataPoint.getAddress());
            AppGateway.access$getLog$p(this.this$0)
               .v(
                  AppGateway.access$getTag$p(this.this$0),
                  "Sending new value notification for "
                     + DataPointExtensionsKt.getName(this.$dataPoint)
                     + ": "
                     + (AppGateway.access$getLog$p(this.this$0).getLogSensitiveInformation() ? String.valueOf(value) : "*")
               );
            Object var10000 = AppGateway.access$getBroker$p(this.this$0).handleMessageFromGateway(notifyMessage, $completion);
            return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
         }
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = {113, 118, 122},
      i = {1, 2},
      s = {"L$0", "L$0"},
      n = {"readMessage", "response"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendReadRequest$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/messagebus/gateway/Result;", "T", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class sendReadRequest$2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<T>>, Object> {
      Object L$0;
      int label;
      final AppGateway this$0;
      final DataPoint<T> $dataPoint;
      final long $timeout;
      final int $maxAttempts;

      sendReadRequest$2(AppGateway $receiver, DataPoint $dataPoint, long $timeout, int $maxAttempts, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$dataPoint = $dataPoint;
         this.$timeout = $timeout;
         this.$maxAttempts = $maxAttempts;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         ReadResponseMessage response;
         label32: {
            ReadMessage readMessage;
            Object var9;
            Object var10000;
            label31: {
               var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Address var4;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     AppGateway.access$getLog$p(this.this$0)
                        .d(AppGateway.access$getTag$p(this.this$0), "Sending read request for " + DataPointExtensionsKt.getName(this.$dataPoint));
                     var4 = this.$dataPoint.getAddress();
                     SequenceNumberStore var11 = AppGateway.access$getSequenceNumberStore$p(this.this$0);
                     Address var10001 = this.$dataPoint.getAddress();
                     Continuation var10002 = this;
                     this.L$0 = var4;
                     this.label = 1;
                     var10000 = var11.getFreeSequenceNumber(var10001, var10002);
                     if (var10000 == var9) {
                        return var9;
                     }
                     break;
                  case 1:
                     var4 = (Address)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break;
                  case 2:
                     readMessage = (ReadMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break label31;
                  case 3:
                     response = (ReadResponseMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     break label32;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               byte var15 = KotlinBruecke.UByte_constructor$impl((byte)((Number)var10000).intValue());
               Address var18 = this.this$0.getAddress();
               Object var5 = null;
               Address var6 = var18;
               byte var7 = var15;
               Address var8 = var4;
               readMessage = new ReadMessage(var8, (byte)var7, var6, (DefaultConstructorMarker)var5);
               AppGateway.access$getOutgoingrequestTracker$p(this.this$0).opened(readMessage.getDestination());
               RequestMessage var12 = readMessage;
               Collection var16 = AppGateway.access$getResponseCallbacks$p(this.this$0);
               long var10003 = this.$timeout;
               int var10004 = this.$maxAttempts;
               Function1 var10005 = new AppGateway.sendReadRequest$2.response$1(this.this$0);
               Continuation var10006 = this;
               this.L$0 = readMessage;
               this.label = 2;
               var10000 = SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$45ZY6uE(var12, var16, true, var10003, var10004, var10005, var10006);
               if (var10000 == var9) {
                  return var9;
               }
            }

            Intrinsics.checkNotNull(
               var10000,
               "null cannot be cast to non-null type com.bosch.ebike.messagebus.message.ReadResponseMessage<T of com.bosch.ebike.messagebus.gateway.AppGateway.sendReadRequest>"
            );
            response = (ReadResponseMessage)var10000;
            AppGateway.access$getOutgoingrequestTracker$p(this.this$0).closed(response.getSource(), response.getStatusCode());
            SequenceNumberStore var13 = AppGateway.access$getSequenceNumberStore$p(this.this$0);
            Address var17 = this.$dataPoint.getAddress();
            int var19 = readMessage.getSequenceNumber$w2LRezQ() & 255;
            Continuation var20 = this;
            this.L$0 = response;
            this.label = 3;
            if (var13.releaseSequenceNumber(var17, var19, var20) == var9) {
               return var9;
            }
         }

         AppGateway.access$getLog$p(this.this$0)
            .v(
               AppGateway.access$getTag$p(this.this$0),
               "Received read response for "
                  + DataPointExtensionsKt.getName(this.$dataPoint)
                  + ": "
                  + response.toString(AppGateway.access$getLog$p(this.this$0).getLogSensitiveInformation())
            );
         Result var14;
         if (response.getStatusCode() == ResponseMessageStatusCode.SUCCESS) {
            var14 = new Result.Success<>(response.getPayload());
         } else {
            AppGateway.access$getLog$p(this.this$0)
               .e(
                  AppGateway.access$getTag$p(this.this$0),
                  "Read request for " + DataPointExtensionsKt.getName(this.$dataPoint) + " failed: " + response.getStatusCode()
               );
            var14 = new Result.Failure(response.getStatusCode());
         }

         return var14;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new AppGateway.sendReadRequest$2(this.this$0, this.$dataPoint, this.$timeout, this.$maxAttempts, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Result<T>> p2) {
         return ((AppGateway.sendReadRequest$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
         d2 = {"<anonymous>", "", "T", "it", "Lcom/bosch/ebike/messagebus/message/RequestMessage;", "invoke"}
      )
      static final class response$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
         final AppGateway this$0;

         response$1(AppGateway $receiver) {
            super(1);
            this.this$0 = $receiver;
         }

         public final void invoke(@NotNull RequestMessage it) {
            Intrinsics.checkNotNullParameter(it, "it");
            KotlinBruecke.BuildersKt_launch$default(
               this.this$0.getScope$MessageBus(), null, null, new AppGateway.sendReadRequest$2.response$1.$1(this.this$0, it, null), 3, null
            );
         }

         @DebugMetadata(
            f = "AppGateway.kt",
            l = 119,
            i = {},
            s = {},
            n = {},
            m = "invokeSuspend",
            c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendReadRequest$2$response$1$1"
         )
         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
            d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
         )
         static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final AppGateway this$0;
            final RequestMessage $it;

            $1(AppGateway $receiver, RequestMessage $it, Continuation $completion) {
               super(2, $completion);
               this.this$0 = $receiver;
               this.$it = $it;
            }

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Broker var10000 = AppGateway.access$getBroker$p(this.this$0);
                     Message var10001 = this.$it;
                     Continuation var10002 = this;
                     this.label = 1;
                     if (var10000.handleMessageFromGateway(var10001, var10002) == var2) {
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
            public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
               return new AppGateway.sendReadRequest$2.response$1.$1(this.this$0, this.$it, $completion);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
               return ((AppGateway.sendReadRequest$2.response$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }

         // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
         @Override
         public Object invoke(Object p1) {
            this.invoke(((com.bosch.ebike.messagebus.message.RequestMessage)p1));
            return kotlin.Unit.INSTANCE;
         }
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = {268, 274, 279},
      i = {1, 2},
      s = {"L$0", "L$0"},
      n = {"rpcMessage", "response"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendRpcRequest$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0002*\u00020\u0004H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/messagebus/gateway/Result;", "R", "A", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class sendRpcRequest$2<R, A> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<R>>, Object> {
      Object L$0;
      int label;
      final AppGateway this$0;
      final DataPoint<R> $dataPoint;
      final A $argument;
      final boolean $autoRetry;
      final long $timeout;
      final int $maxAttempts;

      sendRpcRequest$2(
         AppGateway $receiver, DataPoint $dataPoint, Object $argument, boolean $autoRetry, long $timeout, int $maxAttempts, Continuation $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$dataPoint = $dataPoint;
         this.$argument = (A)$argument;
         this.$autoRetry = $autoRetry;
         this.$timeout = $timeout;
         this.$maxAttempts = $maxAttempts;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         RpcResponseMessage response;
         label37: {
            RpcCallMessage rpcMessage;
            Object var6;
            Object var10000;
            label36: {
               var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Address var7;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     AppGateway.access$getLog$p(this.this$0)
                        .d(
                           AppGateway.access$getTag$p(this.this$0),
                           "Sending RPC request for "
                              + DataPointExtensionsKt.getName(this.$dataPoint)
                              + " with argument: "
                              + (AppGateway.access$getLog$p(this.this$0).getLogSensitiveInformation() ? String.valueOf(this.$argument) : "*")
                        );
                     var7 = this.$dataPoint.getAddress();
                     SequenceNumberStore var9 = AppGateway.access$getSequenceNumberStore$p(this.this$0);
                     Address var10001 = this.$dataPoint.getAddress();
                     Continuation var10002 = this;
                     this.L$0 = var7;
                     this.label = 1;
                     var10000 = var9.getFreeSequenceNumber(var10001, var10002);
                     if (var10000 == var6) {
                        return var6;
                     }
                     break;
                  case 1:
                     var7 = (Address)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break;
                  case 2:
                     rpcMessage = (RpcCallMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break label36;
                  case 3:
                     response = (RpcResponseMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     break label37;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               byte var4 = KotlinBruecke.UByte_constructor$impl((byte)((Number)var10000).intValue());
               Address var5 = this.this$0.getAddress();
               rpcMessage = new RpcCallMessage(var5, var7, this.$argument, (byte)var4, null);
               AppGateway.access$getOutgoingrequestTracker$p(this.this$0).opened(rpcMessage.getDestination());
               RequestMessage var10 = rpcMessage;
               Collection var13 = AppGateway.access$getResponseCallbacks$p(this.this$0);
               boolean var15 = this.$autoRetry;
               long var10003 = this.$timeout;
               int var10004 = this.$maxAttempts;
               Function1 var10005 = new AppGateway.sendRpcRequest$2.response$1(this.this$0);
               Continuation var10006 = this;
               this.L$0 = rpcMessage;
               this.label = 2;
               var10000 = SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$45ZY6uE(var10, var13, var15, var10003, var10004, var10005, var10006);
               if (var10000 == var6) {
                  return var6;
               }
            }

            Intrinsics.checkNotNull(
               var10000,
               "null cannot be cast to non-null type com.bosch.ebike.messagebus.message.RpcResponseMessage<R of com.bosch.ebike.messagebus.gateway.AppGateway.sendRpcRequest>"
            );
            response = (RpcResponseMessage)var10000;
            AppGateway.access$getOutgoingrequestTracker$p(this.this$0).closed(response.getSource(), response.getStatusCode());
            SequenceNumberStore var11 = AppGateway.access$getSequenceNumberStore$p(this.this$0);
            Address var14 = this.$dataPoint.getAddress();
            int var16 = rpcMessage.getSequenceNumber$w2LRezQ() & 255;
            Continuation var17 = this;
            this.L$0 = response;
            this.label = 3;
            if (var11.releaseSequenceNumber(var14, var16, var17) == var6) {
               return var6;
            }
         }

         AppGateway.access$getLog$p(this.this$0)
            .v(
               AppGateway.access$getTag$p(this.this$0),
               "Received RPC response for "
                  + DataPointExtensionsKt.getName(this.$dataPoint)
                  + ": "
                  + response.toString(AppGateway.access$getLog$p(this.this$0).getLogSensitiveInformation())
            );
         Result var12;
         if (response.getStatusCode() == ResponseMessageStatusCode.SUCCESS) {
            var12 = new Result.Success<>(response.getPayload());
         } else {
            AppGateway.access$getLog$p(this.this$0)
               .e(
                  AppGateway.access$getTag$p(this.this$0),
                  "RPC request for " + DataPointExtensionsKt.getName(this.$dataPoint) + " failed: " + response.getStatusCode()
               );
            var12 = new Result.Failure(response.getStatusCode());
         }

         return var12;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new AppGateway.sendRpcRequest$2(this.this$0, this.$dataPoint, this.$argument, this.$autoRetry, this.$timeout, this.$maxAttempts, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Result<R>> p2) {
         return ((AppGateway.sendRpcRequest$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
         d2 = {"<anonymous>", "", "A", "R", "it", "Lcom/bosch/ebike/messagebus/message/RequestMessage;", "invoke"}
      )
      static final class response$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
         final AppGateway this$0;

         response$1(AppGateway $receiver) {
            super(1);
            this.this$0 = $receiver;
         }

         public final void invoke(@NotNull RequestMessage it) {
            Intrinsics.checkNotNullParameter(it, "it");
            KotlinBruecke.BuildersKt_launch$default(
               this.this$0.getScope$MessageBus(), null, null, new AppGateway.sendRpcRequest$2.response$1.$1(this.this$0, it, null), 3, null
            );
         }

         @DebugMetadata(
            f = "AppGateway.kt",
            l = 275,
            i = {},
            s = {},
            n = {},
            m = "invokeSuspend",
            c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendRpcRequest$2$response$1$1"
         )
         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H\u008a@",
            d2 = {"<anonymous>", "", "A", "R", "Lkotlinx/coroutines/CoroutineScope;"}
         )
         static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final AppGateway this$0;
            final RequestMessage $it;

            $1(AppGateway $receiver, RequestMessage $it, Continuation $completion) {
               super(2, $completion);
               this.this$0 = $receiver;
               this.$it = $it;
            }

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Broker var10000 = AppGateway.access$getBroker$p(this.this$0);
                     Message var10001 = this.$it;
                     Continuation var10002 = this;
                     this.label = 1;
                     if (var10000.handleMessageFromGateway(var10001, var10002) == var2) {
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
            public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
               return new AppGateway.sendRpcRequest$2.response$1.$1(this.this$0, this.$it, $completion);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
               return ((AppGateway.sendRpcRequest$2.response$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }

         // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
         @Override
         public Object invoke(Object p1) {
            this.invoke(((com.bosch.ebike.messagebus.message.RequestMessage)p1));
            return kotlin.Unit.INSTANCE;
         }
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = {178, 199},
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"$this$callbackFlow", "callback"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendSubscribeRequest$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/bosch/ebike/messagebus/message/NotifyMessage;"}
   )
   static final class sendSubscribeRequest$1<T>
      extends SuspendLambda
      implements Function2<ProducerScope<? super NotifyMessage<?>>, Continuation<? super Unit>, Object> {
      Object L$1;
      int label;
      private Object L$0;
      final AppGateway this$0;
      final DataPoint<T> $dataPoint;

      sendSubscribeRequest$1(AppGateway $receiver, DataPoint $dataPoint, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$dataPoint = $dataPoint;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         ProducerScope $this$callbackFlow;
         Function2 callback;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$callbackFlow = (ProducerScope)this.L$0;
               callback = new AppGateway.sendSubscribeRequest$1.callback$1($this$callbackFlow, null);
               CoroutineContext var10000 = NonCancellable.INSTANCE;
               Function2 var10001 = new AppGateway.sendSubscribeRequest$1.$1(this.this$0, callback, this.$dataPoint, null);
               Continuation var10002 = this;
               this.L$0 = $this$callbackFlow;
               this.L$1 = callback;
               this.label = 1;
               if (BuildersKt.withContext(var10000, var10001, var10002) == var4) {
                  return var4;
               }
               break;
            case 1:
               callback = (Function2)this.L$1;
               $this$callbackFlow = (ProducerScope)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            case 2:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Function0 var5 = new AppGateway.sendSubscribeRequest$1.$2(this.this$0, callback);
         Continuation var6 = this;
         this.L$0 = null;
         this.L$1 = null;
         this.label = 2;
         return ProduceKt.awaitClose($this$callbackFlow, var5, var6) == var4 ? var4 : Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         AppGateway.sendSubscribeRequest$1 var3 = new AppGateway.sendSubscribeRequest$1(this.this$0, this.$dataPoint, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull ProducerScope<? super NotifyMessage<?>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((AppGateway.sendSubscribeRequest$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "AppGateway.kt",
         l = {184, 189, 197},
         i = 1,
         s = "L$0",
         n = "subscribeMessage",
         m = "invokeSuspend",
         c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendSubscribeRequest$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
         d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         Object L$0;
         int label;
         final AppGateway this$0;
         final Function2<NotifyMessage<?>, Continuation<? super Unit>, Object> $callback;
         final DataPoint<T> $dataPoint;

         $1(AppGateway $receiver, Function2 $callback, DataPoint $dataPoint, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$callback = $callback;
            this.$dataPoint = $dataPoint;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            SubscribeMessage subscribeMessage;
            Object var12;
            Object var13 = null;
            Object var10000 = null;
            label26: {
               var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Address var7;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     AppGateway.access$getNotificationCallbacks$p(this.this$0).add(this.$callback);
                     AppGateway.access$getLog$p(this.this$0)
                        .d(AppGateway.access$getTag$p(this.this$0), "Sending subscribe request for " + DataPointExtensionsKt.getName(this.$dataPoint));
                     var7 = this.$dataPoint.getAddress();
                     SequenceNumberStore var10004 = AppGateway.access$getSequenceNumberStore$p(this.this$0);
                     Address var10001 = this.$dataPoint.getAddress();
                     Continuation var10002 = this;
                     this.L$0 = var7;
                     this.label = 1;
                     var10000 = var10004.getFreeSequenceNumber(var10001, var10002);
                     if (var10000 == var12) {
                        return var12;
                     }
                     break;
                  case 1:
                     var7 = (Address)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break;
                  case 2:
                     subscribeMessage = (SubscribeMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var13 = $result;
                     break label26;
                  case 3:
                     ResultKt.throwOnFailure($result);
                     return $result;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               byte var18 = KotlinBruecke.UByte_constructor$impl((byte)((Number)var10000).intValue());
               Address var21 = this.this$0.getAddress();
               Object var8 = null;
               Address var9 = var21;
               byte var10 = var18;
               Address var11 = var7;
               subscribeMessage = new SubscribeMessage(var11, (byte)var10, var9, (DefaultConstructorMarker)var8);
               AppGateway.access$getOutgoingrequestTracker$p(this.this$0).opened(subscribeMessage.getDestination());
               RequestMessage var16 = subscribeMessage;
               Collection var19 = AppGateway.access$getResponseCallbacks$p(this.this$0);
               long var10003 = AppGatewayKt.getDEFAULT_TIMEOUT();
               Function1 var10005 = new AppGateway.sendSubscribeRequest$1.$1$$1(this.this$0);
               Continuation var10006 = this;
               this.L$0 = subscribeMessage;
               this.label = 2;
               var13 = SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$45ZY6uE$default(
                  var16, var19, true, var10003, 0, var10005, var10006, 8, null
               );
               if (var13 == var12) {
                  return var12;
               }
            }

            Object var3 = var13;
            AppGateway var4 = this.this$0;
            ResponseMessage response = (ResponseMessage)var3;
            int $i$a$$also$AppGateway$sendSubscribeRequest$1$1$2 = 0;
            AppGateway.access$getOutgoingrequestTracker$p(var4).closed(response.getSource(), response.getStatusCode());
            AppGateway.access$getLog$p(this.this$0)
               .v(AppGateway.access$getTag$p(this.this$0), "Received subscribe response for " + DataPointExtensionsKt.getName(this.$dataPoint));
            AppGateway.access$incrementSubscriptionCount(this.this$0, this.$dataPoint);
            SequenceNumberStore var10008 = AppGateway.access$getSequenceNumberStore$p(this.this$0);
            Address var20 = this.$dataPoint.getAddress();
            int var22 = subscribeMessage.getSequenceNumber$w2LRezQ() & 255;
            Continuation var23 = this;
            this.L$0 = null;
            this.label = 3;
            Object var10009 = var10008.releaseSequenceNumber(var20, var22, var23);
            return var10009 == var12 ? var12 : var10009;
         }

         @NotNull
         @Override
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new AppGateway.sendSubscribeRequest$1.$1(this.this$0, this.$callback, this.$dataPoint, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((AppGateway.sendSubscribeRequest$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
         d2 = {"<anonymous>", "", "T", "it", "Lcom/bosch/ebike/messagebus/message/RequestMessage;", "invoke"}
      )
      static final class $1$$1 extends Lambda<Unit> implements Function1<RequestMessage, Unit> {
         final AppGateway this$0;

         $1$$1(AppGateway $receiver) {
            super(1);
            this.this$0 = $receiver;
         }

         public final Unit invoke(@NotNull RequestMessage it) {
            Intrinsics.checkNotNullParameter(it, "it");
            KotlinBruecke.BuildersKt_launch$default(
               this.this$0.getScope$MessageBus(), null, null, new AppGateway.sendSubscribeRequest$1.$1$$1.$1(this.this$0, it, null), 3, null
            );
            return Unit.INSTANCE;
         }

         @DebugMetadata(
            f = "AppGateway.kt",
            l = 190,
            i = {},
            s = {},
            n = {},
            m = "invokeSuspend",
            c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendSubscribeRequest$1$1$1$1"
         )
         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
            d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
         )
         static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final AppGateway this$0;
            final RequestMessage $it;

            $1(AppGateway $receiver, RequestMessage $it, Continuation $completion) {
               super(2, $completion);
               this.this$0 = $receiver;
               this.$it = $it;
            }

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Broker var10000 = AppGateway.access$getBroker$p(this.this$0);
                     Message var10001 = this.$it;
                     Continuation var10002 = this;
                     this.label = 1;
                     if (var10000.handleMessageFromGateway(var10001, var10002) == var2) {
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
            public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
               return new AppGateway.sendSubscribeRequest$1.$1$$1.$1(this.this$0, this.$it, $completion);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
               return ((AppGateway.sendSubscribeRequest$1.$1$$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n\u00a2\u0006\u0002\b\u0003",
         d2 = {"<anonymous>", "", "T", "invoke"}
      )
      static final class $2 extends Lambda<Unit> implements Function0<Unit> {
         final AppGateway this$0;
         final Function2<NotifyMessage<?>, Continuation<? super Unit>, Object> $callback;

         $2(AppGateway $receiver, Function2 $callback) {
            super(0);
            this.this$0 = $receiver;
            this.$callback = $callback;
         }

         public final Unit invoke() {
            AppGateway.access$getNotificationCallbacks$p(this.this$0).remove(this.$callback);
            return Unit.INSTANCE;
         }
      }

      @DebugMetadata(
         f = "AppGateway.kt",
         l = 174,
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendSubscribeRequest$1$callback$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004H\u008a@",
         d2 = {"<anonymous>", "", "T", "it", "Lcom/bosch/ebike/messagebus/message/NotifyMessage;"}
      )
      static final class callback$1 extends SuspendLambda implements Function2<NotifyMessage<?>, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final ProducerScope<NotifyMessage<?>> $$this$callbackFlow;

         callback$1(ProducerScope $$this$callbackFlow, Continuation $completion) {
            super(2, $completion);
            this.$$this$callbackFlow = $$this$callbackFlow;
         }

         // $VF: Handled exception range with multiple entry points by splitting it
         // $VF: Duplicated exception handlers to handle obfuscated exceptions
         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  NotifyMessage it = (NotifyMessage)this.L$0;

                  ProducerScope var8;
                  Object var10003;
                  try {
                     var8 = this.$$this$callbackFlow;
                     Continuation var10002 = this;
                     this.label = 1;
                     // REKONSTRUIERT aus Bytecode: das Ergebnis von send wird NICHT gecastet
                     // (Original: 59: invokeinterface send; 64: dup; 65: aload 4; 67: if_acmpne 79).
                     var10003 = var8.send(it, var10002);
                  } catch (CancellationException var6) {
                     return Unit.INSTANCE;
                  }

                  if (var10003 == var4) {
                     return var4;
                  }
                  break;
               case 1:
                  try {
                     ResultKt.throwOnFailure($result);
                     break;
                  } catch (CancellationException var7) {
                     return Unit.INSTANCE;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               ;
            } catch (CancellationException var5) {
            }

            return Unit.INSTANCE;
         }

         @NotNull
         @Override
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            AppGateway.sendSubscribeRequest$1.callback$1 var3 = new AppGateway.sendSubscribeRequest$1.callback$1(this.$$this$callbackFlow, $completion);
            var3.L$0 = value;
            return var3;
         }

         @Nullable
         public final Object invoke(@NotNull NotifyMessage<?> p1, @Nullable Continuation<? super Unit> p2) {
            return ((AppGateway.sendSubscribeRequest$1.callback$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = 208,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendSubscribeRequest$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/bosch/ebike/messagebus/message/NotifyMessage;", "it", ""}
   )
   static final class sendSubscribeRequest$2<T>
      extends SuspendLambda
      implements Function3<FlowCollector<? super NotifyMessage<?>>, Throwable, Continuation<? super Unit>, Object> {
      int label;
      final AppGateway this$0;
      final DataPoint<T> $dataPoint;

      sendSubscribeRequest$2(AppGateway $receiver, DataPoint $dataPoint, Continuation $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
         this.$dataPoint = $dataPoint;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               AppGateway.access$getLog$p(this.this$0)
                  .v(AppGateway.access$getTag$p(this.this$0), "A subscription for " + DataPointExtensionsKt.getName(this.$dataPoint) + " has been cancelled.");
               AppGateway.access$decrementSubscriptionCount(this.this$0, this.$dataPoint);
               CoroutineContext var10000 = NonCancellable.INSTANCE;
               Function2 var10001 = new AppGateway.sendSubscribeRequest$2.$1(this.this$0, this.$dataPoint, null);
               Continuation var10002 = this;
               this.label = 1;
               if (BuildersKt.withContext(var10000, var10001, var10002) == var2) {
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

      @Nullable
      public final Object invoke(@NotNull FlowCollector<? super NotifyMessage<?>> p1, @Nullable Throwable p2, @Nullable Continuation<? super Unit> p3) {
         return new AppGateway.sendSubscribeRequest$2(this.this$0, this.$dataPoint, p3).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "AppGateway.kt",
         l = 209,
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendSubscribeRequest$2$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
         d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final AppGateway this$0;
         final DataPoint<T> $dataPoint;

         $1(AppGateway $receiver, DataPoint $dataPoint, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$dataPoint = $dataPoint;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  AppGateway var10000 = this.this$0;
                  DataPoint var10001 = this.$dataPoint;
                  Continuation var10002 = this;
                  this.label = 1;
                  if (AppGateway.access$sendUnsubscribeRequestIfNecessary(var10000, var10001, var10002) == var2) {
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
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new AppGateway.sendSubscribeRequest$2.$1(this.this$0, this.$dataPoint, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((AppGateway.sendSubscribeRequest$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendSubscribeRequest$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@",
      d2 = {"<anonymous>", "", "T", "it", "Lcom/bosch/ebike/messagebus/message/NotifyMessage;"}
   )
   static final class sendSubscribeRequest$4<T> extends SuspendLambda implements Function2<NotifyMessage<T>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final AppGateway this$0;
      final DataPoint<T> $dataPoint;

      sendSubscribeRequest$4(AppGateway $receiver, DataPoint $dataPoint, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$dataPoint = $dataPoint;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               NotifyMessage it = (NotifyMessage)this.L$0;
               AppGateway.access$getLog$p(this.this$0)
                  .v(
                     AppGateway.access$getTag$p(this.this$0),
                     "Value update for "
                        + DataPointExtensionsKt.getName(this.$dataPoint)
                        + ": "
                        + (AppGateway.access$getLog$p(this.this$0).getLogSensitiveInformation() ? it.toString() : "*")
                  );
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         AppGateway.sendSubscribeRequest$4 var3 = new AppGateway.sendSubscribeRequest$4(this.this$0, this.$dataPoint, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull NotifyMessage<T> p1, @Nullable Continuation<? super Unit> p2) {
         return ((AppGateway.sendSubscribeRequest$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = {229, 233, 234},
      i = {0, 0, 1, 1, 1, 2, 2},
      s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1"},
      n = {"this", "dataPoint", "this", "dataPoint", "unsubscribeMessage", "this", "unsubscribeMessage"},
      m = "sendUnsubscribeRequestIfNecessary",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class sendUnsubscribeRequestIfNecessary$1<T> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final AppGateway this$0;
      int label;

      sendUnsubscribeRequestIfNecessary$1(AppGateway this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AppGateway.access$sendUnsubscribeRequestIfNecessary(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "AppGateway.kt",
      l = {147, 153, 157},
      i = {1, 2},
      s = {"L$0", "L$0"},
      n = {"writeMessage", "response"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendWriteRequest$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/messagebus/gateway/Result;", "T", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class sendWriteRequest$2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<T>>, Object> {
      Object L$0;
      int label;
      final AppGateway this$0;
      final DataPoint<T> $dataPoint;
      final T $value;
      final boolean $autoRetry;
      final long $timeout;
      final int $maxAttempts;

      sendWriteRequest$2(
         AppGateway $receiver, DataPoint $dataPoint, Object $value, boolean $autoRetry, long $timeout, int $maxAttempts, Continuation $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$dataPoint = $dataPoint;
         this.$value = (T)$value;
         this.$autoRetry = $autoRetry;
         this.$timeout = $timeout;
         this.$maxAttempts = $maxAttempts;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         ResponseMessage response;
         label37: {
            WriteMessage writeMessage;
            Object var6;
            Object var10000;
            label36: {
               var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Address var7;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     AppGateway.access$getLog$p(this.this$0)
                        .d(
                           AppGateway.access$getTag$p(this.this$0),
                           "Sending write request for "
                              + DataPointExtensionsKt.getName(this.$dataPoint)
                              + " with value: "
                              + (AppGateway.access$getLog$p(this.this$0).getLogSensitiveInformation() ? String.valueOf(this.$value) : "*")
                        );
                     var7 = this.$dataPoint.getAddress();
                     SequenceNumberStore var9 = AppGateway.access$getSequenceNumberStore$p(this.this$0);
                     Address var10001 = this.$dataPoint.getAddress();
                     Continuation var10002 = this;
                     this.L$0 = var7;
                     this.label = 1;
                     var10000 = var9.getFreeSequenceNumber(var10001, var10002);
                     if (var10000 == var6) {
                        return var6;
                     }
                     break;
                  case 1:
                     var7 = (Address)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break;
                  case 2:
                     writeMessage = (WriteMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break label36;
                  case 3:
                     response = (ResponseMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     break label37;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               byte var4 = KotlinBruecke.UByte_constructor$impl((byte)((Number)var10000).intValue());
               Address var5 = this.this$0.getAddress();
               writeMessage = new WriteMessage(this.$value, var7, (byte)var4, var5, null);
               AppGateway.access$getOutgoingrequestTracker$p(this.this$0).opened(writeMessage.getDestination());
               RequestMessage var10 = writeMessage;
               Collection var13 = AppGateway.access$getResponseCallbacks$p(this.this$0);
               boolean var15 = this.$autoRetry;
               long var10003 = this.$timeout;
               int var10004 = this.$maxAttempts;
               Function1 var10005 = new AppGateway.sendWriteRequest$2.response$1(this.this$0);
               Continuation var10006 = this;
               this.L$0 = writeMessage;
               this.label = 2;
               var10000 = SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$45ZY6uE(var10, var13, var15, var10003, var10004, var10005, var10006);
               if (var10000 == var6) {
                  return var6;
               }
            }

            response = (ResponseMessage)var10000;
            AppGateway.access$getOutgoingrequestTracker$p(this.this$0).closed(response.getSource(), response.getStatusCode());
            SequenceNumberStore var11 = AppGateway.access$getSequenceNumberStore$p(this.this$0);
            Address var14 = this.$dataPoint.getAddress();
            int var16 = writeMessage.getSequenceNumber$w2LRezQ() & 255;
            Continuation var17 = this;
            this.L$0 = response;
            this.label = 3;
            if (var11.releaseSequenceNumber(var14, var16, var17) == var6) {
               return var6;
            }
         }

         AppGateway.access$getLog$p(this.this$0)
            .v(
               AppGateway.access$getTag$p(this.this$0),
               "Received write response for " + DataPointExtensionsKt.getName(this.$dataPoint) + ": " + response.getStatusCode()
            );
         Result var12;
         if (response.getStatusCode() == ResponseMessageStatusCode.SUCCESS) {
            var12 = new Result.Success(this.$value);
         } else {
            AppGateway.access$getLog$p(this.this$0)
               .e(
                  AppGateway.access$getTag$p(this.this$0),
                  "Write request for " + DataPointExtensionsKt.getName(this.$dataPoint) + " failed: " + response.getStatusCode()
               );
            var12 = new Result.Failure(response.getStatusCode());
         }

         return var12;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new AppGateway.sendWriteRequest$2(this.this$0, this.$dataPoint, this.$value, this.$autoRetry, this.$timeout, this.$maxAttempts, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Result<T>> p2) {
         return ((AppGateway.sendWriteRequest$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
         d2 = {"<anonymous>", "", "T", "it", "Lcom/bosch/ebike/messagebus/message/RequestMessage;", "invoke"}
      )
      static final class response$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
         final AppGateway this$0;

         response$1(AppGateway $receiver) {
            super(1);
            this.this$0 = $receiver;
         }

         public final void invoke(@NotNull RequestMessage it) {
            Intrinsics.checkNotNullParameter(it, "it");
            KotlinBruecke.BuildersKt_launch$default(
               this.this$0.getScope$MessageBus(), null, null, new AppGateway.sendWriteRequest$2.response$1.$1(this.this$0, it, null), 3, null
            );
         }

         @DebugMetadata(
            f = "AppGateway.kt",
            l = 154,
            i = {},
            s = {},
            n = {},
            m = "invokeSuspend",
            c = "com.bosch.ebike.messagebus.gateway.AppGateway$sendWriteRequest$2$response$1$1"
         )
         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
            d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
         )
         static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final AppGateway this$0;
            final RequestMessage $it;

            $1(AppGateway $receiver, RequestMessage $it, Continuation $completion) {
               super(2, $completion);
               this.this$0 = $receiver;
               this.$it = $it;
            }

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Broker var10000 = AppGateway.access$getBroker$p(this.this$0);
                     Message var10001 = this.$it;
                     Continuation var10002 = this;
                     this.label = 1;
                     if (var10000.handleMessageFromGateway(var10001, var10002) == var2) {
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
            public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
               return new AppGateway.sendWriteRequest$2.response$1.$1(this.this$0, this.$it, $completion);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
               return ((AppGateway.sendWriteRequest$2.response$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }

         // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
         @Override
         public Object invoke(Object p1) {
            this.invoke(((com.bosch.ebike.messagebus.message.RequestMessage)p1));
            return kotlin.Unit.INSTANCE;
         }
      }
   }
}
