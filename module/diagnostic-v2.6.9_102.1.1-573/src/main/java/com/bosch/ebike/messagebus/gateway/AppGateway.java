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
      KeySetView callbackSet = ConcurrentHashMap.newKeySet();
      Intrinsics.checkNotNullExpressionValue(callbackSet, "newKeySet<ResponseCallback>()");
      this.responseCallbacks = callbackSet;
      callbackSet = ConcurrentHashMap.newKeySet();
      Intrinsics.checkNotNullExpressionValue(callbackSet, "newKeySet<NotificationCallback>()");
      this.notificationCallbacks = callbackSet;
      String simpleName = AppGateway.class.getSimpleName();
      Intrinsics.checkNotNullExpressionValue(simpleName, "T::class.java.simpleName");
      this.tag = simpleName;
      ((AppGateway)this).broker.registerGateway((Gateway)this);
   }

   public AppGateway(
      Broker broker,
      CoroutineScope scope,
      Address address,
      SequenceNumberStore sequenceNumberStore,
      Logger log,
      RequestTracker incomingRequestTracker,
      RequestTracker outgoingrequestTracker,
      int mask,
      DefaultConstructorMarker marker
   ) {
      // Kotlin-Standardargumente in den Aufruf gezogen (Java verlangt this/super zuerst)
      this(broker, scope, address, ((mask & 8) != 0 ? new SequenceNumberStore() : sequenceNumberStore), ((mask & 16) != 0 ? new PrintLogger() : log), ((mask & 32) != 0 ? new NoOpRequestTracker() : incomingRequestTracker), ((mask & 64) != 0 ? new NoOpRequestTracker() : outgoingrequestTracker));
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
   public Object handleMessageFromBroker(@NotNull Message message, @NotNull Continuation<? super Unit> $completion) {
      AppGateway.handleMessageFromBroker$1 $continuation;
      label123: {
         if ($completion instanceof AppGateway.handleMessageFromBroker$1) {
            $continuation = (AppGateway.handleMessageFromBroker$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label123;
            }
         }

         $continuation = new AppGateway.handleMessageFromBroker$1(this, $completion);
      }

      label131: {
         Object coroutineSuspended;
         Iterator iterator;
         label132: {
            Object $result = $continuation.result;
            coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0: {
                  ResultKt.throwOnFailure($result);
                  this.log.d(this.tag, "Received message from broker: " + message.toString(this.log.getLogSensitiveInformation()));
                  Message currentMessage = message;
                  if (currentMessage instanceof ReadMessage) {
                     ReadMessage readMessage = (ReadMessage)message;
                     $continuation.label = 1;
                     if (this.handleReadMessage(readMessage, $continuation) == coroutineSuspended) {
                        return coroutineSuspended;
                     }

                     return Unit.INSTANCE;
                  }

                  if (currentMessage instanceof WriteMessage) {
                     Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.bosch.ebike.messagebus.message.WriteMessage<kotlin.Any?>");
                     WriteMessage writeMessage = (WriteMessage)message;
                     $continuation.label = 2;
                     if (this.handleWriteMessage(writeMessage, $continuation) == coroutineSuspended) {
                        return coroutineSuspended;
                     }

                     return Unit.INSTANCE;
                  }

                  if (currentMessage instanceof SubscribeMessage) {
                     SubscribeMessage subscribeMessage = (SubscribeMessage)message;
                     $continuation.label = 3;
                     if (this.handleSubscribeMessage(subscribeMessage, $continuation) == coroutineSuspended) {
                        return coroutineSuspended;
                     }

                     return Unit.INSTANCE;
                  }

                  if (currentMessage instanceof UnSubscribeMessage) {
                     UnSubscribeMessage unSubscribeMessage = (UnSubscribeMessage)message;
                     $continuation.label = 4;
                     if (this.handleUnSubscribeMessage(unSubscribeMessage, $continuation) == coroutineSuspended) {
                        return coroutineSuspended;
                     }

                     return Unit.INSTANCE;
                  }

                  if (currentMessage instanceof RpcCallMessage) {
                     Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.bosch.ebike.messagebus.message.RpcCallMessage<kotlin.Any?>");
                     RpcCallMessage rpcCallMessage = (RpcCallMessage)message;
                     $continuation.label = 5;
                     if (this.handleRpcMessage(rpcCallMessage, $continuation) == coroutineSuspended) {
                        return coroutineSuspended;
                     }

                     return Unit.INSTANCE;
                  }

                  if (currentMessage instanceof ResponseMessage) {
                     Iterable $this$forEach$iv = this.responseCallbacks;
                     iterator = $this$forEach$iv.iterator();
                     break label132;
                  }

                  if (!(currentMessage instanceof NotifyMessage)) {
                     return Unit.INSTANCE;
                  }

                  Iterable $this$forEach$iv = this.notificationCallbacks;
                  iterator = $this$forEach$iv.iterator();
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
                  iterator = (Iterator)$continuation.L$1;
                  message = (Message)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break label132;
               }
               case 7: {
                  iterator = (Iterator)$continuation.L$1;
                  message = (Message)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while (iterator.hasNext()) {
               Object element$iv = iterator.next();
               Function2 it = (Function2)element$iv;
               $continuation.L$0 = message;
               $continuation.L$1 = iterator;
               $continuation.label = 7;
               if (it.invoke(message, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }
            break label131;
         }

         while (iterator.hasNext()) {
            Object element$iv = iterator.next();
            Function2 it = (Function2)element$iv;
            $continuation.L$0 = message;
            $continuation.L$1 = iterator;
            $continuation.label = 6;
            if (it.invoke(message, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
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
      AppGateway instance, DataPoint dataPoint, long timeout, int maxAttempts, Continuation completion, int mask, Object marker
   ) {
      if ((mask & 4) != 0) {
         maxAttempts = 3;
      }

      return instance.sendReadRequest$dWUq8MI$MessageBus(dataPoint, timeout, maxAttempts, completion);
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
      AppGateway instance, DataPoint dataPoint, Object value, long timeout, int maxAttempts, boolean autoRetry, Continuation completion, int mask, Object marker
   ) {
      if ((mask & 8) != 0) {
         maxAttempts = 3;
      }

      return instance.sendWriteRequest$WPi__2c$MessageBus(dataPoint, value, timeout, maxAttempts, autoRetry, completion);
   }

   @NotNull
   public final <T> Flow<T> sendSubscribeRequest$MessageBus(@NotNull DataPoint<T> dataPoint) {
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      Flow $this$map$iv = FlowKt.onCompletion(
         FlowKt.callbackFlow(new AppGateway.sendSubscribeRequest$1(this, dataPoint, null)), new AppGateway.sendSubscribeRequest$2(this, dataPoint, null)
      );
      Flow $this$filter$iv$iv = $this$map$iv;
      Flow $this$unsafeTransform$iv$iv$iv = $this$filter$iv$iv;
      $this$map$iv = new AppGateway$sendSubscribeRequest$$inlined$filterIsInstance$1($this$unsafeTransform$iv$iv$iv);
      $this$filter$iv$iv = $this$map$iv;
      $this$map$iv = FlowKt.onEach(
         new AppGateway$sendSubscribeRequest$$inlined$filter$1<>($this$filter$iv$iv, dataPoint),
         (Function2<? super NotifyMessage<T>, ? super Continuation<? super Unit>, ? extends Object>)(
            new AppGateway.sendSubscribeRequest$4<T>(this, dataPoint, null)
         )
      );
      $this$filter$iv$iv = $this$map$iv;
      return KotlinBruecke.FlowKt_buffer$default(new AppGateway$sendSubscribeRequest$$inlined$map$1($this$filter$iv$iv), Integer.MAX_VALUE, null, 2, null);
   }

   private final <T> Object sendUnsubscribeRequestIfNecessary(DataPoint<T> dataPoint, Continuation<? super Unit> $completion) {
      AppGateway.sendUnsubscribeRequestIfNecessary$1 $continuation;
      label45: {
         if ($completion instanceof AppGateway.sendUnsubscribeRequestIfNecessary$1) {
            $continuation = (AppGateway.sendUnsubscribeRequestIfNecessary$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label45;
            }
         }

         $continuation = new AppGateway.sendUnsubscribeRequestIfNecessary$1(this, $completion);
      }

      UnSubscribeMessage unsubscribeMessage;
      label37: {
         Object coroutineSuspended;
         label36: {
            Object $result = $continuation.result;
            coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Address dataPointAddress;
            Object freeSequenceNumber;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  if (this.getSubscriptionCount(dataPoint) != 0) {
                     return Unit.INSTANCE;
                  }

                  this.log.d(this.tag, "Sending unsubscribe request for " + DataPointExtensionsKt.getName(dataPoint));
                  dataPointAddress = dataPoint.getAddress();
                  SequenceNumberStore sequenceStore = this.sequenceNumberStore;
                  Address addressForSequenceNumber = dataPoint.getAddress();
                  $continuation.L$0 = this;
                  $continuation.L$1 = dataPoint;
                  $continuation.L$2 = dataPointAddress;
                  $continuation.label = 1;
                  freeSequenceNumber = sequenceStore.getFreeSequenceNumber(addressForSequenceNumber, $continuation);
                  if (freeSequenceNumber == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  dataPointAddress = (Address)$continuation.L$2;
                  dataPoint = (DataPoint)$continuation.L$1;

                  ResultKt.throwOnFailure($result);
                  freeSequenceNumber = $result;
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

            byte sequenceNumberUByte = KotlinBruecke.UByte_constructor$impl((byte)((Number)freeSequenceNumber).intValue());
            Address gatewayAddress = this.getAddress();
            Object constructorMarker = null;
            Address sourceAddress = gatewayAddress;
            byte sequenceNumber = sequenceNumberUByte;
            Address destinationAddress = dataPointAddress;
            unsubscribeMessage = new UnSubscribeMessage(destinationAddress, (byte)sequenceNumber, sourceAddress, (DefaultConstructorMarker)constructorMarker);
            this.outgoingrequestTracker.opened(unsubscribeMessage.getDestination());
            Broker gatewayBroker = this.broker;
            Message requestMessage = unsubscribeMessage;
            $continuation.L$0 = this;
            $continuation.L$1 = dataPoint;
            $continuation.L$2 = unsubscribeMessage;
            $continuation.label = 2;
            if (gatewayBroker.handleMessageFromGateway(requestMessage, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         SequenceNumberStore releaseStore = this.sequenceNumberStore;
         Address addressForRelease = dataPoint.getAddress();
         int releasedSequenceNumber = unsubscribeMessage.getSequenceNumber$w2LRezQ() & 255;
         $continuation.L$0 = this;
         $continuation.L$1 = unsubscribeMessage;
         $continuation.L$2 = null;
         $continuation.label = 3;
         if (releaseStore.releaseSequenceNumber(addressForRelease, releasedSequenceNumber, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      this.outgoingrequestTracker.closed(unsubscribeMessage.getDestination(), ResponseMessageStatusCode.SUCCESS);
      return Unit.INSTANCE;
   }

   private final synchronized int getSubscriptionCount(DataPoint<?> dataPoint) {
      Map $this$getOrPut$iv = this.subscriptionCounts;
      Object key$iv = dataPoint.getAddress();
      Object value$iv = $this$getOrPut$iv.get(key$iv);
      Object subscriptionCount;
      if (value$iv == null) {
         Object answer$iv = 0;
         $this$getOrPut$iv.put(key$iv, answer$iv);
         subscriptionCount = answer$iv;
      } else {
         subscriptionCount = value$iv;
      }

      return ((Number)subscriptionCount).intValue();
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
      AppGateway instance, DataPoint dataPoint, Object argument, long timeout, int maxAttempts, boolean autoRetry, Continuation completion, int mask, Object marker
   ) {
      if ((mask & 8) != 0) {
         maxAttempts = 3;
      }

      return instance.sendRpcRequest$WPi__2c$MessageBus(dataPoint, argument, timeout, maxAttempts, autoRetry, completion);
   }

   public final <T> void registerProvider$MessageBus(@NotNull DataPoint<T> dataPoint, @NotNull DataPointProvider<T> provider) {
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      Intrinsics.checkNotNullParameter(provider, "provider");
      this.log.i(this.tag, "Registered provider for " + DataPointExtensionsKt.getName(dataPoint));
      if (this.dataProviders.get(dataPoint.getAddress()) != null) {
         String errorMessage = "Only one provider can be registered for datapoint " + DataPointExtensionsKt.getName(dataPoint) + ".";
         throw new IllegalStateException(errorMessage.toString());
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

   private final Object handleReadMessage(ReadMessage message, Continuation<? super Unit> $completion) {
      AppGateway.handleReadMessage$1 $continuation;
      label36: {
         if ($completion instanceof AppGateway.handleReadMessage$1) {
            $continuation = (AppGateway.handleReadMessage$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label36;
            }
         }

         $continuation = new AppGateway.handleReadMessage$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      DataPointProvider provider;
      Object providerValue;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            this.incomingRequestTracker.opened(message.getDestination());
            provider = this.dataProviders.get(message.getDestination());
            providerValue = (ReadableDataPointProvider)provider;
            if ((ReadableDataPointProvider)provider != null) {
               $continuation.L$0 = this;
               $continuation.L$1 = message;
               $continuation.L$2 = provider;
               $continuation.label = 1;
               providerValue = ((ReadableDataPointProvider)providerValue).getValue($continuation);
               if (providerValue == coroutineSuspended) {
                  return coroutineSuspended;
               }
            } else {
               providerValue = null;
            }
            break;
         case 1:
            provider = (DataPointProvider)$continuation.L$2;
            message = (ReadMessage)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            // REKONSTRUIERT aus Bytecode: der wiederaufgenommene Wert ist der Datenwert des
            // Providers, KEIN ReadableDataPointProvider (Original handleReadMessage:
            // 202: aload 7; 209: goto 214; 214: astore 4 - kein checkcast).
            providerValue = $result;
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Object value = providerValue;
      ResponseMessageStatusCode statusCode = provider == null ? ResponseMessageStatusCode.UNSUPPORTED : ResponseMessageStatusCode.SUCCESS;
      ReadResponseMessage readResponse = message.createResponse(statusCode, value);
      this.incomingRequestTracker.closed(message.getSource(), readResponse.getStatusCode());
      this.log.d(this.tag, "Handled " + message.toString(this.log.getLogSensitiveInformation()) + ", response is: " + readResponse.getStatusCode());
      Broker gatewayBroker = this.broker;
      Message responseMessage = readResponse;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.L$2 = null;
      $continuation.label = 2;
      return gatewayBroker.handleMessageFromGateway(responseMessage, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private final <T> Object handleWriteMessage(WriteMessage<T> message, Continuation<? super Unit> $completion) {
      AppGateway.handleWriteMessage$1 $continuation;
      label88: {
         if ($completion instanceof AppGateway.handleWriteMessage$1) {
            $continuation = (AppGateway.handleWriteMessage$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label88;
            }
         }

         $continuation = new AppGateway.handleWriteMessage$1(this, $completion);
      }

      DataPointProvider provider;
      Object coroutineSuspended;
      ResponseMessageStatusCode writeStatusCode;
      label80: {
         ResponseMessageStatusCode resultStatusCode;
         label79: {
            Object $result = $continuation.result;
            coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object writeResult;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.incomingRequestTracker.opened(message.getDestination());
                  provider = this.dataProviders.get(message.getDestination());
                  if (provider == null ? false : !(provider instanceof WritableDataPointProvider)) {
                     String errorMessage = "Check failed.";
                     throw new IllegalStateException(errorMessage.toString());
                  }

                  if ((WritableDataPointProvider)provider == null) {
                     writeStatusCode = null;
                     break label80;
                  }


                  try {
                     WritableDataPointProvider writableProvider = (WritableDataPointProvider)provider;
                     Object payload = message.getPayload();
                     $continuation.L$0 = this;
                     $continuation.L$1 = message;
                     $continuation.L$2 = provider;
                     $continuation.label = 1;
                     writeResult = writableProvider.onWrite(payload, $continuation);
                  } catch (NullPointerException nullPointerException) {
                     this.log
                        .w(
                           this.tag,
                           "Could not handle "
                              + message.toString(this.log.getLogSensitiveInformation())
                              + " because payload was null but a non-null payload was expected.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                        );
                     resultStatusCode = ResponseMessageStatusCode.MALFORMED;
                     break label79;
                  } catch (ClassCastException classCastException) {
                     this.log
                        .w(
                           this.tag,
                           "Could not handle "
                              + message.toString(this.log.getLogSensitiveInformation())
                              + " because the payload did not match the expected payload type.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                        );
                     resultStatusCode = ResponseMessageStatusCode.MALFORMED;
                     break label79;
                  }

                  if (writeResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  provider = (DataPointProvider)$continuation.L$2;
                  message = (WriteMessage)$continuation.L$1;


                  try {
                     ResultKt.throwOnFailure($result);
                     writeResult = $result;
                     break;
                  } catch (NullPointerException resumedNullPointerException) {
                     this.log
                        .w(
                           this.tag,
                           "Could not handle "
                              + message.toString(this.log.getLogSensitiveInformation())
                              + " because payload was null but a non-null payload was expected.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                        );
                     resultStatusCode = ResponseMessageStatusCode.MALFORMED;
                  } catch (ClassCastException resumedClassCastException) {
                     this.log
                        .w(
                           this.tag,
                           "Could not handle "
                              + message.toString(this.log.getLogSensitiveInformation())
                              + " because the payload did not match the expected payload type.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                        );
                     resultStatusCode = ResponseMessageStatusCode.MALFORMED;
                  }
                  break label79;
               case 2:
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               resultStatusCode = (Boolean)writeResult ? ResponseMessageStatusCode.SUCCESS : ResponseMessageStatusCode.INVALID_VALUE;
            } catch (NullPointerException unwrappedNullPointerException) {
               this.log
                  .w(
                     this.tag,
                     "Could not handle "
                        + message.toString(this.log.getLogSensitiveInformation())
                        + " because payload was null but a non-null payload was expected.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                  );
               resultStatusCode = ResponseMessageStatusCode.MALFORMED;
            } catch (ClassCastException unwrappedClassCastException) {
               this.log
                  .w(
                     this.tag,
                     "Could not handle "
                        + message.toString(this.log.getLogSensitiveInformation())
                        + " because the payload did not match the expected payload type.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                  );
               resultStatusCode = ResponseMessageStatusCode.MALFORMED;
            }
         }

         writeStatusCode = resultStatusCode;
      }

      ResponseMessageStatusCode statusCode = writeStatusCode;
      ResponseMessageStatusCode responseStatusCode = statusCode;
      if (statusCode == null) {
         responseStatusCode = ResponseMessageStatusCode.UNSUPPORTED;
      }

      WriteResponseMessage writeResponse = message.createResponse(responseStatusCode);
      this.incomingRequestTracker.closed(message.getSource(), writeResponse.getStatusCode());
      this.log.d(this.tag, "Handled " + message.toString(this.log.getLogSensitiveInformation()) + ", response is " + writeResponse.getStatusCode());
      if (provider instanceof SubscribableDataPointProvider && statusCode == ResponseMessageStatusCode.SUCCESS) {
         ((SubscribableDataPointProvider)provider).updateValue(message.getPayload());
      }

      Broker gatewayBroker = this.broker;
      Message responseMessage = writeResponse;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.L$2 = null;
      $continuation.label = 2;
      return gatewayBroker.handleMessageFromGateway(responseMessage, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   private final Object handleSubscribeMessage(SubscribeMessage message, Continuation<? super Unit> $completion) {
      AppGateway.handleSubscribeMessage$1 $continuation;
      label54: {
         if ($completion instanceof AppGateway.handleSubscribeMessage$1) {
            $continuation = (AppGateway.handleSubscribeMessage$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label54;
            }
         }

         $continuation = new AppGateway.handleSubscribeMessage$1(this, $completion);
      }

      Object coroutineSuspended;
      Broker gatewayBroker;
      // REKONSTRUIERT aus Bytecode: der Wert des ReadableDataPointProvider wird in einem eigenen
      // Object gehalten (Original handleSubscribeMessage: 325: invokeinterface getValue;
      // 330: dup; 331: aload 11; 333: if_acmpne 364 - kein checkcast; 368: astore 5).
      Object providerValue;
      label58: {
         Object $result = $continuation.result;
         coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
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
               gatewayBroker = this.broker;
               Message responseMessage = subscribeResponse;
               $continuation.L$0 = this;
               $continuation.L$1 = message;
               $continuation.L$2 = provider;
               $continuation.label = 1;
               if (gatewayBroker.handleMessageFromGateway(responseMessage, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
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
               providerValue = $result;
               break label58;
            case 3:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         if (!(provider instanceof ReadableDataPointProvider)) {
            return Unit.INSTANCE;
         }

         ReadableDataPointProvider readableProvider = (ReadableDataPointProvider)provider;
         $continuation.L$0 = this;
         $continuation.L$1 = message;
         $continuation.L$2 = null;
         $continuation.label = 2;
         // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT gecastet
         // (Original: 325: invokeinterface getValue; 330: dup; 331: aload 11; 333: if_acmpne 364).
         providerValue = readableProvider.getValue($continuation);
         if (providerValue == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      if (providerValue != null) {
         Object $this$handleSubscribeMessage_u24lambda_u247 = providerValue;
         Address destinationAddress = message.getDestination();
         NotifyMessage notifyMessage = new NotifyMessage<>($this$handleSubscribeMessage_u24lambda_u247, destinationAddress);
         this.log.v(this.tag, "Sending initial value with " + notifyMessage.toString(this.log.getLogSensitiveInformation()));
         gatewayBroker = this.broker;
         Message notifyRequest = notifyMessage;
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.label = 3;
         if (gatewayBroker.handleMessageFromGateway(notifyRequest, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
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
      Object sendResult = this.broker.handleMessageFromGateway(subscribeResponse, $completion);
      return sendResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendResult : Unit.INSTANCE;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private final <A, R> Object handleRpcMessage(RpcCallMessage<A> message, Continuation<? super Unit> $completion) {
      AppGateway.handleRpcMessage$1 $continuation;
      label65: {
         if ($completion instanceof AppGateway.handleRpcMessage$1) {
            $continuation = (AppGateway.handleRpcMessage$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label65;
            }
         }

         $continuation = new AppGateway.handleRpcMessage$1(this, $completion);
      }

      ResponseMessageStatusCode statusCode;
      Object returnValue;
      Object coroutineSuspended;
      label57: {
         Object $result = $continuation.result;
         coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object invocationResult;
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
                  Object payload = message.getPayload();
                  $continuation.L$0 = this;
                  $continuation.L$1 = message;
                  $continuation.label = 1;
                  invocationResult = provider.onInvoke(payload, $continuation);
               } catch (NullPointerException nullPointerException) {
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
               } catch (ClassCastException classCastException) {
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

               if (invocationResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               message = (RpcCallMessage)$continuation.L$1;


               try {
                  ResultKt.throwOnFailure($result);
                  invocationResult = $result;
                  break;
               } catch (NullPointerException resumedNullPointerException) {
                  this.log
                     .w(
                        this.tag,
                        "Could not handle "
                           + message.toString(this.log.getLogSensitiveInformation())
                           + " because payload was null but a non-null payload was expected.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
                     );
                  statusCode = ResponseMessageStatusCode.MALFORMED;
                  returnValue = null;
               } catch (ClassCastException resumedClassCastException) {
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
            InvocationResult result = (InvocationResult)invocationResult;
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
         } catch (NullPointerException unwrappedNullPointerException) {
            this.log
               .w(
                  this.tag,
                  "Could not handle "
                     + message.toString(this.log.getLogSensitiveInformation())
                     + " because payload was null but a non-null payload was expected.This is most likely the fault of the message sender, which is most likely *not* the bike in this case."
               );
            statusCode = ResponseMessageStatusCode.MALFORMED;
            returnValue = null;
         } catch (ClassCastException unwrappedClassCastException) {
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
      Broker gatewayBroker = this.broker;
      Message responseMessage = rpcResponseMessage;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      return gatewayBroker.handleMessageFromGateway(responseMessage, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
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
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Flow valuePublisher = ((SubscribableDataPointProvider)this.$provider).getValuePublisher();
               FlowCollector collector = new AppGateway.registerProvider$2.$1(this.$dataPoint, this.this$0);
               Continuation continuation = this;
               this.label = 1;
               if (valuePublisher.collect(collector, continuation) == coroutineSuspended) {
                  return coroutineSuspended;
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
            Object sendResult = AppGateway.access$getBroker$p(this.this$0).handleMessageFromGateway(notifyMessage, $completion);
            return sendResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendResult : Unit.INSTANCE;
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
            Object coroutineSuspended;
            Object pendingResult;
            label31: {
               coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Address dataPointAddress;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     AppGateway.access$getLog$p(this.this$0)
                        .d(AppGateway.access$getTag$p(this.this$0), "Sending read request for " + DataPointExtensionsKt.getName(this.$dataPoint));
                     dataPointAddress = this.$dataPoint.getAddress();
                     SequenceNumberStore sequenceStore = AppGateway.access$getSequenceNumberStore$p(this.this$0);
                     Address addressForSequenceNumber = this.$dataPoint.getAddress();
                     Continuation sequenceNumberContinuation = this;
                     this.L$0 = dataPointAddress;
                     this.label = 1;
                     pendingResult = sequenceStore.getFreeSequenceNumber(addressForSequenceNumber, sequenceNumberContinuation);
                     if (pendingResult == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                     break;
                  case 1:
                     dataPointAddress = (Address)this.L$0;
                     ResultKt.throwOnFailure($result);
                     pendingResult = $result;
                     break;
                  case 2:
                     readMessage = (ReadMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     pendingResult = $result;
                     break label31;
                  case 3:
                     response = (ReadResponseMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     break label32;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               byte sequenceNumberUByte = KotlinBruecke.UByte_constructor$impl((byte)((Number)pendingResult).intValue());
               Address gatewayAddress = this.this$0.getAddress();
               Object constructorMarker = null;
               Address sourceAddress = gatewayAddress;
               byte sequenceNumber = sequenceNumberUByte;
               Address destinationAddress = dataPointAddress;
               readMessage = new ReadMessage(destinationAddress, (byte)sequenceNumber, sourceAddress, (DefaultConstructorMarker)constructorMarker);
               AppGateway.access$getOutgoingrequestTracker$p(this.this$0).opened(readMessage.getDestination());
               RequestMessage requestMessage = readMessage;
               Collection responseCallbacks = AppGateway.access$getResponseCallbacks$p(this.this$0);
               long timeout = this.$timeout;
               int maxAttempts = this.$maxAttempts;
               Function1 onRequest = new AppGateway.sendReadRequest$2.response$1(this.this$0);
               Continuation responseContinuation = this;
               this.L$0 = readMessage;
               this.label = 2;
               pendingResult = SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$45ZY6uE(requestMessage, responseCallbacks, true, timeout, maxAttempts, onRequest, responseContinuation);
               if (pendingResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            Intrinsics.checkNotNull(
               pendingResult,
               "null cannot be cast to non-null type com.bosch.ebike.messagebus.message.ReadResponseMessage<T of com.bosch.ebike.messagebus.gateway.AppGateway.sendReadRequest>"
            );
            response = (ReadResponseMessage)pendingResult;
            AppGateway.access$getOutgoingrequestTracker$p(this.this$0).closed(response.getSource(), response.getStatusCode());
            SequenceNumberStore releaseStore = AppGateway.access$getSequenceNumberStore$p(this.this$0);
            Address addressForRelease = this.$dataPoint.getAddress();
            int releasedSequenceNumber = readMessage.getSequenceNumber$w2LRezQ() & 255;
            Continuation releaseContinuation = this;
            this.L$0 = response;
            this.label = 3;
            if (releaseStore.releaseSequenceNumber(addressForRelease, releasedSequenceNumber, releaseContinuation) == coroutineSuspended) {
               return coroutineSuspended;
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
         Result readResult;
         if (response.getStatusCode() == ResponseMessageStatusCode.SUCCESS) {
            readResult = new Result.Success<>(response.getPayload());
         } else {
            AppGateway.access$getLog$p(this.this$0)
               .e(
                  AppGateway.access$getTag$p(this.this$0),
                  "Read request for " + DataPointExtensionsKt.getName(this.$dataPoint) + " failed: " + response.getStatusCode()
               );
            readResult = new Result.Failure(response.getStatusCode());
         }

         return readResult;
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
               Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Broker gatewayBroker = AppGateway.access$getBroker$p(this.this$0);
                     Message requestMessage = this.$it;
                     Continuation continuation = this;
                     this.label = 1;
                     if (gatewayBroker.handleMessageFromGateway(requestMessage, continuation) == coroutineSuspended) {
                        return coroutineSuspended;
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
            Object coroutineSuspended;
            Object pendingResult;
            label36: {
               coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Address dataPointAddress;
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
                     dataPointAddress = this.$dataPoint.getAddress();
                     SequenceNumberStore sequenceStore = AppGateway.access$getSequenceNumberStore$p(this.this$0);
                     Address addressForSequenceNumber = this.$dataPoint.getAddress();
                     Continuation sequenceNumberContinuation = this;
                     this.L$0 = dataPointAddress;
                     this.label = 1;
                     pendingResult = sequenceStore.getFreeSequenceNumber(addressForSequenceNumber, sequenceNumberContinuation);
                     if (pendingResult == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                     break;
                  case 1:
                     dataPointAddress = (Address)this.L$0;
                     ResultKt.throwOnFailure($result);
                     pendingResult = $result;
                     break;
                  case 2:
                     rpcMessage = (RpcCallMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     pendingResult = $result;
                     break label36;
                  case 3:
                     response = (RpcResponseMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     break label37;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               byte sequenceNumberUByte = KotlinBruecke.UByte_constructor$impl((byte)((Number)pendingResult).intValue());
               Address gatewayAddress = this.this$0.getAddress();
               rpcMessage = new RpcCallMessage(gatewayAddress, dataPointAddress, this.$argument, (byte)sequenceNumberUByte, null);
               AppGateway.access$getOutgoingrequestTracker$p(this.this$0).opened(rpcMessage.getDestination());
               RequestMessage requestMessage = rpcMessage;
               Collection responseCallbacks = AppGateway.access$getResponseCallbacks$p(this.this$0);
               boolean autoRetry = this.$autoRetry;
               long timeout = this.$timeout;
               int maxAttempts = this.$maxAttempts;
               Function1 onRequest = new AppGateway.sendRpcRequest$2.response$1(this.this$0);
               Continuation responseContinuation = this;
               this.L$0 = rpcMessage;
               this.label = 2;
               pendingResult = SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$45ZY6uE(requestMessage, responseCallbacks, autoRetry, timeout, maxAttempts, onRequest, responseContinuation);
               if (pendingResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            Intrinsics.checkNotNull(
               pendingResult,
               "null cannot be cast to non-null type com.bosch.ebike.messagebus.message.RpcResponseMessage<R of com.bosch.ebike.messagebus.gateway.AppGateway.sendRpcRequest>"
            );
            response = (RpcResponseMessage)pendingResult;
            AppGateway.access$getOutgoingrequestTracker$p(this.this$0).closed(response.getSource(), response.getStatusCode());
            SequenceNumberStore releaseStore = AppGateway.access$getSequenceNumberStore$p(this.this$0);
            Address addressForRelease = this.$dataPoint.getAddress();
            int releasedSequenceNumber = rpcMessage.getSequenceNumber$w2LRezQ() & 255;
            Continuation releaseContinuation = this;
            this.L$0 = response;
            this.label = 3;
            if (releaseStore.releaseSequenceNumber(addressForRelease, releasedSequenceNumber, releaseContinuation) == coroutineSuspended) {
               return coroutineSuspended;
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
         Result rpcResult;
         if (response.getStatusCode() == ResponseMessageStatusCode.SUCCESS) {
            rpcResult = new Result.Success<>(response.getPayload());
         } else {
            AppGateway.access$getLog$p(this.this$0)
               .e(
                  AppGateway.access$getTag$p(this.this$0),
                  "RPC request for " + DataPointExtensionsKt.getName(this.$dataPoint) + " failed: " + response.getStatusCode()
               );
            rpcResult = new Result.Failure(response.getStatusCode());
         }

         return rpcResult;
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
               Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Broker gatewayBroker = AppGateway.access$getBroker$p(this.this$0);
                     Message requestMessage = this.$it;
                     Continuation continuation = this;
                     this.label = 1;
                     if (gatewayBroker.handleMessageFromGateway(requestMessage, continuation) == coroutineSuspended) {
                        return coroutineSuspended;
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
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         ProducerScope $this$callbackFlow;
         Function2 callback;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$callbackFlow = (ProducerScope)this.L$0;
               callback = new AppGateway.sendSubscribeRequest$1.callback$1($this$callbackFlow, null);
               CoroutineContext nonCancellableContext = NonCancellable.INSTANCE;
               Function2 subscribeBlock = new AppGateway.sendSubscribeRequest$1.$1(this.this$0, callback, this.$dataPoint, null);
               Continuation continuation = this;
               this.L$0 = $this$callbackFlow;
               this.L$1 = callback;
               this.label = 1;
               if (BuildersKt.withContext(nonCancellableContext, subscribeBlock, continuation) == coroutineSuspended) {
                  return coroutineSuspended;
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

         Function0 onClose = new AppGateway.sendSubscribeRequest$1.$2(this.this$0, callback);
         Continuation closeContinuation = this;
         this.L$0 = null;
         this.L$1 = null;
         this.label = 2;
         return ProduceKt.awaitClose($this$callbackFlow, onClose, closeContinuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         AppGateway.sendSubscribeRequest$1 newContinuation = new AppGateway.sendSubscribeRequest$1(this.this$0, this.$dataPoint, $completion);
         newContinuation.L$0 = value;
         return newContinuation;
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
            Object coroutineSuspended;
            Object awaitedResponse = null;
            Object freeSequenceNumber = null;
            label26: {
               coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Address dataPointAddress;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     AppGateway.access$getNotificationCallbacks$p(this.this$0).add(this.$callback);
                     AppGateway.access$getLog$p(this.this$0)
                        .d(AppGateway.access$getTag$p(this.this$0), "Sending subscribe request for " + DataPointExtensionsKt.getName(this.$dataPoint));
                     dataPointAddress = this.$dataPoint.getAddress();
                     SequenceNumberStore sequenceStore = AppGateway.access$getSequenceNumberStore$p(this.this$0);
                     Address addressForSequenceNumber = this.$dataPoint.getAddress();
                     Continuation sequenceNumberContinuation = this;
                     this.L$0 = dataPointAddress;
                     this.label = 1;
                     freeSequenceNumber = sequenceStore.getFreeSequenceNumber(addressForSequenceNumber, sequenceNumberContinuation);
                     if (freeSequenceNumber == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                     break;
                  case 1:
                     dataPointAddress = (Address)this.L$0;
                     ResultKt.throwOnFailure($result);
                     freeSequenceNumber = $result;
                     break;
                  case 2:
                     subscribeMessage = (SubscribeMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     awaitedResponse = $result;
                     break label26;
                  case 3:
                     ResultKt.throwOnFailure($result);
                     return $result;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               byte sequenceNumberUByte = KotlinBruecke.UByte_constructor$impl((byte)((Number)freeSequenceNumber).intValue());
               Address gatewayAddress = this.this$0.getAddress();
               Object constructorMarker = null;
               Address sourceAddress = gatewayAddress;
               byte sequenceNumber = sequenceNumberUByte;
               Address destinationAddress = dataPointAddress;
               subscribeMessage = new SubscribeMessage(destinationAddress, (byte)sequenceNumber, sourceAddress, (DefaultConstructorMarker)constructorMarker);
               AppGateway.access$getOutgoingrequestTracker$p(this.this$0).opened(subscribeMessage.getDestination());
               RequestMessage requestMessage = subscribeMessage;
               Collection responseCallbacks = AppGateway.access$getResponseCallbacks$p(this.this$0);
               long timeout = AppGatewayKt.getDEFAULT_TIMEOUT();
               Function1 onRequest = new AppGateway.sendSubscribeRequest$1.$1$$1(this.this$0);
               Continuation responseContinuation = this;
               this.L$0 = subscribeMessage;
               this.label = 2;
               awaitedResponse = SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$45ZY6uE$default(
                  requestMessage, responseCallbacks, true, timeout, 0, onRequest, responseContinuation, 8, null
               );
               if (awaitedResponse == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            Object responseValue = awaitedResponse;
            AppGateway gateway = this.this$0;
            ResponseMessage response = (ResponseMessage)responseValue;
            AppGateway.access$getOutgoingrequestTracker$p(gateway).closed(response.getSource(), response.getStatusCode());
            AppGateway.access$getLog$p(this.this$0)
               .v(AppGateway.access$getTag$p(this.this$0), "Received subscribe response for " + DataPointExtensionsKt.getName(this.$dataPoint));
            AppGateway.access$incrementSubscriptionCount(this.this$0, this.$dataPoint);
            SequenceNumberStore releaseStore = AppGateway.access$getSequenceNumberStore$p(this.this$0);
            Address addressForRelease = this.$dataPoint.getAddress();
            int releasedSequenceNumber = subscribeMessage.getSequenceNumber$w2LRezQ() & 255;
            Continuation releaseContinuation = this;
            this.L$0 = null;
            this.label = 3;
            Object releaseResult = releaseStore.releaseSequenceNumber(addressForRelease, releasedSequenceNumber, releaseContinuation);
            return releaseResult == coroutineSuspended ? coroutineSuspended : releaseResult;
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
               Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Broker gatewayBroker = AppGateway.access$getBroker$p(this.this$0);
                     Message requestMessage = this.$it;
                     Continuation continuation = this;
                     this.label = 1;
                     if (gatewayBroker.handleMessageFromGateway(requestMessage, continuation) == coroutineSuspended) {
                        return coroutineSuspended;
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
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  NotifyMessage it = (NotifyMessage)this.L$0;

                  ProducerScope producerScope;
                  Object sendResult;
                  try {
                     producerScope = this.$$this$callbackFlow;
                     Continuation continuation = this;
                     this.label = 1;
                     // REKONSTRUIERT aus Bytecode: das Ergebnis von send wird NICHT gecastet
                     // (Original: 59: invokeinterface send; 64: dup; 65: aload 4; 67: if_acmpne 79).
                     sendResult = producerScope.send(it, continuation);
                  } catch (CancellationException cancellationException) {
                     return Unit.INSTANCE;
                  }

                  if (sendResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  try {
                     ResultKt.throwOnFailure($result);
                     break;
                  } catch (CancellationException resumedCancellationException) {
                     return Unit.INSTANCE;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               ;
            } catch (CancellationException unwrappedCancellationException) {
            }

            return Unit.INSTANCE;
         }

         @NotNull
         @Override
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            AppGateway.sendSubscribeRequest$1.callback$1 newContinuation = new AppGateway.sendSubscribeRequest$1.callback$1(this.$$this$callbackFlow, $completion);
            newContinuation.L$0 = value;
            return newContinuation;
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
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               AppGateway.access$getLog$p(this.this$0)
                  .v(AppGateway.access$getTag$p(this.this$0), "A subscription for " + DataPointExtensionsKt.getName(this.$dataPoint) + " has been cancelled.");
               AppGateway.access$decrementSubscriptionCount(this.this$0, this.$dataPoint);
               CoroutineContext nonCancellableContext = NonCancellable.INSTANCE;
               Function2 unsubscribeBlock = new AppGateway.sendSubscribeRequest$2.$1(this.this$0, this.$dataPoint, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(nonCancellableContext, unsubscribeBlock, continuation) == coroutineSuspended) {
                  return coroutineSuspended;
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
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  AppGateway gateway = this.this$0;
                  DataPoint dataPoint = this.$dataPoint;
                  Continuation continuation = this;
                  this.label = 1;
                  if (AppGateway.access$sendUnsubscribeRequestIfNecessary(gateway, dataPoint, continuation) == coroutineSuspended) {
                     return coroutineSuspended;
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
         AppGateway.sendSubscribeRequest$4 newContinuation = new AppGateway.sendSubscribeRequest$4(this.this$0, this.$dataPoint, $completion);
         newContinuation.L$0 = value;
         return newContinuation;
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
            Object coroutineSuspended;
            Object pendingResult;
            label36: {
               coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Address dataPointAddress;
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
                     dataPointAddress = this.$dataPoint.getAddress();
                     SequenceNumberStore sequenceStore = AppGateway.access$getSequenceNumberStore$p(this.this$0);
                     Address addressForSequenceNumber = this.$dataPoint.getAddress();
                     Continuation sequenceNumberContinuation = this;
                     this.L$0 = dataPointAddress;
                     this.label = 1;
                     pendingResult = sequenceStore.getFreeSequenceNumber(addressForSequenceNumber, sequenceNumberContinuation);
                     if (pendingResult == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                     break;
                  case 1:
                     dataPointAddress = (Address)this.L$0;
                     ResultKt.throwOnFailure($result);
                     pendingResult = $result;
                     break;
                  case 2:
                     writeMessage = (WriteMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     pendingResult = $result;
                     break label36;
                  case 3:
                     response = (ResponseMessage)this.L$0;
                     ResultKt.throwOnFailure($result);
                     break label37;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               byte sequenceNumberUByte = KotlinBruecke.UByte_constructor$impl((byte)((Number)pendingResult).intValue());
               Address gatewayAddress = this.this$0.getAddress();
               writeMessage = new WriteMessage(this.$value, dataPointAddress, (byte)sequenceNumberUByte, gatewayAddress, null);
               AppGateway.access$getOutgoingrequestTracker$p(this.this$0).opened(writeMessage.getDestination());
               RequestMessage requestMessage = writeMessage;
               Collection responseCallbacks = AppGateway.access$getResponseCallbacks$p(this.this$0);
               boolean autoRetry = this.$autoRetry;
               long timeout = this.$timeout;
               int maxAttempts = this.$maxAttempts;
               Function1 onRequest = new AppGateway.sendWriteRequest$2.response$1(this.this$0);
               Continuation responseContinuation = this;
               this.L$0 = writeMessage;
               this.label = 2;
               pendingResult = SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$45ZY6uE(requestMessage, responseCallbacks, autoRetry, timeout, maxAttempts, onRequest, responseContinuation);
               if (pendingResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            response = (ResponseMessage)pendingResult;
            AppGateway.access$getOutgoingrequestTracker$p(this.this$0).closed(response.getSource(), response.getStatusCode());
            SequenceNumberStore releaseStore = AppGateway.access$getSequenceNumberStore$p(this.this$0);
            Address addressForRelease = this.$dataPoint.getAddress();
            int releasedSequenceNumber = writeMessage.getSequenceNumber$w2LRezQ() & 255;
            Continuation releaseContinuation = this;
            this.L$0 = response;
            this.label = 3;
            if (releaseStore.releaseSequenceNumber(addressForRelease, releasedSequenceNumber, releaseContinuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         AppGateway.access$getLog$p(this.this$0)
            .v(
               AppGateway.access$getTag$p(this.this$0),
               "Received write response for " + DataPointExtensionsKt.getName(this.$dataPoint) + ": " + response.getStatusCode()
            );
         Result writeResult;
         if (response.getStatusCode() == ResponseMessageStatusCode.SUCCESS) {
            writeResult = new Result.Success(this.$value);
         } else {
            AppGateway.access$getLog$p(this.this$0)
               .e(
                  AppGateway.access$getTag$p(this.this$0),
                  "Write request for " + DataPointExtensionsKt.getName(this.$dataPoint) + " failed: " + response.getStatusCode()
               );
            writeResult = new Result.Failure(response.getStatusCode());
         }

         return writeResult;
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
               Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Broker gatewayBroker = AppGateway.access$getBroker$p(this.this$0);
                     Message requestMessage = this.$it;
                     Continuation continuation = this;
                     this.label = 1;
                     if (gatewayBroker.handleMessageFromGateway(requestMessage, continuation) == coroutineSuspended) {
                        return coroutineSuspended;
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
