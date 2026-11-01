package com.bosch.ebike.diagnostic.communication.bike3.messagebus.api;

import com.bosch.ebike.bes3.messagebus.Int8Message;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.communication.bike3.Bes3CommunicationSetting;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspDataChannel;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.MessagebusLogger;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.SubscriptionRetrier;
import com.bosch.ebike.messagebus.Broker;
import com.bosch.ebike.messagebus.constants.BoschDiagnoseAppGatewaysAddresses;
import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.gateway.Gateway;
import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.message.Message;
import com.bosch.ebike.messagebus.message.MessageDecodingKt;
import com.bosch.ebike.messagebus.message.MessageEncodingKt;
import com.bosch.ebike.messagebus.message.NotifyMessage;
import com.bosch.ebike.messagebus.message.ReadResponseMessage;
import com.bosch.ebike.messagebus.message.ResponseMessage;
import com.bosch.ebike.messagebus.message.RpcCallMessage;
import com.bosch.ebike.messagebus.message.RpcResponseMessage;
import com.bosch.ebike.messagebus.message.SubscribeMessage;
import com.bosch.ebike.messagebus.message.SubscribeResponseMessage;
import com.bosch.ebike.messagebus.message.WriteMessage;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001)B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\u001d\u001a\u00020\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\u0019\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u001eH\u0002J\u000e\u0010(\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"R\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u0082.\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006*",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/messagebus/gateway/Gateway;",
         "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
         "subscriptionRetrier",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "broker",
         "Lcom/bosch/ebike/messagebus/Broker;",
         "mcspService",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspService;",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/messagebus/Broker;Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspService;)V",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "brcConnected",
         "",
         "channel",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspDataChannel;",
         "messagebusLogger",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger;",
         "retryLoop",
         "Lkotlinx/coroutines/Job;",
         "subscriptions",
         "",
         "Lcom/bosch/ebike/messagebus/message/SubscribeMessage;",
         "timeoutCheckLoop",
         "doInit",
         "",
         "doShutdown",
         "handleMessageFromBroker",
         "message",
         "Lcom/bosch/ebike/messagebus/message/Message;",
         "(Lcom/bosch/ebike/messagebus/message/Message;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "handleMessageFromUsb",
         "messageBuffer",
         "",
         "renewSubscriptions",
         "sendMessageToUsb",
         "Companion",
         "eds-communication-bike3"
   }
)
public final class UsbGateway extends AbstractService implements Gateway, Initializable {
   @NotNull
   public static final UsbGateway.Companion Companion = new UsbGateway.Companion(null);
   @NotNull
   private final SubscriptionRetrier subscriptionRetrier;
   @NotNull
   private final Settings settings;
   @NotNull
   private final Broker broker;
   @NotNull
   private final McspService mcspService;
   private Job timeoutCheckLoop;
   private Job retryLoop;
   private MessagebusLogger messagebusLogger;
   private McspDataChannel channel;
   @NotNull
   private final Set<SubscribeMessage> subscriptions;
   private boolean brcConnected;
   private static final Logger LOGGER = LoggerFactory.getLogger(UsbGateway.class);
   @NotNull
   public static final String USB_GATEWAY = "UsbGateway";

   @Inject
   public UsbGateway(@NotNull SubscriptionRetrier subscriptionRetrier, @NotNull Settings settings, @NotNull Broker broker, @NotNull McspService mcspService) {
      super(CollectionsKt.listOf(mcspService));
      Intrinsics.checkNotNullParameter(subscriptionRetrier, "subscriptionRetrier");
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(broker, "broker");
      Intrinsics.checkNotNullParameter(mcspService, "mcspService");
      this.subscriptionRetrier = subscriptionRetrier;
      this.settings = settings;
      this.broker = broker;
      this.mcspService = mcspService;
      this.broker.registerGateway(this);
      Set subscriptionSet = Collections.synchronizedSet(new LinkedHashSet());
      Intrinsics.checkNotNullExpressionValue(subscriptionSet, "synchronizedSet(mutableSetOf())");
      this.subscriptions = subscriptionSet;
   }

