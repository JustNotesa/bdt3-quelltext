package com.bosch.ebike.diagnostic.common.bus;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.common.ThrowingFunction;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00b0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 n2\u00020\u00012\u00020\u0002:\u0002noB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u00a2\u0006\u0002\u0010\bJ\u0018\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u000201H\u0014J\b\u00102\u001a\u00020)H\u0014JA\u00103\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u0002H40#\"\u0004\b\u0000\u00105\"\u0004\b\u0001\u001042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u0002H5\u0012\u0004\u0012\u0002H40!2\u0006\u00107\u001a\u0002H5H\u0016\u00a2\u0006\u0002\u00108J\b\u00109\u001a\u00020.H\u0004J\u001c\u0010:\u001a\u00020.\"\u0004\b\u0000\u0010;2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002H;0\u0007H\u0004J\b\u0010=\u001a\u00020.H$J!\u0010>\u001a\b\u0012\u0004\u0012\u0002H;0?\"\u0004\b\u0000\u0010;2\u0006\u0010@\u001a\u00020.H\u0014\u00a2\u0006\u0002\u0010AJ,\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0006\u0012\u0004\u0018\u0001HC\u0012\u0002\b\u00030\"0+\"\u0004\b\u0000\u0010C2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HC0\u000bJ,\u0010E\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0006\u0012\u0004\u0018\u0001HC\u0012\u0002\b\u00030\"0\u0006\"\u0004\b\u0000\u0010C2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HC0\u000bJ\b\u0010F\u001a\u00020.H\u0016J\u0014\u0010G\u001a\u00020)2\n\u0010H\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002JD\u0010I\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u0001H;\u0012\u0006\u0012\u0004\u0018\u0001H;0J\"\u0004\b\u0000\u0010;2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002H;0\u00072\u0016\u0010K\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u0001H;\u0012\u0006\u0012\u0004\u0018\u0001H;0\"H\u0016J\u0014\u0010L\u001a\u00020.2\n\u0010D\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016J\u0014\u0010M\u001a\u00020.2\n\u0010D\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016J\u001c\u0010N\u001a\u00020.\"\u0004\b\u0000\u0010O2\f\u0010P\u001a\b\u0012\u0004\u0012\u0002HO0QH\u0014J#\u0010R\u001a\u0004\u0018\u0001H;\"\u0004\b\u0000\u0010;2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002H;0\u0007H\u0016\u00a2\u0006\u0002\u0010SJ+\u0010T\u001a\u00020.\"\u0004\b\u0000\u0010C2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HC0\u000b2\b\u00107\u001a\u0004\u0018\u0001HCH\u0016\u00a2\u0006\u0002\u0010UJ\u001c\u0010V\u001a\u00020.\"\u0004\b\u0000\u0010;2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002H;0\u0007H\u0004J+\u0010V\u001a\u00020.\"\u0004\b\u0000\u0010;2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002H;0\u00072\b\u0010W\u001a\u0004\u0018\u0001H;H\u0004\u00a2\u0006\u0002\u0010XJ*\u0010Y\u001a\u00020.\"\u0004\b\u0000\u0010;2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002H;0\u00072\f\u0010Z\u001a\b\u0012\u0004\u0012\u0002H;0?H\u0014JH\u0010[\u001a\u00020.\"\u0004\b\u0000\u00105\"\u0004\b\u0001\u001042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u0002H5\u0012\u0004\u0012\u0002H40!2\u001e\u0010K\u001a\u001a\u0012\u0004\u0012\u0002H5\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u0002H40#0\"H\u0016J<\u0010\\\u001a\u00020.\"\u0004\b\u0000\u00105\"\u0004\b\u0001\u001042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u0002H5\u0012\u0004\u0012\u0002H40!2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u0002H5\u0012\u0004\u0012\u0002H40\"H\u0014J<\u0010]\u001a\u00020.\"\u0004\b\u0000\u00105\"\u0004\b\u0001\u001042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u0002H5\u0012\u0004\u0012\u0002H40!2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u0002H5\u0012\u0004\u0012\u0002H40^H\u0014J\b\u0010_\u001a\u00020.H\u0016J3\u0010`\u001a\n\u0012\u0004\u0012\u0002H;\u0018\u00010Q\"\u0004\b\u0000\u0010;2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002H;0\u00072\b\u0010a\u001a\u0004\u0018\u0001H;H\u0004\u00a2\u0006\u0002\u0010bJ4\u0010c\u001a\u00020.\"\u0004\b\u0000\u0010C2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HC0\u000b2\u0016\u0010K\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u0001HC\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\"H\u0014J,\u0010c\u001a\u00020.\"\u0004\b\u0000\u0010C2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HC0\u000b2\u000e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001HC0dH\u0014J4\u0010e\u001a\u00020.\"\u0004\b\u0000\u0010C2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002HC0\u00072\u0016\u0010K\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u0001HC\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\"H\u0014J,\u0010e\u001a\u00020.\"\u0004\b\u0000\u0010C2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002HC0\u00072\u000e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001HC0dH\u0014J2\u0010g\u001a\u00020.\"\u0004\b\u0000\u0010C2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002HC0\u00072\u0014\u0010K\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u0001HC\u0012\u0004\u0012\u00020.0\"H\u0014J,\u0010g\u001a\u00020.\"\u0004\b\u0000\u0010C2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002HC0\u00072\u000e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001HC0dH\u0014J\u001c\u0010h\u001a\u00020.\"\u0004\b\u0000\u0010C2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HC0\u000bH\u0014J\u001c\u0010i\u001a\u00020.\"\u0004\b\u0000\u0010C2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002HC0\u0007H\u0014J+\u0010j\u001a\u00020.\"\u0004\b\u0000\u0010;2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002H;0\u00072\b\u0010a\u001a\u0004\u0018\u0001H;H\u0014\u00a2\u0006\u0002\u0010XJ+\u0010k\u001a\u00020.\"\u0004\b\u0000\u0010;2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002H;0l2\b\u0010a\u001a\u0004\u0018\u0001H;H\u0016\u00a2\u0006\u0002\u0010mR\u0018\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0016@\u0016X\u0097.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR6\u0010 \u001a*\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030!\u0012\u0018\u0012\u0016\u0012\u0002\b\u0003\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020$\u0012\u0002\b\u00030#0\"0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R8\u0010%\u001a,\u0012\u0004\u0012\u00020&\u0012\"\u0012 \u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0002\b\u0003\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020$\u0012\u0002\b\u00030#0'0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e\u00a2\u0006\u0002\n\u0000R,\u0010*\u001a \u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\"0+0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040+X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006p",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/Participant;",
         "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
         "addressBook",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "dataPoints",
         "",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;Ljava/util/List;)V",
         "_allOpenSubscriptions",
         "",
         "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "getAddressBook",
         "()Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "allOpenSubscriptions",
         "getAllOpenSubscriptions",
         "()Ljava/util/Set;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "setBus",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "dataPointValues",
         "",
         "",
         "getDataPoints",
         "()Ljava/util/List;",
         "methodHandlers",
         "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "regexHandlers",
         "Lkotlin/text/Regex;",
         "Lkotlin/Function2;",
         "selfInitDone",
         "",
         "subscriptionCallbacks",
         "",
         "uninitializedDependencies",
         "afterInitialization",
         "",
         "service",
         "then",
         "Ljava/lang/Runnable;",
         "calculateInitDone",
         "call",
         "ReturnType",
         "ArgType",
         "m",
         "arg",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Method;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "checkInitDone",
         "deleteDataPoint",
         "T",
         "d",
         "doInit",
         "getDefaultConstraint",
         "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
         "unit",
         "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
         "getSubscriptionCallbacks",
         "PayloadType",
         "e",
         "getSubscriptionCallbacksSnapshot",
         "init",
         "isSubscribed",
         "event",
         "modify",
         "Lkotlin/Pair;",
         "f",
         "noticeSubscription",
         "noticeUnsubscription",
         "publishSilencedUpdate",
         "P1",
         "message",
         "Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant$SilentUpdateMessage;",
         "readOwn",
         "(Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;)Ljava/lang/Object;",
         "receiveEvent",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Event;Ljava/lang/Object;)V",
         "registerDataPoint",
         "initialValue",
         "(Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;Ljava/lang/Object;)V",
         "registerDataPointConstraint",
         "c",
         "registerMethod",
         "registerMethodWrapped",
         "registerThrowingMethodWrapped",
         "Lcom/bosch/ebike/diagnostic/common/common/ThrowingFunction;",
         "shutdown",
         "silentUpdate",
         "data",
         "(Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant$SilentUpdateMessage;",
         "subscribe",
         "Ljava/util/function/Consumer;",
         "subscribeToDataPoint",
         "dp",
         "subscribeToDataPointAndRead",
         "unsubscribeAll",
         "unsubscribeAllFromDataPoint",
         "update",
         "writeOwn",
         "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;Ljava/lang/Object;)V",
         "Companion",
         "SilentUpdateMessage",
         "eds-common-bus"
   }
)
public abstract class AbstractParticipant implements Participant, Initializable {
   @NotNull
   public static final AbstractParticipant.Companion Companion = new AbstractParticipant.Companion(null);
   @NotNull
   private final AddressBook addressBook;
   @NotNull
   private final List<DataPoint<?>> dataPoints;
   @Inject
   public Bus bus;
   @NotNull
   private final Map<DataPoint<?>, Object> dataPointValues;
   @NotNull
   private final Map<Method<?, ?>, Function1<?, Either<ErrorResult, ?>>> methodHandlers;
   @NotNull
   private final Map<Regex, Function2<List<?>, ?, Either<ErrorResult, ?>>> regexHandlers;
   @NotNull
   private final Map<Event<?>, List<Function1<?, ?>>> subscriptionCallbacks;
   @NotNull
   private final List<AddressBook> uninitializedDependencies;
   private boolean selfInitDone;
   @NotNull
   private final Set<Event<?>> _allOpenSubscriptions;
   @NotNull
   private static final Logger LOGGER;

