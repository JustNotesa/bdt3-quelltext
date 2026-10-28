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
      Set var10001 = Collections.synchronizedSet(new LinkedHashSet());
      Intrinsics.checkNotNullExpressionValue(var10001, "synchronizedSet(mutableSetOf())");
      this.requestsInFlight = var10001;
      ResponseMessageStatusCode[] var1 = new ResponseMessageStatusCode[]{
         ResponseMessageStatusCode.OVERLOADED, ResponseMessageStatusCode.TIMEOUT, ResponseMessageStatusCode.NOT_READY
      };
      this.shouldRetry = SetsKt.setOf(var1);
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

   @Nullable
   public final Object subscriptionLoop(@NotNull Continuation<? super Unit> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: instanceof com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1
      // 004: ifeq 027
      // 007: aload 1
      // 008: checkcast com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1
      // 00b: astore 15
      // 00d: aload 15
      // 00f: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.label I
      // 012: ldc -2147483648
      // 014: iand
      // 015: ifeq 027
      // 018: aload 15
      // 01a: dup
      // 01b: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.label I
      // 01e: ldc -2147483648
      // 020: isub
      // 021: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.label I
      // 024: goto 032
      // 027: new com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1
      // 02a: dup
      // 02b: aload 0
      // 02c: aload 1
      // 02d: invokespecial com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.<init> (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier;Lkotlin/coroutines/Continuation;)V
      // 030: astore 15
      // 032: aload 15
      // 034: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.result Ljava/lang/Object;
      // 037: astore 14
      // 039: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03c: astore 16
      // 03e: aload 15
      // 040: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.label I
      // 043: tableswitch 366 0 2 25 111 244
      // 05c: aload 14
      // 05e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 061: aload 0
      // 062: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier.requestQueue Lkotlinx/coroutines/channels/Channel;
      // 065: checkcast kotlinx/coroutines/channels/ReceiveChannel
      // 068: astore 2
      // 069: bipush 0
      // 06a: istore 3
      // 06b: aload 2
      // 06c: astore 4
      // 06e: bipush 0
      // 06f: istore 5
      // 071: nop
      // 072: aconst_null
      // 073: astore 6
      // 075: nop
      // 076: aload 4
      // 078: astore 7
      // 07a: bipush 0
      // 07b: istore 8
      // 07d: aload 7
      // 07f: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.iterator ()Lkotlinx/coroutines/channels/ChannelIterator; 1
      // 084: astore 9
      // 086: aload 9
      // 088: aload 15
      // 08a: aload 15
      // 08c: aload 0
      // 08d: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$0 Ljava/lang/Object;
      // 090: aload 15
      // 092: aload 4
      // 094: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$1 Ljava/lang/Object;
      // 097: aload 15
      // 099: aload 9
      // 09b: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$2 Ljava/lang/Object;
      // 09e: aload 15
      // 0a0: bipush 1
      // 0a1: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.label I
      // 0a4: invokeinterface kotlinx/coroutines/channels/ChannelIterator.hasNext (Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 2
      // 0a9: dup
      // 0aa: aload 16
      // 0ac: if_acmpne 0e2
      // 0af: aload 16
      // 0b1: areturn
      // 0b2: bipush 0
      // 0b3: istore 3
      // 0b4: bipush 0
      // 0b5: istore 5
      // 0b7: bipush 0
      // 0b8: istore 8
      // 0ba: aload 15
      // 0bc: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$2 Ljava/lang/Object;
      // 0bf: checkcast kotlinx/coroutines/channels/ChannelIterator
      // 0c2: astore 9
      // 0c4: aconst_null
      // 0c5: astore 6
      // 0c7: aload 15
      // 0c9: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$1 Ljava/lang/Object;
      // 0cc: checkcast kotlinx/coroutines/channels/ReceiveChannel
      // 0cf: astore 4
      // 0d1: aload 15
      // 0d3: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$0 Ljava/lang/Object;
      // 0d6: checkcast com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier
      // 0d9: astore 0
      // 0da: nop
      // 0db: aload 14
      // 0dd: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 0e0: aload 14
      // 0e2: checkcast java/lang/Boolean
      // 0e5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0e8: ifeq 18c
      // 0eb: aload 9
      // 0ed: invokeinterface kotlinx/coroutines/channels/ChannelIterator.next ()Ljava/lang/Object; 1
      // 0f2: astore 10
      // 0f4: aload 10
      // 0f6: checkcast com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$SubscriptionRequest
      // 0f9: astore 11
      // 0fb: bipush 0
      // 0fc: istore 12
      // 0fe: getstatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier.LOGGER Lorg/slf4j/Logger;
      // 101: ldc_w "processing next subscription request: {}"
      // 104: aload 11
      // 106: invokeinterface org/slf4j/Logger.debug (Ljava/lang/String;Ljava/lang/Object;)V 3
      // 10b: nop
      // 10c: aload 0
      // 10d: aload 11
      // 10f: aload 15
      // 111: aload 15
      // 113: aload 0
      // 114: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$0 Ljava/lang/Object;
      // 117: aload 15
      // 119: aload 4
      // 11b: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$1 Ljava/lang/Object;
      // 11e: aload 15
      // 120: aload 9
      // 122: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$2 Ljava/lang/Object;
      // 125: aload 15
      // 127: bipush 2
      // 128: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.label I
      // 12b: invokevirtual com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier.handleRequest (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$SubscriptionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 12e: dup
      // 12f: aload 16
      // 131: if_acmpne 16a
      // 134: aload 16
      // 136: areturn
      // 137: bipush 0
      // 138: istore 3
      // 139: bipush 0
      // 13a: istore 5
      // 13c: bipush 0
      // 13d: istore 8
      // 13f: bipush 0
      // 140: istore 12
      // 142: aload 15
      // 144: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$2 Ljava/lang/Object;
      // 147: checkcast kotlinx/coroutines/channels/ChannelIterator
      // 14a: astore 9
      // 14c: aconst_null
      // 14d: astore 6
      // 14f: aload 15
      // 151: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$1 Ljava/lang/Object;
      // 154: checkcast kotlinx/coroutines/channels/ReceiveChannel
      // 157: astore 4
      // 159: aload 15
      // 15b: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier$subscriptionLoop$1.L$0 Ljava/lang/Object;
      // 15e: checkcast com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier
      // 161: astore 0
      // 162: nop
      // 163: aload 14
      // 165: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 168: aload 14
      // 16a: pop
      // 16b: getstatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier.LOGGER Lorg/slf4j/Logger;
      // 16e: ldc_w "finished handling subscribe request"
      // 171: invokeinterface org/slf4j/Logger.trace (Ljava/lang/String;)V 2
      // 176: goto 188
      // 179: astore 13
      // 17b: getstatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier.LOGGER Lorg/slf4j/Logger;
      // 17e: ldc_w "error handling request"
      // 181: aload 13
      // 183: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
      // 188: nop
      // 189: goto 086
      // 18c: nop
      // 18d: aload 4
      // 18f: aload 6
      // 191: invokestatic kotlinx/coroutines/channels/ChannelsKt.cancelConsumed (Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
      // 194: goto 1ac
      // 197: astore 7
      // 199: aload 7
      // 19b: astore 6
      // 19d: aload 7
      // 19f: athrow
      // 1a0: astore 7
      // 1a2: aload 4
      // 1a4: aload 6
      // 1a6: invokestatic kotlinx/coroutines/channels/ChannelsKt.cancelConsumed (Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
      // 1a9: aload 7
      // 1ab: athrow
      // 1ac: nop
      // 1ad: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 1b0: areturn
      // 1b1: new java/lang/IllegalStateException
      // 1b4: dup
      // 1b5: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 1b8: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 1bb: athrow
      // try (114 -> 131): 167 java/lang/Throwable
      // try (158 -> 166): 167 java/lang/Throwable
      // try (47 -> 70): 179 java/lang/Throwable
      // try (95 -> 131): 179 java/lang/Throwable
      // try (158 -> 175): 179 java/lang/Throwable
      // try (47 -> 70): 184 null
      // try (95 -> 131): 184 null
      // try (158 -> 175): 184 null
      // try (179 -> 184): 184 null
      // try (184 -> 185): 184 null
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   public final Object timeoutCheckLoop(@NotNull CoroutineScope coroutineScope, @NotNull Continuation<? super Unit> var2) {
      SubscriptionRetrier.timeoutCheckLoop$1 $continuation;
      label44: {
         if (var2 instanceof SubscriptionRetrier.timeoutCheckLoop$1) {
            $continuation = (SubscriptionRetrier.timeoutCheckLoop$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label44;
            }
         }

         $continuation = new SubscriptionRetrier.timeoutCheckLoop$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            break;
         case 1:
            coroutineScope = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            long var10000 = this.getSettings().get(Bes3CommunicationSetting.SubscriptionTimeoutCheckInterval).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = coroutineScope;
            $continuation.label = 2;
            if (DelayKt.delay(var10000, $continuation) == var5) {
               return var5;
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
         if (this.checkTimeouts($continuation) == var5) {
            return var5;
         }

         long var6 = this.getSettings().get(Bes3CommunicationSetting.SubscriptionTimeoutCheckInterval).longValue();
         $continuation.L$0 = this;
         $continuation.L$1 = coroutineScope;
         $continuation.label = 2;
         if (DelayKt.delay(var6, $continuation) == var5) {
            return var5;
         }
      }

      return Unit.INSTANCE;
   }

   @Nullable
   public final Object handleRequest(@NotNull SubscriptionRetrier.SubscriptionRequest request, @NotNull Continuation<? super Unit> $completion) {
      long maxRetries = this.getSettings().get(Bes3CommunicationSetting.MaxRetryCountPerRequest).longValue();
      if (request.getBrcConnectSequence() < this.brcConnectSequence) {
         LOGGER.info("Retiring subscription to {}", request.getMessage().getDestination());
         Object var6 = this.releaseSequenceNumber(request, $completion);
         return var6 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var6 : Unit.INSTANCE;
      } else if (request.getRetries() >= maxRetries) {
         LOGGER.error("Retries exceeded for subscription to {}", request.getMessage().getDestination());
         Object var5 = this.releaseSequenceNumber(request, $completion);
         return var5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var5 : Unit.INSTANCE;
      } else {
         this.requestsInFlight.add(new SubscriptionRetrier.OpenSubscriptionRequest(request, System.currentTimeMillis()));
         this.getUsbGateway().sendMessageToUsb(request.getMessage());
         Object var10000 = DelayKt.delay(this.getSettings().get(Bes3CommunicationSetting.BikeDelayBetweenBulkRequests).longValue(), $completion);
         return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
      }
   }

   private final Object releaseSequenceNumber(SubscriptionRetrier.SubscriptionRequest request, Continuation<? super Unit> $completion) {
      return this.getSequenceNumberStore()
         .releaseSequenceNumber(request.getMessage().getDestination(), request.getMessage().getSequenceNumber$w2LRezQ() & 255, $completion);
   }

   // $VF: Extended synchronized range to monitorexit
   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   public final Object handleSubscribeResponse(@NotNull SubscribeResponseMessage msg, @NotNull Continuation<? super Unit> var2) {
      SubscriptionRetrier.handleSubscribeResponse$1 $continuation;
      label117: {
         if (var2 instanceof SubscriptionRetrier.handleSubscribeResponse$1) {
            $continuation = (SubscriptionRetrier.handleSubscribeResponse$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label117;
            }
         }

         $continuation = new SubscriptionRetrier.handleSubscribeResponse$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var18 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            List var39;
            synchronized (this.requestsInFlight) {
               int $i$a$$synchronized$SubscriptionRetrier$handleSubscribeResponse$2 = 0;
               Iterable $this$filter$iv = this.requestsInFlight;
               int $i$f$filter = 0;
               Iterable var34 = $this$filter$iv;
               var destination$iv$iv = new ArrayList();
               int $i$f$filterTo = 0;

               for (Object element$iv$iv : var34) {
                  SubscriptionRetrier.OpenSubscriptionRequest it = (SubscriptionRetrier.OpenSubscriptionRequest)element$iv$iv;
                  int $i$a$$filter$SubscriptionRetrier$handleSubscribeResponse$2$1 = 0;
                  SubscribeMessage requestMsg = it.getRequest().getMessage();
                  if (requestMsg.getSequenceNumber$w2LRezQ() == msg.getSequenceNumber$w2LRezQ()
                     && Intrinsics.areEqual(requestMsg.getDestination(), msg.getSource())) {
                     destination$iv$iv.add(element$iv$iv);
                  }
               }

               List var27 = (List)destination$iv$iv;
               var39 = var27;
            }

            Iterable $this$forEach$iv = var39;
            List it = $this$forEach$iv;
            int $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3x = 0;
            if (it.isEmpty()) {
               LOGGER.error("No matches found for response {}", msg);
            } else {
               LOGGER.debug("Found {} entry/s for {}", Boxing.boxInt(it.size()), msg);
            }

            $this$forEach$iv = $this$forEach$iv;
            int $i$f$forEach = 0;
            $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3 = $this$forEach$iv.iterator();
            break;
         case 1: {
            int $i$f$forEach = 0;
            int $i$a$$forEach$SubscriptionRetrier$handleSubscribeResponse$4 = 0;
            SubscriptionRetrier.OpenSubscriptionRequest it = (SubscriptionRetrier.OpenSubscriptionRequest)$continuation.L$3;
            $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3 = (Iterator)$continuation.L$2;
            msg = (SubscribeResponseMessage)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            this.requestsInFlight.remove(it);
            if (this.shouldRetry.contains(msg.getStatusCode())) {
               LOGGER.error("response was negative, retrying: {}", msg.getStatusCode());
               Channel var36 = this.requestQueue;
               SubscriptionRetrier.SubscriptionRequest var10001 = it.getRequest();
               $continuation.L$0 = this;
               $continuation.L$1 = msg;
               $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
               $continuation.L$3 = var36;
               $continuation.label = 2;
               Object var10000 = this.getRetryRequest(var10001, $continuation);
               if (var10000 == var18) {
                  return var18;
               }

               $continuation.L$0 = this;
               $continuation.L$1 = msg;
               $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
               $continuation.L$3 = null;
               $continuation.label = 3;
               if (var36.send(var10000, $continuation) == var18) {
                  return var18;
               }
            } else if (msg.getStatusCode() != ResponseMessageStatusCode.SUCCESS) {
               LOGGER.error("response was negative: {}", msg.getStatusCode());
            }
            break;
         }
         case 2: {
            int $i$f$forEach = 0;
            int $i$a$$forEach$SubscriptionRetrier$handleSubscribeResponse$4 = 0;
            Channel destination$iv$iv = (Channel)$continuation.L$3;
            $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3 = (Iterator)$continuation.L$2;
            msg = (SubscribeResponseMessage)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.L$1 = msg;
            $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
            $continuation.L$3 = null;
            $continuation.label = 3;
            if (destination$iv$iv.send($result, $continuation) == var18) {
               return var18;
            }
            break;
         }
         case 3: {
            int $i$f$forEach = 0;
            int $i$a$$forEach$SubscriptionRetrier$handleSubscribeResponse$4 = 0;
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
         int $i$a$$forEach$SubscriptionRetrier$handleSubscribeResponse$4 = 0;
         LOGGER.debug("got response for {}", it.getRequest().getMessage().getDestination());
         SubscriptionRetrier.SubscriptionRequest var41 = it.getRequest();
         $continuation.L$0 = this;
         $continuation.L$1 = msg;
         $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
         $continuation.L$3 = it;
         $continuation.label = 1;
         if (this.releaseSequenceNumber(var41, $continuation) == var18) {
            return var18;
         }

         this.requestsInFlight.remove(it);
         if (this.shouldRetry.contains(msg.getStatusCode())) {
            LOGGER.error("response was negative, retrying: {}", msg.getStatusCode());
            Channel var38 = this.requestQueue;
            var41 = it.getRequest();
            $continuation.L$0 = this;
            $continuation.L$1 = msg;
            $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
            $continuation.L$3 = var38;
            $continuation.label = 2;
            Object var40 = this.getRetryRequest(var41, $continuation);
            if (var40 == var18) {
               return var18;
            }

            $continuation.L$0 = this;
            $continuation.L$1 = msg;
            $continuation.L$2 = $i$a$$also$SubscriptionRetrier$handleSubscribeResponse$3;
            $continuation.L$3 = null;
            $continuation.label = 3;
            if (var38.send(var40, $continuation) == var18) {
               return var18;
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
   public final Object checkTimeouts(@NotNull Continuation<? super Unit> var1) {
      SubscriptionRetrier.checkTimeouts$1 $continuation;
      label85: {
         if (var1 instanceof SubscriptionRetrier.checkTimeouts$1) {
            $continuation = (SubscriptionRetrier.checkTimeouts$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label85;
            }
         }

         $continuation = new SubscriptionRetrier.checkTimeouts$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var22 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            long timeout = this.getSettings().get(Bes3CommunicationSetting.SubscribeTimeout).longValue();
            long now = System.currentTimeMillis();
            long timestampToTimeoutBefore = now - timeout;
            List var44;
            synchronized (this.requestsInFlight) {
               int $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2x = 0;
               Iterable $this$filter$iv = this.requestsInFlight;
               int $i$f$filter = 0;
               Iterable var35 = $this$filter$iv;
               var destination$iv$iv = new ArrayList();
               int $i$f$filterTo = 0;

               for (Object element$iv$iv : var35) {
                  SubscriptionRetrier.OpenSubscriptionRequest it = (SubscriptionRetrier.OpenSubscriptionRequest)element$iv$iv;
                  int $i$a$$filter$SubscriptionRetrier$checkTimeouts$2$1 = 0;
                  if (timestampToTimeoutBefore > it.getSendTimestamp()) {
                     destination$iv$iv.add(element$iv$iv);
                  }
               }

               List var29 = (List)destination$iv$iv;
               var44 = var29;
            }

            Iterable $this$forEach$iv = var44;
            int $i$f$forEach = 0;
            $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2 = $this$forEach$iv.iterator();
            break;
         case 1: {
            int $i$f$forEach = 0;
            int $i$a$$forEach$SubscriptionRetrier$checkTimeouts$3 = 0;
            SubscriptionRetrier.OpenSubscriptionRequest it = (SubscriptionRetrier.OpenSubscriptionRequest)$continuation.L$2;
            $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            this.requestsInFlight.remove(it);
            SubscriptionRetrier.SubscriptionRequest var10001 = it.getRequest();
            $continuation.L$0 = this;
            $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
            $continuation.L$2 = null;
            $continuation.label = 2;
            Object var42 = this.getRetryRequest(var10001, $continuation);
            if (var42 == var22) {
               return var22;
            }

            SubscriptionRetrier.SubscriptionRequest var39 = (SubscriptionRetrier.SubscriptionRequest)var42;
            Channel var43 = this.requestQueue;
            $continuation.L$0 = this;
            $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
            $continuation.L$2 = var39;
            $continuation.label = 3;
            if (var43.send(var39, $continuation) == var22) {
               return var22;
            }

            LOGGER.debug("retry sent to queue: {}", var39);
            break;
         }
         case 2: {
            int $i$f$forEach = 0;
            int $i$a$$forEach$SubscriptionRetrier$checkTimeouts$3 = 0;
            $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            SubscriptionRetrier.SubscriptionRequest var38 = (SubscriptionRetrier.SubscriptionRequest)$result;
            Channel var10000 = this.requestQueue;
            $continuation.L$0 = this;
            $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
            $continuation.L$2 = var38;
            $continuation.label = 3;
            if (var10000.send(var38, $continuation) == var22) {
               return var22;
            }

            LOGGER.debug("retry sent to queue: {}", var38);
            break;
         }
         case 3: {
            int $i$f$forEach = 0;
            int $i$a$$forEach$SubscriptionRetrier$checkTimeouts$3 = 0;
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
         int $i$a$$forEach$SubscriptionRetrier$checkTimeouts$3 = 0;
         SubscribeMessage msg = it.getRequest().getMessage();
         LOGGER.warn("timeout subscribing to {}", msg.getDestination());
         SubscriptionRetrier.SubscriptionRequest var47 = it.getRequest();
         $continuation.L$0 = this;
         $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
         $continuation.L$2 = it;
         $continuation.label = 1;
         if (this.releaseSequenceNumber(var47, $continuation) == var22) {
            return var22;
         }

         this.requestsInFlight.remove(it);
         var47 = it.getRequest();
         $continuation.L$0 = this;
         $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
         $continuation.L$2 = null;
         $continuation.label = 2;
         Object var45 = this.getRetryRequest(var47, $continuation);
         if (var45 == var22) {
            return var22;
         }

         SubscriptionRetrier.SubscriptionRequest retryRequest = (SubscriptionRetrier.SubscriptionRequest)var45;
         Channel var46 = this.requestQueue;
         $continuation.L$0 = this;
         $continuation.L$1 = $i$a$$synchronized$SubscriptionRetrier$checkTimeouts$2;
         $continuation.L$2 = retryRequest;
         $continuation.label = 3;
         if (var46.send(retryRequest, $continuation) == var22) {
            return var22;
         }

         LOGGER.debug("retry sent to queue: {}", retryRequest);
      }

      return Unit.INSTANCE;
   }

   private final Object getRetryRequest(SubscriptionRetrier.SubscriptionRequest request, Continuation<? super SubscriptionRetrier.SubscriptionRequest> var2) {
      SubscriptionRetrier.getRetryRequest$1 $continuation;
      label20: {
         if (var2 instanceof SubscriptionRetrier.getRetryRequest$1) {
            $continuation = (SubscriptionRetrier.getRetryRequest$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new SubscriptionRetrier.getRetryRequest$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            var3 = request.getRetries() + 1;
            SubscribeMessage var10001 = request.getMessage();
            $continuation.L$0 = request;
            $continuation.I$0 = var3;
            $continuation.label = 1;
            var10000 = this.getRetrySubscriptionMessage(var10001, $continuation);
            if (var10000 == var6) {
               return var6;
            }
            break;
         case 1:
            var3 = $continuation.I$0;
            request = (SubscriptionRetrier.SubscriptionRequest)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return SubscriptionRetrier.SubscriptionRequest.copy$default(request, (SubscribeMessage)var10000, 0, var3, 2, null);
   }

   private final Object getRetrySubscriptionMessage(SubscribeMessage msg, Continuation<? super SubscribeMessage> var2) {
      SubscriptionRetrier.getRetrySubscriptionMessage$1 $continuation;
      label20: {
         if (var2 instanceof SubscriptionRetrier.getRetrySubscriptionMessage$1) {
            $continuation = (SubscriptionRetrier.getRetrySubscriptionMessage$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new SubscriptionRetrier.getRetrySubscriptionMessage$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      SubscribeMessage var3;
      Object var4;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            var4 = null;
            var3 = msg;
            var10000 = this.getSequenceNumberStore();
            Address var10001 = msg.getDestination();
            $continuation.L$0 = var3;
            $continuation.label = 1;
            var10000 = (SequenceNumberStore)var10000.getFreeSequenceNumber(var10001, $continuation);
            if (var10000 == var8) {
               return var8;
            }
            break;
         case 1:
            var4 = null;
            var3 = (SubscribeMessage)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = (SequenceNumberStore)$result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Object var5 = var10000;
      return SubscribeMessage.copy$Zo7BePA$default(var3, (Address)var4, KotlinBruecke.UByte_constructor$impl((byte)((Number)var5).intValue()), null, 5, null);
   }

   @Nullable
   public final Object processSubscriptionMessage(@NotNull SubscribeMessage message, @NotNull Continuation<? super Unit> var2) {
      SubscriptionRetrier.processSubscriptionMessage$1 $continuation;
      label27: {
         if (var2 instanceof SubscriptionRetrier.processSubscriptionMessage$1) {
            $continuation = (SubscriptionRetrier.processSubscriptionMessage$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label27;
            }
         }

         $continuation = new SubscriptionRetrier.processSubscriptionMessage$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Channel var3;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            LOGGER.info("Subscribing to {}...", message.getDestination());
            var3 = this.requestQueue;
            $continuation.L$0 = this;
            $continuation.L$1 = var3;
            $continuation.label = 1;
            var10000 = this.getRetrySubscriptionMessage(message, $continuation);
            if (var10000 == var11) {
               return var11;
            }
            break;
         case 1:
            var3 = (Channel)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      SubscribeMessage var10001 = (SubscribeMessage)var10000;
      Object var6 = null;
      byte var7 = 4;
      byte var8 = 0;
      int var9 = this.brcConnectSequence;
      SubscribeMessage var10 = var10001;
      SubscriptionRetrier.SubscriptionRequest var12 = new SubscriptionRetrier.SubscriptionRequest(var10, var9, var8, var7, (DefaultConstructorMarker)var6);
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      return var3.send(var12, $continuation) == var11 ? var11 : Unit.INSTANCE;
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
         SubscriptionRetrier.OpenSubscriptionRequest var0, SubscriptionRetrier.SubscriptionRequest var1, long var2, int var4, Object var5
      ) {
         if ((var4 & 1) != 0) {
            var1 = var0.request;
         }

         if ((var4 & 2) != 0) {
            var2 = var0.sendTimestamp;
         }

         return var0.copy(var1, var2);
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
         } else if (!(other instanceof SubscriptionRetrier.OpenSubscriptionRequest var2)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.request, var2.request) ? false : this.sendTimestamp == var2.sendTimestamp;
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

      public SubscriptionRequest(SubscribeMessage var1, int var2, int var3, int var4, DefaultConstructorMarker var5) {
         if ((var4 & 4) != 0) {
            var3 = 0;
         }

         this(var1, var2, var3);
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
         SubscriptionRetrier.SubscriptionRequest var0, SubscribeMessage var1, int var2, int var3, int var4, Object var5
      ) {
         if ((var4 & 1) != 0) {
            var1 = var0.message;
         }

         if ((var4 & 2) != 0) {
            var2 = var0.brcConnectSequence;
         }

         if ((var4 & 4) != 0) {
            var3 = var0.retries;
         }

         return var0.copy(var1, var2, var3);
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
         } else if (!(other instanceof SubscriptionRetrier.SubscriptionRequest var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.message, var2.message)) {
            return false;
         } else {
            return this.brcConnectSequence != var2.brcConnectSequence ? false : this.retries == var2.retries;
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

      checkTimeouts$1(SubscriptionRetrier this$0, Continuation<? super SubscriptionRetrier.checkTimeouts$1> $completion) {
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

      getRetryRequest$1(SubscriptionRetrier this$0, Continuation<? super SubscriptionRetrier.getRetryRequest$1> $completion) {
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

      getRetrySubscriptionMessage$1(SubscriptionRetrier this$0, Continuation<? super SubscriptionRetrier.getRetrySubscriptionMessage$1> $completion) {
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

      handleSubscribeResponse$1(SubscriptionRetrier this$0, Continuation<? super SubscriptionRetrier.handleSubscribeResponse$1> $completion) {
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

      processSubscriptionMessage$1(SubscriptionRetrier this$0, Continuation<? super SubscriptionRetrier.processSubscriptionMessage$1> $completion) {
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

      subscriptionLoop$1(SubscriptionRetrier this$0, Continuation<? super SubscriptionRetrier.subscriptionLoop$1> $completion) {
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

      timeoutCheckLoop$1(SubscriptionRetrier this$0, Continuation<? super SubscriptionRetrier.timeoutCheckLoop$1> $completion) {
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
