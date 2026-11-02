package com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component.Errors.TransformerReturnedNull;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService.MessageBusError;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService.RetiredRequest;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.RequestSuspend.ReadRequest;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.messagebus.DataPointExtensionsKt;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.log4j.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0016\u0018\u0000 A*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004:\u0001AB_\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0010\r\u001a\u00028\u0001\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0012\u00a2\u0006\u0002\u0010\u0013Bm\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015\u0012\u0006\u0010\r\u001a\u00028\u0001\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0012\u00a2\u0006\u0002\u0010\u0016J\u001f\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010.H\u0096A\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010/J*\u00100\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0006\u0012\u0004\b\u00028\u0001012\u0006\u00103\u001a\u000204H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0002\u00105J\u0006\u00106\u001a\u000207J\b\u00108\u001a\u000209H\u0016J8\u0010:\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0006\u0012\u0004\b\u00028\u0001012\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00028\u000001H\u0080@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b<\u0010=J1\u0010>\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0006\u0012\u0004\b\u00028\u000101*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00028\u0000012\u0006\u0010?\u001a\u000209H\u0004\u00f8\u0001\u0001J1\u0010@\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0006\u0012\u0004\b\u00028\u000101*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00028\u0000012\u0006\u0010?\u001a\u000209H\u0002\u00f8\u0001\u0001R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\r\u001a\u00028\u0001\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010 R\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0012X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010$X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\b%\u0010&R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0012\u0010)\u001a\u00028\u0001X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\b*\u0010\u001a\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b9\u00a8\u0006B",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "K",
         "T",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "componentConnected",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "singleThreadedScheduler",
         "Lkotlin/coroutines/CoroutineContext;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "dp",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "defaultValue",
         "useCases",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
         "readTransformer",
         "Lkotlin/Function1;",
         "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lcom/bosch/ebike/messagebus/ReadableDataPoint;Ljava/lang/Object;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V",
         "stateDelegate",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lcom/bosch/ebike/messagebus/ReadableDataPoint;Lkotlinx/coroutines/flow/MutableStateFlow;Ljava/lang/Object;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V",
         "_rawValue",
         "",
         "getDefaultValue",
         "()Ljava/lang/Object;",
         "Ljava/lang/Object;",
         "getMessageBusScheduler",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "rawValue",
         "getRawValue",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "getReadTransformer",
         "()Lkotlin/jvm/functions/Function1;",
         "replayCache",
         "",
         "getReplayCache",
         "()Ljava/util/List;",
         "getUseCases",
         "()Ljava/util/Set;",
         "value",
         "getValue",
         "collect",
         "",
         "collector",
         "Lkotlinx/coroutines/flow/FlowCollector;",
         "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "forceUpdate",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "inForeground",
         "",
         "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "reset",
         "",
         "toString",
         "",
         "updateCacheExternal",
         "readResult",
         "updateCacheExternal$eds_adapter_bes3",
         "(Lcom/bosch/ebike/diagnostic/common/common/either/Either;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "updateCacheFromBike",
         "actionName",
         "updateCacheFromBikeInternal",
         "Companion",
         "eds-adapter-bes3"
   }
)
public class BikeStateImpl<K, T> implements BikeState<T>, StateFlow<T> {
   @NotNull
   public static final BikeStateImpl.Companion Companion = new BikeStateImpl.Companion(null);
   @NotNull
   private final StateFlow<EConnectedState> componentConnected;
   @NotNull
   private final CoroutineContext singleThreadedScheduler;
   @NotNull
   private final MessageBusSchedulerService messageBusScheduler;
   @NotNull
   private final ReadableDataPoint<K> dp;
   @NotNull
   private final MutableStateFlow<T> stateDelegate;
   private final T defaultValue;
   @NotNull
   private final Set<MainUseCase> useCases;
   @NotNull
   private final Function1<K, T> readTransformer;
   private final StateFlow<T> $$delegate_0;
   @NotNull
   private final MutableStateFlow<Object> _rawValue;
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeStateImpl.class);

   private BikeStateImpl(
      StateFlow<? extends EConnectedState> componentConnected,
      CoroutineContext singleThreadedScheduler,
      MessageBusSchedulerService messageBusScheduler,
      ReadableDataPoint<K> dp,
      MutableStateFlow<T> stateDelegate,
      T defaultValue,
      Set<? extends MainUseCase> useCases,
      Function1<? super K, ? extends T> readTransformer
   ) {
      this.componentConnected = (StateFlow)componentConnected;
      this.singleThreadedScheduler = singleThreadedScheduler;
      this.messageBusScheduler = messageBusScheduler;
      this.dp = dp;
      this.stateDelegate = stateDelegate;
      this.defaultValue = (T)defaultValue;
      this.useCases = (Set)useCases;
      this.readTransformer = (Function1)readTransformer;
      this.$$delegate_0 = FlowKt.asStateFlow(stateDelegate);
      this._rawValue = StateFlowKt.MutableStateFlow(null);
   }

   @NotNull
   protected final MessageBusSchedulerService getMessageBusScheduler() {
      return this.messageBusScheduler;
   }

   public final T getDefaultValue() {
      return this.defaultValue;
   }

   @NotNull
   public final Set<MainUseCase> getUseCases() {
      return this.useCases;
   }

   @NotNull
   protected final Function1<K, T> getReadTransformer() {
      return this.readTransformer;
   }

   @NotNull
   @Override
   public List<T> getReplayCache() {
      return this.$$delegate_0.getReplayCache();
   }

   @Override
   public T getValue() {
      return this.$$delegate_0.getValue();
   }

   @Nullable
   @Override
   public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
      return this.$$delegate_0.collect(collector, $completion);
   }

   public BikeStateImpl(
      @NotNull StateFlow<? extends EConnectedState> componentConnected,
      @NotNull CoroutineContext singleThreadedScheduler,
      @NotNull MessageBusSchedulerService messageBusScheduler,
      @NotNull ReadableDataPoint<K> dp,
      T defaultValue,
      @NotNull Set<? extends MainUseCase> useCases,
      @NotNull Function1<? super K, ? extends T> readTransformer
   ) {
      this(
         componentConnected,
         singleThreadedScheduler,
         messageBusScheduler,
         dp,
         StateFlowKt.MutableStateFlow((T)defaultValue),
         (T)defaultValue,
         useCases,
         readTransformer
      );
      Intrinsics.checkNotNullParameter(componentConnected, "componentConnected");
      Intrinsics.checkNotNullParameter(singleThreadedScheduler, "singleThreadedScheduler");
      Intrinsics.checkNotNullParameter(messageBusScheduler, "messageBusScheduler");
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(useCases, "useCases");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
   }

   @NotNull
   @Override
   public StateFlow<Object> getRawValue() {
      return FlowKt.asStateFlow(this._rawValue);
   }

   @Nullable
   @Override
   public Object forceUpdate(boolean inForeground, @NotNull Continuation $completion) {
      return forceUpdate$suspendImpl(this, inForeground, $completion);
   }

   static Object forceUpdate$suspendImpl(BikeStateImpl $this, boolean inForeground, Continuation $completion) {
      Continuation uninterceptedContinuation = $completion;
      SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(uninterceptedContinuation));
      Continuation cont = safeContinuation;
      $this.messageBusScheduler
         .receiveRequest(
            new ReadRequest<>(
               inForeground,
               $this.dp,
               (Function2)(
                  new BikeStateImpl.forceUpdate$2$1<>($this, cont, null)
               )
            )
         )
         .handleLeft(new BikeStateImpl.forceUpdate$2$2<>(cont));
      Object updateResult = safeContinuation.getOrThrow();
      if (updateResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended($completion);
      }

      return updateResult;
   }

   public final void reset() {
      this.stateDelegate.setValue(this.defaultValue);
      this._rawValue.setValue(null);
   }

   @Nullable
   public final Object updateCacheExternal$eds_adapter_bes3(
      @NotNull Either<ErrorResult, K> readResult, @NotNull Continuation<? super Either<ErrorResult, T>> $completion
   ) {
      return BuildersKt.withContext(
         this.singleThreadedScheduler,
         (Function2<? super CoroutineScope, ? super Continuation<? super Either<ErrorResult, T>>, ? extends Object>)(
            new BikeStateImpl.updateCacheExternal$2<>(this, readResult, null)
         ),
         $completion
      );
   }

   @NotNull
   protected final Either<ErrorResult, T> updateCacheFromBike(@NotNull Either<ErrorResult, K> $this$updateCacheFromBike, @NotNull String actionName) {
      Intrinsics.checkNotNullParameter($this$updateCacheFromBike, "<this>");
      Intrinsics.checkNotNullParameter(actionName, "actionName");
      Either guardedResult = $this$updateCacheFromBike.guard(lp$0 -> BikeStateImpl.updateCacheFromBike$lambda$1(this, lp$0), lp$0 -> BikeStateImpl.updateCacheFromBike$lambda$2(lp$0));
      Intrinsics.checkNotNullExpressionValue(guardedResult, "this.guard({\n      compo\u2026vice.RetiredRequest\n    }");
      return this.updateCacheFromBikeInternal(guardedResult, actionName);
   }

   private final Either<ErrorResult, T> updateCacheFromBikeInternal(Either<ErrorResult, K> $this$updateCacheFromBikeInternal, String actionName) {
      Either result = $this$updateCacheFromBikeInternal.andThen(lp$0 -> BikeStateImpl.updateCacheFromBikeInternal$lambda$3(this, lp$0));
      result.observeLeft(lp$0 -> BikeStateImpl.updateCacheFromBikeInternal$lambda$4(this, actionName, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0)).observeRight(lp$0 -> BikeStateImpl.updateCacheFromBikeInternal$lambda$5(actionName, this, (kotlin.Pair)lp$0));
      Either mappedResult = result.mapRight(lp$0 -> BikeStateImpl.updateCacheFromBikeInternal$lambda$6((KProperty1)BikeStateImpl.updateCacheFromBikeInternal$3.INSTANCE, (Pair)lp$0));
      Intrinsics.checkNotNullExpressionValue(mappedResult, "result.mapRight(Pair<K, T & Any>::second)");
      return mappedResult;
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeState(value=" + this.stateDelegate.getValue() + ", dp=" + this.dp + ")";
   }

   private static final boolean updateCacheFromBike$lambda$1(BikeStateImpl this$0, Object it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return this$0.componentConnected.getValue() == EConnectedState.APPLICATION;
   }

   private static final ErrorResult updateCacheFromBike$lambda$2(Object it) {
      return RetiredRequest.INSTANCE;
   }

   private static final Either updateCacheFromBikeInternal$lambda$3(BikeStateImpl this$0, Object originalValue) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Object transformedValue = ((Function1)this$0.readTransformer).invoke(originalValue);
      return transformedValue == null
         ? Either.left(new TransformerReturnedNull(this$0.dp, originalValue))
         : Either.right(TuplesKt.to(originalValue, transformedValue));
   }

   private static final void updateCacheFromBikeInternal$lambda$4(BikeStateImpl this$0, String $actionName, ErrorResult error) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($actionName, "$actionName");
      ErrorResult errorResult = error;
      if (errorResult instanceof MessageBusError) {
         LOGGER.warn("Issue when reading datapoint '{}' -> '{}'", DataPointExtensionsKt.getName(this$0.dp), ((MessageBusError)error).getStatusCode());
         this$0.reset();
      } else if (Intrinsics.areEqual(errorResult, RetiredRequest.INSTANCE)) {
         LOGGER.trace(
            "{}: Component was disconnected, so our request "
               + this$0
               + " was retired. We ignore this, since later request might already have re-set the data point",
            $actionName
         );
      } else {
         EitherUtils.log(LOGGER, error, "Issue when " + $actionName + " datapoint '" + DataPointExtensionsKt.getName(this$0.dp) + "' -> '{}'", Level.WARN);
      }
   }

   private static final void updateCacheFromBikeInternal$lambda$5(String $actionName, BikeStateImpl this$0, Pair valuePair) {
      Intrinsics.checkNotNullParameter($actionName, "$actionName");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Object originalData = valuePair.component1();
      Object convertedData = valuePair.component2();
      LOGGER.debug($actionName + " datapoint '{}' -> '{}'", DataPointExtensionsKt.getName(this$0.dp), convertedData);
      ((MutableStateFlow)this$0.stateDelegate).setValue(convertedData);
      this$0._rawValue.setValue(originalData);
   }

   private static final Object updateCacheFromBikeInternal$lambda$6(KProperty1 $tmp0, Pair p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return $tmp0.invoke(p0);
   }

   public static final Either access$updateCacheFromBikeInternal(BikeStateImpl $this, Either $receiver, String actionName) {
      return $this.updateCacheFromBikeInternal($receiver, actionName);
   }

   public static final CoroutineContext access$getSingleThreadedScheduler$p(BikeStateImpl $this) {
      return $this.singleThreadedScheduler;
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-adapter-bes3"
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
      f = "BikeStateImpl.kt",
      l = 65,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImpl$forceUpdate$2$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00020\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "K",
            "T",
            "readResult",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;"
      }
   )
   static final class forceUpdate$2$1<K, T> extends SuspendLambda implements Function2<Either<ErrorResult, K>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BikeStateImpl<K, T> this$0;
      final Continuation<Either<ErrorResult, T>> $cont;

      forceUpdate$2$1(BikeStateImpl $receiver, Continuation $cont, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$cont = $cont;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Either readResult = (Either)this.L$0;
               CoroutineContext singleThreadedScheduler = BikeStateImpl.access$getSingleThreadedScheduler$p(this.this$0);
               Function2 block = new BikeStateImpl.forceUpdate$2$1.$1(this.this$0, readResult, this.$cont, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(singleThreadedScheduler, block, continuation) == coroutineSuspended) {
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
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeStateImpl.forceUpdate$2$1 continuation = new BikeStateImpl.forceUpdate$2$1(this.this$0, this.$cont, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Either<ErrorResult, K> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeStateImpl.forceUpdate$2$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BikeStateImpl.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImpl$forceUpdate$2$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H\u008a@",
         d2 = {"<anonymous>", "", "K", "T", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1<K, T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BikeStateImpl<K, T> this$0;
         final Either<ErrorResult, K> $readResult;
         final Continuation<Either<ErrorResult, T>> $cont;

         $1(BikeStateImpl $receiver, Either $readResult, Continuation $cont, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$readResult = $readResult;
            this.$cont = $cont;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Either result = this.this$0.updateCacheFromBike(this.$readResult, "reading");
                  this.$cont.resumeWith(KotlinBruecke.Result_constructor$impl(result));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new BikeStateImpl.forceUpdate$2$1.$1(this.this$0, this.$readResult, this.$cont, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BikeStateImpl.forceUpdate$2$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {"<anonymous>", "", "K", "T", "e", "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;", "kotlin.jvm.PlatformType", "accept"}
   )
   static final class forceUpdate$2$2<T> implements Consumer {
      final Continuation<Either<ErrorResult, T>> $cont;

      forceUpdate$2$2(Continuation $cont) {
         this.$cont = $cont;
      }

      public final void accept(ErrorResult e) {
         EitherUtils.log(BikeStateImpl.access$getLOGGER$cp(), e, "Error submitting request");
         this.$cont.resumeWith(KotlinBruecke.Result_constructor$impl(Either.left(e)));
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public void accept(java.lang.Object p1) {
         this.accept(((com.bosch.ebike.diagnostic.common.common.ErrorResult)p1));
         return;
      }
   }

   @DebugMetadata(
      f = "BikeStateImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImpl$updateCacheExternal$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\b\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0003*\u00020\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "T",
            "K",
            "Lkotlinx/coroutines/CoroutineScope;"
      }
   )
   static final class updateCacheExternal$2<T, K>
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Either<ErrorResult, T>>, Object> {
      int label;
      final BikeStateImpl<K, T> this$0;
      final Either<ErrorResult, K> $readResult;

      updateCacheExternal$2(BikeStateImpl $receiver, Either $readResult, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$readResult = $readResult;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return BikeStateImpl.access$updateCacheFromBikeInternal(this.this$0, this.$readResult, "external update");
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeStateImpl.updateCacheExternal$2(this.this$0, this.$readResult, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Either<ErrorResult, T>> p2) {
         return ((BikeStateImpl.updateCacheExternal$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class updateCacheFromBikeInternal$3 extends kotlin.jvm.internal.PropertyReference1Impl {
      public static final updateCacheFromBikeInternal$3 INSTANCE = new updateCacheFromBikeInternal$3();
      updateCacheFromBikeInternal$3() {
         super(kotlin.Pair.class, "second", "getSecond()Ljava/lang/Object;", 0);
      }
      @Override
      public java.lang.Object get(java.lang.Object receiver0) {
         return ((kotlin.Pair)receiver0).getSecond();
      }
   }
}
