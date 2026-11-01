package com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl;

import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.communication.bike3.Bes3CommunicationSetting;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.UsbGateway;
import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.gateway.SequenceNumberStore;
import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.message.SubscribeMessage;
import com.bosch.ebike.messagebus.message.SubscribeResponseMessage;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.Channel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 >2\u00020\u0001:\u0003>?@B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0011\u0010(\u001a\u00020)H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010*J\u0019\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000bH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010-J\u0019\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00101J\u0019\u00102\u001a\u00020)2\u0006\u0010,\u001a\u00020\u000bH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010-J\u0019\u00103\u001a\u00020)2\u0006\u00100\u001a\u000204H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00105J\u0019\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020/H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00101J\u0019\u00108\u001a\u00020)2\u0006\u0010,\u001a\u00020\u000bH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010-J\u0011\u00109\u001a\u00020)H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010*J\u0019\u0010:\u001a\u00020)2\u0006\u0010;\u001a\u00020<H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010=R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020#X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006A",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier;",
         "",
         "()V",
         "brcConnectSequence",
         "",
         "getBrcConnectSequence",
         "()I",
         "setBrcConnectSequence",
         "(I)V",
         "requestQueue",
         "Lkotlinx/coroutines/channels/Channel;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$SubscriptionRequest;",
         "getRequestQueue",
         "()Lkotlinx/coroutines/channels/Channel;",
         "requestsInFlight",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$OpenSubscriptionRequest;",
         "getRequestsInFlight",
         "()Ljava/util/Set;",
         "sequenceNumberStore",
         "Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore;",
         "getSequenceNumberStore",
         "()Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore;",
         "setSequenceNumberStore",
         "(Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore;)V",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "setSettings",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "shouldRetry",
         "",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "usbGateway",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;",
         "getUsbGateway",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;",
         "setUsbGateway",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;)V",
         "checkTimeouts",
         "",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getRetryRequest",
         "request",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$SubscriptionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getRetrySubscriptionMessage",
         "Lcom/bosch/ebike/messagebus/message/SubscribeMessage;",
         "msg",
         "(Lcom/bosch/ebike/messagebus/message/SubscribeMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "handleRequest",
         "handleSubscribeResponse",
         "Lcom/bosch/ebike/messagebus/message/SubscribeResponseMessage;",
         "(Lcom/bosch/ebike/messagebus/message/SubscribeResponseMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "processSubscriptionMessage",
         "message",
         "releaseSequenceNumber",
         "subscriptionLoop",
         "timeoutCheckLoop",
         "coroutineScope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "OpenSubscriptionRequest",
         "SubscriptionRequest",
         "eds-communication-bike3"
   }
)
public final class SubscriptionRetrier {
   @NotNull
   public static final SubscriptionRetrier.Companion Companion = new SubscriptionRetrier.Companion(null);
   @Inject
   public SequenceNumberStore sequenceNumberStore;
   @Inject
   public Settings settings;
   public UsbGateway usbGateway;
   private int brcConnectSequence;
   @NotNull
   private final Channel<SubscriptionRetrier.SubscriptionRequest> requestQueue = KotlinBruecke.ChannelKt_Channel$default(512, null, null, 6, null);
   @NotNull
   private final Set<SubscriptionRetrier.OpenSubscriptionRequest> requestsInFlight;
   @NotNull
   private final Set<ResponseMessageStatusCode> shouldRetry;
   private static final Logger LOGGER = LoggerFactory.getLogger(SubscriptionRetrier.class);

   public SubscriptionRetrier() {
      Set requestsInFlightSet = Collections.synchronizedSet(new LinkedHashSet());
      Intrinsics.checkNotNullExpressionValue(requestsInFlightSet, "synchronizedSet(mutableSetOf())");
      this.requestsInFlight = requestsInFlightSet;
      ResponseMessageStatusCode[] retryStatusCodes = new ResponseMessageStatusCode[]{
         ResponseMessageStatusCode.OVERLOADED, ResponseMessageStatusCode.TIMEOUT, ResponseMessageStatusCode.NOT_READY
      };
      this.shouldRetry = SetsKt.setOf(retryStatusCodes);
   }

   @NotNull
   public final SequenceNumberStore getSequenceNumberStore() {
      if (this.sequenceNumberStore != null) {
         return this.sequenceNumberStore;
      }

      Intrinsics.throwUninitializedPropertyAccessException("sequenceNumberStore");
      return null;
   }

   public final void setSequenceNumberStore(@NotNull SequenceNumberStore $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.sequenceNumberStore = $set$$$;
   }