   @NotNull
   @Override
   public Address getAddress() {
      return BoschDiagnoseAppGatewaysAddresses.E_BIKE.getAddress();
   }

   @Override
   protected void doInit() {
      this.messagebusLogger = new MessagebusLogger(this.getScope());
      MessagebusLogger logger = this.messagebusLogger;
      if (this.messagebusLogger == null) {
         Intrinsics.throwUninitializedPropertyAccessException("messagebusLogger");
         logger = null;
      }

      logger.init(this.settings.get(Bes3CommunicationSetting.EnableMessagebusLogging));
      this.channel = this.mcspService.getMessageBusChannel();
      McspDataChannel dataChannel = this.channel;
      if (this.channel == null) {
         Intrinsics.throwUninitializedPropertyAccessException("channel");
         dataChannel = null;
      }

      dataChannel.addReceiver(this, this::handleMessageFromUsb);
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.buffer(this.mcspService.getConnected(), 2, BufferOverflow.DROP_OLDEST), new UsbGateway.doInit$2(this, null)), this.getScope()
      );
      this.subscriptionRetrier.setUsbGateway(this);
      this.timeoutCheckLoop = KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new UsbGateway.doInit$3(this, null), 3, null);
      this.retryLoop = KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new UsbGateway.doInit$4(this, null), 3, null);
   }

   @Override
   public void doShutdown() {
      Job job = this.timeoutCheckLoop;
      if (this.timeoutCheckLoop == null) {
         Intrinsics.throwUninitializedPropertyAccessException("timeoutCheckLoop");
         job = null;
      }

      KotlinBruecke.Job_DefaultImpls_cancel$default(job, null, 1, null);
      job = this.retryLoop;
      if (this.retryLoop == null) {
         Intrinsics.throwUninitializedPropertyAccessException("retryLoop");
         job = null;
      }

      KotlinBruecke.Job_DefaultImpls_cancel$default(job, null, 1, null);
      KotlinBruecke.BuildersKt_runBlocking$default(null, new UsbGateway.doShutdown$1(this, null), 1, null);
   }

   @Nullable
   @Override
   public Object handleMessageFromBroker(@NotNull Message message, @NotNull Continuation<? super Unit> completion) {
      UsbGateway.handleMessageFromBroker$1 $continuation;
      label43: {
         if (completion instanceof UsbGateway.handleMessageFromBroker$1) {
            $continuation = (UsbGateway.handleMessageFromBroker$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label43;
            }
         }

         $continuation = new UsbGateway.handleMessageFromBroker$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            if (!(message instanceof SubscribeMessage)) {
               this.sendMessageToUsb(message);
               return Unit.INSTANCE;
            }

            this.subscriptions.add((SubscribeMessage)message);
            LOGGER.debug("registered subscription, total: {}", Boxing.boxInt(this.subscriptions.size()));
            if (this.brcConnected) {
               SubscriptionRetrier retrier = this.subscriptionRetrier;
               SubscribeMessage subscribeMessage = (SubscribeMessage)message;
               $continuation.L$0 = this;
               $continuation.L$1 = message;
               $continuation.label = 1;
               if (retrier.processSubscriptionMessage(subscribeMessage, $continuation) == suspended) {
                  return suspended;
               }
            }
            break;
         case 1:
            message = (Message)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Broker messageBroker = this.broker;
      Message responseMessage = ((SubscribeMessage)message).createResponse(ResponseMessageStatusCode.SUCCESS);
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      return messageBroker.handleMessageFromGateway(responseMessage, $continuation) == suspended ? suspended : Unit.INSTANCE;
   }

   public final void sendMessageToUsb(@NotNull Message message) {
      Intrinsics.checkNotNullParameter(message, "message");
      if (this.brcConnected) {
         MessagebusLogger logger = this.messagebusLogger;
         if (this.messagebusLogger == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messagebusLogger");
            logger = null;
         }

         logger.logSendData(message);
         List bytes = MessageEncodingKt.encodeMessage$default(message, null, 1, null);
         int index = 0;
         int size = bytes.size();
         byte[] rawBytes = new byte[size];

         while (index < size) {
            int currentIndex = index;
            rawBytes[currentIndex] = KotlinBruecke.UByte_unbox$impl((UByte)bytes.get(currentIndex));
            index++;
         }

         byte[] byteMessage = rawBytes;
         McspDataChannel dataChannel = this.channel;
         if (this.channel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            dataChannel = null;
         }

         dataChannel.sendData(byteMessage);
      }
   }

   private final void renewSubscriptions() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new UsbGateway.renewSubscriptions$1(this, null), 3, null);
   }

   private final void handleMessageFromUsb(byte[] messageBuffer) {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new UsbGateway.handleMessageFromUsb$1(messageBuffer, this, null), 3, null);
   }

   // REKONSTRUIERT aus Bytecode (rein technisch, ändert das Verhalten nicht):
   // Kotlin ruft decodeToMessage ohne @Throws auf; die InvalidProtocolBufferException entsteht tiefer
   // (Protobuf-Parser). Der Original-Bytecode von handleMessageFromUsb$1 fängt sie aber (Exception-Tabelle
   // 93-108 -> 111). Der Wrapper deklariert sie, damit dieser catch-Block in Java übersetzbar bleibt.
   private static Message decodeToMessage$default(List bytes, Function3 decodePayload) throws InvalidProtocolBufferException {
      return MessageDecodingKt.decodeToMessage$default(bytes, decodePayload, null, 2, null);
   }

   public static final void access$setBrcConnected$p(UsbGateway $this, boolean $set$$$) {
      $this.brcConnected = $set$$$;
   }

   public static final SubscriptionRetrier access$getSubscriptionRetrier$p(UsbGateway $this) {
      return $this.subscriptionRetrier;
   }

   public static final boolean access$getBrcConnected$p(UsbGateway $this) {
      return $this.brcConnected;
   }

   public static final void access$renewSubscriptions(UsbGateway $this) {
      $this.renewSubscriptions();
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   private static final Logger access$getLOGGER$cp$UsbGateway() {
      return LOGGER;
   }

   public static final Job access$getTimeoutCheckLoop$p(UsbGateway $this) {
      return $this.timeoutCheckLoop;
   }

   public static final Job access$getRetryLoop$p(UsbGateway $this) {
      return $this.retryLoop;
   }

   public static final Settings access$getSettings$p(UsbGateway $this) {
      return $this.settings;
   }

   public static final Set access$getSubscriptions$p(UsbGateway $this) {
      return $this.subscriptions;
   }

   public static final MessagebusLogger access$getMessagebusLogger$p(UsbGateway $this) {
      return $this.messagebusLogger;
   }

   public static final Broker access$getBroker$p(UsbGateway $this) {
      return $this.broker;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "USB_GATEWAY",
            "",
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

   @DebugMetadata(
      f = "UsbGateway.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.UsbGateway$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<Object, Object, Object> {  // Typargumente angepasst (Original generisch)
      int label;
      boolean Z$0;
      final UsbGateway this$0;

      doInit$2(UsbGateway $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               UsbGateway.access$setBrcConnected$p(this.this$0, it);
               SubscriptionRetrier retrier = UsbGateway.access$getSubscriptionRetrier$p(this.this$0);
               int sequence = retrier.getBrcConnectSequence();
               retrier.setBrcConnectSequence(sequence + 1);
               if (UsbGateway.access$getBrcConnected$p(this.this$0)) {
                  UsbGateway.access$renewSubscriptions(this.this$0);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         UsbGateway.doInit$2 continuation = new UsbGateway.doInit$2(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((UsbGateway.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue(), ((kotlin.coroutines.Continuation)p2));
      }
   }

   @DebugMetadata(
      f = "UsbGateway.kt",
      l = 109,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.UsbGateway$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doInit$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final UsbGateway this$0;

      doInit$3(UsbGateway $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Duplicated exception handlers to handle obfuscated exceptions
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;

               SubscriptionRetrier retrier;
               Object timeoutResult;
               try {
                  retrier = UsbGateway.access$getSubscriptionRetrier$p(this.this$0);
                  Continuation continuation = this;
                  this.label = 1;
                  // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT auf
                  // SubscriptionRetrier gecastet (Original: 62: invokevirtual timeoutCheckLoop;
                  // 65: dup; 66: aload 4; 68: if_acmpne 80 - kein checkcast).
                  timeoutResult = retrier.timeoutCheckLoop($this$launch, continuation);
               } catch (CancellationException timeoutCancellation) {
                  return Unit.INSTANCE;
               } catch (Throwable e) {
                  UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in timeout check loop", e);
                  return Unit.INSTANCE;
               }

               if (timeoutResult == suspended) {
                  return suspended;
               }
               break;
            case 1:
               try {
                  ResultKt.throwOnFailure($result);
                  break;
               } catch (CancellationException cancellation) {
               } catch (Throwable error) {
                  UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in timeout check loop", error);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            ;
         } catch (CancellationException outerCancellation) {
         } catch (Throwable outerError) {
            UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in timeout check loop", outerError);
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         UsbGateway.doInit$3 continuation = new UsbGateway.doInit$3(this.this$0, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((UsbGateway.doInit$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "UsbGateway.kt",
      l = 117,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.UsbGateway$doInit$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doInit$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final UsbGateway this$0;

      doInit$4(UsbGateway $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Duplicated exception handlers to handle obfuscated exceptions
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);

               SubscriptionRetrier retrier;
               Object subscriptionResult;
               try {
                  retrier = UsbGateway.access$getSubscriptionRetrier$p(this.this$0);
                  Continuation continuation = this;
                  this.label = 1;
                  // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT auf
                  // SubscriptionRetrier gecastet (Original: 53: invokevirtual subscriptionLoop;
                  // 56: dup; 57: aload 3; 58: if_acmpne 69 - kein checkcast).
                  subscriptionResult = retrier.subscriptionLoop(continuation);
               } catch (CancellationException subscriptionCancellation) {
                  return Unit.INSTANCE;
               } catch (Throwable e) {
                  UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in subscription processing loop", e);
                  return Unit.INSTANCE;
               }

               if (subscriptionResult == suspended) {
                  return suspended;
               }
               break;
            case 1:
               try {
                  ResultKt.throwOnFailure($result);
                  break;
               } catch (CancellationException cancellation) {
               } catch (Throwable error) {
                  UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in subscription processing loop", error);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            ;
         } catch (CancellationException outerCancellation) {
         } catch (Throwable outerError) {
            UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in subscription processing loop", outerError);
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new UsbGateway.doInit$4(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((UsbGateway.doInit$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "UsbGateway.kt",
      l = {129, 130},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.UsbGateway$doShutdown$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doShutdown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final UsbGateway this$0;

      doShutdown$1(UsbGateway $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Job timeoutJob = UsbGateway.access$getTimeoutCheckLoop$p(this.this$0);
               if (timeoutJob == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("timeoutCheckLoop");
                  timeoutJob = null;
               }

               Continuation timeoutContinuation = this;
               this.label = 1;
               if (timeoutJob.join(timeoutContinuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            case 2:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Job retryJob = UsbGateway.access$getRetryLoop$p(this.this$0);
         if (retryJob == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryLoop");
            retryJob = null;
         }

         Continuation retryContinuation = this;
         this.label = 2;
         return retryJob.join(retryContinuation) == suspended ? suspended : Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new UsbGateway.doShutdown$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((UsbGateway.doShutdown$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "UsbGateway.kt",
      l = {139, 141},
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "message"},
      m = "handleMessageFromBroker",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.UsbGateway"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class handleMessageFromBroker$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final UsbGateway this$0;
      int label;

      handleMessageFromBroker$1(UsbGateway this$0, Continuation $completion) {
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
      f = "UsbGateway.kt",
      l = {220, 225},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.UsbGateway$handleMessageFromUsb$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class handleMessageFromUsb$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final byte[] $messageBuffer;
      final UsbGateway this$0;

      handleMessageFromUsb$1(byte[] $messageBuffer, UsbGateway $receiver, Continuation $completion) {
         super(2, $completion);
         this.$messageBuffer = $messageBuffer;
         this.this$0 = $receiver;
      }

      // REKONSTRUIERT aus Bytecode (Vineflower-Fassung verlor Variablen/Ablauf). Ausnahmebereich wie im Original:
      // alles nach throwOnFailure (Zustand 0) bzw. inkl. throwOnFailure (Zustände 1/2) -> Log "Error in handling message from USB".
      // Auffällig (Bosch-Logik, unverändert): SubscribeResponseMessage geht nur an den SubscriptionRetrier, NICHT an den Broker;
      // NotifyMessage mit Payload-Dekodierfehler wird verworfen ("Dropping notify").
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int entry = this.label;
         switch (entry) {
            case 0:
               ResultKt.throwOnFailure($result);
               break;
            case 1:
            case 2:
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            if (entry == 1 || entry == 2) {
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            }

            byte[] mb0 = this.$messageBuffer;
            UsbGateway.access$getLOGGER$cp$UsbGateway().trace("{}", ByteUtils.lazyString(() -> UsbGateway.handleMessageFromUsb$1.invokeSuspend$lambda$0(mb0)));
            byte[] messageCopy = Arrays.copyOf(this.$messageBuffer, this.$messageBuffer.length);
            Intrinsics.checkNotNullExpressionValue(messageCopy, "copyOf(this, size)");
            List bytes = CollectionsKt.toList(KotlinBruecke.UByteArray_box$impl(KotlinBruecke.UByteArray_constructor$impl(messageCopy)));

            Message message;
            try {
               message = UsbGateway.decodeToMessage$default(bytes, UsbGateway.handleMessageFromUsb$1.$2.INSTANCE);
            } catch (InvalidProtocolBufferException e) {
               byte[] mb1 = this.$messageBuffer;
               UsbGateway.access$getLOGGER$cp$UsbGateway()
                  .error(
                     "Error in decoding message from USB: 0x{}: {}",
                     ByteUtils.lazyString(() -> UsbGateway.handleMessageFromUsb$1.invokeSuspend$lambda$1(mb1)),
                     e.getMessage()
                  );
               message = MessageDecodingKt.decodeToMessage(bytes, UsbGateway.handleMessageFromUsb$1.$4.INSTANCE, UsbGateway.handleMessageFromUsb$1.$5.INSTANCE);
               Message decodedMessage = message;
               if (decodedMessage == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("message");
                  decodedMessage = null;
               }

               Message malformedMessage;
               if (decodedMessage instanceof ReadResponseMessage) {
                  malformedMessage = ReadResponseMessage.copy$VCFxOWM$default((ReadResponseMessage)message, null, null, ResponseMessageStatusCode.MALFORMED, (byte)0, null, 27, null);
               } else if (decodedMessage instanceof RpcResponseMessage) {
                  malformedMessage = RpcResponseMessage.copy$VCFxOWM$default((RpcResponseMessage)message, null, null, null, (byte)0, ResponseMessageStatusCode.MALFORMED, 15, null);
               } else {
                  if (decodedMessage instanceof WriteMessage) {
                     String writeMalformedReason = "answer to usb with malformed";
                     throw new NotImplementedError("An operation is not implemented: " + writeMalformedReason);
                  }

                  if (decodedMessage instanceof RpcCallMessage) {
                     String rpcMalformedReason = "answer to usb with malformed";
                     throw new NotImplementedError("An operation is not implemented: " + rpcMalformedReason);
                  }

                  if (decodedMessage instanceof NotifyMessage) {
                     UsbGateway.access$getLOGGER$cp$UsbGateway().warn("Dropping notify {}", message);
                     return Unit.INSTANCE;
                  }

                  throw new IllegalStateException("non-payloaded message threw InvalidProtocolBufferException during decoding", (Throwable)e);
               }

               message = malformedMessage;
            }

            Logger logger = UsbGateway.access$getLOGGER$cp$UsbGateway();
            Message tracedMessage = message;
            if (tracedMessage == null) {
               Intrinsics.throwUninitializedPropertyAccessException("message");
               tracedMessage = null;
            }

            logger.trace(tracedMessage.toString());
            if (message instanceof ResponseMessage && ((ResponseMessage)message).getStatusCode() != ResponseMessageStatusCode.SUCCESS) {
               UsbGateway.access$getLOGGER$cp$UsbGateway().error("Got error {} ({})", ((ResponseMessage)message).getStatusCode(), message);
            }

            if (message instanceof SubscribeResponseMessage) {
               SubscriptionRetrier retrier = UsbGateway.access$getSubscriptionRetrier$p(this.this$0);
               SubscribeResponseMessage subscribeResponse = (SubscribeResponseMessage)message;
               Continuation subscribeContinuation = this;
               this.label = 1;
               if (retrier.handleSubscribeResponse(subscribeResponse, subscribeContinuation) == suspended) {
                  return suspended;
               }

               return Unit.INSTANCE;
            }

            UsbGateway.access$getLOGGER$cp$UsbGateway().trace("Received message: {}", message);
            MessagebusLogger busLogger = UsbGateway.access$getMessagebusLogger$p(this.this$0);
            if (busLogger == null) {
               Intrinsics.throwUninitializedPropertyAccessException("messagebusLogger");
               busLogger = null;
            }

            busLogger.logRecvData(message);
            Broker messageBroker = UsbGateway.access$getBroker$p(this.this$0);
            Continuation continuation = this;
            this.label = 2;
            if (messageBroker.handleMessageFromGateway(message, continuation) == suspended) {
               return suspended;
            }
         } catch (Throwable e) {
            byte[] mb2 = this.$messageBuffer;
            UsbGateway.access$getLOGGER$cp$UsbGateway()
               .error("Error in handling message from USB: 0x{}", ByteUtils.lazyString(() -> UsbGateway.handleMessageFromUsb$1.invokeSuspend$lambda$2(mb2)), e);
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new UsbGateway.handleMessageFromUsb$1(this.$messageBuffer, this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((UsbGateway.handleMessageFromUsb$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final String invokeSuspend$lambda$0(byte[] $messageBuffer) {
         return ByteUtils.bytesToHex($messageBuffer);
      }

      private static final String invokeSuspend$lambda$1(byte[] $messageBuffer) {
         return HexFormat.of().formatHex($messageBuffer);
      }

      private static final String invokeSuspend$lambda$2(byte[] $messageBuffer) {
         return HexFormat.of().formatHex($messageBuffer);
      }

      // REKONSTRUIERT aus Bytecode (handleMessageFromUsb$1$$2: Kotlin-Funktionsreferenz ::decodePayload, fehlte im Decompilat)
      static final class $2 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function3 {
         public static final UsbGateway.handleMessageFromUsb$1.$2 INSTANCE = new UsbGateway.handleMessageFromUsb$1.$2();

         $2() {
            super(3, com.bosch.ebike.messagebus.message.PayloadKt.class, "decodePayload", "decodePayload(Lcom/bosch/ebike/messagebus/internal/Address;Z[B)Lcom/google/protobuf/MessageLite;", 1);
         }

         @NotNull
         public final MessageLite invoke(@NotNull Address p0, boolean p1, @NotNull byte[] p2) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            return com.bosch.ebike.messagebus.message.PayloadKt.decodePayload(p0, p1, p2);
         }

         @Override
         public Object invoke(Object p1, Object p2, Object p3) {
            return this.invoke((Address)p1, ((Boolean)p2).booleanValue(), (byte[])p3);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n\u00a2\u0006\u0002\b\b",
         d2 = {
               "<anonymous>",
               "Lcom/google/protobuf/MessageLite;",
               "<anonymous parameter 0>",
               "Lcom/bosch/ebike/messagebus/internal/Address;",
               "<anonymous parameter 1>",
               "",
               "<anonymous parameter 2>",
               "",
               "invoke"
         }
      )
      static final class $4 extends Lambda implements Function3 {  // Typargumente angepasst (Original generisch)
         public static final UsbGateway.handleMessageFromUsb$1.$4 INSTANCE = new UsbGateway.handleMessageFromUsb$1.$4();

         $4() {
            super(3);
         }

         @NotNull
         public final MessageLite invoke(@NotNull Address address, boolean isResponse, @NotNull byte[] payload) {
            Intrinsics.checkNotNullParameter(address, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(payload, "<anonymous parameter 2>");
            Int8Message int8Message = Int8Message.newBuilder().build();
            Intrinsics.checkNotNullExpressionValue(int8Message, "newBuilder().build()");
            return int8Message;
         }

         // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
         @Override
         public Object invoke(Object p1, Object p2, Object p3) {
            return this.invoke(((com.bosch.ebike.messagebus.internal.Address)p1), ((java.lang.Boolean)p2).booleanValue(), ((byte[])p3));
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {"<anonymous>", "", "it", "Lcom/google/protobuf/MessageLite;", "invoke"}
      )
      static final class $5 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
         public static final UsbGateway.handleMessageFromUsb$1.$5 INSTANCE = new UsbGateway.handleMessageFromUsb$1.$5();

         $5() {
            super(1);
         }

         public final void invoke(@NotNull MessageLite it) {
            Intrinsics.checkNotNullParameter(it, "it");
         }

         // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
         @Override
         public Object invoke(Object p1) {
            this.invoke(((com.google.protobuf.MessageLite)p1));
            return kotlin.Unit.INSTANCE;
         }
      }
   }

   @DebugMetadata(
      f = "UsbGateway.kt",
      l = {160, 168},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.UsbGateway$renewSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class renewSubscriptions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      Object L$0;
      Object L$1;
      int label;
      final UsbGateway this$0;

      renewSubscriptions$1(UsbGateway $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         // REKONSTRUIERT aus Bytecode
         // Zustandsautomat von renewSubscriptions$1.invokeSuspend (Original: UsbGateway.kt, Zeilen 157-178).
         // Zustand 0 (Start): throwOnFailure (36) -> Verzoegerung (Settings-BikeDelaySubscriptions, 41-75) ->
         //                Snapshot der Subscriptions (synchronized, 92-188) -> Sende-Schleife (197-345).
         // Zustand 1: nach der Verzoegerung fortgesetzt (Label-Sprung 85): throwOnFailure (87), dann Snapshot.
         // Zustand 2: mitten in der Sende-Schleife fortgesetzt (Label-Sprung 283): Iterator und this$0 stehen
         //             in L$1/L$0 (Wiederherstellung 289-305), danach throwOnFailure (309).
         // Ausnahmebehandlung wie im Original-Bytecode:
         //   aeusseres try/catch (Throwable) -> "Error in renew subscriptions"
         //   inneres try/catch (Throwable)  -> "Error in sending subscription"
         // Exception-Regionen des Originals:
         //   [ 40, 76) -> aeusserer Handler (Verzoegerung)
         //   [ 85,274) -> aeusserer Handler (Snapshot, Schleifenkopf, Aufruf)
         //   [238,274) -> innerer Handler (processSubscriptionMessage)
         //   [307,314) -> innerer Handler (Wiederaufnahme Zustand 2, Offset 309)
         //   [307,356) -> aeusserer Handler (Rest ab Wiederaufnahme)
         // Die throwOnFailure-Pruefung gehoert NUR zum Wiederaufnahmepfad (Offset 87 bzw. 309).
         // Nach dem nicht suspendierenden delay (Offset 76-91) wird das Ergebnis nur verworfen (pop) -
         // dort steht im Original keine throwOnFailure. Ebenso steht nach dem nicht suspendierenden
         // processSubscriptionMessage keine throwOnFailure (Offset 274-314: pop, dann "done.").
         // Logtexte und Reihenfolge unveraendert: "sending {} subscribe requests", "sending {} to queue...",
         // "done.", "All subscribe requests sent", "Error in sending subscription", "Error in renew subscriptions".
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int entry = this.label;
         if (entry != 0 && entry != 1 && entry != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         // Zustand 2: Iterator und this$0 aus den Feldern wiederherstellen (Bytecode 289-305)
         Iterator<SubscribeMessage> iterator = null;
         UsbGateway gateway = this.this$0;
         if (entry == 2) {
            iterator = (Iterator<SubscribeMessage>)this.L$1;
            gateway = (UsbGateway)this.L$0;
         }

         if (entry == 0) {
            // Bytecode 36: throwOnFailure liegt vor dem aeusseren try
            ResultKt.throwOnFailure($result);
         }

         try {
            if (entry == 2) {
               // Bytecode 283-313: Wiederaufnahme in der Sende-Schleife. Der Wiederaufnahmepunkt
               // liegt in der Exception-Region 307-314 -> innerer Handler (317)
               // ("Error in sending subscription"); danach "done." (331) und weiter mit dem
               // naechsten Element der Schleife.
               try {
                  ResultKt.throwOnFailure($result);   // Bytecode 309
               } catch (Throwable e) {
                  UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in sending subscription", e);
               }

               UsbGateway.access$getLOGGER$cp$UsbGateway().trace("done.");   // Bytecode 331
            }

            if (entry == 0) {
               // Bytecode 41-75: eigene Verzoegerung aus der Einstellung
               long ownDelay = ((Number)UsbGateway.access$getSettings$p(gateway).get(Bes3CommunicationSetting.BikeDelaySubscriptions)).longValue();
               this.label = 1;
               Object delayResult = DelayKt.delay(ownDelay, (Continuation)this);
               if (delayResult == suspended) {
                  return suspended;
               }

               // Bytecode 76-91: das Ergebnis der nicht suspendierenden Verzoegerung wird verworfen
               // (pop). Eine throwOnFailure steht hier NICHT - sie folgt nur beim Wiederaufnahme-
               // pfad (Zustand 1) direkt darunter.
            } else if (entry == 1) {
               // Bytecode 85-91: Fortsetzung nach der Verzoegerung, Ergebnis pruefen
               ResultKt.throwOnFailure($result);   // Bytecode 87
            }

            if (entry != 2) {
               // Bytecode 92-188: Snapshot der Subscriptions unter dem Monitor der Subscription-Menge
               Set<SubscribeMessage> subscriptionSet = UsbGateway.access$getSubscriptions$p(gateway);
               Object monitor = subscriptionSet;
               ArrayList<SubscribeMessage> subscriptionSnapshot;
               synchronized (monitor) {
                  UsbGateway.access$getLOGGER$cp$UsbGateway().debug("sending {} subscribe requests", Boxing.boxInt(subscriptionSet.size()));
                  subscriptionSnapshot = new ArrayList<SubscribeMessage>(subscriptionSet);
               }

               iterator = subscriptionSnapshot.iterator();
            }

            while (iterator.hasNext()) {
               // Bytecode 207-221
               SubscribeMessage it = (SubscribeMessage)iterator.next();

               // Bytecode 226-235: liegt ausserhalb des inneren try
               UsbGateway.access$getLOGGER$cp$UsbGateway().debug("sending {} to queue...", it);

               try {
                  // Bytecode 239-248
                  SubscriptionRetrier retrier = UsbGateway.access$getSubscriptionRetrier$p(gateway);
                  Intrinsics.checkNotNullExpressionValue(it, "it");
                  this.L$0 = gateway;
                  this.L$1 = iterator;
                  this.label = 2;
                  Object processResult = retrier.processSubscriptionMessage(it, (Continuation)this);
                  if (processResult == suspended) {
                     return suspended;
                  }

                  // Bytecode 313/314: Ergebnis verwerfen, direkt weiter zu "done." (331).
                  // Der Original-Bytecode prueft hier KEIN throwOnFailure - die Pruefung des
                  // Ergebnisses steht nur im Wiederaufnahmepunkt (Offset 309, Zustand 2, oben).
                  // Eine throwOnFailure an dieser Stelle wuerde bei einem Wiederaufnahme-Fehler
                  // ein zweites "Error in sending subscription" loggen.
               } catch (Throwable e) {
                  // Bytecode 317-330
                  UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in sending subscription", e);
               }

               UsbGateway.access$getLOGGER$cp$UsbGateway().trace("done.");   // Bytecode 331
            }

            UsbGateway.access$getLOGGER$cp$UsbGateway().trace("All subscribe requests sent");   // Bytecode 346
         } catch (Throwable e) {
            // Bytecode 359-370
            UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in renew subscriptions", e);
         }

         return Unit.INSTANCE;   // Bytecode 371-374
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new UsbGateway.renewSubscriptions$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((UsbGateway.renewSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
