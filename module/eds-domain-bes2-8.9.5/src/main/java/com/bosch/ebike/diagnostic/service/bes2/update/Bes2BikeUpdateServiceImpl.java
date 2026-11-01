package com.bosch.ebike.diagnostic.service.bes2.update;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeAdapter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdatePackage;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlinx.coroutines.DelayKt;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001QBS\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ%\u0010/\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202002\u0006\u00103\u001a\u00020.H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00104J%\u00105\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202002\u0006\u00103\u001a\u00020.H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00104J%\u00106\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202002\u0006\u00103\u001a\u00020.H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00104J-\u00107\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202002\u0006\u00103\u001a\u00020.2\u0006\u00108\u001a\u000209H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010:J%\u0010;\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202002\u0006\u00103\u001a\u00020.H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00104J%\u0010<\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202002\u0006\u00103\u001a\u00020.H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00104J-\u0010=\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202002\u0006\u00103\u001a\u00020.2\u0006\u0010>\u001a\u00020\u0004H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010?J%\u0010@\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202002\u0006\u00108\u001a\u000209H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010AJ\b\u0010B\u001a\u000202H\u0014J\u0011\u0010C\u001a\u000202H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010DJ\b\u0010E\u001a\u00020\u0004H\u0002J\u0010\u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\"H\u0002J\u0011\u0010H\u001a\u000202H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010DJ\b\u0010I\u001a\u000202H\u0002J\b\u0010J\u001a\u000202H\u0002JA\u0010K\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202002\f\u0010-\u001a\b\u0012\u0004\u0012\u00020.0!2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u00108\u001a\u000209H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010LJ%\u0010M\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202002\u0006\u0010N\u001a\u00020OH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u001d8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u001fR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u001d8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b&\u0010\u001fR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u001d8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b(\u0010\u001fR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b*\u0010\u001fR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b,\u0010\u001fR\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020.0!X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006R",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2BikeUpdateServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2BikeUpdateService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bui2xxFlashAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2FlashAdapter;",
         "bui330FlashAdapter",
         "bbpOneFlashAdapter",
         "bbpTwoFlashAdapter",
         "bduFlashAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2DriveUnitFlashAdapter;",
         "basFlashAdapter",
         "gateway",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2GatewayResource;",
         "bikeAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2FlashAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2FlashAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2FlashAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2FlashAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2DriveUnitFlashAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2FlashAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2GatewayResource;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;)V",
         "_componentUpdating",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "_overallProgress",
         "",
         "_overallState",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdateState;",
         "_stepProgress",
         "_stepState",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2ComponentUpdateState;",
         "_stepUpdating",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdateStep;",
         "componentUpdating",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getComponentUpdating",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "connectedComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "overallProgress",
         "getOverallProgress",
         "overallState",
         "getOverallState",
         "stepProgress",
         "getStepProgress",
         "stepState",
         "getStepState",
         "stepUpdating",
         "getStepUpdating",
         "updatePackages",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdatePackage;",
         "doBasFirmwareUpdate",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "data",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdatePackage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "doBbpOneFirmwareUpdate",
         "doBbpTwoFirmwareUpdate",
         "doBduApplicationUpdate",
         "allowApplicationChange",
         "",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdatePackage;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "doBduFirmwareUpdate",
         "doBuiFirmwareUpdate",
         "doComponentFirmwareUpdate",
         "adapter",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdatePackage;Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2FlashAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "doFirmwareUpdate",
         "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "doInit",
         "finalizeFirmwareUpdate",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getBuiFlashAdapter",
         "getFlashAdapterForComponent",
         "component",
         "prepareBikeForNextComponentUpdate",
         "prepareUpdate",
         "resetProgress",
         "startUpdate",
         "(Ljava/util/List;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "writeApplicationParameterReferenceId",
         "id",
         "",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "eds-domain-bes2"
   }
)
public final class Bes2BikeUpdateServiceImpl extends AbstractService implements Bes2BikeUpdateService {
   @NotNull
   public static final Bes2BikeUpdateServiceImpl.Companion Companion = new Bes2BikeUpdateServiceImpl.Companion(null);
   @NotNull
   private final Bes2FlashAdapter bui2xxFlashAdapter;
   @NotNull
   private final Bes2FlashAdapter bui330FlashAdapter;
   @NotNull
   private final Bes2FlashAdapter bbpOneFlashAdapter;
   @NotNull
   private final Bes2FlashAdapter bbpTwoFlashAdapter;
   @NotNull
   private final Bes2DriveUnitFlashAdapter bduFlashAdapter;
   @NotNull
   private final Bes2FlashAdapter basFlashAdapter;
   @NotNull
   private final Bes2GatewayResource gateway;
   @NotNull
   private final Bes2BikeAdapter bikeAdapter;
   @NotNull
   private final MutableStateFlow<Integer> _overallProgress;
   @NotNull
   private final MutableStateFlow<Bes2UpdateState> _overallState;
   @NotNull
   private final MutableStateFlow<Bes2ComponentType> _componentUpdating;
   @NotNull
   private final MutableStateFlow<Bes2UpdateStep> _stepUpdating;
   @NotNull
   private final MutableStateFlow<Integer> _stepProgress;
   @NotNull
   private final MutableStateFlow<Bes2ComponentUpdateState> _stepState;
   @NotNull
   private List<Bes2UpdatePackage> updatePackages;
   @NotNull
   private List<? extends Bes2Component> connectedComponents;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2BikeUpdateServiceImpl.class);
   private static final long DELAY_UNTIL_BIKE_IS_OFF = 1000L;

   @Inject
   public Bes2BikeUpdateServiceImpl(
      @Named("BUI2xx") @NotNull Bes2FlashAdapter bui2xxFlashAdapter,
      @Named("BUI330") @NotNull Bes2FlashAdapter bui330FlashAdapter,
      @Named("BBP") @NotNull Bes2FlashAdapter bbpOneFlashAdapter,
      @Named("BBP2") @NotNull Bes2FlashAdapter bbpTwoFlashAdapter,
      @Named("BDU") @NotNull Bes2DriveUnitFlashAdapter bduFlashAdapter,
      @Named("BAS") @NotNull Bes2FlashAdapter basFlashAdapter,
      @NotNull Bes2GatewayResource gateway,
      @NotNull Bes2BikeAdapter bikeAdapter
   ) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(bui2xxFlashAdapter, "bui2xxFlashAdapter");
      Intrinsics.checkNotNullParameter(bui330FlashAdapter, "bui330FlashAdapter");
      Intrinsics.checkNotNullParameter(bbpOneFlashAdapter, "bbpOneFlashAdapter");
      Intrinsics.checkNotNullParameter(bbpTwoFlashAdapter, "bbpTwoFlashAdapter");
      Intrinsics.checkNotNullParameter(bduFlashAdapter, "bduFlashAdapter");
      Intrinsics.checkNotNullParameter(basFlashAdapter, "basFlashAdapter");
      Intrinsics.checkNotNullParameter(gateway, "gateway");
      Intrinsics.checkNotNullParameter(bikeAdapter, "bikeAdapter");
      this.bui2xxFlashAdapter = bui2xxFlashAdapter;
      this.bui330FlashAdapter = bui330FlashAdapter;
      this.bbpOneFlashAdapter = bbpOneFlashAdapter;
      this.bbpTwoFlashAdapter = bbpTwoFlashAdapter;
      this.bduFlashAdapter = bduFlashAdapter;
      this.basFlashAdapter = basFlashAdapter;
      this.gateway = gateway;
      this.bikeAdapter = bikeAdapter;
      this._overallProgress = AbstractService.Companion.state(0);
      this._overallState = AbstractService.Companion.state(Bes2UpdateState.PENDING);
      this._componentUpdating = AbstractService.Companion.state(Bes2ComponentType.COMP_UNSPECIFIED);
      this._stepUpdating = AbstractService.Companion.state(Bes2UpdateStep.PREPARE);
      this._stepProgress = AbstractService.Companion.state(0);
      this._stepState = AbstractService.Companion.state(Bes2ComponentUpdateState.IDLE);
      this.updatePackages = CollectionsKt.emptyList();
      this.connectedComponents = CollectionsKt.emptyList();
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   @Override
   public StateFlow<Integer> getOverallProgress() {
      return FlowKt.asStateFlow(this._overallProgress);
   }

   @NotNull
   @Override
   public StateFlow<Bes2UpdateState> getOverallState() {
      return FlowKt.asStateFlow(this._overallState);
   }

   @NotNull
   @Override
   public StateFlow<Bes2ComponentType> getComponentUpdating() {
      return FlowKt.asStateFlow(this._componentUpdating);
   }

   @NotNull
   @Override
   public StateFlow<Bes2UpdateStep> getStepUpdating() {
      return FlowKt.asStateFlow(this._stepUpdating);
   }

   @NotNull
   @Override
   public StateFlow<Integer> getStepProgress() {
      return FlowKt.asStateFlow(this._stepProgress);
   }

   @NotNull
   @Override
   public StateFlow<Bes2ComponentUpdateState> getStepState() {
      return FlowKt.asStateFlow(this._stepState);
   }

   // REKONSTRUIERT aus Bytecode. Kotlin-Vorlage:
   //   updatePackages = updatePackages.toList(); connectedComponents = …; prepareUpdate()
   //   val result = gateway.lockExclusive().andThenKt { stamp ->
   //      try { val r = doFirmwareUpdate(allowApplicationChange); finalizeFirmwareUpdate(); r }
   //      finally { gateway.unlockExclusive(stamp).handleLeft(EitherUtils.log(LOGGER, "Error unlocking …")) } }
   //   delay(1000); result.handle(…lambda$1, …lambda$2); return result
   // Das finally ist (wie im Bytecode) als catch-any + explizites Entsperren im Normalpfad geschrieben, damit beim
   // Suspendieren (return COROUTINE_SUSPENDED) NICHT entsperrt wird – genau wie die Exception-Tabelle des Originals.
   @Nullable
   @Override
   public Object startUpdate(
      @NotNull List<Bes2UpdatePackage> updatePackages,
      @NotNull List<? extends Bes2Component> connectedComponents,
      boolean allowApplicationChange,
      @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion
   ) {
      Bes2BikeUpdateServiceImpl.startUpdate$1 $continuation;
      label_cont: {
         if ($completion instanceof Bes2BikeUpdateServiceImpl.startUpdate$1) {
            $continuation = (Bes2BikeUpdateServiceImpl.startUpdate$1)$completion;
            if (($continuation.label & Integer.MIN_VALUE) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label_cont;
            }
         }

         $continuation = new Bes2BikeUpdateServiceImpl.startUpdate$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Bes2BikeUpdateServiceImpl self = this;
      Either result;
      label_delayed: {
         label_andThen: {
            Object stamp;
            Either fwResult;
            label_finalized: {
               Object var10000;
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     self.updatePackages = CollectionsKt.toList((Iterable)updatePackages);
                     self.connectedComponents = connectedComponents;
                     self.prepareUpdate();
                     Either $this$andThenKt$iv = self.gateway.lockExclusive();
                     int $i$f$andThenKt = 0;
                     if ($this$andThenKt$iv.isLeft()) {
                        Either var15 = $this$andThenKt$iv.coerceLeft();
                        Intrinsics.checkNotNullExpressionValue(var15, "{\n    this.coerceLeft()\n  }");
                        result = var15;
                        break label_andThen;
                     }

                     stamp = $this$andThenKt$iv.getRight();
                     int $i$a$$andThenKt$Bes2BikeUpdateServiceImpl$startUpdate$result$1 = 0;
                     try {
                        $continuation.L$0 = self;
                        $continuation.L$1 = stamp;
                        $continuation.label = 1;
                        var10000 = self.doFirmwareUpdate(allowApplicationChange, $continuation);
                     } catch (Throwable var11) {
                        self.gateway.unlockExclusive(stamp).handleLeft(EitherUtils.log(LOGGER, "Error unlocking after update, this should never happen!"));
                        throw var11;
                     }

                     if (var10000 == var14) {
                        return var14;
                     }
                     break;
                  case 1:
                     stamp = $continuation.L$1;
                     self = (Bes2BikeUpdateServiceImpl)$continuation.L$0;
                     try {
                        ResultKt.throwOnFailure($result);
                     } catch (Throwable var11) {
                        self.gateway.unlockExclusive(stamp).handleLeft(EitherUtils.log(LOGGER, "Error unlocking after update, this should never happen!"));
                        throw var11;
                     }

                     var10000 = $result;
                     break;
                  case 2:
                     fwResult = (Either)$continuation.L$2;
                     stamp = $continuation.L$1;
                     self = (Bes2BikeUpdateServiceImpl)$continuation.L$0;
                     try {
                        ResultKt.throwOnFailure($result);
                     } catch (Throwable var11) {
                        self.gateway.unlockExclusive(stamp).handleLeft(EitherUtils.log(LOGGER, "Error unlocking after update, this should never happen!"));
                        throw var11;
                     }
                     break label_finalized;
                  case 3:
                     result = (Either)$continuation.L$1;
                     self = (Bes2BikeUpdateServiceImpl)$continuation.L$0;
                     ResultKt.throwOnFailure($result);
                     break label_delayed;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Object var16;
               try {
                  fwResult = (Either)var10000;
                  $continuation.L$0 = self;
                  $continuation.L$1 = stamp;
                  $continuation.L$2 = fwResult;
                  $continuation.label = 2;
                  var16 = self.finalizeFirmwareUpdate($continuation);
               } catch (Throwable var11) {
                  self.gateway.unlockExclusive(stamp).handleLeft(EitherUtils.log(LOGGER, "Error unlocking after update, this should never happen!"));
                  throw var11;
               }

               if (var16 == var14) {
                  return var14;
               }
            }

            self.gateway.unlockExclusive(stamp).handleLeft(EitherUtils.log(LOGGER, "Error unlocking after update, this should never happen!"));
            result = fwResult;
         }

         $continuation.L$0 = self;
         $continuation.L$1 = result;
         $continuation.L$2 = null;
         $continuation.label = 3;
         if (DelayKt.delay(1000L, $continuation) == var14) {
            return var14;
         }
      }

      Bes2BikeUpdateServiceImpl var17 = self;
      Either var18 = result;
      result.handle(it -> startUpdate$lambda$1(var18, var17, (ErrorResult)it), it -> startUpdate$lambda$2(var17, (Unit)it));
      return result;
   }

   private final void prepareUpdate() {
      LOGGER.info("BES2 bike update - prepare update");
      this._stepUpdating.setValue(Bes2UpdateStep.PREPARE);
      this.resetProgress();

      for (Bes2Component component : this.connectedComponents) {
         LOGGER.info("BES2 bike update - {} connected at start of update", component);
      }

      for (Bes2UpdatePackage updatePackage : this.updatePackages) {
         LOGGER.info("BES2 bike update - {} marked for update", updatePackage.getComponentType());
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object doFirmwareUpdate(boolean allowApplicationChange, Continuation<? super Either<ErrorResult, Unit>> var2) {
      Bes2BikeUpdateServiceImpl.doFirmwareUpdate$1 $continuation;
      label109: {
         if (var2 instanceof Bes2BikeUpdateServiceImpl.doFirmwareUpdate$1) {
            $continuation = (Bes2BikeUpdateServiceImpl.doFirmwareUpdate$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label109;
            }
         }

         $continuation = new Bes2BikeUpdateServiceImpl.doFirmwareUpdate$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either result;
      Iterator var4;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either var10000 = Either.right(Unit.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(var10000, "right(Unit)");
            result = var10000;
            var4 = this.updatePackages.iterator();
            break;
         case 1:
            allowApplicationChange = $continuation.Z$0;
            var4 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            if (result.isLeft()) {
               return result;
            }
            break;
         case 2:
            allowApplicationChange = $continuation.Z$0;
            var4 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            if (result.isLeft()) {
               return result;
            }
            break;
         case 3:
            allowApplicationChange = $continuation.Z$0;
            var4 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            if (result.isLeft()) {
               return result;
            }
            break;
         case 4:
            allowApplicationChange = $continuation.Z$0;
            var4 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            if (result.isLeft()) {
               return result;
            }
            break;
         case 5:
            allowApplicationChange = $continuation.Z$0;
            var4 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            if (result.isLeft()) {
               return result;
            }
            break;
         case 6:
            allowApplicationChange = $continuation.Z$0;
            var4 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            if (result.isLeft()) {
               return result;
            }
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (var4.hasNext()) {
         Bes2UpdatePackage updatePackage = (Bes2UpdatePackage)var4.next();
         Either var9;
         // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird erst NACH dem Vergleich
         // mit COROUTINE_SUSPENDED auf Either gecastet. Original je Zweig:
         // invokespecial doXxxFirmwareUpdate; dup; aload 8; if_acmpne <offset>; aload 8; areturn;
         // <offset>: checkcast Either (294/374/454/534/623/704). Ein Cast vor dem Vergleich
         // wuerde beim echten Suspend eine ClassCastException (CoroutineSingletons) ausloesen.
         Object var10004;
         switch (Bes2BikeUpdateServiceImpl.WhenMappings.$EnumSwitchMapping$0[updatePackage.getStep().ordinal()]) {
            case 1:
               $continuation.L$0 = this;
               $continuation.L$1 = var4;
               $continuation.Z$0 = allowApplicationChange;
               $continuation.label = 1;
               var10004 = this.doBuiFirmwareUpdate(updatePackage, $continuation);
               if (var10004 == var8) {
                  return var8;
               }

               var9 = (Either)var10004;
               break;
            case 2:
               $continuation.L$0 = this;
               $continuation.L$1 = var4;
               $continuation.Z$0 = allowApplicationChange;
               $continuation.label = 2;
               var10004 = this.doBbpOneFirmwareUpdate(updatePackage, $continuation);
               if (var10004 == var8) {
                  return var8;
               }

               var9 = (Either)var10004;
               break;
            case 3:
               $continuation.L$0 = this;
               $continuation.L$1 = var4;
               $continuation.Z$0 = allowApplicationChange;
               $continuation.label = 3;
               var10004 = this.doBbpTwoFirmwareUpdate(updatePackage, $continuation);
               if (var10004 == var8) {
                  return var8;
               }

               var9 = (Either)var10004;
               break;
            case 4:
               $continuation.L$0 = this;
               $continuation.L$1 = var4;
               $continuation.Z$0 = allowApplicationChange;
               $continuation.label = 4;
               var10004 = this.doBduFirmwareUpdate(updatePackage, $continuation);
               if (var10004 == var8) {
                  return var8;
               }

               var9 = (Either)var10004;
               break;
            case 5:
               $continuation.L$0 = this;
               $continuation.L$1 = var4;
               $continuation.Z$0 = allowApplicationChange;
               $continuation.label = 5;
               var10004 = this.doBduApplicationUpdate(updatePackage, allowApplicationChange, $continuation);
               if (var10004 == var8) {
                  return var8;
               }

               var9 = (Either)var10004;
               break;
            case 6:
               $continuation.L$0 = this;
               $continuation.L$1 = var4;
               $continuation.Z$0 = allowApplicationChange;
               $continuation.label = 6;
               var10004 = this.doBasFirmwareUpdate(updatePackage, $continuation);
               if (var10004 == var8) {
                  return var8;
               }

               var9 = (Either)var10004;
               break;
            case 7:
               var9 = Either.right(Unit.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var9, "right(Unit)");
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }

         result = var9;
         if (result.isLeft()) {
            break;
         }
      }

      return result;
   }

   private final Object doBuiFirmwareUpdate(Bes2UpdatePackage data, Continuation<? super Either<ErrorResult, Unit>> $completion) {
      LOGGER.info("BES2 bike update - start BUI firmware update");
      this._stepUpdating.setValue(data.getStep());
      return this.doComponentFirmwareUpdate(data, this.getBuiFlashAdapter(), $completion);
   }

   private final Object doBbpOneFirmwareUpdate(Bes2UpdatePackage data, Continuation<? super Either<ErrorResult, Unit>> var2) {
      Bes2BikeUpdateServiceImpl.doBbpOneFirmwareUpdate$1 $continuation;
      label27: {
         if (var2 instanceof Bes2BikeUpdateServiceImpl.doBbpOneFirmwareUpdate$1) {
            $continuation = (Bes2BikeUpdateServiceImpl.doBbpOneFirmwareUpdate$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label27;
            }
         }

         $continuation = new Bes2BikeUpdateServiceImpl.doBbpOneFirmwareUpdate$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.L$1 = data;
            $continuation.label = 1;
            if (this.prepareBikeForNextComponentUpdate($continuation) == var5) {
               return var5;
            }
            break;
         case 1:
            data = (Bes2UpdatePackage)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return $result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      LOGGER.info("BES2 bike update - start BBP one firmware update");
      this._stepUpdating.setValue(data.getStep());
      Bes2FlashAdapter var10002 = this.bbpOneFlashAdapter;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      Object var10000 = this.doComponentFirmwareUpdate(data, var10002, $continuation);
      return var10000 == var5 ? var5 : var10000;
   }

   private final Object doBbpTwoFirmwareUpdate(Bes2UpdatePackage data, Continuation<? super Either<ErrorResult, Unit>> var2) {
      Bes2BikeUpdateServiceImpl.doBbpTwoFirmwareUpdate$1 $continuation;
      label27: {
         if (var2 instanceof Bes2BikeUpdateServiceImpl.doBbpTwoFirmwareUpdate$1) {
            $continuation = (Bes2BikeUpdateServiceImpl.doBbpTwoFirmwareUpdate$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label27;
            }
         }

         $continuation = new Bes2BikeUpdateServiceImpl.doBbpTwoFirmwareUpdate$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.L$1 = data;
            $continuation.label = 1;
            if (this.prepareBikeForNextComponentUpdate($continuation) == var5) {
               return var5;
            }
            break;
         case 1:
            data = (Bes2UpdatePackage)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return $result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      LOGGER.info("BES2 bike update - start BBP two firmware update");
      this._stepUpdating.setValue(data.getStep());
      Bes2FlashAdapter var10002 = this.bbpTwoFlashAdapter;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      Object var10000 = this.doComponentFirmwareUpdate(data, var10002, $continuation);
      return var10000 == var5 ? var5 : var10000;
   }

   private final Object doBasFirmwareUpdate(Bes2UpdatePackage data, Continuation<? super Either<ErrorResult, Unit>> var2) {
      Bes2BikeUpdateServiceImpl.doBasFirmwareUpdate$1 $continuation;
      label27: {
         if (var2 instanceof Bes2BikeUpdateServiceImpl.doBasFirmwareUpdate$1) {
            $continuation = (Bes2BikeUpdateServiceImpl.doBasFirmwareUpdate$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label27;
            }
         }

         $continuation = new Bes2BikeUpdateServiceImpl.doBasFirmwareUpdate$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.L$1 = data;
            $continuation.label = 1;
            if (this.prepareBikeForNextComponentUpdate($continuation) == var5) {
               return var5;
            }
            break;
         case 1:
            data = (Bes2UpdatePackage)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return $result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      LOGGER.info("BES2 bike update - start BAS firmware update");
      this._stepUpdating.setValue(data.getStep());
      Bes2FlashAdapter var10002 = this.basFlashAdapter;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      Object var10000 = this.doComponentFirmwareUpdate(data, var10002, $continuation);
      return var10000 == var5 ? var5 : var10000;
   }

   private final Object doBduFirmwareUpdate(Bes2UpdatePackage data, Continuation<? super Either<ErrorResult, Unit>> var2) {
      Bes2BikeUpdateServiceImpl.doBduFirmwareUpdate$1 $continuation;
      label45: {
         if (var2 instanceof Bes2BikeUpdateServiceImpl.doBduFirmwareUpdate$1) {
            $continuation = (Bes2BikeUpdateServiceImpl.doBduFirmwareUpdate$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label45;
            }
         }

         $continuation = new Bes2BikeUpdateServiceImpl.doBduFirmwareUpdate$1(this, var2);
      }

      Object var6;
      Object var7;
      label37: {
         Object $result = $continuation.result;
         var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $continuation.L$0 = this;
               $continuation.L$1 = data;
               $continuation.label = 1;
               if (this.prepareBikeForNextComponentUpdate($continuation) == var6) {
                  return var6;
               }
               break;
            case 1:
               data = (Bes2UpdatePackage)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               break;
            case 2:
               data = (Bes2UpdatePackage)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               var7 = $result;
               break label37;
            case 3:
               ResultKt.throwOnFailure($result);
               return $result;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         LOGGER.info("BES2 bike update - start BDU firmware update");
         this._stepUpdating.setValue(data.getStep());
         Bes2DriveUnitFlashAdapter var8 = this.bduFlashAdapter;
         $continuation.L$0 = this;
         $continuation.L$1 = data;
         $continuation.label = 2;
         var7 = var8.readComponentType($continuation);
         if (var7 == var6) {
            return var6;
         }
      }

      Either componentType = (Either)var7;
      if (componentType.isRight() && componentType.getRight() != data.getComponentType()) {
         LOGGER.error("BDU component type mismatch detected!");
         Either var9 = Either.left(new ErrorMessage("BDU component type mismatch"));
         Intrinsics.checkNotNullExpressionValue(var9, "left(ErrorResult.ErrorMe\u2026omponent type mismatch\"))");
         return var9;
      } else {
         Bes2FlashAdapter var10002 = this.bduFlashAdapter;
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.label = 3;
         var7 = this.doComponentFirmwareUpdate(data, var10002, $continuation);
         return var7 == var6 ? var6 : var7;
      }
   }

   private final Object doBduApplicationUpdate(Bes2UpdatePackage data, boolean allowApplicationChange, Continuation<? super Either<ErrorResult, Unit>> var3) {
      Bes2BikeUpdateServiceImpl.doBduApplicationUpdate$1 $continuation;
      label82: {
         if (var3 instanceof Bes2BikeUpdateServiceImpl.doBduApplicationUpdate$1) {
            $continuation = (Bes2BikeUpdateServiceImpl.doBduApplicationUpdate$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label82;
            }
         }

         $continuation = new Bes2BikeUpdateServiceImpl.doBduApplicationUpdate$1(this, var3);
      }

      Object var12;
      Object var15;
      label95: {
         label87: {
            label69: {
               Object $result = $continuation.result;
               var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     $continuation.L$0 = this;
                     $continuation.L$1 = data;
                     $continuation.Z$0 = allowApplicationChange;
                     $continuation.label = 1;
                     if (this.prepareBikeForNextComponentUpdate($continuation) == var12) {
                        return var12;
                     }
                     break;
                  case 1:
                     allowApplicationChange = $continuation.Z$0;
                     data = (Bes2UpdatePackage)$continuation.L$1;

                     ResultKt.throwOnFailure($result);
                     break;
                  case 2:
                     allowApplicationChange = $continuation.Z$0;
                     data = (Bes2UpdatePackage)$continuation.L$1;

                     ResultKt.throwOnFailure($result);
                     var15 = $result;
                     break label69;
                  case 3:
                     allowApplicationChange = $continuation.Z$0;
                     data = (Bes2UpdatePackage)$continuation.L$1;

                     ResultKt.throwOnFailure($result);
                     var15 = $result;
                     break label87;
                  case 4:
                     data = (Bes2UpdatePackage)$continuation.L$1;

                     ResultKt.throwOnFailure($result);
                     var15 = $result;
                     break label95;
                  case 5:
                     int $i$f$andThenKt = 0;
                     int $i$a$$andThenKt$Bes2BikeUpdateServiceImpl$doBduApplicationUpdate$2 = 0;
                     ResultKt.throwOnFailure($result);
                     return (Either)$result;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               LOGGER.info("BES2 bike update - start BDU application update");
               this._stepUpdating.setValue(data.getStep());
               Bes2DriveUnitFlashAdapter var18 = this.bduFlashAdapter;
               $continuation.L$0 = this;
               $continuation.L$1 = data;
               $continuation.Z$0 = allowApplicationChange;
               $continuation.label = 2;
               var15 = var18.readProductLine($continuation);
               if (var15 == var12) {
                  return var12;
               }
            }

            Either productLine = (Either)var15;
            if (productLine.isRight() && productLine.getRight() != data.getProductLine()) {
               LOGGER.error("Product line mismatch detected!- Bike: {}, Update: {}", productLine, data.getProductLine());
               Either var24 = Either.left(new ErrorMessage("BDU product line mismatch"));
               Intrinsics.checkNotNullExpressionValue(var24, "left(ErrorResult.ErrorMe\u2026 product line mismatch\"))");
               return var24;
            }

            Bes2DriveUnitFlashAdapter var19 = this.bduFlashAdapter;
            $continuation.L$0 = this;
            $continuation.L$1 = data;
            $continuation.Z$0 = allowApplicationChange;
            $continuation.label = 3;
            var15 = var19.readApplicationId($continuation);
            if (var15 == var12) {
               return var12;
            }
         }

         Either applicationId = (Either)var15;
         String newApplicationId = data.getApplicationId();
         if (newApplicationId == null) {
            LOGGER.error("No application ID in application!");
            Either var23 = Either.left(new ErrorMessage("No application ID in application!"));
            Intrinsics.checkNotNullExpressionValue(var23, "left(ErrorResult.ErrorMe\u2026ion ID in application!\"))");
            return var23;
         }

         if (!allowApplicationChange && applicationId.isRight() && !Intrinsics.areEqual(applicationId.getRight(), newApplicationId)) {
            LOGGER.error("Application id mismatch detected! - Bike: {}, Update: {}", applicationId, newApplicationId);
            Either var22 = Either.left(new ErrorMessage("BDU application id mismatch"));
            Intrinsics.checkNotNullExpressionValue(var22, "left(ErrorResult.ErrorMe\u2026pplication id mismatch\"))");
            return var22;
         }

         $continuation.L$0 = this;
         $continuation.L$1 = data;
         $continuation.label = 4;
         var15 = this.writeApplicationParameterReferenceId(newApplicationId, $continuation);
         if (var15 == var12) {
            return var12;
         }
      }

      Either $this$andThenKt$iv = (Either)var15;
      int $i$f$andThenKt = 0;
      if ($this$andThenKt$iv.isLeft()) {
         Either var21 = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(var21, "{\n    this.coerceLeft()\n  }");
         return var21;
      } else {
         Unit var20 = (Unit)$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$Bes2BikeUpdateServiceImpl$doBduApplicationUpdate$2 = 0;
         Bes2FlashAdapter var10002 = this.bduFlashAdapter;
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.label = 5;
         Object var10000 = this.doComponentFirmwareUpdate(data, var10002, $continuation);
         return var10000 == var12 ? var12 : (Either)var10000;
      }
   }

   private final Object writeApplicationParameterReferenceId(String id, Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return this.bduFlashAdapter.writeApplicationId(id, $completion);
   }

   private final Object doComponentFirmwareUpdate(Bes2UpdatePackage data, Bes2FlashAdapter adapter, Continuation<? super Either<ErrorResult, Unit>> var3) {
      Bes2BikeUpdateServiceImpl.doComponentFirmwareUpdate$1 $continuation;
      label20: {
         if (var3 instanceof Bes2BikeUpdateServiceImpl.doComponentFirmwareUpdate$1) {
            $continuation = (Bes2BikeUpdateServiceImpl.doComponentFirmwareUpdate$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new Bes2BikeUpdateServiceImpl.doComponentFirmwareUpdate$1(this, var3);
      }

      Object $result = $continuation.result;
      Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int overallOffset;
      Job job;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            adapter.resetProgress();
            this._componentUpdating.setValue(data.getComponentType());
            this._stepUpdating.setValue(data.getStep());
            this._stepProgress.setValue(Boxing.boxInt(0));
            overallOffset = this._overallProgress.getValue().intValue();
            job = FlowKt.launchIn(
               FlowKt.combine(
                  adapter.getProgress(), adapter.getState(), new Bes2BikeUpdateServiceImpl.doComponentFirmwareUpdate$job$1(this, overallOffset, null)
               ),
               this.getScope()
            );
            Bes2ComponentType var10001 = data.getComponentType();
            Bes2FlashData var10002 = data.getFlashData();
            $continuation.L$0 = this;
            $continuation.L$1 = adapter;
            $continuation.L$2 = job;
            $continuation.I$0 = overallOffset;
            $continuation.label = 1;
            var10000 = adapter.programComponent(var10001, var10002, $continuation);
            if (var10000 == var9) {
               return var9;
            }
            break;
         case 1:
            overallOffset = $continuation.I$0;
            job = (Job)$continuation.L$2;
            adapter = (Bes2FlashAdapter)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = (Either)var10000;
      KotlinBruecke.Job_DefaultImpls_cancel$default(job, null, 1, null);
      this._stepProgress.setValue(adapter.getProgress().getValue());
      this._overallProgress.setValue(Boxing.boxInt(overallOffset + this._stepProgress.getValue().intValue() / this.updatePackages.size()));
      return result;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object finalizeFirmwareUpdate(Continuation<? super Unit> var1) {
      Bes2BikeUpdateServiceImpl.finalizeFirmwareUpdate$1 $continuation;
      label39: {
         if (var1 instanceof Bes2BikeUpdateServiceImpl.finalizeFirmwareUpdate$1) {
            $continuation = (Bes2BikeUpdateServiceImpl.finalizeFirmwareUpdate$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label39;
            }
         }

         $continuation = new Bes2BikeUpdateServiceImpl.finalizeFirmwareUpdate$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator var2;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            LOGGER.info("BES2 bike update - finalize");
            var2 = this.connectedComponents.iterator();
            break;
         case 1:
            var2 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (var2.hasNext()) {
         Bes2Component component = (Bes2Component)var2.next();
         Bes2FlashAdapter var10000 = this.getFlashAdapterForComponent(component);
         $continuation.L$0 = this;
         $continuation.L$1 = var2;
         $continuation.label = 1;
         if (var10000.startExtendedSessionAndActivateComponent($continuation) == var6) {
            return var6;
         }
      }

      Bes2FlashAdapter var7 = this.getBuiFlashAdapter();
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      return var7.restartComponent($continuation) == var6 ? var6 : Unit.INSTANCE;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object prepareBikeForNextComponentUpdate(Continuation<? super Unit> var1) {
      Bes2BikeUpdateServiceImpl.prepareBikeForNextComponentUpdate$1 $continuation;
      label33: {
         if (var1 instanceof Bes2BikeUpdateServiceImpl.prepareBikeForNextComponentUpdate$1) {
            $continuation = (Bes2BikeUpdateServiceImpl.prepareBikeForNextComponentUpdate$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label33;
            }
         }

         $continuation = new Bes2BikeUpdateServiceImpl.prepareBikeForNextComponentUpdate$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator var2;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            LOGGER.info("BES2 bike update - prepare for next component update");
            var2 = this.connectedComponents.iterator();
            break;
         case 1:
            var2 = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (var2.hasNext()) {
         Bes2Component component = (Bes2Component)var2.next();
         Bes2FlashAdapter var10000 = this.getFlashAdapterForComponent(component);
         $continuation.L$0 = this;
         $continuation.L$1 = var2;
         $continuation.label = 1;
         if (var10000.startExtendedSessionAndSilenceComponent($continuation) == var6) {
            return var6;
         }
      }

      return Unit.INSTANCE;
   }

   private final Bes2FlashAdapter getFlashAdapterForComponent(Bes2Component component) {
      Bes2Component var2 = component;
      Bes2FlashAdapter var10000;
      if (Intrinsics.areEqual(var2, Bes2Component.Display.INSTANCE)) {
         var10000 = this.getBuiFlashAdapter();
      } else if (Intrinsics.areEqual(var2, Bes2Component.Motor.INSTANCE)) {
         var10000 = this.bduFlashAdapter;
      } else if (Intrinsics.areEqual(var2, Bes2Component.BatteryOne.INSTANCE)) {
         var10000 = this.bbpOneFlashAdapter;
      } else if (Intrinsics.areEqual(var2, Bes2Component.BatteryTwo.INSTANCE)) {
         var10000 = this.bbpTwoFlashAdapter;
      } else {
         if (!Intrinsics.areEqual(var2, Bes2Component.ABS.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         var10000 = this.basFlashAdapter;
      }

      return var10000;
   }

   private final Bes2FlashAdapter getBuiFlashAdapter() {
      return switch (Bes2BikeUpdateServiceImpl.WhenMappings.$EnumSwitchMapping$1[this.bikeAdapter.getConnectedBui().getValue().ordinal()]) {
         case 1, 2 -> this.bui330FlashAdapter;
         default -> this.bui2xxFlashAdapter;
      };
   }

   private final void resetProgress() {
      this._overallProgress.setValue(0);
      this._overallState.setValue(Bes2UpdateState.RUNNING);
      this._stepProgress.setValue(0);
      this._stepUpdating.setValue(Bes2UpdateStep.PREPARE);
      this.bui2xxFlashAdapter.resetProgress();
      this.bui330FlashAdapter.resetProgress();
      this.bbpOneFlashAdapter.resetProgress();
      this.bbpTwoFlashAdapter.resetProgress();
      this.bduFlashAdapter.resetProgress();
      this.basFlashAdapter.resetProgress();
   }

   private static final void startUpdate$lambda$1(Either $result, Bes2BikeUpdateServiceImpl this$0, ErrorResult it) {
      Intrinsics.checkNotNullParameter($result, "$result");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      LOGGER.error("BES2 bike update - failed with error {}", $result.getLeft());
      this$0._overallState.setValue(Bes2UpdateState.FAILED);
   }

   private static final void startUpdate$lambda$2(Bes2BikeUpdateServiceImpl this$0, Unit it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      LOGGER.info("BES2 bike update - finished successfully");
      this$0._overallProgress.setValue(100);
      this$0._overallState.setValue(Bes2UpdateState.SUCCESS);
   }

   public static final Object access$doFirmwareUpdate(Bes2BikeUpdateServiceImpl $this, boolean allowApplicationChange, Continuation $completion) {
      return $this.doFirmwareUpdate(allowApplicationChange, $completion);
   }

   public static final Object access$doBuiFirmwareUpdate(Bes2BikeUpdateServiceImpl $this, Bes2UpdatePackage data, Continuation $completion) {
      return $this.doBuiFirmwareUpdate(data, $completion);
   }

   public static final Object access$doBbpOneFirmwareUpdate(Bes2BikeUpdateServiceImpl $this, Bes2UpdatePackage data, Continuation $completion) {
      return $this.doBbpOneFirmwareUpdate(data, $completion);
   }

   public static final Object access$doBbpTwoFirmwareUpdate(Bes2BikeUpdateServiceImpl $this, Bes2UpdatePackage data, Continuation $completion) {
      return $this.doBbpTwoFirmwareUpdate(data, $completion);
   }

   public static final Object access$doBasFirmwareUpdate(Bes2BikeUpdateServiceImpl $this, Bes2UpdatePackage data, Continuation $completion) {
      return $this.doBasFirmwareUpdate(data, $completion);
   }

   public static final Object access$doBduFirmwareUpdate(Bes2BikeUpdateServiceImpl $this, Bes2UpdatePackage data, Continuation $completion) {
      return $this.doBduFirmwareUpdate(data, $completion);
   }

   public static final Object access$doBduApplicationUpdate(
      Bes2BikeUpdateServiceImpl $this, Bes2UpdatePackage data, boolean allowApplicationChange, Continuation $completion
   ) {
      return $this.doBduApplicationUpdate(data, allowApplicationChange, $completion);
   }

   public static final Object access$writeApplicationParameterReferenceId(Bes2BikeUpdateServiceImpl $this, String id, Continuation $completion) {
      return $this.writeApplicationParameterReferenceId(id, $completion);
   }

   public static final Object access$doComponentFirmwareUpdate(
      Bes2BikeUpdateServiceImpl $this, Bes2UpdatePackage data, Bes2FlashAdapter adapter, Continuation $completion
   ) {
      return $this.doComponentFirmwareUpdate(data, adapter, $completion);
   }

   public static final MutableStateFlow access$get_stepProgress$p(Bes2BikeUpdateServiceImpl $this) {
      return $this._stepProgress;
   }

   public static final MutableStateFlow access$get_stepState$p(Bes2BikeUpdateServiceImpl $this) {
      return $this._stepState;
   }

   public static final MutableStateFlow access$get_overallProgress$p(Bes2BikeUpdateServiceImpl $this) {
      return $this._overallProgress;
   }

   public static final List access$getUpdatePackages$p(Bes2BikeUpdateServiceImpl $this) {
      return $this.updatePackages;
   }

   // umbenannt: gleichnamige static final Methode in AbstractService (Java verbietet Verdecken); nur klassenintern benutzt

   public static final Logger access$getLOGGER$cp$Bes2BikeUpdateServiceImpl() {
      return LOGGER;
   }

   public static final Object access$finalizeFirmwareUpdate(Bes2BikeUpdateServiceImpl $this, Continuation $completion) {
      return $this.finalizeFirmwareUpdate($completion);
   }

   public static final Object access$prepareBikeForNextComponentUpdate(Bes2BikeUpdateServiceImpl $this, Continuation $completion) {
      return $this.prepareBikeForNextComponentUpdate($completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2BikeUpdateServiceImpl$Companion;",
            "",
            "()V",
            "DELAY_UNTIL_BIKE_IS_OFF",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain-bes2"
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
      f = "Bes2BikeUpdateServiceImpl.kt",
      l = {177, 180},
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "data"},
      m = "doBasFirmwareUpdate",
      c = "com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doBasFirmwareUpdate$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2BikeUpdateServiceImpl this$0;
      int label;

      doBasFirmwareUpdate$1(Bes2BikeUpdateServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BikeUpdateServiceImpl.access$doBasFirmwareUpdate(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeUpdateServiceImpl.kt",
      l = {163, 166},
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "data"},
      m = "doBbpOneFirmwareUpdate",
      c = "com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doBbpOneFirmwareUpdate$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2BikeUpdateServiceImpl this$0;
      int label;

      doBbpOneFirmwareUpdate$1(Bes2BikeUpdateServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BikeUpdateServiceImpl.access$doBbpOneFirmwareUpdate(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeUpdateServiceImpl.kt",
      l = {170, 173},
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "data"},
      m = "doBbpTwoFirmwareUpdate",
      c = "com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doBbpTwoFirmwareUpdate$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2BikeUpdateServiceImpl this$0;
      int label;

      doBbpTwoFirmwareUpdate$1(Bes2BikeUpdateServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BikeUpdateServiceImpl.access$doBbpTwoFirmwareUpdate(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeUpdateServiceImpl.kt",
      l = {200, 205, 210, 221, 222},
      i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3},
      s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1"},
      n = {"this", "data", "allowApplicationChange", "this", "data", "allowApplicationChange", "this", "data", "allowApplicationChange", "this", "data"},
      m = "doBduApplicationUpdate",
      c = "com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doBduApplicationUpdate$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      boolean Z$0;
      Object result;
      final Bes2BikeUpdateServiceImpl this$0;
      int label;

      doBduApplicationUpdate$1(Bes2BikeUpdateServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BikeUpdateServiceImpl.access$doBduApplicationUpdate(this.this$0, null, false, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeUpdateServiceImpl.kt",
      l = {184, 189, 195},
      i = {0, 0, 1, 1},
      s = {"L$0", "L$1", "L$0", "L$1"},
      n = {"this", "data", "this", "data"},
      m = "doBduFirmwareUpdate",
      c = "com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doBduFirmwareUpdate$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2BikeUpdateServiceImpl this$0;
      int label;

      doBduFirmwareUpdate$1(Bes2BikeUpdateServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BikeUpdateServiceImpl.access$doBduFirmwareUpdate(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeUpdateServiceImpl.kt",
      l = 245,
      i = {0, 0, 0, 0},
      s = {"L$0", "L$1", "L$2", "I$0"},
      n = {"this", "adapter", "job", "overallOffset"},
      m = "doComponentFirmwareUpdate",
      c = "com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doComponentFirmwareUpdate$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      int I$0;
      Object result;
      final Bes2BikeUpdateServiceImpl this$0;
      int label;

      doComponentFirmwareUpdate$1(Bes2BikeUpdateServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BikeUpdateServiceImpl.access$doComponentFirmwareUpdate(this.this$0, null, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeUpdateServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl$doComponentFirmwareUpdate$job$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@",
      d2 = {"<anonymous>", "", "progress", "", "state", "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2ComponentUpdateState;"}
   )
   static final class doComponentFirmwareUpdate$job$1
      extends SuspendLambda
      implements Function3<Integer, Bes2ComponentUpdateState, Continuation<? super Unit>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Object invoke(Integer p1, Bes2ComponentUpdateState p2, Continuation<? super Unit> p3) {
         return this.invoke(p1.intValue(), p2, p3);
      }

      int label;
      int I$0;
      Object L$0;
      final Bes2BikeUpdateServiceImpl this$0;
      final int $overallOffset;

      doComponentFirmwareUpdate$job$1(Bes2BikeUpdateServiceImpl $receiver, int $overallOffset, Continuation $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
         this.$overallOffset = $overallOffset;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               int progress = this.I$0;
               Bes2ComponentUpdateState state = (Bes2ComponentUpdateState)this.L$0;
               Bes2BikeUpdateServiceImpl.access$get_stepProgress$p(this.this$0).setValue(Boxing.boxInt(progress));
               Bes2BikeUpdateServiceImpl.access$get_stepState$p(this.this$0).setValue(state);
               Bes2BikeUpdateServiceImpl.access$get_overallProgress$p(this.this$0)
                  .setValue(
                     Boxing.boxInt(
                        this.$overallOffset
                           + ((Number)Bes2BikeUpdateServiceImpl.access$get_stepProgress$p(this.this$0).getValue()).intValue()
                              / Bes2BikeUpdateServiceImpl.access$getUpdatePackages$p(this.this$0).size()
                     )
                  );
               Logger var10000 = Bes2BikeUpdateServiceImpl.access$getLOGGER$cp$Bes2BikeUpdateServiceImpl();
               Object[] var4 = new Object[]{
                  this.this$0.getOverallProgress().getValue(), this.this$0.getStepProgress().getValue(), this.this$0.getStepUpdating().getValue()
               };
               var10000.info("BES2 bike update progress: {}% ({}% of {})", var4);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(int p1, @NotNull Bes2ComponentUpdateState p2, @Nullable Continuation<? super Unit> p3) {
         Bes2BikeUpdateServiceImpl.doComponentFirmwareUpdate$job$1 var4 = new Bes2BikeUpdateServiceImpl.doComponentFirmwareUpdate$job$1(
            this.this$0, this.$overallOffset, p3
         );
         var4.I$0 = p1;
         var4.L$0 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeUpdateServiceImpl.kt",
      l = {141, 142, 143, 144, 145, 146},
      i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5},
      s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0"},
      n = {
            "this",
            "allowApplicationChange",
            "this",
            "allowApplicationChange",
            "this",
            "allowApplicationChange",
            "this",
            "allowApplicationChange",
            "this",
            "allowApplicationChange",
            "this",
            "allowApplicationChange"
      },
      m = "doFirmwareUpdate",
      c = "com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doFirmwareUpdate$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      boolean Z$0;
      Object result;
      final Bes2BikeUpdateServiceImpl this$0;
      int label;

      doFirmwareUpdate$1(Bes2BikeUpdateServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BikeUpdateServiceImpl.access$doFirmwareUpdate(this.this$0, false, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeUpdateServiceImpl.kt",
      l = {258, 260},
      i = 0,
      s = "L$0",
      n = "this",
      m = "finalizeFirmwareUpdate",
      c = "com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class finalizeFirmwareUpdate$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2BikeUpdateServiceImpl this$0;
      int label;

      finalizeFirmwareUpdate$1(Bes2BikeUpdateServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BikeUpdateServiceImpl.access$finalizeFirmwareUpdate(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeUpdateServiceImpl.kt",
      l = 266,
      i = 0,
      s = "L$0",
      n = "this",
      m = "prepareBikeForNextComponentUpdate",
      c = "com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class prepareBikeForNextComponentUpdate$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2BikeUpdateServiceImpl this$0;
      int label;

      prepareBikeForNextComponentUpdate$1(Bes2BikeUpdateServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BikeUpdateServiceImpl.access$prepareBikeForNextComponentUpdate(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeUpdateServiceImpl.kt",
      l = {98, 100, 109},
      i = {0, 0, 1, 1, 1, 2, 2},
      s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1"},
      n = {"this", "stamp", "this", "stamp", "result", "this", "result"},
      m = "startUpdate",
      c = "com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class startUpdate$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final Bes2BikeUpdateServiceImpl this$0;
      int label;

      startUpdate$1(Bes2BikeUpdateServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.startUpdate(null, null, false, this);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.values().length];
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BUI_FIRMWARE.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BBP_ONE_FIRMWARE.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BBP_TWO_FIRMWARE.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BDU_FIRMWARE.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BDU_APPLICATION.ordinal()] = 5;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BAS_FIRMWARE.ordinal()] = 6;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.PREPARE.ordinal()] = 7;
         $EnumSwitchMapping$0 = var0;
         int[] var1 = new int[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.values().length];
         var1[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI330_APP.ordinal()] = 1;
         var1[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI330_FBL.ordinal()] = 2;
         $EnumSwitchMapping$1 = var1;
      }
   }
}
