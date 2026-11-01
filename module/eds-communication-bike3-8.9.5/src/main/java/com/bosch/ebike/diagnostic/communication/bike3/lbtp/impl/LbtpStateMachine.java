package com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl;

import com.bosch.ebike.diagnostic.common.bus.BusErrorResult.NotSupported;
import com.bosch.ebike.diagnostic.common.common.CommonFileSystem;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.communication.bike3.Bes3CommunicationSetting;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspDataChannel;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspService;
import com.bosch.ebike.diagnostic.communication.bike3.usb.api.BrcService;
import com.github.klangfarbe.statechart.Action;
import com.github.klangfarbe.statechart.Context;
import com.github.klangfarbe.statechart.Event;
import com.github.klangfarbe.statechart.Parameter;
import com.github.klangfarbe.statechart.PseudoState;
import com.github.klangfarbe.statechart.State;
import com.github.klangfarbe.statechart.Statechart;
import com.github.klangfarbe.statechart.StatechartException;
import com.github.klangfarbe.statechart.Transition;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.ArrayUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u007f2\u00020\u0001:\u0007\u007f\u0080\u0001\u0081\u0001\u0082\u0001B'\b\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0014J?\u0010>\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u0002H@0\u0019\"\u0004\b\u0000\u0010A\"\b\b\u0001\u0010@*\u0002HA2\u0006\u0010B\u001a\u0002HA2\f\u0010C\u001a\b\u0012\u0004\u0012\u0002H@0DH\u0004\u00a2\u0006\u0002\u0010EJ\u001c\u0010F\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020G0\u00192\u0006\u0010B\u001a\u00020HH\u0002J\u001c\u0010I\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010<\u001a\u00020JH\u0002J\u001c\u0010K\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010<\u001a\u00020LH\u0002J\b\u0010M\u001a\u00020;H\u0002J\u001a\u0010N\u001a\u00020;2\u0006\u0010O\u001a\u00020\u00182\b\u0010P\u001a\u0004\u0018\u00010/H\u0002JF\u0010Q\u001a\u00020R\"\b\b\u0000\u0010@*\u00020=\"\u0004\b\u0001\u0010S2\f\u0010C\u001a\b\u0012\u0004\u0012\u0002H@0D2\u001e\u0010T\u001a\u001a\u0012\u0004\u0012\u0002H@\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u0002HS0\u00190\u0017H\u0002Jf\u0010Q\u001a\u00020R\"\b\b\u0000\u0010@*\u00020=\"\u0004\b\u0001\u0010S2\f\u0010C\u001a\b\u0012\u0004\u0012\u0002H@0D2\u001e\u0010T\u001a\u001a\u0012\u0004\u0012\u0002H@\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u0002HS0\u00190\u00172\u001e\u0010U\u001a\u001a\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u0002HS\u0012\u0004\u0012\u00020;0VH\u0002J\u0012\u0010W\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010Z\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010\u0012H\u0002J\u000e\u0010[\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002J\u0016\u0010\\\u001a\u00020;2\u0006\u0010<\u001a\u00020J2\u0006\u0010]\u001a\u00020^J\b\u0010_\u001a\u00020;H\u0014J\b\u0010`\u001a\u00020;H\u0016J\u001c\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010O\u001a\u00020\u0018H\u0002J\u0012\u0010b\u001a\u00020;2\b\u0010c\u001a\u0004\u0018\u00010^H\u0002J\b\u0010d\u001a\u00020;H\u0002J\u0016\u0010e\u001a\b\u0012\u0004\u0012\u00020/0f2\b\u0010g\u001a\u0004\u0018\u00010\u001bJ\u001b\u0010e\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010O\u001a\u00020\u0018H\u0000\u00a2\u0006\u0002\bhJ\u001c\u0010i\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010<\u001a\u00020jH\u0002J\u001c\u0010k\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010<\u001a\u00020jH\u0002J\u001c\u0010l\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010<\u001a\u00020mH\u0002J.\u0010n\u001a\u00020;2\u0006\u0010o\u001a\u00020p2\n\u0010q\u001a\u00060rj\u0002`s2\u0006\u0010t\u001a\u00020?2\b\u0010B\u001a\u0004\u0018\u00010HH\u0002J\u001a\u0010u\u001a\u00020;2\u0006\u0010v\u001a\u0002092\b\u0010B\u001a\u0004\u0018\u00010HH\u0002J\u0010\u0010w\u001a\u00020;2\b\b\u0002\u0010o\u001a\u00020pJ\u001c\u0010x\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010<\u001a\u00020LH\u0002J\u001e\u0010y\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020=0\u00192\b\u0010<\u001a\u0004\u0018\u00010jH\u0002J\u001e\u0010z\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020=0\u00192\b\u0010<\u001a\u0004\u0018\u00010mH\u0002J\u001c\u0010{\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010<\u001a\u00020|H\u0002J\u0010\u0010}\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0014J\u001c\u0010~\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020=0\u00192\u0006\u0010<\u001a\u00020JH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0084.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R4\u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019\u0018\u00010\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0012X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010(R\u0012\u0010)\u001a\u0004\u0018\u00010'X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010(R\u0010\u0010*\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R6\u0010,\u001a*\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0-j\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.`0X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u00101\u001a\u0004\u0018\u00010\u0012X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0014\"\u0004\b3\u0010#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u00104\u001a\u000205X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u000e\u00108\u001a\u000209X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0083\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "fileSystem",
         "Lcom/bosch/ebike/diagnostic/common/common/CommonFileSystem;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "brcService",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/BrcService;",
         "mcspService",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspService;",
         "(Lcom/bosch/ebike/diagnostic/common/common/CommonFileSystem;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/BrcService;Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspService;)V",
         "channel",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspDataChannel;",
         "getChannel",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspDataChannel;",
         "setChannel",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspDataChannel;)V",
         "currentState",
         "Lcom/github/klangfarbe/statechart/State;",
         "getCurrentState",
         "()Lcom/github/klangfarbe/statechart/State;",
         "errorOccurred",
         "getResourceCallback",
         "Lkotlin/Function1;",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "getGetResourceCallback",
         "()Lkotlin/jvm/functions/Function1;",
         "setGetResourceCallback",
         "(Lkotlin/jvm/functions/Function1;)V",
         "idle",
         "getIdle$eds_communication_bike3",
         "setIdle$eds_communication_bike3",
         "(Lcom/github/klangfarbe/statechart/State;)V",
         "lastBrcConnect",
         "Ljava/time/LocalDateTime;",
         "pullSize",
         "",
         "Ljava/lang/Integer;",
         "pushSize",
         "resourceForPull",
         "resourceForPushs",
         "resourcePullStatuses",
         "Ljava/util/HashMap;",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/EResourcePullStatus;",
         "Lkotlin/collections/HashMap;",
         "sendPayload",
         "getSendPayload$eds_communication_bike3",
         "setSendPayload$eds_communication_bike3",
         "statechart",
         "Lcom/github/klangfarbe/statechart/Statechart;",
         "getStatechart",
         "()Lcom/github/klangfarbe/statechart/Statechart;",
         "statechartState",
         "Lcom/github/klangfarbe/statechart/Metadata;",
         "acceptMessage",
         "",
         "msg",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
         "cast",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
         "T",
         "T1",
         "p",
         "clazz",
         "Ljava/lang/Class;",
         "(Ljava/lang/Object;Ljava/lang/Class;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "castParameter",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine$LbtpParameter;",
         "Lcom/github/klangfarbe/statechart/Parameter;",
         "checkPullMessage",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Pull;",
         "checkPushMessage",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Push;",
         "cleanupHandles",
         "cleanupResourceShouldBePulledCallbacks",
         "id",
         "lastStatusToWrite",
         "createAction",
         "Lcom/github/klangfarbe/statechart/Action;",
         "R",
         "f",
         "fr",
         "Lkotlin/Function3;",
         "createErrorTransition",
         "Lcom/github/klangfarbe/statechart/Transition;",
         "s",
         "createInterruptTransition",
         "createResourceShouldBePulledCallbacks",
         "debugOutputFiles",
         "data",
         "",
         "doInit",
         "doShutdown",
         "getResourceById",
         "handleUsbMessage",
         "byteBuffer",
         "initStateMachine",
         "onResourceShouldBePulled",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "resource",
         "onResourceShouldBePulled$eds_communication_bike3",
         "processCompleteMessagePull",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Completed;",
         "processCompleteMessagePush",
         "processReceivedPayload",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Payload;",
         "publishErrorOccurred",
         "isError",
         "",
         "underlyingStackTrace",
         "Ljava/lang/Exception;",
         "Lkotlin/Exception;",
         "e",
         "publishOk",
         "m",
         "resetStateMachine",
         "sendAcceptAfterPush",
         "sendCompleteMessagePull",
         "sendCompleteMessagePush",
         "sendErrorMessage",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Interrupt;",
         "sendMessage",
         "startSendingPayload",
         "Companion",
         "LbtpEventProvider",
         "LbtpParameter",
         "LbtpStatemachineState",
         "eds-communication-bike3"
   }
)
public class LbtpStateMachine extends AbstractService {
   @NotNull
   public static final LbtpStateMachine.Companion Companion = new LbtpStateMachine.Companion(null);
   @NotNull
   private final CommonFileSystem fileSystem;
   @NotNull
   private final Settings settings;
   @NotNull
   private final BrcService brcService;
   @NotNull
   private final McspService mcspService;
   @Nullable
   private Function1<? super String, ? extends Either<ErrorResult, Resource>> getResourceCallback;
   protected McspDataChannel channel;
   @NotNull
   private final Statechart statechart;
   @NotNull
   private com.github.klangfarbe.statechart.Metadata statechartState;
   @Nullable
   private State errorOccurred;
   @Nullable
   private State idle;
   @Nullable
   private State sendPayload;
   @Nullable
   private Resource resourceForPushs;
   @Nullable
   private Integer pushSize;
   @Nullable
   private Resource resourceForPull;
   @Nullable
   private Integer pullSize;
   @NotNull
   private final HashMap<String, MutableStateFlow<EResourcePullStatus>> resourcePullStatuses;
   @NotNull
   private LocalDateTime lastBrcConnect;
   private static final Logger LOGGER = LoggerFactory.getLogger(LbtpStateMachine.class);
   @NotNull
   private static final ByteOrder CHANNEL_BYTE_ORDER;
   @NotNull
   private static final Event okEvent = new LbtpStateMachine.Companion$okEvent$1();
   @NotNull
   private static final Event errorEvent = new LbtpStateMachine.Companion$errorEvent$1();

   private static java.util.List $superArgs(CommonFileSystem fileSystem, Settings settings, BrcService brcService, McspService mcspService) {
      Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(brcService, "brcService");
      Intrinsics.checkNotNullParameter(mcspService, "mcspService");
      IService[] services = new IService[]{brcService, mcspService};
      return CollectionsKt.listOf(services);
   }

   @Inject
   protected LbtpStateMachine(
      @NotNull CommonFileSystem fileSystem, @NotNull Settings settings, @NotNull BrcService brcService, @NotNull McspService mcspService
   ) {
      // Anweisungen vor super(...) in Hilfsmethode verlagert (gleiche Reihenfolge)
      super($superArgs(fileSystem, settings, brcService, mcspService));
      this.fileSystem = fileSystem;
      this.settings = settings;
      this.brcService = brcService;
      this.mcspService = mcspService;
      this.statechart = LbtpStateMachine.newStatechart("LbtpStateMachine", 1, true);
      this.statechartState = new com.github.klangfarbe.statechart.Metadata();
      this.resourcePullStatuses = new HashMap<>();
      LocalDateTime now = LocalDateTime.now();
      Intrinsics.checkNotNullExpressionValue(now, "now()");
      this.lastBrcConnect = now;
   }

   // REKONSTRUIERT: Kotlin kennt keine geprüften Ausnahmen – der Statechart-Konstruktor wirft
   // StatechartException, im Original-Bytecode ohne Exception-Tabelle (also unverändert weiter).
   private static Statechart newStatechart(String name, int maxStates, boolean validate) {
      try {
         return new Statechart(name, maxStates, validate);
      } catch (StatechartException e) {
         throw LbtpStateMachine.<RuntimeException>sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   // Bytecode-Hilfe für LbtpStatemachineState (4-Parameter-Konstruktor): Original-Bytecode prüft
   // lbtpState (Offset 0) VOR super(name, parent) (Offset 11). Die Prüfung läuft deshalb im
   // super()-Argument, damit sie vor dem Aufruf der Basisklasse erfolgt.
   private static String checkLbtpState(LbtpState lbtpState, String name) {
      Intrinsics.checkNotNullParameter(lbtpState, "lbtpState");
      return name;
   }

   // Bytecode-Hilfe für LbtpStatemachineState (3-Parameter-Konstruktor): Original-Bytecode prüft
   // lbtpState (Offset 0) vor lbtpState.name() (Offset 9).
   private static String lbtpStateName(LbtpState lbtpState) {
      Intrinsics.checkNotNullParameter(lbtpState, "lbtpState");
      return lbtpState.name();
   }

   @Nullable
   public final Function1<String, Either<ErrorResult, Resource>> getGetResourceCallback() {
      return (Function1<String, Either<ErrorResult, Resource>>)this.getResourceCallback;
   }

   public final void setGetResourceCallback(@Nullable Function1<? super String, ? extends Either<ErrorResult, Resource>> $set$$$) {
      this.getResourceCallback = $set$$$;
   }

   @NotNull
   protected final McspDataChannel getChannel() {
      if (this.channel != null) {
         return this.channel;
      }

      Intrinsics.throwUninitializedPropertyAccessException("channel");
      return null;
   }

   protected final void setChannel(@NotNull McspDataChannel $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.channel = $set$$$;
   }

   @NotNull
   protected final Statechart getStatechart() {
      return this.statechart;
   }

   @Nullable
   public final State getIdle$eds_communication_bike3() {
      return this.idle;
   }

   public final void setIdle$eds_communication_bike3(@Nullable State $set$$$) {
      this.idle = $set$$$;
   }

   @Nullable
   public final State getSendPayload$eds_communication_bike3() {
      return this.sendPayload;
   }

   public final void setSendPayload$eds_communication_bike3(@Nullable State $set$$$) {
      this.sendPayload = $set$$$;
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(FlowKt.onEach(this.brcService.getBrcCount(), new LbtpStateMachine.doInit$1(this, null)), this.getScope());
      this.initStateMachine();
   }

   private final void initStateMachine() {
      FlowKt.launchIn(FlowKt.onEach(this.mcspService.getConnected(), new LbtpStateMachine.initStateMachine$1(this, null)), this.getScope());

      try {
         this.setChannel(this.mcspService.getLbtpChannel());
         this.getChannel().addReceiver(this, byteBuffer -> LbtpStateMachine.initStateMachine$lambda$0(this, byteBuffer));
         PseudoState start = new PseudoState("init", this.statechart, 1);
         this.idle = new LbtpStateMachine.LbtpStatemachineState(LbtpState.Idle, this.statechart);
         LbtpStateMachine.LbtpStatemachineState pushReceived = new LbtpStateMachine.LbtpStatemachineState(LbtpState.PushReceived, this.statechart);
         LbtpStateMachine.LbtpStatemachineState receivePayload = new LbtpStateMachine.LbtpStatemachineState(LbtpState.ReceivePayload, this.statechart);
         LbtpStateMachine.LbtpStatemachineState pullReceived = new LbtpStateMachine.LbtpStatemachineState(LbtpState.PullReceived, this.statechart);
         this.sendPayload = new LbtpStateMachine.LbtpStatemachineState(LbtpState.SendPayload, this.statechart);
         LbtpStateMachine.LbtpStatemachineState sendCompletePush = new LbtpStateMachine.LbtpStatemachineState(LbtpState.SendComplete, this.statechart);
         LbtpStateMachine.LbtpStatemachineState waitForCompletePush = new LbtpStateMachine.LbtpStatemachineState(
            "WFC1", LbtpState.WaitForComplete, this.statechart
         );
         LbtpStateMachine.LbtpStatemachineState waitForCompletePull = new LbtpStateMachine.LbtpStatemachineState(
            "WFC2", LbtpState.WaitForComplete, this.statechart
         );
         this.errorOccurred = new LbtpStateMachine.LbtpStatemachineState(LbtpState.ErrorOccurred, this.statechart);
         Supplier<Stream<State>> getAllStates = () -> LbtpStateMachine.initStateMachine$lambda$1(this, pushReceived, receivePayload, pullReceived, sendCompletePush, waitForCompletePush, waitForCompletePull);
         new Transition(start, this.idle);
         new Transition(
            this.idle,
            pushReceived,
            LbtpStateMachine.LbtpEventProvider.INSTANCE.getEvent(LbtpMessage.Push.class),
            this.createAction(LbtpMessage.Push.class, new LbtpStateMachine.initStateMachine$3(this), new LbtpStateMachine.initStateMachine$4(this))
         );
         new Transition(pushReceived, receivePayload, okEvent, this.createAction(LbtpMessage.Push.class, new LbtpStateMachine.initStateMachine$5(this)));
         new Transition(
            receivePayload,
            sendCompletePush,
            LbtpStateMachine.LbtpEventProvider.INSTANCE.getEvent(LbtpMessage.Payload.class),
            this.createAction(LbtpMessage.Payload.class, new LbtpStateMachine.initStateMachine$6(this), new LbtpStateMachine.initStateMachine$7(this))
         );
         new Transition(
            sendCompletePush, waitForCompletePush, okEvent, this.createAction(LbtpMessage.Payload.class, new LbtpStateMachine.initStateMachine$8(this))
         );
         new Transition(
            waitForCompletePush,
            this.idle,
            LbtpStateMachine.LbtpEventProvider.INSTANCE.getEvent(LbtpMessage.Completed.class),
            this.createAction(LbtpMessage.Completed.class, new LbtpStateMachine.initStateMachine$9(this))
         );
         new Transition(
            this.idle,
            pullReceived,
            LbtpStateMachine.LbtpEventProvider.INSTANCE.getEvent(LbtpMessage.Pull.class),
            this.createAction(LbtpMessage.Pull.class, new LbtpStateMachine.initStateMachine$10(this), new LbtpStateMachine.initStateMachine$11(this))
         );
         new Transition(pullReceived, this.sendPayload, okEvent, this.createAction(LbtpMessage.Pull.class, new LbtpStateMachine.initStateMachine$12(this)));
         new Transition(
            this.sendPayload,
            waitForCompletePull,
            LbtpStateMachine.LbtpEventProvider.INSTANCE.getEvent(LbtpMessage.Completed.class),
            this.createAction(LbtpMessage.Completed.class, new LbtpStateMachine.initStateMachine$13(this), new LbtpStateMachine.initStateMachine$14(this))
         );
         new Transition(waitForCompletePull, this.idle, okEvent, this.createAction(LbtpMessage.Completed.class, new LbtpStateMachine.initStateMachine$15(this)));
         new Transition(this.errorOccurred, this.idle, this.createAction(LbtpMessage.Interrupt.class, new LbtpStateMachine.initStateMachine$16(this)));
         new Transition(this.idle, this.idle, errorEvent);
         getAllStates.get().filter(it -> LbtpStateMachine.initStateMachine$lambda$2(this, it)).forEach(s -> LbtpStateMachine.initStateMachine$lambda$3(this, s));
         getAllStates.get().forEach(s -> LbtpStateMachine.initStateMachine$lambda$4(this, s));
         this.statechart.start(this.statechartState);
      } catch (StatechartException statechartException) {
         StatechartException e = statechartException;
         LOGGER.error(statechartException.getMessage(), statechartException);
         MutableStateFlow $this$update$iv = this.get_initializationErrors();

         Object prevValue$iv;
         Object nextValue$iv;
         do {
            prevValue$iv = $this$update$iv.getValue();
            nextValue$iv = (List)prevValue$iv;
            nextValue$iv = CollectionsKt.plus((Collection<? extends ExceptionThrown>)nextValue$iv, new ExceptionThrown(e));
         } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
      }
   }

   @Override
   public void doShutdown() {
      super.doShutdown();
      this.statechart.shutdown();
   }

   public final void resetStateMachine(boolean isError) {
      this.publishErrorOccurred(isError, new Exception(), StatusCode.Unknown, null);
   }

   public static void resetStateMachine$default(LbtpStateMachine instance, boolean isError, int mask, Object marker) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetStateMachine");
      }

      if ((mask & 1) != 0) {
         isError = true;
      }

      instance.resetStateMachine(isError);
   }

   @NotNull
   public final StateFlow<EResourcePullStatus> onResourceShouldBePulled(@Nullable Resource resource) {
      Intrinsics.checkNotNull(resource);
      return this.onResourceShouldBePulled$eds_communication_bike3(resource.getId());
   }

   @NotNull
   public final MutableStateFlow<EResourcePullStatus> onResourceShouldBePulled$eds_communication_bike3(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      Object pullStatusFlow = this.resourcePullStatuses.computeIfAbsent(id, it -> LbtpStateMachine.onResourceShouldBePulled$lambda$6(this, it));
      Intrinsics.checkNotNullExpressionValue(pullStatusFlow, "resourcePullStatuses.com\u2026ouldBePulledCallbacks() }");
      return (MutableStateFlow<EResourcePullStatus>)pullStatusFlow;
   }

   private final MutableStateFlow<EResourcePullStatus> createResourceShouldBePulledCallbacks() {
      return StateFlowKt.MutableStateFlow(EResourcePullStatus.Waiting);
   }

   private final void cleanupResourceShouldBePulledCallbacks(String id, EResourcePullStatus lastStatusToWrite) {
      MutableStateFlow addresses = this.resourcePullStatuses.remove(id);
      if (lastStatusToWrite != null && addresses != null) {
         addresses.setValue(lastStatusToWrite);
      }
   }

   private final void handleUsbMessage(byte[] byteBuffer) {
      Optional optionalMessage;
      if (byteBuffer != null) {
         byte[] it = byteBuffer;
         LbtpMessage.Companion companion = LbtpMessage.Companion;
         ByteBuffer buffer = ByteBuffer.wrap(it);
         Intrinsics.checkNotNullExpressionValue(buffer, "wrap(it)");
         optionalMessage = companion.deserializeOptional(buffer);
      } else {
         optionalMessage = null;
      }

      Optional msg = optionalMessage;
      if (msg != null ? msg.isPresent() : false) {
         Object message = msg.get();
         Intrinsics.checkNotNullExpressionValue(message, "msg.get()");
         this.acceptMessage((LbtpMessage)message);
      } else {
         LOGGER.error("Message parsing failed! {}", byteBuffer);
      }
   }

   protected void sendMessage(@NotNull LbtpMessage msg) {
      Intrinsics.checkNotNullParameter(msg, "msg");
      LOGGER.trace("Sending msg: {} ({})", msg.getType(), msg);
      if (this.mcspService.getConnected().getValue()) {
         this.getChannel().sendData(msg.serialize(CHANNEL_BYTE_ORDER));
      }
   }

   protected void acceptMessage(@NotNull LbtpMessage msg) {
      Intrinsics.checkNotNullParameter(msg, "msg");
      Entry eventEntry = LbtpStateMachine.LbtpEventProvider.INSTANCE.getEvent(msg);
      Event key = (Event)eventEntry.getKey();
      Parameter value = (Parameter)eventEntry.getValue();
      LOGGER.trace("Received msg: {} ({})", key, msg);
      this.statechart.dispatchAsynchron(this.statechartState, key, value);
   }

   @NotNull
   protected final <T1, T extends T1> Either<StatusCode, T> cast(T1 p, @NotNull Class<T> clazz) {
      Intrinsics.checkNotNullParameter(clazz, "clazz");
      if (clazz.isInstance(p)) {
         Either rightResult = Either.right(clazz.cast(p));
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(clazz.cast(p))");
         return rightResult;
      } else {
         LOGGER.error("Not a {}: {}", clazz.getSimpleName(), p);
         Either leftResult = Either.left(StatusCode.Unknown);
         Intrinsics.checkNotNullExpressionValue(leftResult, "left(StatusCode.Unknown)");
         return leftResult;
      }
   }

   private final Either<StatusCode, LbtpStateMachine.LbtpParameter> castParameter(Parameter p) {
      return this.cast(p, LbtpStateMachine.LbtpParameter.class);
   }

   private final void publishOk(com.github.klangfarbe.statechart.Metadata m, Parameter p) {
      this.statechart.dispatchAsynchron(m, okEvent, p);
   }

   private final void publishErrorOccurred(boolean isError, Exception underlyingStackTrace, StatusCode e, Parameter p) {
      if (isError) {
         if (p instanceof LbtpStateMachine.LbtpParameter) {
            LOGGER.error("Error: {} ({})", e.toString(), ((LbtpStateMachine.LbtpParameter)p).getMsg());
         } else {
            LOGGER.error("Error: {} ({})", e.toString(), p);
         }

         LOGGER.debug("At: ", new Exception());
         LOGGER.debug("Caused by: ", underlyingStackTrace);
      }

      this.statechart.dispatchAsynchron(this.statechartState, errorEvent, new LbtpStateMachine.LbtpParameter(new LbtpMessage.Interrupt(e)));
   }

   private final <T extends LbtpMessage, R> Action createAction(
      Class<T> clazz,
      Function1<? super T, ? extends Either<StatusCode, R>> f,
      Function3<? super com.github.klangfarbe.statechart.Metadata, ? super Parameter, ? super R, Unit> fr
   ) {
      Exception creationStackTrace = new Exception();
      return (m, p) -> LbtpStateMachine.createAction$lambda$12(this, f, clazz, creationStackTrace, fr, m, p);
   }

   private final <T extends LbtpMessage, R> Action createAction(Class<T> clazz, Function1<? super T, ? extends Either<StatusCode, R>> f) {
      return this.createAction(clazz, f, LbtpStateMachine.createAction$2.INSTANCE);
   }

   private final Either<ErrorResult, Resource> getResourceById(String id) {
      if (this.getResourceCallback != null) {
         Function1 it = this.getResourceCallback;
         Either callbackResult = (Either)it.invoke(id);
         if (callbackResult != null) {
            return callbackResult;
         }
      }

      Either notSupportedResult = Either.left(new NotSupported(null));
      Intrinsics.checkNotNullExpressionValue(notSupportedResult, "left(BusErrorResult.NotSupported(null))");
      return notSupportedResult;
   }

   private final Either<StatusCode, LbtpMessage> checkPushMessage(LbtpMessage.Push msg) {
      Either eitherErrorResourcePath = this.getResourceById(msg.getResourceId()).orElseTry(LbtpStateMachine::checkPushMessage$lambda$14);
      if (eitherErrorResourcePath.isLeft()) {
         Either leftResult = Either.left(StatusCode.Unknown);
         Intrinsics.checkNotNullExpressionValue(leftResult, "left(StatusCode.Unknown)");
         return leftResult;
      } else {
         this.resourceForPushs = (Resource)eitherErrorResourcePath.getRight();
         Either rightResult = Either.right(msg);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(msg)");
         return rightResult;
      }
   }

   private final Either<StatusCode, LbtpMessage> sendAcceptAfterPush(LbtpMessage.Push msg) {
      this.sendMessage(new LbtpMessage.Accept(0, (Object)null));
      Either rightResult = Either.right(msg);
      Intrinsics.checkNotNullExpressionValue(rightResult, "right(msg)");
      return rightResult;
   }

   private final Either<StatusCode, LbtpMessage> processReceivedPayload(LbtpMessage.Payload msg) {
      if (this.resourceForPushs == null) {
         Either noResourceResult = Either.left(StatusCode.Unknown);
         Intrinsics.checkNotNullExpressionValue(noResourceResult, "left(StatusCode.Unknown)");
         return noResourceResult;
      } else {
         Resource pushResource = this.resourceForPushs;
         Intrinsics.checkNotNull(this.resourceForPushs);
         ByteBuffer dataBuffer = ByteBuffer.wrap(msg.getData());
         Intrinsics.checkNotNullExpressionValue(dataBuffer, "wrap(msg.data)");
         ErrorResult mbError = pushResource.writeBuffer(dataBuffer);
         this.resourceForPushs = null;
         if (mbError != null) {
            LOGGER.error("Error in push - write: {}", mbError);
            Either writeErrorResult = Either.left(StatusCode.Unknown);
            Intrinsics.checkNotNullExpressionValue(writeErrorResult, "left(StatusCode.Unknown)");
            return writeErrorResult;
         } else {
            this.pushSize = msg.getData().length;
            Either rightResult = Either.right(msg);
            Intrinsics.checkNotNullExpressionValue(rightResult, "right(msg)");
            return rightResult;
         }
      }
   }

   private final Either<StatusCode, LbtpMessage> sendCompleteMessagePush(LbtpMessage.Payload msg) {
      if (this.pushSize == null) {
         Either leftResult = Either.left(StatusCode.Unknown);
         Intrinsics.checkNotNullExpressionValue(leftResult, "left(StatusCode.Unknown)");
         return leftResult;
      } else {
         Integer pushSizeValue = this.pushSize;
         Intrinsics.checkNotNull(this.pushSize);
         this.sendMessage(new LbtpMessage.Completed(pushSizeValue, (Object)null));
         Either rightResult = Either.right(msg);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(msg)");
         return rightResult;
      }
   }

   private final Either<StatusCode, LbtpMessage> processCompleteMessagePush(LbtpMessage.Completed msg) {
      Integer pushSizeValue = this.pushSize;
      int messageSize = msg.getSize$pVg5ArA();
      Either result;
      if (pushSizeValue != null && pushSizeValue == messageSize) {
         result = Either.right(msg);
         Intrinsics.checkNotNullExpressionValue(result, "right(msg)");
      } else {
         result = Either.left(StatusCode.SizeMissmatch);
         Intrinsics.checkNotNullExpressionValue(result, "{\n      Either.left(Stat\u2026Code.SizeMissmatch)\n    }");
      }

      return result;
   }

   private final Either<StatusCode, LbtpMessage> checkPullMessage(LbtpMessage.Pull msg) {
      MutableStateFlow notificationAddress = this.resourcePullStatuses.get(msg.getResourceId());
      if (notificationAddress != null) {
         notificationAddress.setValue(EResourcePullStatus.PullReceived);
      }

      Either eitherErrorResourcePath = this.getResourceById(msg.getResourceId());
      if (eitherErrorResourcePath.isLeft()) {
         LOGGER.error("Resource not found: {} ({})", msg.getResourceId(), ((ErrorResult)eitherErrorResourcePath.getLeft()).toString());
         this.cleanupResourceShouldBePulledCallbacks(msg.getResourceId(), EResourcePullStatus.ResourceNotFound);
         Either resourceNotFoundResult = Either.left(StatusCode.UnknownResource);
         Intrinsics.checkNotNullExpressionValue(resourceNotFoundResult, "left(StatusCode.UnknownResource)");
         return resourceNotFoundResult;
      } else {
         Resource mbResourcePath = (Resource)eitherErrorResourcePath.getRight();
         if (mbResourcePath == null) {
            LOGGER.error("Unknown resource: {}", msg.getResourceId());
            this.cleanupResourceShouldBePulledCallbacks(msg.getResourceId(), EResourcePullStatus.ResourceNotFound);
            Either unknownResourceResult = Either.left(StatusCode.UnknownResource);
            Intrinsics.checkNotNullExpressionValue(unknownResourceResult, "left(StatusCode.UnknownResource)");
            return unknownResourceResult;
         } else {
            Long size = mbResourcePath.getSize();
            if (size != null && size >= msg.getOffset$pVg5ArA()) {
               this.resourceForPull = mbResourcePath;
               LOGGER.trace("check pull OK");
               Either rightResult = Either.right(msg);
               Intrinsics.checkNotNullExpressionValue(rightResult, "right(msg)");
               return rightResult;
            } else {
               LOGGER.error("Bad size: {}", size);
               this.cleanupResourceShouldBePulledCallbacks(msg.getResourceId(), EResourcePullStatus.ResourceNotFound);
               Either badSizeResult = Either.left(StatusCode.UnknownResource);
               Intrinsics.checkNotNullExpressionValue(badSizeResult, "left(StatusCode.UnknownResource)");
               return badSizeResult;
            }
         }
      }
   }

   private final Either<StatusCode, LbtpMessage> startSendingPayload(LbtpMessage.Pull msg) {
      MutableStateFlow notificationAddress = this.resourcePullStatuses.get(msg.getResourceId());
      Resource pullResource = this.resourceForPull;
      Intrinsics.checkNotNull(this.resourceForPull);
      Long size = pullResource.getSize();
      if (size == null) {
         Resource pullResourceForCleanup = this.resourceForPull;
         Intrinsics.checkNotNull(this.resourceForPull);
         this.cleanupResourceShouldBePulledCallbacks(pullResourceForCleanup.getId(), EResourcePullStatus.OtherError);
         LOGGER.error("size null!");
         Either sizeUnknownResult = Either.left(StatusCode.Unknown);
         Intrinsics.checkNotNullExpressionValue(sizeUnknownResult, "left(StatusCode.Unknown)");
         return sizeUnknownResult;
      }

      this.pullSize = (int)size.longValue();
      pullResource = this.resourceForPull;
      Intrinsics.checkNotNull(this.resourceForPull);
      Either bufferOrError = pullResource.getContents(msg.getOffset$pVg5ArA());
      if (bufferOrError.isLeft()) {
         LOGGER.error("error getting contents!");
         Resource pullResourceForError = this.resourceForPull;
         Intrinsics.checkNotNull(this.resourceForPull);
         this.cleanupResourceShouldBePulledCallbacks(pullResourceForError.getId(), EResourcePullStatus.ResourceNotFound);
         Either contentsErrorResult = Either.left(StatusCode.Unknown);
         Intrinsics.checkNotNullExpressionValue(contentsErrorResult, "left(StatusCode.Unknown)");
         return contentsErrorResult;
      }

      byte[] data = (byte[])bufferOrError.getRight();
      if (notificationAddress != null) {
         notificationAddress.setValue(EResourcePullStatus.ResourceOpened);
      }

      if (notificationAddress != null) {
         notificationAddress.setValue(EResourcePullStatus.SendingResource);
      }

      LOGGER.info("sending data with size: {} bytes", data.length);
      LOGGER.trace("first 50 bytes: {}", Arrays.toString(ArrayUtils.subarray(data, 0, 50)));
      Intrinsics.checkNotNullExpressionValue(data, "data");
      this.sendMessage(new LbtpMessage.Payload(data));
      this.debugOutputFiles(msg, data);
      Either rightResult = Either.right(msg);
      Intrinsics.checkNotNullExpressionValue(rightResult, "right(msg)");
      return rightResult;
   }

   public final void debugOutputFiles(@NotNull LbtpMessage.Pull msg, @NotNull byte[] data) {
      Intrinsics.checkNotNullParameter(msg, "msg");
      Intrinsics.checkNotNullParameter(data, "data");
      if (this.settings.get(Bes3CommunicationSetting.DebugSaveTransferredFilesToDisk)) {
         try {
            if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
            Path targetDir = this.fileSystem
               .getTemp()
               .resolve("bdpTransferredFiles")
               .resolve(this.lastBrcConnect.format(DateTimeFormatter.ofPattern("uuuu-MM-dd_HH-mm-ss__SSSS")));
            Files.createDirectories(targetDir);
            Path targetFile = targetDir.resolve(KotlinBruecke.UInt_toString$impl(msg.getOffset$pVg5ArA()) + "__" + msg.getResourceId());
            OpenOption[] options = new OpenOption[]{StandardOpenOption.CREATE_NEW};
            Files.write(targetFile, data, options);
            LOGGER.info("DEBUG_SAVE_TRANSFERRED_FILES_TO_DISK: wrote file {}", targetFile);
         } catch (InterruptedException e) {
            LOGGER.warn("DEBUG_SAVE_TRANSFERRED_FILES_TO_DISK: Interrupted saving debug output", e);
            Thread.currentThread().interrupt();
         } catch (Exception e) {
            LOGGER.warn("DEBUG_SAVE_TRANSFERRED_FILES_TO_DISK: Error saving debug output", e);
         }
      }
   }

   private final Either<StatusCode, LbtpMessage> processCompleteMessagePull(LbtpMessage.Completed msg) {
      MutableStateFlow statusFlow;
      if (this.resourceForPull != null) {
         Resource it = this.resourceForPull;
         statusFlow = this.resourcePullStatuses.get(it.getId());
      } else {
         statusFlow = null;
      }

      MutableStateFlow notificationAddress = statusFlow;
      Integer pullSizeValue = this.pullSize;
      int messageSize = msg.getSize$pVg5ArA();
      if (pullSizeValue != null && pullSizeValue == messageSize) {
         if (notificationAddress != null) {
            Resource pullResource = this.resourceForPull;
            Intrinsics.checkNotNull(this.resourceForPull);
            this.cleanupResourceShouldBePulledCallbacks(pullResource.getId(), EResourcePullStatus.SendComplete);
         }

         Either rightResult = Either.right(msg);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(msg)");
         return rightResult;
      } else {
         if (notificationAddress != null) {
            Resource pullResourceForError = this.resourceForPull;
            Intrinsics.checkNotNull(this.resourceForPull);
            this.cleanupResourceShouldBePulledCallbacks(pullResourceForError.getId(), EResourcePullStatus.ErrorInSend);
         }

         LOGGER.error("Size missmatch: {} != {}", KotlinBruecke.UInt_box$impl(msg.getSize$pVg5ArA()), this.pullSize);
         Either sizeMissmatchResult = Either.left(StatusCode.SizeMissmatch);
         Intrinsics.checkNotNullExpressionValue(sizeMissmatchResult, "left(StatusCode.SizeMissmatch)");
         return sizeMissmatchResult;
      }
   }

   private final Either<StatusCode, LbtpMessage> sendCompleteMessagePull(LbtpMessage.Completed msg) {
      if (this.pullSize == null) {
         LOGGER.error("Unknown size!");
         Either leftResult = Either.left(StatusCode.Unknown);
         Intrinsics.checkNotNullExpressionValue(leftResult, "left(StatusCode.Unknown)");
         return leftResult;
      } else {
         Integer pullSizeValue = this.pullSize;
         Intrinsics.checkNotNull(this.pullSize);
         this.sendMessage(new LbtpMessage.Completed(pullSizeValue, (Object)null));
         this.resourceForPull = null;
         this.pullSize = null;
         Either rightResult = Either.right(msg);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(msg)");
         return rightResult;
      }
   }

   private final Either<StatusCode, LbtpMessage> sendErrorMessage(LbtpMessage.Interrupt msg) {
      this.sendMessage(msg);
      this.cleanupHandles();
      Either rightResult = Either.right(msg);
      Intrinsics.checkNotNullExpressionValue(rightResult, "right(msg)");
      return rightResult;
   }

   private final Transition createErrorTransition(State s) {
      return new Transition(s, this.errorOccurred, errorEvent);
   }

   private final Transition createInterruptTransition(State s) {
      return new Transition(
         s,
         this.idle,
         LbtpStateMachine.LbtpEventProvider.INSTANCE.getEvent(LbtpMessage.Interrupt.class),
         this.createAction(LbtpMessage.Interrupt.class, new LbtpStateMachine.createInterruptTransition$1(this))
      );
   }

   @NotNull
   public final State getCurrentState() {
      State currentState = this.statechartState.getData(this.statechart).currentState;
      Intrinsics.checkNotNullExpressionValue(currentState, "statechartState.getData(statechart).currentState");
      return currentState;
   }

   private final void cleanupHandles() {
      this.resourceForPushs = null;
      this.pushSize = null;
      if (this.resourceForPull != null) {
         Resource pullResource = this.resourceForPull;
         Intrinsics.checkNotNull(this.resourceForPull);
         String id = pullResource.getId();
         this.cleanupResourceShouldBePulledCallbacks(id, EResourcePullStatus.OtherError);
      }

      this.resourceForPull = null;
      this.pullSize = null;
   }

   private static final void initStateMachine$lambda$0(LbtpStateMachine this$0, byte[] byteBuffer) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.handleUsbMessage(byteBuffer);
   }

   private static final Stream<State> initStateMachine$lambda$1(
      LbtpStateMachine this$0,
      LbtpStateMachine.LbtpStatemachineState $pushReceived,
      LbtpStateMachine.LbtpStatemachineState $receivePayload,
      LbtpStateMachine.LbtpStatemachineState $pullReceived,
      LbtpStateMachine.LbtpStatemachineState $sendCompletePush,
      LbtpStateMachine.LbtpStatemachineState $waitForCompletePush,
      LbtpStateMachine.LbtpStatemachineState $waitForCompletePull
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($pushReceived, "$pushReceived");
      Intrinsics.checkNotNullParameter($receivePayload, "$receivePayload");
      Intrinsics.checkNotNullParameter($pullReceived, "$pullReceived");
      Intrinsics.checkNotNullParameter($sendCompletePush, "$sendCompletePush");
      Intrinsics.checkNotNullParameter($waitForCompletePush, "$waitForCompletePush");
      Intrinsics.checkNotNullParameter($waitForCompletePull, "$waitForCompletePull");
      State[] states = new State[]{
         this$0.idle,
         $pushReceived,
         $receivePayload,
         $pullReceived,
         this$0.sendPayload,
         $sendCompletePush,
         $waitForCompletePush,
         $waitForCompletePull,
         this$0.errorOccurred
      };
      // Stream.<State>of erzwingt die Varargs-Form (Bytecode: Stream.of([Ljava/lang/Object;)), nicht of(T t)
      return Stream.<State>of(states);
   }

   private static final boolean initStateMachine$lambda$2(LbtpStateMachine this$0, State it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return it != this$0.idle;
   }

   private static final void initStateMachine$lambda$3(LbtpStateMachine this$0, State s) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.createErrorTransition(s);
   }

   private static final void initStateMachine$lambda$4(LbtpStateMachine this$0, State s) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.createInterruptTransition(s);
   }

   private static final MutableStateFlow onResourceShouldBePulled$lambda$6(LbtpStateMachine this$0, String it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(it, "it");
      return this$0.createResourceShouldBePulledCallbacks();
   }

   private static final <T extends LbtpMessage> Either<StatusCode, T> createAction$lambda$12$lambda$8(
      LbtpStateMachine this$0, Class<T> $clazz, LbtpStateMachine.LbtpParameter it
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($clazz, "$clazz");
      LbtpMessage msg = it.getMsg();
      return this$0.cast(msg, $clazz);
   }

   private static final <T extends LbtpMessage, R> Either<StatusCode, R> createAction$lambda$12$lambda$9(
      Function1<? super T, ? extends Either<StatusCode, R>> $tmp0, T p0
   ) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return $tmp0.invoke(p0);
   }

   private static final void createAction$lambda$12$lambda$10(LbtpStateMachine this$0, Exception $creationStackTrace, Parameter $p, StatusCode e) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($creationStackTrace, "$creationStackTrace");
      Intrinsics.checkNotNullParameter($p, "$p");
      Intrinsics.checkNotNullParameter(e, "e");
      this$0.publishErrorOccurred(true, $creationStackTrace, e, $p);
   }

   private static final <R> void createAction$lambda$12$lambda$11(
      Function3<? super com.github.klangfarbe.statechart.Metadata, ? super Parameter, ? super R, Unit> $fr,
      com.github.klangfarbe.statechart.Metadata $m,
      Parameter $p,
      R r
   ) {
      Intrinsics.checkNotNullParameter($fr, "$fr");
      Intrinsics.checkNotNullParameter($m, "$m");
      Intrinsics.checkNotNullParameter($p, "$p");
      $fr.invoke($m, $p, r);
   }

   private static final <T extends LbtpMessage, R> void createAction$lambda$12(
      LbtpStateMachine this$0,
      Function1<? super T, ? extends Either<StatusCode, R>> $f,
      Class<T> $clazz,
      Exception $creationStackTrace,
      Function3<? super com.github.klangfarbe.statechart.Metadata, ? super Parameter, ? super R, Unit> $fr,
      com.github.klangfarbe.statechart.Metadata m,
      Parameter p
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($f, "$f");
      Intrinsics.checkNotNullParameter($clazz, "$clazz");
      Intrinsics.checkNotNullParameter($creationStackTrace, "$creationStackTrace");
      Intrinsics.checkNotNullParameter($fr, "$fr");
      Intrinsics.checkNotNullParameter(m, "m");
      Intrinsics.checkNotNullParameter(p, "p");
      this$0.castParameter(p)
         .andThen(it -> LbtpStateMachine.createAction$lambda$12$lambda$8(this$0, $clazz, it))
         .andThen(it -> LbtpStateMachine.createAction$lambda$12$lambda$9($f, it))
         .handle(
            e -> LbtpStateMachine.createAction$lambda$12$lambda$10(this$0, $creationStackTrace, p, e),
            r -> LbtpStateMachine.createAction$lambda$12$lambda$11($fr, m, p, r)
         );
   }

   private static final Either checkPushMessage$lambda$14() {
      String message = "create resource here";
      throw new NotImplementedError("An operation is not implemented: " + message);
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   private static final Logger access$getLOGGER$cp$LbtpStateMachine() {
      return LOGGER;
   }

   public static final void access$setLastBrcConnect$p(LbtpStateMachine $this, LocalDateTime $set$$$) {
      $this.lastBrcConnect = $set$$$;
   }

   public static final Either access$checkPushMessage(LbtpStateMachine $this, LbtpMessage.Push msg) {
      return $this.checkPushMessage(msg);
   }

   public static final void access$publishOk(LbtpStateMachine $this, com.github.klangfarbe.statechart.Metadata m, Parameter p) {
      $this.publishOk(m, p);
   }

   public static final Either access$sendAcceptAfterPush(LbtpStateMachine $this, LbtpMessage.Push msg) {
      return $this.sendAcceptAfterPush(msg);
   }

   public static final Either access$processReceivedPayload(LbtpStateMachine $this, LbtpMessage.Payload msg) {
      return $this.processReceivedPayload(msg);
   }

   public static final Either access$sendCompleteMessagePush(LbtpStateMachine $this, LbtpMessage.Payload msg) {
      return $this.sendCompleteMessagePush(msg);
   }

   public static final Either access$processCompleteMessagePush(LbtpStateMachine $this, LbtpMessage.Completed msg) {
      return $this.processCompleteMessagePush(msg);
   }

   public static final Either access$checkPullMessage(LbtpStateMachine $this, LbtpMessage.Pull msg) {
      return $this.checkPullMessage(msg);
   }

   public static final Either access$startSendingPayload(LbtpStateMachine $this, LbtpMessage.Pull msg) {
      return $this.startSendingPayload(msg);
   }

   public static final Either access$processCompleteMessagePull(LbtpStateMachine $this, LbtpMessage.Completed msg) {
      return $this.processCompleteMessagePull(msg);
   }

   public static final Either access$sendCompleteMessagePull(LbtpStateMachine $this, LbtpMessage.Completed msg) {
      return $this.sendCompleteMessagePull(msg);
   }

   public static final Either access$sendErrorMessage(LbtpStateMachine $this, LbtpMessage.Interrupt msg) {
      return $this.sendErrorMessage(msg);
   }

   public static final void access$cleanupHandles(LbtpStateMachine $this) {
      $this.cleanupHandles();
   }

   public static final ByteOrder access$getCHANNEL_BYTE_ORDER$cp() {
      return CHANNEL_BYTE_ORDER;
   }

   public static final Event access$getOkEvent$cp() {
      return okEvent;
   }

   public static final Event access$getErrorEvent$cp() {
      return errorEvent;
   }

   static {
      ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
      Intrinsics.checkNotNullExpressionValue(ByteOrder.BIG_ENDIAN, "BIG_ENDIAN");
      CHANNEL_BYTE_ORDER = byteOrder;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine$Companion;",
            "",
            "()V",
            "CHANNEL_BYTE_ORDER",
            "Ljava/nio/ByteOrder;",
            "getCHANNEL_BYTE_ORDER",
            "()Ljava/nio/ByteOrder;",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "errorEvent",
            "Lcom/github/klangfarbe/statechart/Event;",
            "getErrorEvent",
            "()Lcom/github/klangfarbe/statechart/Event;",
            "okEvent",
            "getOkEvent",
            "eds-communication-bike3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final ByteOrder getCHANNEL_BYTE_ORDER() {
         return LbtpStateMachine.access$getCHANNEL_BYTE_ORDER$cp();
      }

      @NotNull
      protected final Event getOkEvent() {
         return LbtpStateMachine.access$getOkEvent$cp();
      }

      @NotNull
      protected final Event getErrorEvent() {
         return LbtpStateMachine.access$getErrorEvent$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002",
      d2 = {
            "com/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine$Companion$errorEvent$1",
            "Lcom/github/klangfarbe/statechart/Event;",
            "eds-communication-bike3"
      }
   )
   public static final class Companion$errorEvent$1 extends Event {
      Companion$errorEvent$1() {
         super("Error");
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002",
      d2 = {
            "com/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine$Companion$okEvent$1",
            "Lcom/github/klangfarbe/statechart/Event;",
            "eds-communication-bike3"
      }
   )
   public static final class Companion$okEvent$1 extends Event {
      Companion$okEvent$1() {
         super("Ok");
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0006J\u0016\u0010\f\u001a\u00020\u00072\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005R.\u0010\u0003\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine$LbtpEventProvider;",
            "",
            "()V",
            "events",
            "",
            "Ljava/lang/Class;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "Lcom/github/klangfarbe/statechart/Event;",
            "getEvents$eds_communication_bike3",
            "()Ljava/util/Map;",
            "setEvents$eds_communication_bike3",
            "(Ljava/util/Map;)V",
            "getEvent",
            "",
            "Lcom/github/klangfarbe/statechart/Parameter;",
            "message",
            "forMessage",
            "eds-communication-bike3"
      }
   )
   public static final class LbtpEventProvider {
      @NotNull
      public static final LbtpStateMachine.LbtpEventProvider INSTANCE = new LbtpStateMachine.LbtpEventProvider();
      @NotNull
      private static Map<Class<? extends LbtpMessage>, Event> events = new HashMap<>();

      private LbtpEventProvider() {
      }

      @NotNull
      public final Map<Class<? extends LbtpMessage>, Event> getEvents$eds_communication_bike3() {
         return events;
      }

      public final void setEvents$eds_communication_bike3(@NotNull Map<Class<? extends LbtpMessage>, Event> $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         events = $set$$$;
      }

      @NotNull
      public final Event getEvent(@NotNull Class<? extends LbtpMessage> forMessage) {
         Intrinsics.checkNotNullParameter(forMessage, "forMessage");
         Object event = events.computeIfAbsent(forMessage, it -> LbtpStateMachine.LbtpEventProvider.getEvent$lambda$0(forMessage, it));
         Intrinsics.checkNotNullExpressionValue(event, "events.computeIfAbsent(f\u2026canonicalName) {}\n      }");
         return (Event)event;
      }

      @NotNull
      public final Entry<Event, Parameter> getEvent(@NotNull LbtpMessage message) {
         Intrinsics.checkNotNullParameter(message, "message");
         Entry entry = Map.entry(this.getEvent((Class<? extends LbtpMessage>)message.getClass()), new LbtpStateMachine.LbtpParameter(message));
         Intrinsics.checkNotNullExpressionValue(entry, "entry(getEvent(message.j\u2026, LbtpParameter(message))");
         return entry;
      }

      private static final Event getEvent$lambda$0(Class $forMessage, Class it) {
         Intrinsics.checkNotNullParameter($forMessage, "$forMessage");
         Intrinsics.checkNotNullParameter(it, "it");
         String canonicalName = $forMessage.getCanonicalName();
         return new LbtpStateMachine.LbtpEventProvider.getEvent$1$1(canonicalName);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002",
         d2 = {
               "com/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine$LbtpEventProvider$getEvent$1$1",
               "Lcom/github/klangfarbe/statechart/Event;",
               "eds-communication-bike3"
         }
      )
      public static final class getEvent$1$1 extends Event {
         getEvent$1$1(String $super_call_param$1) {
            super($super_call_param$1);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine$LbtpParameter;",
            "Lcom/github/klangfarbe/statechart/Parameter;",
            "msg",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "(Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;)V",
            "getMsg",
            "()Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "eds-communication-bike3"
      }
   )
   public static final class LbtpParameter extends Parameter {
      @NotNull
      private final LbtpMessage msg;

      public LbtpParameter(@NotNull LbtpMessage msg) {
         super();
         Intrinsics.checkNotNullParameter(msg, "msg");
         this.msg = msg;
      }

      @NotNull
      public final LbtpMessage getMsg() {
         return this.msg;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006B!\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine$LbtpStatemachineState;",
            "Lcom/github/klangfarbe/statechart/State;",
            "lbtpState",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpState;",
            "parent",
            "Lcom/github/klangfarbe/statechart/Context;",
            "(Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine;Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpState;Lcom/github/klangfarbe/statechart/Context;)V",
            "name",
            "",
            "(Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpState;Lcom/github/klangfarbe/statechart/Context;)V",
            "eds-communication-bike3"
      }
   )
   public final class LbtpStatemachineState extends State {
      @NotNull
      private final LbtpState lbtpState;

      // REKONSTRUIERT: Kotlin-`inner class` → Java-Innenklasse: die äußere Instanz ist der
      // implizite erste Konstruktorparameter (Original-Bytecode: Descriptor
      // (LbtpStateMachine;String;LbtpState;Context)V; das Feld this$0 erzeugt javac).
      // State(name, parent) wirft StatechartException (geprüfte Ausnahme). Kotlin kennt keine
      // geprüften Ausnahmen, deshalb steht im Original-Bytecode keine Exception-Tabelle und die
      // Ausnahme wird unverändert weitergereicht. In Java muss sie deklariert werden: javac erlaubt
      // den super()-Aufruf nur als erste Anweisung ("call to super must be first statement in
      // constructor"), ein try/catch um super() – und damit ein sneakyThrow – ist mit javac 17
      // (--release 17) nicht darstellbar. Die Exception erreicht denselben Aufrufer wie im Original
      // (initStateMachine() fängt StatechartException an dieser Stelle).
      // Bytecode-Reihenfolge: checkNotNullParameter(lbtpState) (Offset 0) → this$0 (Offset 6) →
      // super(name, parent) (Offset 11) → lbtpState (Offset 18) → setEntryAction (Offset 24).
      public LbtpStatemachineState(@NotNull String name, @Nullable LbtpState lbtpState, Context parent) throws StatechartException {
         super(LbtpStateMachine.checkLbtpState(lbtpState, name), parent);
         this.lbtpState = lbtpState;
         this.setEntryAction((metadata, parameter) -> LbtpStateMachine.LbtpStatemachineState._init_$lambda$0(this, metadata, parameter));
      }

      // Bytecode-Reihenfolge: checkNotNullParameter(lbtpState) (Offset 0) → lbtpState.name()
      // (Offset 9) → Aufruf des 4-Parameter-Konstruktors (Offset 14, dort erneut Prüfung).
      public LbtpStatemachineState(@Nullable LbtpState lbtpState, Context parent) throws StatechartException {
         this(LbtpStateMachine.lbtpStateName(lbtpState), lbtpState, parent);
      }

      private static final void _init_$lambda$0(LbtpStateMachine.LbtpStatemachineState this$0, com.github.klangfarbe.statechart.Metadata metadata, Parameter parameter) {
         Intrinsics.checkNotNullParameter(this$0, "this$0");
         LbtpStateMachine.access$getLOGGER$cp$LbtpStateMachine().info("Entered state: {}", this$0.lbtpState);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u0002H\u0004H\n\u00a2\u0006\u0004\b\n\u0010\u000b",
      d2 = {
            "<anonymous>",
            "",
            "T",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "R",
            "<anonymous parameter 0>",
            "Lcom/github/klangfarbe/statechart/Metadata;",
            "<anonymous parameter 1>",
            "Lcom/github/klangfarbe/statechart/Parameter;",
            "<anonymous parameter 2>",
            "invoke",
            "(Lcom/github/klangfarbe/statechart/Metadata;Lcom/github/klangfarbe/statechart/Parameter;Ljava/lang/Object;)V"
      }
   )
   static final class createAction$2<R> extends Lambda implements Function3 {  // Typargumente angepasst (Original generisch)
      public static final LbtpStateMachine.createAction$2 INSTANCE = new LbtpStateMachine.createAction$2();

      createAction$2() {
         super(3);
      }

      public final void invoke(@NotNull com.github.klangfarbe.statechart.Metadata metadata, @NotNull Parameter parameter, R result) {
         Intrinsics.checkNotNullParameter(metadata, "<anonymous parameter 0>");
         Intrinsics.checkNotNullParameter(parameter, "<anonymous parameter 1>");
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2, Object p3) {
         this.invoke(((com.github.klangfarbe.statechart.Metadata)p1), ((com.github.klangfarbe.statechart.Parameter)p2), p3);
         return kotlin.Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "",
            "kotlin.jvm.PlatformType",
            "<name for destructuring parameter 0>",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Interrupt;",
            "invoke"
      }
   )
   static final class createInterruptTransition$1
      extends Lambda<Either<StatusCode, Unit>>
      implements Function1<LbtpMessage.Interrupt, Either<StatusCode, Unit>> {
      final LbtpStateMachine this$0;

      createInterruptTransition$1(LbtpStateMachine $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<StatusCode, Unit> invoke(@NotNull LbtpMessage.Interrupt interrupt) {
         Intrinsics.checkNotNullParameter(interrupt, "<name for destructuring parameter 0>");
         StatusCode statusCode = interrupt.component1();
         LbtpStateMachine.access$getLOGGER$cp$LbtpStateMachine().error("Transmission interrupted! {}", statusCode.name());
         LbtpStateMachine.access$cleanupHandles(this.this$0);
         if (this.this$0.getCurrentState() == this.this$0.getSendPayload$eds_communication_bike3()) {
            LbtpStateMachine.access$getLOGGER$cp$LbtpStateMachine().info("Cancelling running transfer...");
            this.this$0.getChannel().cancelCurrentTransferByTruncating();
         }

         Either rightResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(Unit)");
         return rightResult;
      }
   }

   @DebugMetadata(
      f = "LbtpStateMachine.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpStateMachine$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "e", ""}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Object, Object, Object> {  // Typargumente angepasst (Original generisch)
      int label;
      int I$0;
      final LbtpStateMachine this$0;

      doInit$1(LbtpStateMachine $receiver, Continuation $completion) {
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
               int e = this.I$0;
               if (e != 1) {
                  LbtpStateMachine.access$getLOGGER$cp$LbtpStateMachine().info("Resetting state machine due to disconnect");
                  this.this$0.resetStateMachine(false);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         LbtpStateMachine.doInit$1 continuation = new LbtpStateMachine.doInit$1(this.this$0, $completion);
         continuation.I$0 = ((Number)value).intValue();
         return continuation;
      }

      @Nullable
      public final Object invoke(int p1, @Nullable Continuation<? super Unit> p2) {
         return ((LbtpStateMachine.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((java.lang.Number)p1).intValue(), ((kotlin.coroutines.Continuation)p2));
      }
   }

   @DebugMetadata(
      f = "LbtpStateMachine.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpStateMachine$initStateMachine$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "connected", ""}
   )
   static final class initStateMachine$1 extends SuspendLambda implements Function2<Object, Object, Object> {  // Typargumente angepasst (Original generisch)
      int label;
      boolean Z$0;
      final LbtpStateMachine this$0;

      initStateMachine$1(LbtpStateMachine $receiver, Continuation $completion) {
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
               boolean connected = this.Z$0;
               if (!connected) {
                  LbtpStateMachine.access$getLOGGER$cp$LbtpStateMachine().info("Resetting state machine due to mcsp disconnect");
                  this.this$0.resetStateMachine(false);
               } else {
                  LbtpStateMachine instance = this.this$0;
                  LocalDateTime now = LocalDateTime.now();
                  Intrinsics.checkNotNullExpressionValue(now, "now()");
                  LbtpStateMachine.access$setLastBrcConnect$p(instance, now);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         LbtpStateMachine.initStateMachine$1 continuation = new LbtpStateMachine.initStateMachine$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((LbtpStateMachine.initStateMachine$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue(), ((kotlin.coroutines.Continuation)p2));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "msg",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Pull;",
            "invoke"
      }
   )
   static final class initStateMachine$10
      extends Lambda<Either<StatusCode, LbtpMessage>>
      implements Function1<LbtpMessage.Pull, Either<StatusCode, LbtpMessage>> {
      final LbtpStateMachine this$0;

      initStateMachine$10(LbtpStateMachine $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<StatusCode, LbtpMessage> invoke(@NotNull LbtpMessage.Pull msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return LbtpStateMachine.access$checkPullMessage(this.this$0, msg);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "",
            "m",
            "Lcom/github/klangfarbe/statechart/Metadata;",
            "p",
            "Lcom/github/klangfarbe/statechart/Parameter;",
            "<anonymous parameter 2>",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "invoke"
      }
   )
   static final class initStateMachine$11 extends Lambda implements Function3 {  // Typargumente angepasst (Original generisch)
      final LbtpStateMachine this$0;

      initStateMachine$11(LbtpStateMachine $receiver) {
         super(3);
         this.this$0 = $receiver;
      }

      public final void invoke(@NotNull com.github.klangfarbe.statechart.Metadata m, @NotNull Parameter p, @NotNull LbtpMessage msg) {
         Intrinsics.checkNotNullParameter(m, "m");
         Intrinsics.checkNotNullParameter(p, "p");
         Intrinsics.checkNotNullParameter(msg, "<anonymous parameter 2>");
         LbtpStateMachine.access$publishOk(this.this$0, m, p);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2, Object p3) {
         this.invoke(((com.github.klangfarbe.statechart.Metadata)p1), ((com.github.klangfarbe.statechart.Parameter)p2), ((com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpMessage)p3));
         return kotlin.Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "msg",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Pull;",
            "invoke"
      }
   )
   static final class initStateMachine$12
      extends Lambda<Either<StatusCode, LbtpMessage>>
      implements Function1<LbtpMessage.Pull, Either<StatusCode, LbtpMessage>> {
      final LbtpStateMachine this$0;

      initStateMachine$12(LbtpStateMachine $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<StatusCode, LbtpMessage> invoke(@NotNull LbtpMessage.Pull msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return LbtpStateMachine.access$startSendingPayload(this.this$0, msg);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "msg",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Completed;",
            "invoke"
      }
   )
   static final class initStateMachine$13
      extends Lambda<Either<StatusCode, LbtpMessage>>
      implements Function1<LbtpMessage.Completed, Either<StatusCode, LbtpMessage>> {
      final LbtpStateMachine this$0;

      initStateMachine$13(LbtpStateMachine $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<StatusCode, LbtpMessage> invoke(@NotNull LbtpMessage.Completed msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return LbtpStateMachine.access$processCompleteMessagePull(this.this$0, msg);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "",
            "m",
            "Lcom/github/klangfarbe/statechart/Metadata;",
            "p",
            "Lcom/github/klangfarbe/statechart/Parameter;",
            "<anonymous parameter 2>",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "invoke"
      }
   )
   static final class initStateMachine$14 extends Lambda implements Function3 {  // Typargumente angepasst (Original generisch)
      final LbtpStateMachine this$0;

      initStateMachine$14(LbtpStateMachine $receiver) {
         super(3);
         this.this$0 = $receiver;
      }

      public final void invoke(@NotNull com.github.klangfarbe.statechart.Metadata m, @NotNull Parameter p, @NotNull LbtpMessage msg) {
         Intrinsics.checkNotNullParameter(m, "m");
         Intrinsics.checkNotNullParameter(p, "p");
         Intrinsics.checkNotNullParameter(msg, "<anonymous parameter 2>");
         LbtpStateMachine.access$publishOk(this.this$0, m, p);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2, Object p3) {
         this.invoke(((com.github.klangfarbe.statechart.Metadata)p1), ((com.github.klangfarbe.statechart.Parameter)p2), ((com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpMessage)p3));
         return kotlin.Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "msg",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Completed;",
            "invoke"
      }
   )
   static final class initStateMachine$15
      extends Lambda<Either<StatusCode, LbtpMessage>>
      implements Function1<LbtpMessage.Completed, Either<StatusCode, LbtpMessage>> {
      final LbtpStateMachine this$0;

      initStateMachine$15(LbtpStateMachine $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<StatusCode, LbtpMessage> invoke(@Nullable LbtpMessage.Completed msg) {
         return LbtpStateMachine.access$sendCompleteMessagePull(this.this$0, msg);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "msg",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Interrupt;",
            "invoke"
      }
   )
   static final class initStateMachine$16
      extends Lambda<Either<StatusCode, LbtpMessage>>
      implements Function1<LbtpMessage.Interrupt, Either<StatusCode, LbtpMessage>> {
      final LbtpStateMachine this$0;

      initStateMachine$16(LbtpStateMachine $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<StatusCode, LbtpMessage> invoke(@NotNull LbtpMessage.Interrupt msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return LbtpStateMachine.access$sendErrorMessage(this.this$0, msg);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "msg",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Push;",
            "invoke"
      }
   )
   static final class initStateMachine$3
      extends Lambda<Either<StatusCode, LbtpMessage>>
      implements Function1<LbtpMessage.Push, Either<StatusCode, LbtpMessage>> {
      final LbtpStateMachine this$0;

      initStateMachine$3(LbtpStateMachine $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<StatusCode, LbtpMessage> invoke(@NotNull LbtpMessage.Push msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return LbtpStateMachine.access$checkPushMessage(this.this$0, msg);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "",
            "m",
            "Lcom/github/klangfarbe/statechart/Metadata;",
            "p",
            "Lcom/github/klangfarbe/statechart/Parameter;",
            "<anonymous parameter 2>",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "invoke"
      }
   )
   static final class initStateMachine$4 extends Lambda implements Function3 {  // Typargumente angepasst (Original generisch)
      final LbtpStateMachine this$0;

      initStateMachine$4(LbtpStateMachine $receiver) {
         super(3);
         this.this$0 = $receiver;
      }

      public final void invoke(@NotNull com.github.klangfarbe.statechart.Metadata m, @NotNull Parameter p, @NotNull LbtpMessage msg) {
         Intrinsics.checkNotNullParameter(m, "m");
         Intrinsics.checkNotNullParameter(p, "p");
         Intrinsics.checkNotNullParameter(msg, "<anonymous parameter 2>");
         LbtpStateMachine.access$publishOk(this.this$0, m, p);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2, Object p3) {
         this.invoke(((com.github.klangfarbe.statechart.Metadata)p1), ((com.github.klangfarbe.statechart.Parameter)p2), ((com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpMessage)p3));
         return kotlin.Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "msg",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Push;",
            "invoke"
      }
   )
   static final class initStateMachine$5
      extends Lambda<Either<StatusCode, LbtpMessage>>
      implements Function1<LbtpMessage.Push, Either<StatusCode, LbtpMessage>> {
      final LbtpStateMachine this$0;

      initStateMachine$5(LbtpStateMachine $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<StatusCode, LbtpMessage> invoke(@NotNull LbtpMessage.Push msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return LbtpStateMachine.access$sendAcceptAfterPush(this.this$0, msg);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "msg",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Payload;",
            "invoke"
      }
   )
   static final class initStateMachine$6
      extends Lambda<Either<StatusCode, LbtpMessage>>
      implements Function1<LbtpMessage.Payload, Either<StatusCode, LbtpMessage>> {
      final LbtpStateMachine this$0;

      initStateMachine$6(LbtpStateMachine $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<StatusCode, LbtpMessage> invoke(@NotNull LbtpMessage.Payload msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return LbtpStateMachine.access$processReceivedPayload(this.this$0, msg);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "",
            "m",
            "Lcom/github/klangfarbe/statechart/Metadata;",
            "p",
            "Lcom/github/klangfarbe/statechart/Parameter;",
            "<anonymous parameter 2>",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "invoke"
      }
   )
   static final class initStateMachine$7 extends Lambda implements Function3 {  // Typargumente angepasst (Original generisch)
      final LbtpStateMachine this$0;

      initStateMachine$7(LbtpStateMachine $receiver) {
         super(3);
         this.this$0 = $receiver;
      }

      public final void invoke(@NotNull com.github.klangfarbe.statechart.Metadata m, @NotNull Parameter p, @NotNull LbtpMessage msg) {
         Intrinsics.checkNotNullParameter(m, "m");
         Intrinsics.checkNotNullParameter(p, "p");
         Intrinsics.checkNotNullParameter(msg, "<anonymous parameter 2>");
         LbtpStateMachine.access$publishOk(this.this$0, m, p);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2, Object p3) {
         this.invoke(((com.github.klangfarbe.statechart.Metadata)p1), ((com.github.klangfarbe.statechart.Parameter)p2), ((com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpMessage)p3));
         return kotlin.Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "msg",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Payload;",
            "invoke"
      }
   )
   static final class initStateMachine$8
      extends Lambda<Either<StatusCode, LbtpMessage>>
      implements Function1<LbtpMessage.Payload, Either<StatusCode, LbtpMessage>> {
      final LbtpStateMachine this$0;

      initStateMachine$8(LbtpStateMachine $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<StatusCode, LbtpMessage> invoke(@Nullable LbtpMessage.Payload msg) {
         return LbtpStateMachine.access$sendCompleteMessagePush(this.this$0, msg);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/StatusCode;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage;",
            "msg",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpMessage$Completed;",
            "invoke"
      }
   )
   static final class initStateMachine$9
      extends Lambda<Either<StatusCode, LbtpMessage>>
      implements Function1<LbtpMessage.Completed, Either<StatusCode, LbtpMessage>> {
      final LbtpStateMachine this$0;

      initStateMachine$9(LbtpStateMachine $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<StatusCode, LbtpMessage> invoke(@NotNull LbtpMessage.Completed msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return LbtpStateMachine.access$processCompleteMessagePush(this.this$0, msg);
      }
   }
}
