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
import java.util.Arrays;
import java.util.Collections;
import java.util.HexFormat;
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
      Set var10001 = Collections.synchronizedSet(new LinkedHashSet());
      Intrinsics.checkNotNullExpressionValue(var10001, "synchronizedSet(mutableSetOf())");
      this.subscriptions = var10001;
   }

   @NotNull
   @Override
   public Address getAddress() {
      return BoschDiagnoseAppGatewaysAddresses.E_BIKE.getAddress();
   }

   @Override
   protected void doInit() {
      this.messagebusLogger = new MessagebusLogger(this.getScope());
      MessagebusLogger var10000 = this.messagebusLogger;
      if (this.messagebusLogger == null) {
         Intrinsics.throwUninitializedPropertyAccessException("messagebusLogger");
         var10000 = null;
      }

      var10000.init(this.settings.get(Bes3CommunicationSetting.EnableMessagebusLogging));
      this.channel = this.mcspService.getMessageBusChannel();
      McspDataChannel var1 = this.channel;
      if (this.channel == null) {
         Intrinsics.throwUninitializedPropertyAccessException("channel");
         var1 = null;
      }

      var1.addReceiver(this, this::handleMessageFromUsb);
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.buffer(this.mcspService.getConnected(), 2, BufferOverflow.DROP_OLDEST), new UsbGateway.doInit$2(this, null)), this.getScope()
      );
      this.subscriptionRetrier.setUsbGateway(this);
      this.timeoutCheckLoop = KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new UsbGateway.doInit$3(this, null), 3, null);
      this.retryLoop = KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new UsbGateway.doInit$4(this, null), 3, null);
   }

   @Override
   public void doShutdown() {
      Job var10000 = this.timeoutCheckLoop;
      if (this.timeoutCheckLoop == null) {
         Intrinsics.throwUninitializedPropertyAccessException("timeoutCheckLoop");
         var10000 = null;
      }

      KotlinBruecke.Job_DefaultImpls_cancel$default(var10000, null, 1, null);
      var10000 = this.retryLoop;
      if (this.retryLoop == null) {
         Intrinsics.throwUninitializedPropertyAccessException("retryLoop");
         var10000 = null;
      }

      KotlinBruecke.Job_DefaultImpls_cancel$default(var10000, null, 1, null);
      KotlinBruecke.BuildersKt_runBlocking$default(null, new UsbGateway.doShutdown$1(this, null), 1, null);
   }

   @Nullable
   @Override
   public Object handleMessageFromBroker(@NotNull Message message, @NotNull Continuation<? super Unit> var2) {
      UsbGateway.handleMessageFromBroker$1 $continuation;
      label43: {
         if (var2 instanceof UsbGateway.handleMessageFromBroker$1) {
            $continuation = (UsbGateway.handleMessageFromBroker$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label43;
            }
         }

         $continuation = new UsbGateway.handleMessageFromBroker$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            if (!(message instanceof SubscribeMessage)) {
               this.sendMessageToUsb(message);
               return Unit.INSTANCE;
            }

            this.subscriptions.add(message);
            LOGGER.debug("registered subscription, total: {}", Boxing.boxInt(this.subscriptions.size()));
            if (this.brcConnected) {
               SubscriptionRetrier var10000 = this.subscriptionRetrier;
               SubscribeMessage var10001 = (SubscribeMessage)message;
               $continuation.L$0 = this;
               $continuation.L$1 = message;
               $continuation.label = 1;
               if (var10000.processSubscriptionMessage(var10001, $continuation) == var5) {
                  return var5;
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

      Broker var6 = this.broker;
      Message var7 = ((SubscribeMessage)message).createResponse(ResponseMessageStatusCode.SUCCESS);
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      return var6.handleMessageFromGateway(var7, $continuation) == var5 ? var5 : Unit.INSTANCE;
   }

   public final void sendMessageToUsb(@NotNull Message message) {
      Intrinsics.checkNotNullParameter(message, "message");
      if (this.brcConnected) {
         MessagebusLogger var10000 = this.messagebusLogger;
         if (this.messagebusLogger == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messagebusLogger");
            var10000 = null;
         }

         var10000.logSendData(message);
         List bytes = MessageEncodingKt.encodeMessage$default(message, null, 1, null);
         int var4 = 0;
         int var5 = bytes.size();
         byte[] var6 = new byte[var5];

         while (var4 < var5) {
            int var7 = var4;
            var6[var7] = KotlinBruecke.UByte_unbox$impl((UByte)bytes.get(var7));
            var4++;
         }

         byte[] byteMessage = var6;
         McspDataChannel var8 = this.channel;
         if (this.channel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            var8 = null;
         }

         var8.sendData(byteMessage);
      }
   }

   private final void renewSubscriptions() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new UsbGateway.renewSubscriptions$1(this, null), 3, null);
   }

   private final void handleMessageFromUsb(byte[] messageBuffer) {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new UsbGateway.handleMessageFromUsb$1(messageBuffer, this, null), 3, null);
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
               SubscriptionRetrier var3 = UsbGateway.access$getSubscriptionRetrier$p(this.this$0);
               int var4 = var3.getBrcConnectSequence();
               var3.setBrcConnectSequence(var4 + 1);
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
         UsbGateway.doInit$2 var3 = new UsbGateway.doInit$2(this.this$0, $completion);
         var3.Z$0 = (Boolean)value;
         return var3;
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
         Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;

               SubscriptionRetrier var11;
               try {
                  var11 = UsbGateway.access$getSubscriptionRetrier$p(this.this$0);
                  Continuation var10002 = this;
                  this.label = 1;
                  var11 = (SubscriptionRetrier)var11.timeoutCheckLoop($this$launch, var10002);
               } catch (CancellationException var7) {
                  return Unit.INSTANCE;
               } catch (Throwable e) {
                  UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in timeout check loop", e);
                  return Unit.INSTANCE;
               }

               if (var11 == var4) {
                  return var4;
               }
               break;
            case 1:
               try {
                  ResultKt.throwOnFailure($result);
                  break;
               } catch (CancellationException var9) {
               } catch (Throwable var10) {
                  UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in timeout check loop", var10);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            ;
         } catch (CancellationException var5) {
         } catch (Throwable var6) {
            UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in timeout check loop", var6);
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         UsbGateway.doInit$3 var3 = new UsbGateway.doInit$3(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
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
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);

               SubscriptionRetrier var10;
               try {
                  var10 = UsbGateway.access$getSubscriptionRetrier$p(this.this$0);
                  Continuation var10001 = this;
                  this.label = 1;
                  var10 = (SubscriptionRetrier)var10.subscriptionLoop(var10001);
               } catch (CancellationException var6) {
                  return Unit.INSTANCE;
               } catch (Throwable e) {
                  UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in subscription processing loop", e);
                  return Unit.INSTANCE;
               }

               if (var10 == var3) {
                  return var3;
               }
               break;
            case 1:
               try {
                  ResultKt.throwOnFailure($result);
                  break;
               } catch (CancellationException var8) {
               } catch (Throwable var9) {
                  UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in subscription processing loop", var9);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            ;
         } catch (CancellationException var4) {
         } catch (Throwable var5) {
            UsbGateway.access$getLOGGER$cp$UsbGateway().error("Error in subscription processing loop", var5);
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
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Job var10000 = UsbGateway.access$getTimeoutCheckLoop$p(this.this$0);
               if (var10000 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("timeoutCheckLoop");
                  var10000 = null;
               }

               Continuation var10001 = this;
               this.label = 1;
               if (var10000.join(var10001) == var2) {
                  return var2;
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

         Job var3 = UsbGateway.access$getRetryLoop$p(this.this$0);
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryLoop");
            var3 = null;
         }

         Continuation var4 = this;
         this.label = 2;
         return var3.join(var4) == var2 ? var2 : Unit.INSTANCE;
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

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Duplicated exception handlers to handle obfuscated exceptions
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         label105: {
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);

                  byte[] var24;
                  label110: {
                     Message message;
                     try {
                        UsbGateway.access$getLOGGER$cp$UsbGateway().trace("{}", ByteUtils.lazyString(() -> UsbGateway.handleMessageFromUsb$1.invokeSuspend$lambda$0(messageBuffer)));
                        var24 = Arrays.copyOf(this.$messageBuffer, this.$messageBuffer.length);
                        Intrinsics.checkNotNullExpressionValue(var24, "copyOf(this, size)");
                        List bytes = CollectionsKt.toList(KotlinBruecke.UByteArray_box$impl(KotlinBruecke.UByteArray_constructor$impl(var24)));

                        try {
                           message = MessageDecodingKt.decodeToMessage$default(bytes, UsbGateway.handleMessageFromUsb$1.$2.INSTANCE, null, 2, null);
                        } catch (InvalidProtocolBufferException e) {
                           UsbGateway.access$getLOGGER$cp$UsbGateway()
                              .error(
                                 "Error in decoding message from USB: 0x{}: {}",
                                 ByteUtils.lazyString(() -> UsbGateway.handleMessageFromUsb$1.invokeSuspend$lambda$1(messageBuffer)),
                                 e.getMessage()
                              );
                           message = MessageDecodingKt.decodeToMessage(
                              bytes, UsbGateway.handleMessageFromUsb$1.$4.INSTANCE, UsbGateway.handleMessageFromUsb$1.$5.INSTANCE
                           );
                           Message var17 = message;
                           if (message == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("message");
                              var17 = null;
                           }

                           Message var5 = var17;
                           Message var18;
                           if (var5 instanceof ReadResponseMessage) {
                              var18 = ReadResponseMessage.copy$VCFxOWM$default(
                                 (ReadResponseMessage)message, null, null, ResponseMessageStatusCode.MALFORMED, (byte)0, null, 27, null
                              );
                           } else {
                              if (!(var5 instanceof RpcResponseMessage)) {
                                 if (var5 instanceof WriteMessage) {
                                    String var16 = "answer to usb with malformed";
                                    throw new NotImplementedError("An operation is not implemented: " + var16);
                                 }

                                 if (var5 instanceof RpcCallMessage) {
                                    String var6 = "answer to usb with malformed";
                                    throw new NotImplementedError("An operation is not implemented: " + var6);
                                 }

                                 if (var5 instanceof NotifyMessage) {
                                    UsbGateway.access$getLOGGER$cp$UsbGateway().warn("Dropping notify {}", message);
                                    return Unit.INSTANCE;
                                 }

                                 throw new IllegalStateException("non-payloaded message threw InvalidProtocolBufferException during decoding", e);
                              }

                              var18 = RpcResponseMessage.copy$VCFxOWM$default(
                                 (RpcResponseMessage)message, null, null, null, (byte)0, ResponseMessageStatusCode.MALFORMED, 15, null
                              );
                           }

                           message = var18;
                        }

                        Logger var19 = UsbGateway.access$getLOGGER$cp$UsbGateway();
                        SubscribeResponseMessage var10001 = message;
                        if (message == null) {
                           Intrinsics.throwUninitializedPropertyAccessException("message");
                           var10001 = null;
                        }

                        var19.trace(var10001.toString());
                        if (message instanceof ResponseMessage && ((ResponseMessage)message).getStatusCode() != ResponseMessageStatusCode.SUCCESS) {
                           UsbGateway.access$getLOGGER$cp$UsbGateway().error("Got error {} ({})", ((ResponseMessage)message).getStatusCode(), message);
                        }

                        if (message instanceof SubscribeResponseMessage) {
                           SubscriptionRetrier var23 = UsbGateway.access$getSubscriptionRetrier$p(this.this$0);
                           var10001 = (SubscribeResponseMessage)message;
                           Continuation var26 = this;
                           this.label = 1;
                           var24 = (byte[])var23.handleSubscribeResponse(var10001, var26);
                           break label110;
                        }
                     } catch (Throwable e) {
                        UsbGateway.access$getLOGGER$cp$UsbGateway()
                           .error(
                              "Error in handling message from USB: 0x{}", ByteUtils.lazyString(() -> UsbGateway.handleMessageFromUsb$1.invokeSuspend$lambda$2(messageBuffer)), e
                           );
                        return Unit.INSTANCE;
                     }

                     try {
                        UsbGateway.access$getLOGGER$cp$UsbGateway().trace("Received message: {}", message);
                        MessagebusLogger var20 = UsbGateway.access$getMessagebusLogger$p(this.this$0);
                        if (var20 == null) {
                           Intrinsics.throwUninitializedPropertyAccessException("messagebusLogger");
                           var20 = null;
                        }

                        var20.logRecvData(message);
                        Broker var21 = UsbGateway.access$getBroker$p(this.this$0);
                        Continuation var10002 = this;
                        this.label = 2;
                        var24 = (byte[])var21.handleMessageFromGateway(message, var10002);
                     } catch (Throwable var12) {
                        UsbGateway.access$getLOGGER$cp$UsbGateway()
                           .error(
                              "Error in handling message from USB: 0x{}",
                              ByteUtils.lazyString(() -> UsbGateway.handleMessageFromUsb$1.invokeSuspend$lambda$2(messageBuffer)),
                              var12
                           );
                        return Unit.INSTANCE;
                     }

                     if (var24 == var7) {
                        return var7;
                     }
                     break label105;
                  }

                  if (var24 == var7) {
                     return var7;
                  }
                  break;
               case 1:
                  try {
                     ResultKt.throwOnFailure($result);
                     break;
                  } catch (Throwable var10) {
                     UsbGateway.access$getLOGGER$cp$UsbGateway()
                        .error(
                           "Error in handling message from USB: 0x{}", ByteUtils.lazyString(() -> UsbGateway.handleMessageFromUsb$1.invokeSuspend$lambda$2(messageBuffer)), var10
                        );
                     return Unit.INSTANCE;
                  }
               case 2:
                  try {
                     ResultKt.throwOnFailure($result);
                     break label105;
                  } catch (Throwable var11) {
                     UsbGateway.access$getLOGGER$cp$UsbGateway()
                        .error(
                           "Error in handling message from USB: 0x{}", ByteUtils.lazyString(() -> UsbGateway.handleMessageFromUsb$1.invokeSuspend$lambda$2(messageBuffer)), var11
                        );
                     return Unit.INSTANCE;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               return Unit.INSTANCE;
            } catch (Throwable var9) {
               UsbGateway.access$getLOGGER$cp$UsbGateway()
                  .error("Error in handling message from USB: 0x{}", ByteUtils.lazyString(() -> UsbGateway.handleMessageFromUsb$1.invokeSuspend$lambda$2(messageBuffer)), var9);
               return Unit.INSTANCE;
            }
         }

         try {
            ;
         } catch (Throwable var8) {
            UsbGateway.access$getLOGGER$cp$UsbGateway()
               .error("Error in handling message from USB: 0x{}", ByteUtils.lazyString(() -> UsbGateway.handleMessageFromUsb$1.invokeSuspend$lambda$2(messageBuffer)), var8);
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
         public final MessageLite invoke(@NotNull Address var1, boolean var2, @NotNull byte[] var3) {
            Intrinsics.checkNotNullParameter(var1, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(var3, "<anonymous parameter 2>");
            Int8Message var10000 = Int8Message.newBuilder().build();
            Intrinsics.checkNotNullExpressionValue(var10000, "newBuilder().build()");
            return var10000;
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
      public final Object invokeSuspend(@NotNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
         //
         // Bytecode:
         // 000: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
         // 003: astore 12
         // 005: aload 0
         // 006: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$renewSubscriptions$1.label I
         // 009: tableswitch 366 0 2 27 76 274
         // 024: aload 1
         // 025: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
         // 028: nop
         // 029: aload 0
         // 02a: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$renewSubscriptions$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;
         // 02d: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway.access$getSettings$p (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;)Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;
         // 030: getstatic com/bosch/ebike/diagnostic/communication/bike3/Bes3CommunicationSetting.BikeDelaySubscriptions Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;
         // 033: invokeinterface com/bosch/ebike/diagnostic/common/common/settings/Settings.get (Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;)Ljava/lang/Object; 2
         // 038: checkcast java/lang/Number
         // 03b: invokevirtual java/lang/Number.longValue ()J
         // 03e: lstore 2
         // 03f: lload 2
         // 040: aload 0
         // 041: checkcast kotlin/coroutines/Continuation
         // 044: aload 0
         // 045: bipush 1
         // 046: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$renewSubscriptions$1.label I
         // 049: invokestatic kotlinx/coroutines/DelayKt.delay (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
         // 04c: dup
         // 04d: aload 12
         // 04f: if_acmpne 05b
         // 052: aload 12
         // 054: areturn
         // 055: nop
         // 056: aload 1
         // 057: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
         // 05a: aload 1
         // 05b: pop
         // 05c: aload 0
         // 05d: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$renewSubscriptions$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;
         // 060: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway.access$getSubscriptions$p (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;)Ljava/util/Set;
         // 063: astore 4
         // 065: aload 0
         // 066: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$renewSubscriptions$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;
         // 069: astore 5
         // 06b: aload 4
         // 06d: astore 6
         // 06f: aload 6
         // 071: monitorenter
         // 072: nop
         // 073: bipush 0
         // 074: istore 7
         // 076: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway.access$getLOGGER$cp ()Lorg/slf4j/Logger;
         // 079: ldc "sending {} subscribe requests"
         // 07b: aload 5
         // 07d: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway.access$getSubscriptions$p (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;)Ljava/util/Set;
         // 080: invokeinterface java/util/Set.size ()I 1
         // 085: invokestatic kotlin/coroutines/jvm/internal/Boxing.boxInt (I)Ljava/lang/Integer;
         // 088: invokeinterface org/slf4j/Logger.debug (Ljava/lang/String;Ljava/lang/Object;)V 3
         // 08d: new java/util/ArrayList
         // 090: dup
         // 091: aload 5
         // 093: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway.access$getSubscriptions$p (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;)Ljava/util/Set;
         // 096: checkcast java/util/Collection
         // 099: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
         // 09c: astore 7
         // 09e: aload 6
         // 0a0: monitorexit
         // 0a1: aload 7
         // 0a3: goto 0ae
         // 0a6: astore 7
         // 0a8: aload 6
         // 0aa: monitorexit
         // 0ab: aload 7
         // 0ad: athrow
         // 0ae: checkcast java/lang/Iterable
         // 0b1: astore 4
         // 0b3: aload 0
         // 0b4: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$renewSubscriptions$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;
         // 0b7: astore 5
         // 0b9: bipush 0
         // 0ba: istore 6
         // 0bc: aload 4
         // 0be: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
         // 0c3: astore 7
         // 0c5: aload 7
         // 0c7: invokeinterface java/util/Iterator.hasNext ()Z 1
         // 0cc: ifeq 159
         // 0cf: aload 7
         // 0d1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // 0d6: astore 8
         // 0d8: aload 8
         // 0da: checkcast com/bosch/ebike/messagebus/message/SubscribeMessage
         // 0dd: astore 9
         // 0df: bipush 0
         // 0e0: istore 10
         // 0e2: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway.access$getLOGGER$cp ()Lorg/slf4j/Logger;
         // 0e5: ldc "sending {} to queue..."
         // 0e7: aload 9
         // 0e9: invokeinterface org/slf4j/Logger.debug (Ljava/lang/String;Ljava/lang/Object;)V 3
         // 0ee: nop
         // 0ef: aload 5
         // 0f1: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway.access$getSubscriptionRetrier$p (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway;)Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier;
         // 0f4: aload 9
         // 0f6: ldc "it"
         // 0f8: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
         // 0fb: aload 9
         // 0fd: aload 0
         // 0fe: aload 0
         // 0ff: aload 5
         // 101: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$renewSubscriptions$1.L$0 Ljava/lang/Object;
         // 104: aload 0
         // 105: aload 7
         // 107: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$renewSubscriptions$1.L$1 Ljava/lang/Object;
         // 10a: aload 0
         // 10b: bipush 2
         // 10c: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$renewSubscriptions$1.label I
         // 10f: invokevirtual com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/SubscriptionRetrier.processSubscriptionMessage (Lcom/bosch/ebike/messagebus/message/SubscribeMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
         // 112: dup
         // 113: aload 12
         // 115: if_acmpne 139
         // 118: aload 12
         // 11a: areturn
         // 11b: bipush 0
         // 11c: istore 6
         // 11e: bipush 0
         // 11f: istore 10
         // 121: aload 0
         // 122: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$renewSubscriptions$1.L$1 Ljava/lang/Object;
         // 125: checkcast java/util/Iterator
         // 128: astore 7
         // 12a: aload 0
         // 12b: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway$renewSubscriptions$1.L$0 Ljava/lang/Object;
         // 12e: checkcast com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway
         // 131: astore 5
         // 133: nop
         // 134: aload 1
         // 135: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
         // 138: aload 1
         // 139: pop
         // 13a: goto 14b
         // 13d: astore 11
         // 13f: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway.access$getLOGGER$cp ()Lorg/slf4j/Logger;
         // 142: ldc "Error in sending subscription"
         // 144: aload 11
         // 146: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // 14b: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway.access$getLOGGER$cp ()Lorg/slf4j/Logger;
         // 14e: ldc "done."
         // 150: invokeinterface org/slf4j/Logger.trace (Ljava/lang/String;)V 2
         // 155: nop
         // 156: goto 0c5
         // 159: nop
         // 15a: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway.access$getLOGGER$cp ()Lorg/slf4j/Logger;
         // 15d: ldc "All subscribe requests sent"
         // 15f: invokeinterface org/slf4j/Logger.trace (Ljava/lang/String;)V 2
         // 164: goto 173
         // 167: astore 2
         // 168: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/UsbGateway.access$getLOGGER$cp ()Lorg/slf4j/Logger;
         // 16b: ldc "Error in renew subscriptions"
         // 16d: aload 2
         // 16e: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // 173: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 176: areturn
         // 177: new java/lang/IllegalStateException
         // 17a: dup
         // 17b: ldc "call to 'resume' before 'invoke' with coroutine"
         // 17d: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
         // 180: athrow
         // try (44 -> 61): 65 null
         // try (65 -> 66): 65 null
         // try (95 -> 113): 136 java/lang/Throwable
         // try (130 -> 135): 136 java/lang/Throwable
         // try (7 -> 23): 151 java/lang/Throwable
         // try (28 -> 113): 151 java/lang/Throwable
         // try (130 -> 150): 151 java/lang/Throwable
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
