package com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.communication.bike3.Bes3CommunicationSetting;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.Request;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.RequestSuspend;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.DataPointExtensionsKt;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.WritableDataPoint;
import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.gateway.Result;
import com.bosch.ebike.messagebus.gateway.Result.Failure;
import com.bosch.ebike.messagebus.gateway.Result.Success;
import com.bosch.ebike.messagebus.message.MessageBusException;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.sync.Semaphore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nB\u0011\b\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\u000bJ%\u0010(\u001a\u00020)\"\u0004\b\u0000\u0010*2\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H*0\u0015H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010,J\b\u0010-\u001a\u00020%H\u0014J\b\u0010.\u001a\u00020%H\u0016J\u0014\u0010/\u001a\u00020\u00122\n\u00100\u001a\u0006\u0012\u0002\b\u000301H\u0002J\u0014\u00102\u001a\u00020\u00182\n\u0010+\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0002J\u0010\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u0011H\u0002J\u0010\u00105\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u0011H\u0002J%\u00106\u001a\u00020)\"\u0004\b\u0000\u0010*2\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H*0\u0015H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010,J$\u00107\u001a\u00020%2\n\u00100\u001a\u0006\u0012\u0002\b\u0003012\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u000eH\u0002J\u0018\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020)H\u0016J;\u0010>\u001a\u00020)\"\u0004\b\u0000\u0010*2\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H*0\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u0002H*0@2\u0006\u0010A\u001a\u00020\u0018H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010BJ\u0014\u0010C\u001a\u00020%2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0002J \u0010D\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020%0E2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030GH\u0016J \u0010D\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020%0E2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0016J\u0010\u0010H\u001a\u00020)2\u0006\u0010I\u001a\u000209H\u0002R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020\"8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020%0$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020%0$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020%0$X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006K",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "io",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "default",
         "usbGateway",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/bosch/ebike/diagnostic/common/service/IService;)V",
         "(Lcom/bosch/ebike/diagnostic/common/service/IService;)V",
         "_openRequests",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "componentStates",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$Companion$ComponentState;",
         "dataQueue",
         "Lkotlinx/coroutines/channels/Channel;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;",
         "fallbackComponentState",
         "maxRetriesPerComponent",
         "",
         "maxRetriesPerRequest",
         "maximumParallelRequests",
         "Lkotlinx/coroutines/sync/Semaphore;",
         "openRequests",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getOpenRequests",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "rpcTimeoutMs",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "updateBikeRpcTimeout",
         "Lkotlin/Function1;",
         "",
         "updateMaxRetryCountPerComponent",
         "updateMaxRetryCountPerRequest",
         "dispatch",
         "",
         "T",
         "r",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "doInit",
         "doShutdown",
         "getComponentState",
         "dp",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "getConnectDelayMs",
         "getRequestDelayMs",
         "c",
         "getRpcTimeout",
         "handleRequest",
         "logDataPointReadError",
         "s",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "retries",
         "notifyConnected",
         "component",
         "connectedInApplication",
         "processResult",
         "x",
         "Lcom/bosch/ebike/messagebus/gateway/Result;",
         "startTime",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;Lcom/bosch/ebike/messagebus/gateway/Result;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "receiveInternalRequest",
         "receiveRequest",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/Request;",
         "shouldRetry",
         "statusCode",
         "Companion",
         "eds-communication-bike3"
   }
)
public final class MessageBusSchedulerServiceImpl extends AbstractService implements MessageBusSchedulerService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent.values().length];
         var0[com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent.DriveUnit.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent.RemoteControl.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent.BatteryOne.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent.BatteryTwo.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent.Mocked.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @NotNull
   public static final MessageBusSchedulerServiceImpl.Companion Companion = new MessageBusSchedulerServiceImpl.Companion(null);
   @NotNull
   private final Channel<RequestSuspend<?>> dataQueue = KotlinBruecke.ChannelKt_Channel$default(512, null, null, 6, null);
   @NotNull
   private final MessageBusSchedulerServiceImpl.Companion.ComponentState fallbackComponentState;
   @NotNull
   private final Map<MessageBusSchedulerComponent, MessageBusSchedulerServiceImpl.Companion.ComponentState> componentStates;
   @Inject
   private Settings settings;
   private long maxRetriesPerComponent;
   private long maxRetriesPerRequest;
   private long rpcTimeoutMs;
   @NotNull
   private Function1<? super Long, Unit> updateMaxRetryCountPerComponent;
   @NotNull
   private Function1<? super Long, Unit> updateMaxRetryCountPerRequest;
   @NotNull
   private Function1<? super Long, Unit> updateBikeRpcTimeout;
   private Semaphore maximumParallelRequests;
   @NotNull
   private final MutableStateFlow<Integer> _openRequests;
   private static final Logger LOGGER = LoggerFactory.getLogger(MessageBusSchedulerServiceImpl.class);
   private static final int CAPACITY = 512;
   public static final int BCM_BASE = 2560;
   public static final int BCM_MASK = 65024;
   public static final int BRC_BASE = 8192;
   public static final int BRC_MASK = 63488;
   public static final int ABS_MASK = 65024;
   public static final int ABS_BASE = 2048;
   public static final int BHU_BASE = 3072;
   public static final int BHU_MASK = 65024;
   public static final int BDU_BASE = 4096;
   public static final int BDU_MASK = 61440;
   public static final int BBP0_BASE = 0;
   public static final int BBP1_BASE = 512;
   public static final int BBP_MASK = 65024;
   public static final int MOCK_MASK = 65280;
   public static final int MOCK_BASE = 65280;

   @Inject
   private MessageBusSchedulerServiceImpl(@Named("UsbGateway") IService usbGateway) {
      super(CollectionsKt.listOf(usbGateway));
      MessageBusSchedulerServiceImpl.Companion.ComponentState var2 = new MessageBusSchedulerServiceImpl.Companion.ComponentState();
      MessageBusSchedulerServiceImpl.Companion.ComponentState it = var2;
      MessageBusSchedulerServiceImpl var5 = this;
      int $i$a$$also$MessageBusSchedulerServiceImpl$fallbackComponentState$1 = 0;
      it.setRetryCount(16777215);
      var5.fallbackComponentState = var2;
      this.componentStates = new LinkedHashMap<>();
      this.maxRetriesPerComponent = Bes3CommunicationSetting.MaxRetryCountPerComponent.getDefaultValue().longValue();
      this.maxRetriesPerRequest = Bes3CommunicationSetting.MaxRetryCountPerRequest.getDefaultValue().longValue();
      this.rpcTimeoutMs = Bes3CommunicationSetting.BikeRpcTimeout.getDefaultValue().longValue();
      this.updateMaxRetryCountPerComponent = new MessageBusSchedulerServiceImpl.updateMaxRetryCountPerComponent$1(this);
      this.updateMaxRetryCountPerRequest = new MessageBusSchedulerServiceImpl.updateMaxRetryCountPerRequest$1(this);
      this.updateBikeRpcTimeout = new MessageBusSchedulerServiceImpl.updateBikeRpcTimeout$1(this);
      this._openRequests = AbstractService.Companion.state(0);
   }

   public MessageBusSchedulerServiceImpl(
      @NotNull CoroutineScope scope, @NotNull CoroutineDispatcher io, @NotNull CoroutineDispatcher default_, @NotNull IService usbGateway
   ) {
      this(usbGateway);
      Intrinsics.checkNotNullParameter(scope, "scope");
      Intrinsics.checkNotNullParameter(io, "io");
      Intrinsics.checkNotNullParameter(default_, "default");
      Intrinsics.checkNotNullParameter(usbGateway, "usbGateway");
      this.manualInjections(scope, io, default_);
   }

   @NotNull
   @Override
   public StateFlow<Integer> getOpenRequests() {
      return FlowKt.asStateFlow(this._openRequests);
   }

   @Override
   protected void doInit() {
      Settings var10000 = this.settings;
      if (this.settings == null) {
         Intrinsics.throwUninitializedPropertyAccessException("settings");
         var10000 = null;
      }

      Function1 tmp0MaxRetryCountPerComponent = this.updateMaxRetryCountPerComponent; // im Original beim Erzeugen des Consumers eingefangen
      var10000.readAndSubscribe(Bes3CommunicationSetting.MaxRetryCountPerComponent, p0 -> MessageBusSchedulerServiceImpl.doInit$lambda$1(tmp0MaxRetryCountPerComponent, p0));
      var10000 = this.settings;
      if (this.settings == null) {
         Intrinsics.throwUninitializedPropertyAccessException("settings");
         var10000 = null;
      }

      Function1 tmp0MaxRetryCountPerRequest = this.updateMaxRetryCountPerRequest; // im Original beim Erzeugen des Consumers eingefangen
      var10000.readAndSubscribe(Bes3CommunicationSetting.MaxRetryCountPerRequest, p0 -> MessageBusSchedulerServiceImpl.doInit$lambda$2(tmp0MaxRetryCountPerRequest, p0));
      var10000 = this.settings;
      if (this.settings == null) {
         Intrinsics.throwUninitializedPropertyAccessException("settings");
         var10000 = null;
      }

      Function1 tmp0BikeRpcTimeout = this.updateBikeRpcTimeout; // im Original beim Erzeugen des Consumers eingefangen
      var10000.readAndSubscribe(Bes3CommunicationSetting.BikeRpcTimeout, p0 -> MessageBusSchedulerServiceImpl.doInit$lambda$3(tmp0BikeRpcTimeout, p0));
      Settings var10001 = this.settings;
      if (this.settings == null) {
         Intrinsics.throwUninitializedPropertyAccessException("settings");
         var10001 = null;
      }

      this.maximumParallelRequests = KotlinBruecke.SemaphoreKt_Semaphore$default(
         var10001.get(Bes3CommunicationSetting.MessageBusMaximumParallelRequests).intValue(), 0, 2, null
      );
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new MessageBusSchedulerServiceImpl.doInit$1(this, null), 3, null);
   }

   @Override
   public void doShutdown() {
      super.doShutdown();
      Settings var10000 = this.settings;
      if (this.settings == null) {
         Intrinsics.throwUninitializedPropertyAccessException("settings");
         var10000 = null;
      }

      Function1 tmp0MaxRetryCountPerComponent = this.updateMaxRetryCountPerComponent; // im Original beim Erzeugen des Consumers eingefangen
      var10000.unsubscribe(Bes3CommunicationSetting.MaxRetryCountPerComponent, p0 -> MessageBusSchedulerServiceImpl.doShutdown$lambda$4(tmp0MaxRetryCountPerComponent, p0));
      var10000 = this.settings;
      if (this.settings == null) {
         Intrinsics.throwUninitializedPropertyAccessException("settings");
         var10000 = null;
      }

      Function1 tmp0MaxRetryCountPerRequest = this.updateMaxRetryCountPerRequest; // im Original beim Erzeugen des Consumers eingefangen
      var10000.unsubscribe(Bes3CommunicationSetting.MaxRetryCountPerRequest, p0 -> MessageBusSchedulerServiceImpl.doShutdown$lambda$5(tmp0MaxRetryCountPerRequest, p0));
      var10000 = this.settings;
      if (this.settings == null) {
         Intrinsics.throwUninitializedPropertyAccessException("settings");
         var10000 = null;
      }

      Function1 tmp0BikeRpcTimeout = this.updateBikeRpcTimeout; // im Original beim Erzeugen des Consumers eingefangen
      var10000.unsubscribe(Bes3CommunicationSetting.BikeRpcTimeout, p0 -> MessageBusSchedulerServiceImpl.doShutdown$lambda$6(tmp0BikeRpcTimeout, p0));
      KotlinBruecke.SendChannel_DefaultImpls_close$default(this.dataQueue, null, 1, null);
   }

   private final void receiveInternalRequest(RequestSuspend<?> r) {
      ChannelsKt.trySendBlocking(this.dataQueue, r);
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> receiveRequest(@NotNull Request<?> r) {
      Intrinsics.checkNotNullParameter(r, "r");
      AbstractService this_$iv = this;
      int $i$f$safe = 0;

      Either var5;
      try {
         int $i$a$$safe$MessageBusSchedulerServiceImpl$receiveRequest$1 = 0;
         var5 = this.receiveRequest(r.toSuspend());
      } catch (InterruptedException e$iv) {
         Thread.currentThread().interrupt();
         String msg$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
         Either var10 = Either.left(new Interrupted(msg$iv));
         Intrinsics.checkNotNullExpressionValue(var10, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var5 = var10;
      } catch (Throwable e$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var5 = var10000;
      }

      return var5;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> receiveRequest(@NotNull RequestSuspend<?> r) {
      Intrinsics.checkNotNullParameter(r, "r");
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var14;
      try {
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$MessageBusSchedulerServiceImpl$receiveRequest$2 = 0;
         if (r.getInForeground()) {
            MutableStateFlow $this$update$iv = this._openRequests;
            int $i$f$update = 0;

            Object prevValue$iv;
            Object nextValue$iv;
            do {
               prevValue$iv = $this$update$iv.getValue();
               nextValue$iv = ((Number)prevValue$iv).intValue();
               int $i$a$$update$MessageBusSchedulerServiceImpl$receiveRequest$2$1 = 0;
               nextValue$iv = nextValue$iv + 1;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
         }

         RequestSuspend var18 = r;
         RequestSuspend var19 = var18;
         MessageBusSchedulerServiceImpl var13 = this;
         int $i$a$$also$MessageBusSchedulerServiceImpl$receiveRequest$2$2 = 0;
         var19.setSequence(this.getComponentState(r.getDp()).getSequence());
         var13.receiveInternalRequest(var18);
         Either var23 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var23, "right(actual())");
         var14 = var23;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either var22 = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var22, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var14 = var22;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var14 = var10000;
      }

      return var14;
   }

   private final <T> Object handleRequest(RequestSuspend<T> r, Continuation<? super Boolean> var2) {
      MessageBusSchedulerServiceImpl.handleRequest$1 $continuation;
      label62: {
         if (var2 instanceof MessageBusSchedulerServiceImpl.handleRequest$1) {
            $continuation = (MessageBusSchedulerServiceImpl.handleRequest$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label62;
            }
         }

         $continuation = new MessageBusSchedulerServiceImpl.handleRequest$1(this, var2);
      }

      Object var7;
      Object var10000;
      label51: {
         Object $result = $continuation.result;
         var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MessageBusSchedulerServiceImpl.Companion.ComponentState componentState = this.getComponentState(r.getDp());
               if (!componentState.getConnected() || r.getSequence() < componentState.getSequence()) {
                  Function2 var11 = r.getWhenDone();
                  Either var8 = Either.left(MessageBusSchedulerService.RetiredRequest.INSTANCE);
                  Intrinsics.checkNotNullExpressionValue(var8, "left(MessageBusSchedulerService.RetiredRequest)");
                  $continuation.label = 4;
                  if (var11.invoke(var8, $continuation) == var7) {
                     return var7;
                  }

                  return Boxing.boxBoolean(true);
               }

               long var9 = this.getConnectDelayMs(r);
               $continuation.L$0 = this;
               $continuation.L$1 = r;
               $continuation.label = 1;
               if (DelayKt.delay(var9, $continuation) == var7) {
                  return var7;
               }
               break;
            case 1:
               r = (RequestSuspend)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               break;
            case 2:
               r = (RequestSuspend)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break label51;
            case 3:
               boolean result = $continuation.Z$0;
               ResultKt.throwOnFailure($result);
               return Boxing.boxBoolean(result);
            case 4:
               ResultKt.throwOnFailure($result);
               return Boxing.boxBoolean(true);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         $continuation.L$0 = this;
         $continuation.L$1 = r;
         $continuation.label = 2;
         var10000 = this.dispatch(r, $continuation);
         if (var10000 == var7) {
            return var7;
         }
      }

      boolean result = (Boolean)var10000;
      long var10 = this.getRequestDelayMs(
         MessageBusSchedulerServiceImpl.Companion.access$findMatch$WZ4Q5Ns(
            Companion, KotlinBruecke.UInt_constructor$impl(r.getDp().getAddress().build$Mh2AYeg() & 65535)
         )
      );
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.Z$0 = result;
      $continuation.label = 3;
      return DelayKt.delay(var10, $continuation) == var7 ? var7 : Boxing.boxBoolean(result);
   }

   private final <T> Object dispatch(RequestSuspend<T> r, Continuation<? super Boolean> var2) {
      MessageBusSchedulerServiceImpl.dispatch$1 $continuation;
      label75: {
         if (var2 instanceof MessageBusSchedulerServiceImpl.dispatch$1) {
            $continuation = (MessageBusSchedulerServiceImpl.dispatch$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label75;
            }
         }

         $continuation = new MessageBusSchedulerServiceImpl.dispatch$1(this, var2);
      }

      long startTime;
      Object var12;
      MessageBusSchedulerServiceImpl var14;
      RequestSuspend var16;
      ReadableDataPoint var23;
      label97: {
         label98: {
            Object $result = $continuation.result;
            var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var23 = ByteUtils.lazyString(() -> MessageBusSchedulerServiceImpl.dispatch$lambda$11(r));
                  Intrinsics.checkNotNullExpressionValue(var23, "lazyString {\n      try {\u2026       null\n      }\n    }");
                  Object dpName = var23;
                  LOGGER.debug("R/W/C: {} | {}", dpName, r);
                  startTime = System.nanoTime();
                  RequestSuspend var6 = r;
                  if (var6 instanceof RequestSuspend.ReadRequest) {
                     var16 = r;
                     var14 = this;
                     var23 = ((RequestSuspend.ReadRequest)r).getDp();
                     $continuation.L$0 = var14;
                     $continuation.L$1 = var16;
                     $continuation.J$0 = startTime;
                     $continuation.label = 1;
                     var23 = (ReadableDataPoint)ReadableDataPoint.read$KLykuaI$default(var23, 0L, 1, $continuation, 1, null);
                     if (var23 == var12) {
                        return var12;
                     }
                     break label97;
                  }

                  if (var6 instanceof RequestSuspend.WriteRequest) {
                     var16 = r;
                     var14 = this;
                     WritableDataPoint var25 = ((RequestSuspend.WriteRequest)r).getDp();
                     Object var27 = ((RequestSuspend.WriteRequest)r).getValue();
                     $continuation.L$0 = var14;
                     $continuation.L$1 = var16;
                     $continuation.J$0 = startTime;
                     $continuation.label = 3;
                     var23 = WritableDataPoint.write$WPwdCS8$default(var25, var27, 0L, 1, false, $continuation, 10, null);
                     if (var23 == var12) {
                        return var12;
                     }
                     break label98;
                  }

                  if (!(var6 instanceof RequestSuspend.RpcRequest)) {
                     throw new NoWhenBranchMatchedException();
                  }

                  var16 = r;
                  var14 = this;
                  RequestSuspend.RpcRequest var10001 = (RequestSuspend.RpcRequest)r;
                  $continuation.L$0 = var14;
                  $continuation.L$1 = var16;
                  $continuation.J$0 = startTime;
                  $continuation.label = 5;
                  var23 = dispatch$callDp(this, var10001, $continuation);
                  if (var23 == var12) {
                     return var12;
                  }
                  break;
               case 1:
                  startTime = $continuation.J$0;
                  var16 = (RequestSuspend)$continuation.L$1;
                  var14 = (MessageBusSchedulerServiceImpl)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var23 = (ReadableDataPoint)$result;
                  break label97;
               case 2:
                  ResultKt.throwOnFailure($result);
                  return $result;
               case 3:
                  startTime = $continuation.J$0;
                  var16 = (RequestSuspend)$continuation.L$1;
                  var14 = (MessageBusSchedulerServiceImpl)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var23 = $result;
                  break label98;
               case 4:
                  ResultKt.throwOnFailure($result);
                  return $result;
               case 5:
                  startTime = $continuation.J$0;
                  var16 = (RequestSuspend)$continuation.L$1;
                  var14 = (MessageBusSchedulerServiceImpl)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var23 = $result;
                  break;
               case 6:
                  ResultKt.throwOnFailure($result);
                  return $result;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Object var9 = var23;
            Result var10002 = (Result)var9;
            $continuation.L$0 = null;
            $continuation.L$1 = null;
            $continuation.label = 6;
            Object var10000 = var14.processResult(var16, var10002, startTime, $continuation);
            if (var10000 == var12) {
               return var12;
            }

            return var10000;
         }

         Object var17 = var23;
         Result var28 = (Result)var17;
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.label = 4;
         Object var20 = var14.processResult(var16, var28, startTime, $continuation);
         if (var20 == var12) {
            return var12;
         }

         return var20;
      }

      Object var18 = var23;
      Result var29 = (Result)var18;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      Object var22 = var14.processResult(var16, var29, startTime, $continuation);
      return var22 == var12 ? var12 : var22;
   }

   private final MessageBusSchedulerServiceImpl.Companion.ComponentState getComponentState(DataPoint<?> dp) {
      MessageBusSchedulerComponent component = MessageBusSchedulerServiceImpl.Companion.access$getComponent(Companion, dp);
      if (component == MessageBusSchedulerComponent.Mocked) {
         return this.fallbackComponentState;
      }

      Map $this$getOrPut$iv = this.componentStates;
      int $i$f$getOrPut = 0;
      Object value$iv = $this$getOrPut$iv.get(component);
      Object var10000;
      if (value$iv == null) {
         int $i$a$$getOrPut$MessageBusSchedulerServiceImpl$getComponentState$1 = 0;
         Object answer$iv = new MessageBusSchedulerServiceImpl.Companion.ComponentState();
         $this$getOrPut$iv.put(component, answer$iv);
         var10000 = answer$iv;
      } else {
         var10000 = value$iv;
      }

      return (MessageBusSchedulerServiceImpl.Companion.ComponentState)var10000;
   }

   // $VF: Extended synchronized range to monitorexit
   @Override
   public void notifyConnected(@NotNull MessageBusSchedulerComponent component, boolean connectedInApplication) {
      Intrinsics.checkNotNullParameter(component, "component");
      synchronized (this) {
         int $i$a$$synchronized$MessageBusSchedulerServiceImpl$notifyConnected$1 = 0;
         Map $this$getOrPut$iv = this.componentStates;
         int $i$f$getOrPut = 0;
         Object value$iv = $this$getOrPut$iv.get(component);
         Object var10000;
         if (value$iv == null) {
            int $i$a$$getOrPut$MessageBusSchedulerServiceImpl$notifyConnected$1$result$1 = 0;
            Object answer$iv = new MessageBusSchedulerServiceImpl.Companion.ComponentState();
            $this$getOrPut$iv.put(component, answer$iv);
            var10000 = answer$iv;
         } else {
            var10000 = value$iv;
         }

         MessageBusSchedulerServiceImpl.Companion.ComponentState result = (MessageBusSchedulerServiceImpl.Companion.ComponentState)var10000;
         result.setConnected(connectedInApplication);
         int var12 = result.getSequence();
         result.setSequence(var12 + 1);
         LOGGER.debug("MBScheduler: {} {}connected", component.name(), connectedInApplication ? "" : "dis");
         if (connectedInApplication) {
            result.setLastConnectTime(System.currentTimeMillis());
         } else {
            Logger var15 = LOGGER;
            Object[] var13 = new Object[]{component.name(), result.getAvgRequestTimeNanos(), result.getTotalSuccessfulRequests()};
            var15.info("Disconnected {}, average request time {}ns over {} requests", var13);
            result.setRetryCount(0);
            result.setTotalSuccessfulRequests(0);
            result.setAvgRequestTimeNanos(0L);
         }

         Unit var11 = Unit.INSTANCE;
      }
   }

   private final <T> Object processResult(RequestSuspend<T> r, Result<T> x, long startTime, Continuation<? super Boolean> var5) {
      MessageBusSchedulerServiceImpl.processResult$1 $continuation;
      label46: {
         if (var5 instanceof MessageBusSchedulerServiceImpl.processResult$1) {
            $continuation = (MessageBusSchedulerServiceImpl.processResult$1)var5;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label46;
            }
         }

         $continuation = new MessageBusSchedulerServiceImpl.processResult$1(this, var5);
      }

      Object $result = $continuation.result;
      Object var19 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Result var6 = x;
            if (var6 instanceof Success) {
               long endTime = System.nanoTime();
               long elapsedNanos = endTime - startTime;
               MessageBusSchedulerServiceImpl.Companion.ComponentState state = this.getComponentState(r.getDp());
               state.setTotalSuccessfulRequests(state.getTotalSuccessfulRequests() + 1);
               long oldAverage = state.getAvgRequestTimeNanos();
               long newAverage = oldAverage + (elapsedNanos - oldAverage) / state.getTotalSuccessfulRequests();
               state.setAvgRequestTimeNanos(newAverage);
               Function2 var23 = r.getWhenDone();
               Either var16 = Either.right(((Success)x).getValue());
               Intrinsics.checkNotNullExpressionValue(var16, "right(x.value)");
               $continuation.label = 1;
               if (var23.invoke(var16, $continuation) == var19) {
                  return var19;
               }

               return Boxing.boxBoolean(true);
            }

            if (!(var6 instanceof Failure)) {
               throw new NoWhenBranchMatchedException();
            }

            this.logDataPointReadError(r.getDp(), ((Failure)x).getStatusCode(), r.getRetryCount());
            if (this.shouldRetry(((Failure)x).getStatusCode())) {
               r.setRetryCount(r.getRetryCount() + 1);
               if (r.getRetryCount() <= this.maxRetriesPerRequest) {
                  MessageBusSchedulerServiceImpl.Companion.ComponentState endTime = this.getComponentState(r.getDp());
                  endTime.setRetryCount(endTime.getRetryCount() + 1);
                  if (endTime.getRetryCount() <= this.maxRetriesPerComponent) {
                     this.receiveInternalRequest(r);
                     return Boxing.boxBoolean(false);
                  }
               }
            }

            Function2 var10000 = r.getWhenDone();
            Either var20 = Either.left(new MessageBusSchedulerService.MessageBusError(((Failure)x).getStatusCode()));
            Intrinsics.checkNotNullExpressionValue(var20, "left(MessageBusScheduler\u2026geBusError(x.statusCode))");
            $continuation.label = 2;
            if (var10000.invoke(var20, $continuation) == var19) {
               return var19;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            return Boxing.boxBoolean(true);
         case 2:
            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Boxing.boxBoolean(true);
   }

   private final boolean shouldRetry(ResponseMessageStatusCode statusCode) {
      return statusCode == ResponseMessageStatusCode.OVERLOADED
         || statusCode == ResponseMessageStatusCode.TIMEOUT
         || statusCode == ResponseMessageStatusCode.NOT_READY;
   }

   private final long getConnectDelayMs(RequestSuspend<?> r) {
      long now = System.currentTimeMillis();
      if (MessageBusSchedulerServiceImpl.Companion.access$getComponent(Companion, r.getDp()) != MessageBusSchedulerComponent.RemoteControl) {
         return 0L;
      }

      long lastConnect = this.getComponentState(r.getDp()).getLastConnectTime();
      int $i$a$$let$MessageBusSchedulerServiceImpl$getConnectDelayMs$1 = 0;
      long diff = now - lastConnect;
      Settings var10000 = this.settings;
      if (this.settings == null) {
         Intrinsics.throwUninitializedPropertyAccessException("settings");
         var10000 = null;
      }

      long ownDelay = var10000.get(Bes3CommunicationSetting.BikeDelaySubscriptions).longValue();
      long delay = ownDelay - diff;
      return RangesKt.coerceIn(delay, 0L, ownDelay);
   }

   private final long getRequestDelayMs(MessageBusSchedulerComponent c) {
      switch (MessageBusSchedulerServiceImpl.WhenMappings.$EnumSwitchMapping$0[c.ordinal()]) {
         case 1:
            Settings var4 = this.settings;
            if (this.settings == null) {
               Intrinsics.throwUninitializedPropertyAccessException("settings");
               var4 = null;
            }

            return var4.get(Bes3CommunicationSetting.BduDelayBetweenBulkRequests).longValue();
         case 2:
            Settings var3 = this.settings;
            if (this.settings == null) {
               Intrinsics.throwUninitializedPropertyAccessException("settings");
               var3 = null;
            }

            return var3.get(Bes3CommunicationSetting.BrcDelayBetweenBulkRequests).longValue();
         case 3:
         case 4:
            Settings var2 = this.settings;
            if (this.settings == null) {
               Intrinsics.throwUninitializedPropertyAccessException("settings");
               var2 = null;
            }

            return var2.get(Bes3CommunicationSetting.BbpDelayBetweenBulkRequests).longValue();
         case 5:
            return 0L;
         default:
            Settings var10000 = this.settings;
            if (this.settings == null) {
               Intrinsics.throwUninitializedPropertyAccessException("settings");
               var10000 = null;
            }

            return var10000.get(Bes3CommunicationSetting.BikeDelayBetweenBulkRequests).longValue();
      }
   }

   private final long getRpcTimeout(MessageBusSchedulerComponent c) {
      return c == MessageBusSchedulerComponent.Mocked ? 100L : this.rpcTimeoutMs;
   }

   private final void logDataPointReadError(DataPoint<?> dp, ResponseMessageStatusCode s, int retries) {
      if (KotlinBruecke.UInt_constructor$impl(dp.getAddress().build$Mh2AYeg() & 65535) != 0) {
         String errorFormatString = "Error accessing {} - 0x{} ({}): {}";
         String componentName = MessageBusSchedulerServiceImpl.Companion.access$findMatch$WZ4Q5Ns(
               Companion, KotlinBruecke.UInt_constructor$impl(dp.getAddress().build$Mh2AYeg() & 65535)
            )
            .name();
         Logger var10000 = LOGGER;
         Object[] var6 = new Object[]{componentName, KotlinBruecke.UStringsKt_toString$olVBNx4(dp.getAddress().build$Mh2AYeg(), 16), retries, s};
         var10000.warn(errorFormatString, var6);
      }
   }

   private static final void doInit$lambda$1(Function1 $tmp0, long p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      $tmp0.invoke(p0);
   }

   private static final void doInit$lambda$2(Function1 $tmp0, long p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      $tmp0.invoke(p0);
   }

   private static final void doInit$lambda$3(Function1 $tmp0, long p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      $tmp0.invoke(p0);
   }

   private static final void doShutdown$lambda$4(Function1 $tmp0, long p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      $tmp0.invoke(p0);
   }

   private static final void doShutdown$lambda$5(Function1 $tmp0, long p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      $tmp0.invoke(p0);
   }

   private static final void doShutdown$lambda$6(Function1 $tmp0, long p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      $tmp0.invoke(p0);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static final <A, T> Object dispatch$callDp(
      MessageBusSchedulerServiceImpl this$0, RequestSuspend.RpcRequest<A, T> r, Continuation<? super Result<T>> var2
   ) {
      MessageBusSchedulerServiceImpl.dispatch$callDp$1 $continuation;
      label38: {
         if (var2 instanceof MessageBusSchedulerServiceImpl.dispatch$callDp$1) {
            $continuation = (MessageBusSchedulerServiceImpl.dispatch$callDp$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label38;
            }
         }

         $continuation = new MessageBusSchedulerServiceImpl.dispatch$callDp$1(var2);
      }

      Object $result = $continuation.result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);

            try {
               CallableDataPoint var11 = r.getDp();
               Object var10001 = r.getArg();
               long var10002 = DurationKt.toDuration(
                  this$0.getRpcTimeout(
                     MessageBusSchedulerServiceImpl.Companion.access$findMatch$WZ4Q5Ns(
                        Companion, KotlinBruecke.UInt_constructor$impl(r.getDp().getAddress().build$Mh2AYeg() & 65535)
                     )
                  ),
                  DurationUnit.MILLISECONDS
               );
               $continuation.label = 1;
               var10000 = CallableDataPoint.invoke$WPwdCS8$default(var11, var10001, var10002, 1, false, $continuation, 8, null);
            } catch (MessageBusException e) {
               return new Failure(e.getStatusCode());
            }

            if (var10000 == var7) {
               return var7;
            }
            break;
         case 1:
            try {
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            } catch (MessageBusException var10) {
               return new Failure(var10.getStatusCode());
            }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Result var3;
      try {
         var3 = (Result)var10000;
      } catch (MessageBusException var8) {
         var3 = new Failure(var8.getStatusCode());
      }

      return var3;
   }

   private static final String dispatch$lambda$11(RequestSuspend $r) {
      Intrinsics.checkNotNullParameter($r, "$r");

      String var1;
      try {
         var1 = DataPointExtensionsKt.getName($r.getDp());
      } catch (Exception e) {
         var1 = (String)null;
      }

      return var1;
   }

   public static final Channel access$getDataQueue$p(MessageBusSchedulerServiceImpl $this) {
      return $this.dataQueue;
   }

   public static final CoroutineScope access$getScope(MessageBusSchedulerServiceImpl $this) {
      return $this.getScope();
   }

   public static final CoroutineDispatcher access$getIo(MessageBusSchedulerServiceImpl $this) {
      return $this.getIo();
   }

   public static final Semaphore access$getMaximumParallelRequests$p(MessageBusSchedulerServiceImpl $this) {
      return $this.maximumParallelRequests;
   }

   public static final MutableStateFlow access$get_openRequests$p(MessageBusSchedulerServiceImpl $this) {
      return $this._openRequests;
   }

   public static final Object access$handleRequest(MessageBusSchedulerServiceImpl $this, RequestSuspend r, Continuation $completion) {
      return $this.handleRequest(r, $completion);
   }

   public static final Object access$dispatch(MessageBusSchedulerServiceImpl $this, RequestSuspend r, Continuation $completion) {
      return $this.dispatch(r, $completion);
   }

   public static final Object access$processResult(MessageBusSchedulerServiceImpl $this, RequestSuspend r, Result x, long startTime, Continuation $completion) {
      return $this.processResult(r, x, startTime, $completion);
   }

   public static final Object access$dispatch$callDp(MessageBusSchedulerServiceImpl this$0, RequestSuspend.RpcRequest r, Continuation $completion) {
      return dispatch$callDp(this$0, r, $completion);
   }

   public static final void access$setMaxRetriesPerComponent$p(MessageBusSchedulerServiceImpl $this, long $set$$$) {
      $this.maxRetriesPerComponent = $set$$$;
   }

   public static final void access$setMaxRetriesPerRequest$p(MessageBusSchedulerServiceImpl $this, long $set$$$) {
      $this.maxRetriesPerRequest = $set$$$;
   }

   public static final void access$setRpcTimeoutMs$p(MessageBusSchedulerServiceImpl $this, long $set$$$) {
      $this.rpcTimeoutMs = $set$$$;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001 B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001d\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0004H\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u001a*\u0006\u0012\u0002\b\u00030\u001fH\u0002R\u0019\u0010\u0003\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\u0006\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\u0007\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\b\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\t\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\n\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\u000b\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\f\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\r\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\u000e\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\u000f\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\u0010\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\u0011\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0017\u001a\u00020\u0004X\u0086T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\u0018\u001a\u00020\u0004X\u0080T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006!",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$Companion;",
            "",
            "()V",
            "ABS_BASE",
            "Lkotlin/UInt;",
            "I",
            "ABS_MASK",
            "BBP0_BASE",
            "BBP1_BASE",
            "BBP_MASK",
            "BCM_BASE",
            "BCM_MASK",
            "BDU_BASE",
            "BDU_MASK",
            "BHU_BASE",
            "BHU_MASK",
            "BRC_BASE",
            "BRC_MASK",
            "CAPACITY",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "MOCK_BASE",
            "MOCK_MASK",
            "findMatch",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
            "address",
            "findMatch-WZ4Q5Ns",
            "(I)Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
            "getComponent",
            "Lcom/bosch/ebike/messagebus/DataPoint;",
            "ComponentState",
            "eds-communication-bike3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      private final MessageBusSchedulerComponent findMatch$WZ4Q5Ns(int address) {
         MessageBusSchedulerComponent[] var2 = MessageBusSchedulerComponent.values();
         int var3 = 0;
         int var4 = var2.length;

         MessageBusSchedulerComponent var10000;
         while (true) {
            if (var3 >= var4) {
               var10000 = null;
               break;
            }

            MessageBusSchedulerComponent var5 = var2[var3];
            MessageBusSchedulerComponent it = var5;
            int $i$a$$find$MessageBusSchedulerServiceImpl$Companion$findMatch$1 = 0;
            if (it.handles$WZ4Q5Ns$eds_communication_bike3(address)) {
               var10000 = var5;
               break;
            }

            var3++;
         }

         if (var10000 == null) {
            var10000 = MessageBusSchedulerComponent.Mocked;
         }

         return var10000;
      }

      private final MessageBusSchedulerComponent getComponent(DataPoint<?> $this$getComponent) {
         return this.findMatch$WZ4Q5Ns(KotlinBruecke.UInt_constructor$impl($this$getComponent.getAddress().build$Mh2AYeg() & 65535));
      }

      public static final MessageBusSchedulerComponent access$findMatch$WZ4Q5Ns(MessageBusSchedulerServiceImpl.Companion $this, int address) {
         return $this.findMatch$WZ4Q5Ns(address);
      }

      public static final MessageBusSchedulerComponent access$getComponent(MessageBusSchedulerServiceImpl.Companion $this, DataPoint $receiver) {
         return $this.getComponent($receiver);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017\u00a8\u0006\u001e",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$Companion$ComponentState;",
               "",
               "()V",
               "avgRequestTimeNanos",
               "",
               "getAvgRequestTimeNanos",
               "()J",
               "setAvgRequestTimeNanos",
               "(J)V",
               "connected",
               "",
               "getConnected",
               "()Z",
               "setConnected",
               "(Z)V",
               "lastConnectTime",
               "getLastConnectTime",
               "setLastConnectTime",
               "retryCount",
               "",
               "getRetryCount",
               "()I",
               "setRetryCount",
               "(I)V",
               "sequence",
               "getSequence",
               "setSequence",
               "totalSuccessfulRequests",
               "getTotalSuccessfulRequests",
               "setTotalSuccessfulRequests",
               "eds-communication-bike3"
         }
      )
      private static final class ComponentState {
         private int retryCount;
         private int sequence;
         private long lastConnectTime = System.currentTimeMillis();
         private boolean connected;
         private int totalSuccessfulRequests;
         private long avgRequestTimeNanos;

         public ComponentState() {
         }

         public final int getRetryCount() {
            return this.retryCount;
         }

         public final void setRetryCount(int $set$$$) {
            this.retryCount = $set$$$;
         }

         public final int getSequence() {
            return this.sequence;
         }

         public final void setSequence(int $set$$$) {
            this.sequence = $set$$$;
         }

         public final long getLastConnectTime() {
            return this.lastConnectTime;
         }

         public final void setLastConnectTime(long $set$$$) {
            this.lastConnectTime = $set$$$;
         }

         public final boolean getConnected() {
            return this.connected;
         }

         public final void setConnected(boolean $set$$$) {
            this.connected = $set$$$;
         }

         public final int getTotalSuccessfulRequests() {
            return this.totalSuccessfulRequests;
         }

         public final void setTotalSuccessfulRequests(int $set$$$) {
            this.totalSuccessfulRequests = $set$$$;
         }

         public final long getAvgRequestTimeNanos() {
            return this.avgRequestTimeNanos;
         }

         public final void setAvgRequestTimeNanos(long $set$$$) {
            this.avgRequestTimeNanos = $set$$$;
         }
      }
   }

   @DebugMetadata(
      f = "MessageBusSchedulerServiceImpl.kt",
      l = {214, 214, 218, 218, 222, 222},
      i = {0, 2, 4},
      s = {"J$0", "J$0", "J$0"},
      n = {"startTime", "startTime", "startTime"},
      m = "dispatch",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.MessageBusSchedulerServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class dispatch$1<T> extends ContinuationImpl {
      long J$0;
      Object L$0;
      Object L$1;
      Object result;
      final MessageBusSchedulerServiceImpl this$0;
      int label;

      dispatch$1(MessageBusSchedulerServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return MessageBusSchedulerServiceImpl.access$dispatch(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "MessageBusSchedulerServiceImpl.kt",
      l = 194,
      i = {},
      s = {},
      n = {},
      m = "dispatch$callDp",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.MessageBusSchedulerServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class dispatch$callDp$1<A, T> extends ContinuationImpl {
      Object result;
      int label;

      dispatch$callDp$1(Continuation $completion) {
         super($completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return MessageBusSchedulerServiceImpl.access$dispatch$callDp(null, null, this);
      }
   }

   @DebugMetadata(
      f = "MessageBusSchedulerServiceImpl.kt",
      l = 354,
      i = 0,
      s = "L$1",
      n = "$this$consume$iv$iv",
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.MessageBusSchedulerServiceImpl$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      Object L$0;
      Object L$1;
      Object L$2;
      int label;
      final MessageBusSchedulerServiceImpl this$0;

      doInit$1(MessageBusSchedulerServiceImpl $receiver, Continuation $completion) {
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
         // 003: astore 14
         // 005: aload 0
         // 006: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1.label I
         // 009: tableswitch 257 0 1 23 112
         // 020: aload 1
         // 021: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
         // 024: aload 0
         // 025: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;
         // 028: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl.access$getDataQueue$p (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;)Lkotlinx/coroutines/channels/Channel;
         // 02b: checkcast kotlinx/coroutines/channels/ReceiveChannel
         // 02e: astore 2
         // 02f: aload 0
         // 030: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;
         // 033: astore 3
         // 034: bipush 0
         // 035: istore 4
         // 037: aload 2
         // 038: astore 5
         // 03a: bipush 0
         // 03b: istore 6
         // 03d: nop
         // 03e: aconst_null
         // 03f: astore 7
         // 041: nop
         // 042: aload 5
         // 044: astore 8
         // 046: bipush 0
         // 047: istore 9
         // 049: aload 8
         // 04b: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.iterator ()Lkotlinx/coroutines/channels/ChannelIterator; 1
         // 050: astore 10
         // 052: aload 10
         // 054: aload 0
         // 055: aload 0
         // 056: aload 3
         // 057: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1.L$0 Ljava/lang/Object;
         // 05a: aload 0
         // 05b: aload 5
         // 05d: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1.L$1 Ljava/lang/Object;
         // 060: aload 0
         // 061: aload 10
         // 063: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1.L$2 Ljava/lang/Object;
         // 066: aload 0
         // 067: bipush 1
         // 068: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1.label I
         // 06b: invokeinterface kotlinx/coroutines/channels/ChannelIterator.hasNext (Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 2
         // 070: dup
         // 071: aload 14
         // 073: if_acmpne 0a5
         // 076: aload 14
         // 078: areturn
         // 079: bipush 0
         // 07a: istore 4
         // 07c: bipush 0
         // 07d: istore 6
         // 07f: bipush 0
         // 080: istore 9
         // 082: aload 0
         // 083: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1.L$2 Ljava/lang/Object;
         // 086: checkcast kotlinx/coroutines/channels/ChannelIterator
         // 089: astore 10
         // 08b: aconst_null
         // 08c: astore 7
         // 08e: aload 0
         // 08f: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1.L$1 Ljava/lang/Object;
         // 092: checkcast kotlinx/coroutines/channels/ReceiveChannel
         // 095: astore 5
         // 097: aload 0
         // 098: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1.L$0 Ljava/lang/Object;
         // 09b: checkcast com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl
         // 09e: astore 3
         // 09f: nop
         // 0a0: aload 1
         // 0a1: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
         // 0a4: aload 1
         // 0a5: checkcast java/lang/Boolean
         // 0a8: invokevirtual java/lang/Boolean.booleanValue ()Z
         // 0ab: ifeq 0e5
         // 0ae: aload 10
         // 0b0: invokeinterface kotlinx/coroutines/channels/ChannelIterator.next ()Ljava/lang/Object; 1
         // 0b5: astore 11
         // 0b7: aload 11
         // 0b9: checkcast com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend
         // 0bc: astore 12
         // 0be: bipush 0
         // 0bf: istore 13
         // 0c1: aload 3
         // 0c2: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl.access$getScope (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;)Lkotlinx/coroutines/CoroutineScope;
         // 0c5: aload 3
         // 0c6: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl.access$getIo (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;)Lkotlinx/coroutines/CoroutineDispatcher;
         // 0c9: checkcast kotlin/coroutines/CoroutineContext
         // 0cc: aconst_null
         // 0cd: new com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1
         // 0d0: dup
         // 0d1: aload 3
         // 0d2: aload 12
         // 0d4: aconst_null
         // 0d5: invokespecial com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.<init> (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;Lkotlin/coroutines/Continuation;)V
         // 0d8: checkcast kotlin/jvm/functions/Function2
         // 0db: bipush 2
         // 0dc: aconst_null
         // 0dd: invokestatic kotlinbruecke/KotlinBruecke.BuildersKt_launch$default (Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;
         // 0e0: pop
         // 0e1: nop
         // 0e2: goto 052
         // 0e5: nop
         // 0e6: aload 5
         // 0e8: aload 7
         // 0ea: invokestatic kotlinx/coroutines/channels/ChannelsKt.cancelConsumed (Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
         // 0ed: goto 105
         // 0f0: astore 8
         // 0f2: aload 8
         // 0f4: astore 7
         // 0f6: aload 8
         // 0f8: athrow
         // 0f9: astore 8
         // 0fb: aload 5
         // 0fd: aload 7
         // 0ff: invokestatic kotlinx/coroutines/channels/ChannelsKt.cancelConsumed (Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
         // 102: aload 8
         // 104: athrow
         // 105: nop
         // 106: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 109: areturn
         // 10a: new java/lang/IllegalStateException
         // 10d: dup
         // 10e: ldc "call to 'resume' before 'invoke' with coroutine"
         // 110: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
         // 113: athrow
         // try (24 -> 47): 111 java/lang/Throwable
         // try (72 -> 107): 111 java/lang/Throwable
         // try (24 -> 47): 116 null
         // try (72 -> 107): 116 null
         // try (111 -> 116): 116 null
         // try (116 -> 117): 116 null
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new MessageBusSchedulerServiceImpl.doInit$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((MessageBusSchedulerServiceImpl.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "MessageBusSchedulerServiceImpl.kt",
         l = {351, 140},
         i = {0, 1},
         s = {"L$0", "L$0"},
         n = {"$this$withPermit$iv", "$this$withPermit$iv"},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.MessageBusSchedulerServiceImpl$doInit$1$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         Object L$0;
         Object L$1;
         Object L$2;
         int label;
         final MessageBusSchedulerServiceImpl this$0;
         final RequestSuspend<?> $r;

         $1$1(MessageBusSchedulerServiceImpl $receiver, RequestSuspend $r, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$r = $r;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object param1) {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
            //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
            //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
            //
            // Bytecode:
            // 000: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
            // 003: astore 9
            // 005: aload 0
            // 006: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.label I
            // 009: tableswitch 281 0 2 27 107 183
            // 024: aload 1
            // 025: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
            // 028: aload 0
            // 029: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;
            // 02c: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl.access$getMaximumParallelRequests$p (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;)Lkotlinx/coroutines/sync/Semaphore;
            // 02f: dup
            // 030: ifnonnull 03a
            // 033: pop
            // 034: ldc "maximumParallelRequests"
            // 036: invokestatic kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException (Ljava/lang/String;)V
            // 039: aconst_null
            // 03a: astore 3
            // 03b: aload 0
            // 03c: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;
            // 03f: astore 4
            // 041: aload 0
            // 042: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.$r Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;
            // 045: astore 5
            // 047: bipush 0
            // 048: istore 6
            // 04a: nop
            // 04b: aload 3
            // 04c: aload 0
            // 04d: checkcast kotlin/coroutines/Continuation
            // 050: aload 0
            // 051: aload 3
            // 052: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.L$0 Ljava/lang/Object;
            // 055: aload 0
            // 056: aload 4
            // 058: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.L$1 Ljava/lang/Object;
            // 05b: aload 0
            // 05c: aload 5
            // 05e: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.L$2 Ljava/lang/Object;
            // 061: aload 0
            // 062: bipush 1
            // 063: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.label I
            // 066: invokeinterface kotlinx/coroutines/sync/Semaphore.acquire (Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 2
            // 06b: dup
            // 06c: aload 9
            // 06e: if_acmpne 096
            // 071: aload 9
            // 073: areturn
            // 074: bipush 0
            // 075: istore 6
            // 077: aload 0
            // 078: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.L$2 Ljava/lang/Object;
            // 07b: checkcast com/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend
            // 07e: astore 5
            // 080: aload 0
            // 081: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.L$1 Ljava/lang/Object;
            // 084: checkcast com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl
            // 087: astore 4
            // 089: aload 0
            // 08a: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.L$0 Ljava/lang/Object;
            // 08d: checkcast kotlinx/coroutines/sync/Semaphore
            // 090: astore 3
            // 091: aload 1
            // 092: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
            // 095: aload 1
            // 096: pop
            // 097: nop
            // 098: bipush 0
            // 099: istore 7
            // 09b: aload 4
            // 09d: aload 5
            // 09f: aload 0
            // 0a0: aload 0
            // 0a1: aload 3
            // 0a2: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.L$0 Ljava/lang/Object;
            // 0a5: aload 0
            // 0a6: aconst_null
            // 0a7: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.L$1 Ljava/lang/Object;
            // 0aa: aload 0
            // 0ab: aconst_null
            // 0ac: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.L$2 Ljava/lang/Object;
            // 0af: aload 0
            // 0b0: bipush 2
            // 0b1: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.label I
            // 0b4: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl.access$handleRequest (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
            // 0b7: dup
            // 0b8: aload 9
            // 0ba: if_acmpne 0d4
            // 0bd: aload 9
            // 0bf: areturn
            // 0c0: bipush 0
            // 0c1: istore 6
            // 0c3: bipush 0
            // 0c4: istore 7
            // 0c6: aload 0
            // 0c7: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.L$0 Ljava/lang/Object;
            // 0ca: checkcast kotlinx/coroutines/sync/Semaphore
            // 0cd: astore 3
            // 0ce: nop
            // 0cf: aload 1
            // 0d0: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
            // 0d3: aload 1
            // 0d4: checkcast java/lang/Boolean
            // 0d7: invokevirtual java/lang/Boolean.booleanValue ()Z
            // 0da: istore 8
            // 0dc: aload 3
            // 0dd: invokeinterface kotlinx/coroutines/sync/Semaphore.release ()V 1
            // 0e2: iload 8
            // 0e4: goto 0f2
            // 0e7: astore 8
            // 0e9: aload 3
            // 0ea: invokeinterface kotlinx/coroutines/sync/Semaphore.release ()V 1
            // 0ef: aload 8
            // 0f1: athrow
            // 0f2: istore 2
            // 0f3: aload 0
            // 0f4: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;
            // 0f7: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl.access$getScope (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;)Lkotlinx/coroutines/CoroutineScope;
            // 0fa: aconst_null
            // 0fb: aconst_null
            // 0fc: new com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1$$1
            // 0ff: dup
            // 100: iload 2
            // 101: ifeq 108
            // 104: bipush 1
            // 105: goto 109
            // 108: bipush 0
            // 109: aload 0
            // 10a: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.$r Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;
            // 10d: aload 0
            // 10e: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;
            // 111: aconst_null
            // 112: invokespecial com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl$doInit$1$$1$1$$1.<init> (ZLcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/RequestSuspend;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessageBusSchedulerServiceImpl;Lkotlin/coroutines/Continuation;)V
            // 115: checkcast kotlin/jvm/functions/Function2
            // 118: bipush 3
            // 119: aconst_null
            // 11a: invokestatic kotlinbruecke/KotlinBruecke.BuildersKt_launch$default (Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;
            // 11d: pop
            // 11e: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
            // 121: areturn
            // 122: new java/lang/IllegalStateException
            // 125: dup
            // 126: ldc "call to 'resume' before 'invoke' with coroutine"
            // 128: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
            // 12b: athrow
            // try (65 -> 84): 108 null
            // try (97 -> 104): 108 null
            // try (108 -> 109): 108 null
         }

         @NotNull
         @Override
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new MessageBusSchedulerServiceImpl.doInit$1.$1$1(this.this$0, this.$r, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((MessageBusSchedulerServiceImpl.doInit$1.$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }

         @DebugMetadata(
            f = "MessageBusSchedulerServiceImpl.kt",
            l = {},
            i = {},
            s = {},
            n = {},
            m = "invokeSuspend",
            c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.MessageBusSchedulerServiceImpl$doInit$1$1$1$1"
         )
         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
            d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
         )
         static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final boolean $removed;
            final RequestSuspend<?> $r;
            final MessageBusSchedulerServiceImpl this$0;

            $1(boolean $removed, RequestSuspend $r, MessageBusSchedulerServiceImpl $receiver, Continuation $completion) {
               super(2, $completion);
               this.$removed = $removed;
               this.$r = $r;
               this.this$0 = $receiver;
            }

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     if (this.$removed && this.$r.getInForeground()) {
                        MutableStateFlow $this$update$iv = MessageBusSchedulerServiceImpl.access$get_openRequests$p(this.this$0);
                        int $i$f$update = 0;

                        Object prevValue$iv;
                        Object nextValue$iv;
                        do {
                           prevValue$iv = $this$update$iv.getValue();
                           nextValue$iv = ((Number)prevValue$iv).intValue();
                           int $i$a$$update$MessageBusSchedulerServiceImpl$doInit$1$1$1$1$1 = 0;
                           nextValue$iv = Boxing.boxInt(nextValue$iv - 1);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                     }

                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            @NotNull
            @Override
            public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
               return new MessageBusSchedulerServiceImpl.doInit$1.$1$1.$1(this.$removed, this.$r, this.this$0, $completion);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
               return ((MessageBusSchedulerServiceImpl.doInit$1.$1$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }
      }
   }

   @DebugMetadata(
      f = "MessageBusSchedulerServiceImpl.kt",
      l = {180, 181, 182, 185},
      i = {0, 0, 1, 1, 2},
      s = {"L$0", "L$1", "L$0", "L$1", "Z$0"},
      n = {"this", "r", "this", "r", "result"},
      m = "handleRequest",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.MessageBusSchedulerServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class handleRequest$1<T> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      boolean Z$0;
      Object result;
      final MessageBusSchedulerServiceImpl this$0;
      int label;

      handleRequest$1(MessageBusSchedulerServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return MessageBusSchedulerServiceImpl.access$handleRequest(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "MessageBusSchedulerServiceImpl.kt",
      l = {268, 281},
      i = {},
      s = {},
      n = {},
      m = "processResult",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.MessageBusSchedulerServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class processResult$1<T> extends ContinuationImpl {
      Object result;
      final MessageBusSchedulerServiceImpl this$0;
      int label;

      processResult$1(MessageBusSchedulerServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return MessageBusSchedulerServiceImpl.access$processResult(this.this$0, null, null, 0L, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "value", "", "invoke"}
   )
   static final class updateBikeRpcTimeout$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      final MessageBusSchedulerServiceImpl this$0;

      updateBikeRpcTimeout$1(MessageBusSchedulerServiceImpl $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(long value) {
         MessageBusSchedulerServiceImpl.access$setRpcTimeoutMs$p(this.this$0, value);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         this.invoke(((java.lang.Number)p1).longValue());
         return kotlin.Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "value", "", "invoke"}
   )
   static final class updateMaxRetryCountPerComponent$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      final MessageBusSchedulerServiceImpl this$0;

      updateMaxRetryCountPerComponent$1(MessageBusSchedulerServiceImpl $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(long value) {
         MessageBusSchedulerServiceImpl.access$setMaxRetriesPerComponent$p(this.this$0, value);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         this.invoke(((java.lang.Number)p1).longValue());
         return kotlin.Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "value", "", "invoke"}
   )
   static final class updateMaxRetryCountPerRequest$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      final MessageBusSchedulerServiceImpl this$0;

      updateMaxRetryCountPerRequest$1(MessageBusSchedulerServiceImpl $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(long value) {
         MessageBusSchedulerServiceImpl.access$setMaxRetriesPerRequest$p(this.this$0, value);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1) {
         this.invoke(((java.lang.Number)p1).longValue());
         return kotlin.Unit.INSTANCE;
      }
   }
}