   public AbstractParticipant(@NotNull AddressBook addressBook, @NotNull List<? extends DataPoint<?>> dataPoints) {
      super();
      Intrinsics.checkNotNullParameter(addressBook, "addressBook");
      Intrinsics.checkNotNullParameter(dataPoints, "dataPoints");
      this.addressBook = addressBook;
      this.dataPoints = (List)(Object)dataPoints;
      this.dataPointValues = new LinkedHashMap<>();
      this.methodHandlers = new LinkedHashMap<>();
      this.regexHandlers = new LinkedHashMap<>();
      this.subscriptionCallbacks = new LinkedHashMap<>();
      this.uninitializedDependencies = new ArrayList<>();
      this._allOpenSubscriptions = new LinkedHashSet<>();
      Iterable $this$forEach$iv = this.dataPoints;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         DataPoint it = (DataPoint)element$iv;
         int $i$a$$forEach$AbstractParticipant$1 = 0;
         this.registerDataPoint(it);
      }

      this.registerDataPoint(new InitDone(this.addressBook), false);
      this.registerDataPoint(new InitializationErrors(this.addressBook), new ArrayList<>());
   }

   @NotNull
   public final AddressBook getAddressBook() {
      return this.addressBook;
   }

   @NotNull
   public final List<DataPoint<?>> getDataPoints() {
      return this.dataPoints;
   }

   @NotNull
   public Bus getBus() {
      if (this.bus != null) {
         return this.bus;
      }

      Intrinsics.throwUninitializedPropertyAccessException("bus");
      return null;
   }

   public void setBus(@NotNull Bus $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bus = $set$$$;
   }

   @NotNull
   @Override
   public final URI getAddress() {
      return this.addressBook.getAddress();
   }

   // $VF: Extended synchronized range to monitorexit
   @NotNull
   @Override
   public Set<Event<?>> getAllOpenSubscriptions() {
      HashSet var10000;
      synchronized (this._allOpenSubscriptions) {
         int $i$a$$synchronized$AbstractParticipant$allOpenSubscriptions$1 = 0;
         HashSet var4 = new HashSet<>(this._allOpenSubscriptions);
         var10000 = var4;
      }

      return var10000;
   }

   @Nullable
   @Override
   public <T> T readOwn(@NotNull DataPoint<T> d) {
      Intrinsics.checkNotNullParameter(d, "d");
      return (T)this.dataPointValues.get(d);
   }

   @Override
   public <T> void writeOwn(@NotNull WritableDataPoint<T> d, @Nullable T data) {
      Intrinsics.checkNotNullParameter(d, "d");
      if (!this.dataPointValues.containsKey(d)) {
         LOGGER.error("trying to write data point not belonging to this Participant! Data point: {}", d);
      } else {
         this.update(d, (T)data);
      }
   }

   // $VF: Extended synchronized range to monitorexit
   @Override
   public void noticeSubscription(@NotNull Event<?> e) {
      Intrinsics.checkNotNullParameter(e, "e");
      synchronized (this._allOpenSubscriptions) {
         int $i$a$$synchronized$AbstractParticipant$noticeSubscription$1 = 0;
         boolean var5 = this._allOpenSubscriptions.add(e);
      }
   }

   // $VF: Extended synchronized range to monitorexit
   @Override
   public void noticeUnsubscription(@NotNull Event<?> e) {
      Intrinsics.checkNotNullParameter(e, "e");
      synchronized (this._allOpenSubscriptions) {
         int $i$a$$synchronized$AbstractParticipant$noticeUnsubscription$1 = 0;
         boolean var5 = this._allOpenSubscriptions.remove(e);
      }
   }

   protected <T> void update(@NotNull DataPoint<T> d, @Nullable T data) {
      Intrinsics.checkNotNullParameter(d, "d");
      AbstractParticipant.SilentUpdateMessage var10000 = this.silentUpdate(d, data);
      if (var10000 != null) {
         AbstractParticipant.SilentUpdateMessage it = var10000;
         int $i$a$$let$AbstractParticipant$update$1 = 0;
         this.publishSilencedUpdate(it);
      }
   }

   protected <P1> void publishSilencedUpdate(@NotNull AbstractParticipant.SilentUpdateMessage<P1> message) {
      Intrinsics.checkNotNullParameter(message, "message");
      this.getBus().publish(message.getEvent(), message.getValue());
   }

   @Nullable
   protected final <T> AbstractParticipant.SilentUpdateMessage<T> silentUpdate(@NotNull DataPoint<T> d, @Nullable T data) {
      Intrinsics.checkNotNullParameter(d, "d");
      this.dataPointValues.put(d, data);
      return new AbstractParticipant.SilentUpdateMessage<>(new NewValue<>(d), (T)data);
   }

   // $VF: Extended synchronized range to monitorexit
   @NotNull
   public <T> Pair<T, T> modify(@NotNull DataPoint<T> d, @NotNull Function1<? super T, ? extends T> f) {
      Intrinsics.checkNotNullParameter(d, "d");
      Intrinsics.checkNotNullParameter(f, "f");
      synchronized (d) {
         int $i$a$$synchronized$AbstractParticipant$modify$1 = 0;
         Object oldValue = this.readOwn(d);
         Object newValue = f.invoke((T)oldValue);
         this.update(d, (T)newValue);
         return TuplesKt.to((T)oldValue, (T)newValue);
      }
   }

   @NotNull
   @Override
   public <ArgType, ReturnType> Either<ErrorResult, ReturnType> call(@NotNull Method<ArgType, ReturnType> m, ArgType arg) {
      Intrinsics.checkNotNullParameter(m, "m");
      Object var3 = this.methodHandlers.get(m);
      Function1 var10000 = TypeIntrinsics.isFunctionOfArity(var3, 1) ? (Function1)var3 : null;
      if (var10000 != null) {
         Either var4 = (Either)var10000.invoke(arg);
         if (var4 != null) {
            return var4;
         }
      }

      Either var5 = Either.left(new BusErrorResult.NotSupported(m));
      Intrinsics.checkNotNullExpressionValue(var5, "left<ErrorResult, Return\u2026orResult.NotSupported(m))");
      return var5;
   }

   // $VF: Extended synchronized range to monitorexit
   @NotNull
   public final <PayloadType> List<Function1<PayloadType, ?>> getSubscriptionCallbacks(@NotNull Event<PayloadType> e) {
      Intrinsics.checkNotNullParameter(e, "e");
      synchronized (this.subscriptionCallbacks) {
         int $i$a$$synchronized$AbstractParticipant$getSubscriptionCallbacks$1 = 0;
         Object var10000 = this.subscriptionCallbacks.computeIfAbsent(e, AbstractParticipant::getSubscriptionCallbacks$lambda$7$lambda$6);
         Intrinsics.checkNotNull(
            var10000,
            "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Function1<PayloadType of com.bosch.ebike.diagnostic.common.bus.AbstractParticipant.getSubscriptionCallbacks$lambda-7?, *>>"
         );
         return TypeIntrinsics.asMutableList(var10000);
      }
   }

   @NotNull
   public final <PayloadType> List<Function1<PayloadType, ?>> getSubscriptionCallbacksSnapshot(@NotNull Event<PayloadType> e) {
      Intrinsics.checkNotNullParameter(e, "e");
      return new ArrayList<>(this.getSubscriptionCallbacks(e));
   }

   @Override
   public <PayloadType> void receiveEvent(@NotNull Event<PayloadType> e, @Nullable PayloadType arg) {
      Intrinsics.checkNotNullParameter(e, "e");
      Iterable $this$forEach$iv = this.getSubscriptionCallbacksSnapshot(e);
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Function1 it = (Function1)element$iv;
         int $i$a$$forEach$AbstractParticipant$receiveEvent$1 = 0;
         it.invoke(arg);
      }
   }

   protected final <T> void registerDataPoint(@NotNull DataPoint<T> d) {
      Intrinsics.checkNotNullParameter(d, "d");
      this.registerDataPoint(d, null);
   }

   protected final <T> void registerDataPoint(@NotNull DataPoint<T> d, @Nullable T initialValue) {
      Intrinsics.checkNotNullParameter(d, "d");
      this.dataPointValues.put(d, initialValue);
      this.registerMethodWrapped(
         (Method<Unit, Constraint<? super T>>)(new GetDataPointConstraint<>(d)),
         (Function1)(new AbstractParticipant.registerDataPoint$1<T>(this))
      );
   }

   protected final <T> void deleteDataPoint(@NotNull DataPoint<T> d) {
      Intrinsics.checkNotNullParameter(d, "d");
      this.dataPointValues.remove(d);
      this.methodHandlers.remove(new GetDataPointConstraint(d));
   }

   @NotNull
   protected <T> Constraint<T> getDefaultConstraint(@NotNull Unit unit) {
      Intrinsics.checkNotNullParameter(unit, "unit");
      return (Constraint<T>)(Object)Constraint.Tautology.INSTANCE;
   }

   protected <T> void registerDataPointConstraint(@NotNull DataPoint<T> d, @NotNull Constraint<? super T> c) {
      Intrinsics.checkNotNullParameter(d, "d");
      Intrinsics.checkNotNullParameter(c, "c");
      this.registerMethodWrapped(
         (Method<Unit, Constraint<? super T>>)(new GetDataPointConstraint<>(d)),
         (Function1<? super Unit, ? extends Constraint<? super T>>)(new AbstractParticipant.registerDataPointConstraint$1<>(c))
      );
   }

   public <ArgType, ReturnType> void registerMethod(
      @NotNull Method<ArgType, ReturnType> m, @NotNull Function1<? super ArgType, ? extends Either<ErrorResult, ReturnType>> f
   ) {
      Intrinsics.checkNotNullParameter(m, "m");
      Intrinsics.checkNotNullParameter(f, "f");
      this.methodHandlers.put(m, (Function1<?, Either<ErrorResult, ?>>)TypeIntrinsics.beforeCheckcastToFunctionOfArity(f, 1));
   }

   protected <ArgType, ReturnType> void registerMethodWrapped(
      @NotNull Method<ArgType, ReturnType> m, @NotNull Function1<? super ArgType, ? extends ReturnType> f
   ) {
      Intrinsics.checkNotNullParameter(m, "m");
      Intrinsics.checkNotNullParameter(f, "f");
      this.registerMethod(m, new AbstractParticipant.registerMethodWrapped$1<>(f));
   }

   protected <ArgType, ReturnType> void registerThrowingMethodWrapped(@NotNull Method<ArgType, ReturnType> m, @NotNull ThrowingFunction<ArgType, ReturnType> f) {
      Intrinsics.checkNotNullParameter(m, "m");
      Intrinsics.checkNotNullParameter(f, "f");
      this.registerMethodWrapped(m, (Function1)new AbstractParticipant.registerThrowingMethodWrapped$1<ArgType, ReturnType>(f));
   }

   protected <PayloadType> void subscribe(@NotNull Event<PayloadType> e, @NotNull Consumer<PayloadType> f) {
      Intrinsics.checkNotNullParameter(e, "e");
      Intrinsics.checkNotNullParameter(f, "f");
      this.subscribe(e, (Function1<? super PayloadType, ? extends Object>)(new AbstractParticipant.subscribe$1<>(f)));
   }

   protected <PayloadType> void subscribe(@NotNull Event<PayloadType> e, @NotNull Function1<? super PayloadType, ? extends Object> f) {
      Intrinsics.checkNotNullParameter(e, "e");
      Intrinsics.checkNotNullParameter(f, "f");
      this.getSubscriptionCallbacks(e).add((Function1<PayloadType, ?>)(Object)f);
      if (!this.getBus().isSubscribed(e, this)) {
         this.getBus().subscribe(e, this);
      }
   }

   protected <PayloadType> void subscribeToDataPoint(@NotNull DataPoint<PayloadType> dp, @NotNull Consumer<PayloadType> f) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(f, "f");
      this.subscribeToDataPoint(dp, (Function1<? super PayloadType, ? extends Object>)(new AbstractParticipant.subscribeToDataPoint$1<>(f)));
   }

   protected <PayloadType> void subscribeToDataPoint(@NotNull DataPoint<PayloadType> dp, @NotNull Function1<? super PayloadType, ? extends Object> f) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(f, "f");
      NewValue e = new NewValue(dp);
      this.getSubscriptionCallbacks(e).add((Function1<PayloadType, ?>)(Object)f);
      if (!this.getBus().isSubscribed(e, this)) {
         this.getBus().subscribe(e, this);
      }
   }

   protected <PayloadType> void subscribeToDataPointAndRead(@NotNull DataPoint<PayloadType> dp, @NotNull Consumer<PayloadType> f) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(f, "f");
      this.subscribeToDataPointAndRead(dp, (Function1<? super PayloadType, Unit>)(new AbstractParticipant.subscribeToDataPointAndRead$1<>(f)));
   }

   protected <PayloadType> void subscribeToDataPointAndRead(@NotNull DataPoint<PayloadType> dp, @NotNull Function1<? super PayloadType, Unit> f) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(f, "f");
      NewValue e = new NewValue(dp);
      this.getSubscriptionCallbacks(e).add((Function1<PayloadType, ?>)(Object)f);
      if (!this.getBus().isSubscribed(e, this)) {
         this.getBus().subscribeToDataPoint(dp, this);
      }

      f.invoke(this.getBus().read(dp));
   }

   private final boolean isSubscribed(Event<?> event) {
      return !this.getSubscriptionCallbacks(event).isEmpty();
   }

   // $VF: Extended synchronized range to monitorexit
   protected <PayloadType> void unsubscribeAll(@NotNull Event<PayloadType> e) {
      Intrinsics.checkNotNullParameter(e, "e");
      this.getBus().unsubscribe(e, this);
      synchronized (this.subscriptionCallbacks) {
         int $i$a$$synchronized$AbstractParticipant$unsubscribeAll$1 = 0;
         List var5 = this.subscriptionCallbacks.remove(e);
      }
   }

   protected <PayloadType> void unsubscribeAllFromDataPoint(@NotNull DataPoint<PayloadType> dp) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      this.unsubscribeAll(new NewValue<>(dp));
   }

   protected void afterInitialization(@NotNull AddressBook service, @NotNull Runnable then) {
      Intrinsics.checkNotNullParameter(service, "service");
      Intrinsics.checkNotNullParameter(then, "then");
      this.uninitializedDependencies.add(service);
      this.subscribeToDataPointAndRead(new InitDone(service), new AbstractParticipant.afterInitialization$1(this, service, then));
   }

   protected final void checkInitDone() {
      if (!Intrinsics.areEqual(this.readOwn(new InitDone(this.addressBook)), true) && this.calculateInitDone()) {
         this.update(new InitDone(this.addressBook), true);
      }
   }

   protected boolean calculateInitDone() {
      return this.selfInitDone && this.uninitializedDependencies.isEmpty();
   }

   // $VF: Extended synchronized range to monitorexit
   @Override
   public void init() {
      synchronized (this) {
         int $i$a$$synchronized$AbstractParticipant$init$1 = 0;
         Object var10000 = this.readOwn(new InitDone(this.addressBook));
         Intrinsics.checkNotNull(var10000);
         if (!(Boolean)var10000) {
            this.getBus().addParticipant(this);
            this.doInit();
            this.selfInitDone = true;
            this.update(new InitDone(this.addressBook), this.calculateInitDone());
         }

         Unit var4 = Unit.INSTANCE;
      }
   }

   protected abstract void doInit();

   @Override
   public void shutdown() {
   }

   private static final List getSubscriptionCallbacks$lambda$7$lambda$6(Event it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return new ArrayList<>();
   }

   public static final List access$getUninitializedDependencies$p(AbstractParticipant $this) {
      return $this.uninitializedDependencies;
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(AbstractParticipant.class);
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(AbstractParticipant::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant$Companion;", "", "()V", "LOGGER", "Lorg/slf4j/Logger;", "eds-common-bus"}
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
      d1 = "\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0002\u0010\u0006J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u00c6\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00018\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ0\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant$SilentUpdateMessage;",
            "T",
            "",
            "event",
            "Lcom/bosch/ebike/diagnostic/common/bus/NewValue;",
            "value",
            "(Lcom/bosch/ebike/diagnostic/common/bus/NewValue;Ljava/lang/Object;)V",
            "getEvent",
            "()Lcom/bosch/ebike/diagnostic/common/bus/NewValue;",
            "getValue",
            "()Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "component1",
            "component2",
            "copy",
            "(Lcom/bosch/ebike/diagnostic/common/bus/NewValue;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant$SilentUpdateMessage;",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "eds-common-bus"
      }
   )
   public static final class SilentUpdateMessage<T> {
      @NotNull
      private final NewValue<T> event;
      @Nullable
      private final T value;

      public SilentUpdateMessage(@NotNull NewValue<T> event, @Nullable T value) {
         super();
         Intrinsics.checkNotNullParameter(event, "event");
         this.event = event;
         this.value = (T)value;
      }

      @NotNull
      public final NewValue<T> getEvent() {
         return this.event;
      }

      @Nullable
      public final T getValue() {
         return this.value;
      }

      @NotNull
      public final NewValue<T> component1() {
         return this.event;
      }

      @Nullable
      public final T component2() {
         return this.value;
      }

      @NotNull
      public final AbstractParticipant.SilentUpdateMessage<T> copy(@NotNull NewValue<T> event, @Nullable T value) {
         Intrinsics.checkNotNullParameter(event, "event");
         return new AbstractParticipant.SilentUpdateMessage<>(event, (T)value);
      }

      public static AbstractParticipant.SilentUpdateMessage copy$default(
         AbstractParticipant.SilentUpdateMessage var0, NewValue var1, Object var2, int var3, Object var4
      ) {
         if ((var3 & 1) != 0) {
            var1 = var0.event;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.value;
         }

         return var0.copy(var1, var2);
      }

      @NotNull
      @Override
      public String toString() {
         return "SilentUpdateMessage(event=" + this.event + ", value=" + this.value + ")";
      }

      @Override
      public int hashCode() {
         int result = this.event.hashCode();
         return result * 31 + (this.value == null ? 0 : this.value.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof AbstractParticipant.SilentUpdateMessage var2)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.event, var2.event) ? false : Intrinsics.areEqual(this.value, var2.value);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "initDone", "", "invoke", "(Ljava/lang/Boolean;)V"}
   )
   static final class afterInitialization$1 extends Lambda<Unit> implements Function1<Boolean, Unit> {
      final AbstractParticipant this$0;
      final AddressBook $service;
      final Runnable $then;

      afterInitialization$1(AbstractParticipant $receiver, AddressBook $service, Runnable $then) {
         super(1);
         this.this$0 = $receiver;
         this.$service = $service;
         this.$then = $then;
      }

      // Original: void invoke(..) + Brücke Object invoke(..) -> Unit; in Java eine Methode
      public final Unit invoke(@Nullable Boolean initDone) {
         if (Intrinsics.areEqual(initDone, true)) {
            AbstractParticipant.access$getUninitializedDependencies$p(this.this$0).remove(this.$service);
            this.this$0.unsubscribeAllFromDataPoint(new InitDone(this.$service));
            this.$then.run();
            this.this$0.checkInitDone();
         }
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
            "T",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/bus/Constraint;"
      }
   )
   static final class registerDataPointConstraint$1<T> extends Lambda<Constraint<? super T>> implements Function1<Unit, Constraint<? super T>> {
      final Constraint<T> $c;

      registerDataPointConstraint$1(Constraint $c) {
         super(1);
         this.$c = $c;
      }

      @NotNull
      public final Constraint<T> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.$c;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0005\u001a\u0002H\u0004H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "ReturnType",
            "ArgType",
            "it",
            "invoke",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class registerMethodWrapped$1<ArgType, ReturnType>
      extends Lambda<Either<ErrorResult, ReturnType>>
      implements Function1<ArgType, Either<ErrorResult, ReturnType>> {
      final Function1<ArgType, ReturnType> $f;

      registerMethodWrapped$1(Function1 $f) {
         super(1);
         this.$f = $f;
      }

      @NotNull
      public final Either<ErrorResult, ReturnType> invoke(ArgType it) {
         Either var2;
         try {
            var2 = Either.right(this.$f.invoke((ArgType)it));
         } catch (Throwable e) {
            var2 = Either.left(new ExceptionThrown(e));
         }

         Intrinsics.checkNotNullExpressionValue(var2, "try {\n        Either.rig\u2026ceptionThrown(e))\n      }");
         return var2;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0002H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "PayloadType", "it", "invoke", "(Ljava/lang/Object;)V"}
   )
   static final class subscribe$1<PayloadType> extends Lambda<Unit> implements Function1<PayloadType, Unit> {
      final Consumer<PayloadType> $f;

      subscribe$1(Consumer $f) {
         super(1);
         this.$f = $f;
      }

      // Original: void invoke(..) + Brücke Object invoke(..) -> Unit; in Java eine Methode
      public final Unit invoke(@Nullable PayloadType it) {
         this.$f.accept((PayloadType)it);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0002H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "PayloadType", "it", "invoke", "(Ljava/lang/Object;)V"}
   )
   static final class subscribeToDataPoint$1<PayloadType> extends Lambda<Unit> implements Function1<PayloadType, Unit> {
      final Consumer<PayloadType> $f;

      subscribeToDataPoint$1(Consumer $f) {
         super(1);
         this.$f = $f;
      }

      // Original: void invoke(..) + Brücke Object invoke(..) -> Unit; in Java eine Methode
      public final Unit invoke(@Nullable PayloadType it) {
         this.$f.accept((PayloadType)it);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0002H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "PayloadType", "it", "invoke", "(Ljava/lang/Object;)V"}
   )
   static final class subscribeToDataPointAndRead$1<PayloadType> extends Lambda<Unit> implements Function1<PayloadType, Unit> {
      final Consumer<PayloadType> $f;

      subscribeToDataPointAndRead$1(Consumer $f) {
         super(1);
         this.$f = $f;
      }

      // Original: void invoke(..) + Brücke Object invoke(..) -> Unit; in Java eine Methode
      public final Unit invoke(@Nullable PayloadType it) {
         this.$f.accept((PayloadType)it);
         return Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode (AbstractParticipant$registerDataPoint$1: gebundene Funktionsreferenz this::getDefaultConstraint)
   static final class registerDataPoint$1<T> extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      registerDataPoint$1(Object receiver) {
         super(1, receiver, AbstractParticipant.class, "getDefaultConstraint", "getDefaultConstraint(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/bus/Constraint;", 0);
      }

      @NotNull
      public final Constraint<T> invoke(@NotNull Unit p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return ((AbstractParticipant)this.receiver).getDefaultConstraint(p0);
      }

      @Override
      public Object invoke(Object p1) {
         return this.invoke((Unit)p1);
      }
   }

   // REKONSTRUIERT aus Bytecode (AbstractParticipant$registerThrowingMethodWrapped$1: gebundene Funktionsreferenz f::apply)
   static final class registerThrowingMethodWrapped$1<ArgType, ReturnType> extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      registerThrowingMethodWrapped$1(Object receiver) {
         super(1, receiver, ThrowingFunction.class, "apply", "apply(Ljava/lang/Object;)Ljava/lang/Object;", 0);
      }

      // Original: einzige Methode invoke(ArgType) (Erasure invoke(Object)), ruft apply ohne Ausnahmebehandlung
      @Override
      public final Object invoke(Object p0) {
         try {
            return ((ThrowingFunction)this.receiver).apply(p0);
         } catch (Exception $e) {
            throw AbstractParticipant.<RuntimeException>$sneakyThrow($e);
         }
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t; // Kotlin kennt keine geprüften Ausnahmen: unverändert weiterwerfen
   }
}