   @NotNull
   public final Settings getSettings() {
      if (this.settings != null) {
         return this.settings;
      }

      Intrinsics.throwUninitializedPropertyAccessException("settings");
      return null;
   }

   public final void setSettings(@NotNull Settings $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.settings = $set$$$;
   }

   @NotNull
   public final UsbGateway getUsbGateway() {
      if (this.usbGateway != null) {
         return this.usbGateway;
      }

      Intrinsics.throwUninitializedPropertyAccessException("usbGateway");
      return null;
   }

   public final void setUsbGateway(@NotNull UsbGateway $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.usbGateway = $set$$$;
   }

   public final int getBrcConnectSequence() {
      return this.brcConnectSequence;
   }

   public final void setBrcConnectSequence(int $set$$$) {
      this.brcConnectSequence = $set$$$;
   }

   @NotNull
   public final Channel<SubscriptionRetrier.SubscriptionRequest> getRequestQueue() {
      return this.requestQueue;
   }

   @NotNull
   public final Set<SubscriptionRetrier.OpenSubscriptionRequest> getRequestsInFlight() {
      return this.requestsInFlight;
   }

   // REKONSTRUIERT aus Bytecode (Vineflower: "Couldn't be decompiled"). Kotlin-Quelle sinngemäß:
   //   requestQueue.consumeEach { req ->
   //      LOGGER.debug("processing next subscription request: {}", req)
   //      try { handleRequest(req); LOGGER.trace("finished handling subscribe request") }
   //      catch (e: Throwable) { LOGGER.error("error handling request", e) }
   //   }
   // Zustände: 0 = Start, 1 = nach ChannelIterator.hasNext, 2 = nach handleRequest.
   // Wie im Bytecode laufen die Rücksprünge bei Suspendierung (return COROUTINE_SUSPENDED) NICHT durch
   // cancelConsumed (Flag $suspended); Ausnahmen aus dem Schleifenkörper setzen cause und laufen durch cancelConsumed.
   @Nullable
   public final Object subscriptionLoop(@NotNull Continuation<? super Unit> completion) {
      SubscriptionRetrier.subscriptionLoop$1 $continuation;
      label: {
         if (completion instanceof SubscriptionRetrier.subscriptionLoop$1) {
            $continuation = (SubscriptionRetrier.subscriptionLoop$1)completion;
            if (($continuation.label & Integer.MIN_VALUE) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label;
            }
         }

         $continuation = new SubscriptionRetrier.subscriptionLoop$1(this, completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      SubscriptionRetrier self = this;
      kotlinx.coroutines.channels.ReceiveChannel $this$consume$iv$iv;
      kotlinx.coroutines.channels.ChannelIterator channelIterator = null;
      int entry = $continuation.label;
      switch (entry) {
         case 0:
            ResultKt.throwOnFailure($result);
            $this$consume$iv$iv = (kotlinx.coroutines.channels.ReceiveChannel)this.requestQueue;
            break;
         case 1:
         case 2:
            channelIterator = (kotlinx.coroutines.channels.ChannelIterator)$continuation.L$2;
            $this$consume$iv$iv = (kotlinx.coroutines.channels.ReceiveChannel)$continuation.L$1;
            self = (SubscriptionRetrier)$continuation.L$0;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Throwable cause$iv$iv = null;
      boolean $suspended = false;
      try {
         if (entry == 0) {
            channelIterator = $this$consume$iv$iv.iterator();
         }

         while (true) {
            Object hasNext;
            if (entry == 2) {
               entry = -1;
               try {
                  ResultKt.throwOnFailure($result);
                  LOGGER.trace("finished handling subscribe request");
               } catch (Throwable e) {
                  LOGGER.error("error handling request", e);
               }
               continue;
            }

            if (entry == 1) {
               entry = -1;
               ResultKt.throwOnFailure($result);
               hasNext = $result;
            } else {
               $continuation.L$0 = self;
               $continuation.L$1 = $this$consume$iv$iv;
               $continuation.L$2 = channelIterator;
               $continuation.label = 1;
               hasNext = channelIterator.hasNext($continuation);
               if (hasNext == coroutineSuspended) {
                  $suspended = true;
                  return coroutineSuspended;
               }
            }

            if (!(Boolean)hasNext) {
               break;
            }

            Object e$iv = channelIterator.next();
            SubscriptionRetrier.SubscriptionRequest request = (SubscriptionRetrier.SubscriptionRequest)e$iv;
            LOGGER.debug("processing next subscription request: {}", request);

            try {
               $continuation.L$0 = self;
               $continuation.L$1 = $this$consume$iv$iv;
               $continuation.L$2 = channelIterator;
               $continuation.label = 2;
               if (self.handleRequest(request, $continuation) == coroutineSuspended) {
                  $suspended = true;
                  return coroutineSuspended;
               }

               LOGGER.trace("finished handling subscribe request");
            } catch (Throwable e) {
               LOGGER.error("error handling request", e);
            }
         }
      } catch (Throwable e$iv$iv) {
         cause$iv$iv = e$iv$iv;
         throw e$iv$iv;
      } finally {
         if (!$suspended) {
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
         }
      }

      return Unit.INSTANCE;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   public final Object timeoutCheckLoop(@NotNull CoroutineScope coroutineScope, @NotNull Continuation<? super Unit> completion) {
      SubscriptionRetrier.timeoutCheckLoop$1 $continuation;
      label44: {
         if (completion instanceof SubscriptionRetrier.timeoutCheckLoop$1) {
            $continuation = (SubscriptionRetrier.timeoutCheckLoop$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label44;
            }
         }

         $continuation = new SubscriptionRetrier.timeoutCheckLoop$1(this, completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            break;
         case 1:
            coroutineScope = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            long initialCheckInterval = this.getSettings().get(Bes3CommunicationSetting.SubscriptionTimeoutCheckInterval).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = coroutineScope;
            $continuation.label = 2;
            if (DelayKt.delay(initialCheckInterval, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 2:
            coroutineScope = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (CoroutineScopeKt.isActive(coroutineScope)) {
         $continuation.L$0 = this;
         $continuation.L$1 = coroutineScope;
         $continuation.label = 1;
         if (this.checkTimeouts($continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }

         long checkInterval = this.getSettings().get(Bes3CommunicationSetting.SubscriptionTimeoutCheckInterval).longValue();
         $continuation.L$0 = this;
         $continuation.L$1 = coroutineScope;
         $continuation.label = 2;
         if (DelayKt.delay(checkInterval, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      return Unit.INSTANCE;
   }

   @Nullable
   public final Object handleRequest(@NotNull SubscriptionRetrier.SubscriptionRequest request, @NotNull Continuation<? super Unit> $completion) {
      long maxRetries = this.getSettings().get(Bes3CommunicationSetting.MaxRetryCountPerRequest).longValue();
      if (request.getBrcConnectSequence() < this.brcConnectSequence) {
         LOGGER.info("Retiring subscription to {}", request.getMessage().getDestination());
         Object retireReleaseResult = this.releaseSequenceNumber(request, $completion);
         return retireReleaseResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? retireReleaseResult : Unit.INSTANCE;
      } else if (request.getRetries() >= maxRetries) {
         LOGGER.error("Retries exceeded for subscription to {}", request.getMessage().getDestination());
         Object exceededRetriesReleaseResult = this.releaseSequenceNumber(request, $completion);
         return exceededRetriesReleaseResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? exceededRetriesReleaseResult : Unit.INSTANCE;
      } else {
         this.requestsInFlight.add(new SubscriptionRetrier.OpenSubscriptionRequest(request, System.currentTimeMillis()));
         this.getUsbGateway().sendMessageToUsb(request.getMessage());
         Object delayResult = DelayKt.delay(this.getSettings().get(Bes3CommunicationSetting.BikeDelayBetweenBulkRequests).longValue(), $completion);
         return delayResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? delayResult : Unit.INSTANCE;
      }
   }

   private final Object releaseSequenceNumber(SubscriptionRetrier.SubscriptionRequest request, Continuation<? super Unit> $completion) {
      return this.getSequenceNumberStore()
         .releaseSequenceNumber(request.getMessage().getDestination(), request.getMessage().getSequenceNumber$w2LRezQ() & 255, $completion);
   }

   // $VF: Extended synchronized range to monitorexit
   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   public final Object handleSubscribeResponse(@NotNull SubscribeResponseMessage msg, @NotNull Continuation<? super Unit> completion) {
      SubscriptionRetrier.handleSubscribeResponse$1 $continuation;
      label117: {
         if (completion instanceof SubscriptionRetrier.handleSubscribeResponse$1) {
            $continuation = (SubscriptionRetrier.handleSubscribeResponse$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label117;
            }
         }

         $continuation = new SubscriptionRetrier.handleSubscribeResponse$1(this, completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            List matchedRequests;
            synchronized (this.requestsInFlight) {
               Iterable $this$filter$iv = this.requestsInFlight;
               Iterable requestsInFlightIterable = $this$filter$iv;
               var destination$iv$iv = new ArrayList();

               for (Object element$iv$iv : requestsInFlightIterable) {
                  SubscriptionRetrier.OpenSubscriptionRequest it = (SubscriptionRetrier.OpenSubscriptionRequest)element$iv$iv;
                  SubscribeMessage requestMsg = it.getRequest().getMessage();
                  if (requestMsg.getSequenceNumber$w2LRezQ() == msg.getSequenceNumber$w2LRezQ()
                     && Intrinsics.areEqual(requestMsg.getDestination(), msg.getSource())) {
                     destination$iv$iv.add(element$iv$iv);
                  }
               }

               List filteredRequests = (List)destination$iv$iv;
               matchedRequests = filteredRequests;
            }

            List $this$also$iv = matchedRequests;
            List itAlso = $this$also$iv;
            if (itAlso.isEmpty()) {
               LOGGER.error("No matches found for response {}", msg);
            } else {
               LOGGER.debug("Found {} entry/s for {}", Boxing.boxInt(itAlso.size()), msg);
            }

            Iterable $this$forEach$iv = $this$also$iv;
            $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3 = $this$forEach$iv.iterator();
            break;
         case 1: {
            SubscriptionRetrier.OpenSubscriptionRequest it = (SubscriptionRetrier.OpenSubscriptionRequest)$continuation.L$3;
            $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3 = (Iterator)$continuation.L$2;
            msg = (SubscribeResponseMessage)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            this.requestsInFlight.remove(it);
            if (this.shouldRetry.contains(msg.getStatusCode())) {
               LOGGER.error("response was negative, retrying: {}", msg.getStatusCode());
               Channel resumedQueue = this.requestQueue;
               SubscriptionRetrier.SubscriptionRequest resumedRequest = it.getRequest();
               $continuation.L$0 = this;
               $continuation.L$1 = msg;
               $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
               $continuation.L$3 = resumedQueue;
               $continuation.label = 2;
               Object resumedRetryRequest = this.getRetryRequest(resumedRequest, $continuation);
               if (resumedRetryRequest == coroutineSuspended) {
                  return coroutineSuspended;
               }

               $continuation.L$0 = this;
               $continuation.L$1 = msg;
               $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
               $continuation.L$3 = null;
               $continuation.label = 3;
               if (resumedQueue.send(resumedRetryRequest, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            } else if (msg.getStatusCode() != ResponseMessageStatusCode.SUCCESS) {
               LOGGER.error("response was negative: {}", msg.getStatusCode());
            }
            break;
         }
         case 2: {
            Channel destination$iv$iv = (Channel)$continuation.L$3;
            $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3 = (Iterator)$continuation.L$2;
            msg = (SubscribeResponseMessage)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.L$1 = msg;
            $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
            $continuation.L$3 = null;
            $continuation.label = 3;
            if (destination$iv$iv.send($result, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         }
         case 3: {
            $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3 = (Iterator)$continuation.L$2;
            msg = (SubscribeResponseMessage)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while ($i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3.hasNext()) {
         Object element$iv = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3.next();
         SubscriptionRetrier.OpenSubscriptionRequest it = (SubscriptionRetrier.OpenSubscriptionRequest)element$iv;
         LOGGER.debug("got response for {}", it.getRequest().getMessage().getDestination());
         SubscriptionRetrier.SubscriptionRequest subscriptionRequest = it.getRequest();
         $continuation.L$0 = this;
         $continuation.L$1 = msg;
         $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
         $continuation.L$3 = it;
         $continuation.label = 1;
         if (this.releaseSequenceNumber(subscriptionRequest, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }

         this.requestsInFlight.remove(it);
         if (this.shouldRetry.contains(msg.getStatusCode())) {
            LOGGER.error("response was negative, retrying: {}", msg.getStatusCode());
            Channel retryQueue = this.requestQueue;
            subscriptionRequest = it.getRequest();
            $continuation.L$0 = this;
            $continuation.L$1 = msg;
            $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
            $continuation.L$3 = retryQueue;
            $continuation.label = 2;
            Object retryRequest = this.getRetryRequest(subscriptionRequest, $continuation);
            if (retryRequest == coroutineSuspended) {
               return coroutineSuspended;
            }

            $continuation.L$0 = this;
            $continuation.L$1 = msg;
            $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
            $continuation.L$3 = null;
            $continuation.label = 3;
            if (retryQueue.send(retryRequest, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         } else if (msg.getStatusCode() != ResponseMessageStatusCode.SUCCESS) {
            LOGGER.error("response was negative: {}", msg.getStatusCode());
         }
      }

      LOGGER.trace("finished handling subscribe response");
      return Unit.INSTANCE;
   }

   // $VF: Extended synchronized range to monitorexit
   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   public final Object checkTimeouts(@NotNull Continuation<? super Unit> completion) {
      SubscriptionRetrier.checkTimeouts$1 $continuation;
      label85: {
         if (completion instanceof SubscriptionRetrier.checkTimeouts$1) {
            $continuation = (SubscriptionRetrier.checkTimeouts$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label85;
            }
         }

         $continuation = new SubscriptionRetrier.checkTimeouts$1(this, completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            long timeout = this.getSettings().get(Bes3CommunicationSetting.SubscribeTimeout).longValue();
            long now = System.currentTimeMillis();
            long timestampToTimeoutBefore = now - timeout;
            List timedOutRequests;
            synchronized (this.requestsInFlight) {
               Iterable $this$filter$iv = this.requestsInFlight;
               Iterable requestsInFlightIterable = $this$filter$iv;
               var destination$iv$iv = new ArrayList();

               for (Object element$iv$iv : requestsInFlightIterable) {
                  SubscriptionRetrier.OpenSubscriptionRequest it = (SubscriptionRetrier.OpenSubscriptionRequest)element$iv$iv;
                  if (timestampToTimeoutBefore > it.getSendTimestamp()) {
                     destination$iv$iv.add(element$iv$iv);
                  }
               }

               List timedOutRequestList = (List)destination$iv$iv;
               timedOutRequests = timedOutRequestList;
            }

            Iterable $this$forEach$iv = timedOutRequests;
            $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2 = $this$forEach$iv.iterator();
            break;
         case 1: {
            SubscriptionRetrier.OpenSubscriptionRequest it = (SubscriptionRetrier.OpenSubscriptionRequest)$continuation.L$2;
            $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            this.requestsInFlight.remove(it);
            SubscriptionRetrier.SubscriptionRequest requestToRetry = it.getRequest();
            $continuation.L$0 = this;
            $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
            $continuation.L$2 = null;
            $continuation.label = 2;
            Object retryRequestRaw = this.getRetryRequest(requestToRetry, $continuation);
            if (retryRequestRaw == coroutineSuspended) {
               return coroutineSuspended;
            }

            SubscriptionRetrier.SubscriptionRequest retryRequestValue = (SubscriptionRetrier.SubscriptionRequest)retryRequestRaw;
            Channel retryQueue = this.requestQueue;
            $continuation.L$0 = this;
            $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
            $continuation.L$2 = retryRequestValue;
            $continuation.label = 3;
            if (retryQueue.send(retryRequestValue, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }

            LOGGER.debug("retry sent to queue: {}", retryRequestValue);
            break;
         }
         case 2: {
            $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            SubscriptionRetrier.SubscriptionRequest resumedRetryRequest = (SubscriptionRetrier.SubscriptionRequest)$result;
            Channel resumedQueue = this.requestQueue;
            $continuation.L$0 = this;
            $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
            $continuation.L$2 = resumedRetryRequest;
            $continuation.label = 3;
            if (resumedQueue.send(resumedRetryRequest, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }

            LOGGER.debug("retry sent to queue: {}", resumedRetryRequest);
            break;
         }
         case 3: {
            SubscriptionRetrier.SubscriptionRequest retryRequest = (SubscriptionRetrier.SubscriptionRequest)$continuation.L$2;
            $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            LOGGER.debug("retry sent to queue: {}", retryRequest);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while ($i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2.hasNext()) {
         Object element$iv = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2.next();
         SubscriptionRetrier.OpenSubscriptionRequest it = (SubscriptionRetrier.OpenSubscriptionRequest)element$iv;
         SubscribeMessage msg = it.getRequest().getMessage();
         LOGGER.warn("timeout subscribing to {}", msg.getDestination());
         SubscriptionRetrier.SubscriptionRequest subscriptionRequest = it.getRequest();
         $continuation.L$0 = this;
         $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
         $continuation.L$2 = it;
         $continuation.label = 1;
         if (this.releaseSequenceNumber(subscriptionRequest, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }

         this.requestsInFlight.remove(it);
         subscriptionRequest = it.getRequest();
         $continuation.L$0 = this;
         $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
         $continuation.L$2 = null;
         $continuation.label = 2;
         Object retryRequestResult = this.getRetryRequest(subscriptionRequest, $continuation);
         if (retryRequestResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         SubscriptionRetrier.SubscriptionRequest retryRequest = (SubscriptionRetrier.SubscriptionRequest)retryRequestResult;
         Channel timeoutRetryQueue = this.requestQueue;
         $continuation.L$0 = this;
         $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
         $continuation.L$2 = retryRequest;
         $continuation.label = 3;
         if (timeoutRetryQueue.send(retryRequest, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }

         LOGGER.debug("retry sent to queue: {}", retryRequest);
      }

      return Unit.INSTANCE;
   }

   private final Object getRetryRequest(SubscriptionRetrier.SubscriptionRequest request, Continuation<? super SubscriptionRetrier.SubscriptionRequest> completion) {
      SubscriptionRetrier.getRetryRequest$1 $continuation;
      label20: {
         if (completion instanceof SubscriptionRetrier.getRetryRequest$1) {
            $continuation = (SubscriptionRetrier.getRetryRequest$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new SubscriptionRetrier.getRetryRequest$1(this, completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int nextRetries;
      Object retryMessage;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            nextRetries = request.getRetries() + 1;
            SubscribeMessage originalMessage = request.getMessage();
            $continuation.L$0 = request;
            $continuation.I$0 = nextRetries;
            $continuation.label = 1;
            retryMessage = this.getRetrySubscriptionMessage(originalMessage, $continuation);
            if (retryMessage == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            nextRetries = $continuation.I$0;
            request = (SubscriptionRetrier.SubscriptionRequest)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            retryMessage = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return SubscriptionRetrier.SubscriptionRequest.copy$default(request, (SubscribeMessage)retryMessage, 0, nextRetries, 2, null);
   }

   private final Object getRetrySubscriptionMessage(SubscribeMessage msg, Continuation<? super SubscribeMessage> completion) {
      SubscriptionRetrier.getRetrySubscriptionMessage$1 $continuation;
      label20: {
         if (completion instanceof SubscriptionRetrier.getRetrySubscriptionMessage$1) {
            $continuation = (SubscriptionRetrier.getRetrySubscriptionMessage$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new SubscriptionRetrier.getRetrySubscriptionMessage$1(this, completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      SubscribeMessage message;
      Object destination;
      Object sequenceNumber;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            destination = null;
            message = msg;
            SequenceNumberStore store = this.getSequenceNumberStore();
            Address destinationAddress = msg.getDestination();
            $continuation.L$0 = message;
            $continuation.label = 1;
            sequenceNumber = store.getFreeSequenceNumber(destinationAddress, $continuation);
            if (sequenceNumber == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            destination = null;
            message = (SubscribeMessage)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            sequenceNumber = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Object sequenceNumberValue = sequenceNumber;
      return SubscribeMessage.copy$Zo7BePA$default(message, (Address)destination, KotlinBruecke.UByte_constructor$impl((byte)((Number)sequenceNumberValue).intValue()), null, 5, null);
   }

   @Nullable
   public final Object processSubscriptionMessage(@NotNull SubscribeMessage message, @NotNull Continuation<? super Unit> completion) {
      SubscriptionRetrier.processSubscriptionMessage$1 $continuation;
      label27: {
         if (completion instanceof SubscriptionRetrier.processSubscriptionMessage$1) {
            $continuation = (SubscriptionRetrier.processSubscriptionMessage$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label27;
            }
         }

         $continuation = new SubscriptionRetrier.processSubscriptionMessage$1(this, completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Channel queue;
      Object retryMessageResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            LOGGER.info("Subscribing to {}...", message.getDestination());
            queue = this.requestQueue;
            $continuation.L$0 = this;
            $continuation.L$1 = queue;
            $continuation.label = 1;
            retryMessageResult = this.getRetrySubscriptionMessage(message, $continuation);
            if (retryMessageResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            queue = (Channel)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            retryMessageResult = $result;
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      SubscribeMessage retryMessage = (SubscribeMessage)retryMessageResult;
      Object constructorMarker = null;
      byte mask = 4;
      byte retries = 0;
      int connectSequence = this.brcConnectSequence;
      SubscribeMessage subscribeMessage = retryMessage;
      SubscriptionRetrier.SubscriptionRequest subscriptionRequest = new SubscriptionRetrier.SubscriptionRequest(subscribeMessage, connectSequence, retries, mask, (DefaultConstructorMarker)constructorMarker);
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      return queue.send(subscriptionRequest, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   public static final Object access$releaseSequenceNumber(SubscriptionRetrier $this, SubscriptionRetrier.SubscriptionRequest request, Continuation $completion) {
      return $this.releaseSequenceNumber(request, $completion);
   }

   public static final Object access$getRetryRequest(SubscriptionRetrier $this, SubscriptionRetrier.SubscriptionRequest request, Continuation $completion) {
      return $this.getRetryRequest(request, $completion);
   }

   public static final Object access$getRetrySubscriptionMessage(SubscriptionRetrier $this, SubscribeMessage msg, Continuation $completion) {
      return $this.getRetrySubscriptionMessage(msg, $completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-communication-bike3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$OpenSubscriptionRequest;",
            "",
            "request",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$SubscriptionRequest;",
            "sendTimestamp",
            "",
            "(Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$SubscriptionRequest;J)V",
            "getRequest",
            "()Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$SubscriptionRequest;",
            "getSendTimestamp",
            "()J",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "eds-communication-bike3"
      }
   )
   public static final class OpenSubscriptionRequest {
      @NotNull
      private final SubscriptionRetrier.SubscriptionRequest request;
      private final long sendTimestamp;

      public OpenSubscriptionRequest(@NotNull SubscriptionRetrier.SubscriptionRequest request, long sendTimestamp) {
         super();
         Intrinsics.checkNotNullParameter(request, "request");
         this.request = request;
         this.sendTimestamp = sendTimestamp;
      }

      @NotNull
      public final SubscriptionRetrier.SubscriptionRequest getRequest() {
         return this.request;
      }

      public final long getSendTimestamp() {
         return this.sendTimestamp;
      }

      @NotNull
      public final SubscriptionRetrier.SubscriptionRequest component1() {
         return this.request;
      }

      public final long component2() {
         return this.sendTimestamp;
      }

      @NotNull
      public final SubscriptionRetrier.OpenSubscriptionRequest copy(@NotNull SubscriptionRetrier.SubscriptionRequest request, long sendTimestamp) {
         Intrinsics.checkNotNullParameter(request, "request");
         return new SubscriptionRetrier.OpenSubscriptionRequest(request, sendTimestamp);
      }

      public static SubscriptionRetrier.OpenSubscriptionRequest copy$default(
         SubscriptionRetrier.OpenSubscriptionRequest instance, SubscriptionRetrier.SubscriptionRequest request, long sendTimestamp, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            request = instance.request;
         }

         if ((mask & 2) != 0) {
            sendTimestamp = instance.sendTimestamp;
         }

         return instance.copy(request, sendTimestamp);
      }

      @NotNull
      @Override
      public String toString() {
         return "OpenSubscriptionRequest(request=" + this.request + ", sendTimestamp=" + this.sendTimestamp + ")";
      }

      @Override
      public int hashCode() {
         int result = this.request.hashCode();
         return result * 31 + Long.hashCode(this.sendTimestamp);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof SubscriptionRetrier.OpenSubscriptionRequest otherRequest)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.request, otherRequest.request) ? false : this.sendTimestamp == otherRequest.sendTimestamp;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$SubscriptionRequest;",
            "",
            "message",
            "Lcom/bosch/ebike/messagebus/message/SubscribeMessage;",
            "brcConnectSequence",
            "",
            "retries",
            "(Lcom/bosch/ebike/messagebus/message/SubscribeMessage;II)V",
            "getBrcConnectSequence",
            "()I",
            "getMessage",
            "()Lcom/bosch/ebike/messagebus/message/SubscribeMessage;",
            "getRetries",
            "component1",
            "component2",
            "component3",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "toString",
            "",
            "eds-communication-bike3"
      }
   )
   public static final class SubscriptionRequest {
      @NotNull
      private final SubscribeMessage message;
      private final int brcConnectSequence;
      private final int retries;

      public SubscriptionRequest(@NotNull SubscribeMessage message, int brcConnectSequence, int retries) {
         super();
         Intrinsics.checkNotNullParameter(message, "message");
         this.message = message;
         this.brcConnectSequence = brcConnectSequence;
         this.retries = retries;
      }

      public SubscriptionRequest(SubscribeMessage message, int brcConnectSequence, int retries, int mask, DefaultConstructorMarker marker) {
         // Kotlin-Standardargumente in den Aufruf gezogen (Java verlangt this/super zuerst)
         this(message, brcConnectSequence, ((mask & 4) != 0 ? 0 : retries));
      }

      @NotNull
      public final SubscribeMessage getMessage() {
         return this.message;
      }

      public final int getBrcConnectSequence() {
         return this.brcConnectSequence;
      }

      public final int getRetries() {
         return this.retries;
      }

      @NotNull
      public final SubscribeMessage component1() {
         return this.message;
      }

      public final int component2() {
         return this.brcConnectSequence;
      }

      public final int component3() {
         return this.retries;
      }

      @NotNull
      public final SubscriptionRetrier.SubscriptionRequest copy(@NotNull SubscribeMessage message, int brcConnectSequence, int retries) {
         Intrinsics.checkNotNullParameter(message, "message");
         return new SubscriptionRetrier.SubscriptionRequest(message, brcConnectSequence, retries);
      }

      public static SubscriptionRetrier.SubscriptionRequest copy$default(
         SubscriptionRetrier.SubscriptionRequest instance, SubscribeMessage message, int brcConnectSequence, int retries, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            message = instance.message;
         }

         if ((mask & 2) != 0) {
            brcConnectSequence = instance.brcConnectSequence;
         }

         if ((mask & 4) != 0) {
            retries = instance.retries;
         }

         return instance.copy(message, brcConnectSequence, retries);
      }

      @NotNull
      @Override
      public String toString() {
         return "SubscriptionRequest(message=" + this.message + ", brcConnectSequence=" + this.brcConnectSequence + ", retries=" + this.retries + ")";
      }

      @Override
      public int hashCode() {
         int result = this.message.hashCode();
         result = result * 31 + Integer.hashCode(this.brcConnectSequence);
         return result * 31 + Integer.hashCode(this.retries);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof SubscriptionRetrier.SubscriptionRequest otherRequest)) {
            return false;
         } else if (!Intrinsics.areEqual(this.message, otherRequest.message)) {
            return false;
         } else {
            return this.brcConnectSequence != otherRequest.brcConnectSequence ? false : this.retries == otherRequest.retries;
         }
      }
   }

   @DebugMetadata(
      f = "SubscriptionRetrier.kt",
      l = {125, 127, 128},
      i = {0, 0, 1, 2, 2},
      s = {"L$0", "L$2", "L$0", "L$0", "L$2"},
      n = {"this", "it", "this", "this", "retryRequest"},
      m = "checkTimeouts",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.SubscriptionRetrier"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class checkTimeouts$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final SubscriptionRetrier this$0;
      int label;

      checkTimeouts$1(SubscriptionRetrier this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.checkTimeouts(this);
      }
   }

   @DebugMetadata(
      f = "SubscriptionRetrier.kt",
      l = 134,
      i = 0,
      s = "L$0",
      n = "request",
      m = "getRetryRequest",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.SubscriptionRetrier"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getRetryRequest$1 extends ContinuationImpl {
      Object L$0;
      int I$0;
      Object result;
      final SubscriptionRetrier this$0;
      int label;

      getRetryRequest$1(SubscriptionRetrier this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return SubscriptionRetrier.access$getRetryRequest(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "SubscriptionRetrier.kt",
      l = 137,
      i = {},
      s = {},
      n = {},
      m = "getRetrySubscriptionMessage",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.SubscriptionRetrier"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getRetrySubscriptionMessage$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final SubscriptionRetrier this$0;
      int label;

      getRetrySubscriptionMessage$1(SubscriptionRetrier this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return SubscriptionRetrier.access$getRetrySubscriptionMessage(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "SubscriptionRetrier.kt",
      l = {104, 108, 108},
      i = {0, 0, 0, 1, 1, 2, 2},
      s = {"L$0", "L$1", "L$3", "L$0", "L$1", "L$0", "L$1"},
      n = {"this", "msg", "it", "this", "msg", "this", "msg"},
      m = "handleSubscribeResponse",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.SubscriptionRetrier"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class handleSubscribeResponse$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object result;
      final SubscriptionRetrier this$0;
      int label;

      handleSubscribeResponse$1(SubscriptionRetrier this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.handleSubscribeResponse(null, this);
      }
   }

   @DebugMetadata(
      f = "SubscriptionRetrier.kt",
      l = {141, 141},
      i = 0,
      s = "L$0",
      n = "this",
      m = "processSubscriptionMessage",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.SubscriptionRetrier"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class processSubscriptionMessage$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final SubscriptionRetrier this$0;
      int label;

      processSubscriptionMessage$1(SubscriptionRetrier this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.processSubscriptionMessage(null, this);
      }
   }

   @DebugMetadata(
      f = "SubscriptionRetrier.kt",
      l = {151, 53},
      i = {0, 0, 1, 1},
      s = {"L$0", "L$1", "L$0", "L$1"},
      n = {"this", "$this$consume$iv$iv", "this", "$this$consume$iv$iv"},
      m = "subscriptionLoop",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.SubscriptionRetrier"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class subscriptionLoop$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final SubscriptionRetrier this$0;
      int label;

      subscriptionLoop$1(SubscriptionRetrier this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.subscriptionLoop(this);
      }
   }

   @DebugMetadata(
      f = "SubscriptionRetrier.kt",
      l = {63, 64},
      i = {0, 0, 1, 1},
      s = {"L$0", "L$1", "L$0", "L$1"},
      n = {"this", "coroutineScope", "this", "coroutineScope"},
      m = "timeoutCheckLoop",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.SubscriptionRetrier"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class timeoutCheckLoop$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final SubscriptionRetrier this$0;
      int label;

      timeoutCheckLoop$1(SubscriptionRetrier this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.timeoutCheckLoop(null, this);
      }
   }
}
