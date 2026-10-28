package com.bosch.ebike.diagnostic.feature.releaseset.api;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2BikeComponent;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2BikeComponentMotor;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateFacade;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.IbdUpdateReleaseSetBes2;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.ReleaseSetUtil;
import com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2CombiningBikeService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.ABS;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryOne;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryTwo;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Display;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Motor;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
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
   d1 = "\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+BC\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\b\u0010\"\u001a\u00020#H\u0014J\u0018\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c2\u0006\u0010%\u001a\u00020&H\u0002J\"\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00150\u001c2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u0015J\u000e\u0010)\u001a\u00020!2\u0006\u0010%\u001a\u00020&J\b\u0010*\u001a\u00020#H\u0016R&\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00130\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R,\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00130\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00150\u001c8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2CombiningBikeService;",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetService;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;",
         "obcApi",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2IbdUpdateFacade;",
         "display",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "battery1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2",
         "abs",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2IbdUpdateFacade;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;)V",
         "_availableReleaseSets",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;",
         "availableReleaseSets",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getAvailableReleaseSets",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "componentInfos",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;",
         "getComponentInfos",
         "()Lkotlinx/coroutines/flow/Flow;",
         "triggerUpdateAgain",
         "",
         "doInit",
         "",
         "getInfos",
         "it",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "getInfosForComponents",
         "components",
         "isUpdatable",
         "triggerUpdateCheck",
         "Companion",
         "bdp-feature"
   }
)
public final class ReleaseSetServiceBes2 extends Bes2CombiningBikeService implements ReleaseSetService {
   @NotNull
   public static final ReleaseSetServiceBes2.Companion Companion = new ReleaseSetServiceBes2.Companion(null);
   @NotNull
   private final Bes2BikeInformationService bike;
   @NotNull
   private final Bes2IbdUpdateFacade obcApi;
   @NotNull
   private final MutableStateFlow<Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>>> _availableReleaseSets;
   @NotNull
   private final MutableStateFlow<Boolean> triggerUpdateAgain;
   private static final Logger LOGGER = LoggerFactory.getLogger(ReleaseSetServiceBes2.class);
   @JvmField
   @NotNull
   public static final List<Bes2Component> UPDATABLE_COMPONENTS;
   private static final long newInfoDebounceDelay = 50L;

   @Inject
   private ReleaseSetServiceBes2(
      Bes2BikeInformationService bike,
      Bes2IbdUpdateFacade obcApi,
      Bes2DisplayInformationService display,
      Bes2MotorInformationService motor,
      @Named("BBP1") Bes2BatteryInformationService battery1,
      @Named("BBP2") Bes2BatteryInformationService battery2,
      Bes2AbsInformationService abs
   ) {
      super(CollectionsKt.listOf(bike), display, motor, battery1, battery2, abs);
      this.bike = bike;
      this.obcApi = obcApi;
      com.bosch.ebike.diagnostic.common.service.AbstractService.Companion var10001 = AbstractService.Companion;
      Either var10002 = Either.left(ComponentUpdateCheckStatus.PENDING);
      Intrinsics.checkNotNullExpressionValue(var10002, "left(ComponentUpdateCheckStatus.PENDING)");
      this._availableReleaseSets = var10001.state(var10002);
      this.triggerUpdateAgain = AbstractService.Companion.state(false);
   }

   @NotNull
   @Override
   public StateFlow<Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>>> getAvailableReleaseSets() {
      return FlowKt.asStateFlow(this._availableReleaseSets);
   }

   private final Flow<List<Bes2BikeComponent>> getComponentInfos() {
      Flow $this$flatMapLatest$iv = this.bike.getConnectedComponents();
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new ReleaseSetServiceBes2$special$$inlined$flatMapLatest$1(null, this));
   }

   @NotNull
   public final Flow<List<Bes2BikeComponent>> getInfosForComponents(@NotNull List<? extends Bes2Component> components) {
      Intrinsics.checkNotNullParameter(components, "components");
      Iterable $this$filter$iv = components;
      int $i$f$filter = 0;
      Iterable $i$f$toTypedArray = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $i$f$toTypedArray) {
         Bes2Component it = (Bes2Component)element$iv$iv;
         int $i$a$$filter$ReleaseSetServiceBes2$getInfosForComponents$infos$1 = 0;
         if (this.isUpdatable(it)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filter$iv = (Iterable & List)destination$iv$iv;
      $i$f$filter = 0;
      $i$f$toTypedArray = $this$filter$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filter$iv, 10));
      $i$f$filterTo = 0;

      for (Object item$iv$iv : $i$f$toTypedArray) {
         Bes2Component var26 = (Bes2Component)item$iv$iv;
         Collection var12 = destination$iv$iv;
         int $i$a$$map$ReleaseSetServiceBes2$getInfosForComponents$infos$2 = 0;
         var12.add(this.getInfos(var26));
      }

      List infos = (List)destination$iv$iv;
      ReleaseSetServiceBes2.Companion var10000 = Companion;
      int $i$f$combine = 0;
      Collection $this$toTypedArray$iv$iv = CollectionsKt.toList(infos);
      int $i$f$toTypedArrayx = 0;
      destination$iv$iv = $this$toTypedArray$iv$iv;
      Object[] var10001 = destination$iv$iv.toArray(new Flow[0]);
      if (var10001 == null) {
         throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      }

      Flow[] flowArray$iv = (Flow[])var10001;
      $i$f$filter = 0;
      return var10000.ensureAllNotNull$bdp_feature(new ReleaseSetServiceBes2$getInfosForComponents$$inlined$combine$1(flowArray$iv));
   }

   @Override
   protected void doInit() {
      Flow $this$flatMapLatest$iv = this.triggerUpdateAgain;
      int $i$f$flatMapLatest = 0;
      Flow componentInfosWithManualUpdate = FlowKt.transformLatest(
         $this$flatMapLatest$iv, new ReleaseSetServiceBes2$doInit$$inlined$flatMapLatest$1(null, this)
      );
      FlowKt.launchIn(
         FlowKt.flowOn(
            FlowKt.onEach(
               FlowKt.distinctUntilChanged(
                  FlowKt.flowOn(
                     FlowKt.transformLatest(
                        FlowKt.flowOn(
                           FlowKt.debounce(
                              FlowKt.combine(componentInfosWithManualUpdate, this.getMotor().getApplicationId(), new ReleaseSetServiceBes2.doInit$1(null)),
                              newInfoDebounceDelay
                           ),
                           this.getDefault()
                        ),
                        new ReleaseSetServiceBes2.doInit$2(this, null)
                     ),
                     this.getIo()
                  )
               ),
               new ReleaseSetServiceBes2.doInit$3(this, null)
            ),
            this.getDefault()
         ),
         this.getScope()
      );
   }

   @Override
   public void triggerUpdateCheck() {
      MutableStateFlow $this$update$iv = this.triggerUpdateAgain;
      int $i$f$update = 0;

      Object prevValue$iv;
      Object nextValue$iv;
      do {
         prevValue$iv = $this$update$iv.getValue();
         nextValue$iv = (Boolean)prevValue$iv;
         int $i$a$$update$ReleaseSetServiceBes2$triggerUpdateCheck$1 = 0;
         nextValue$iv = !nextValue$iv;
      } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
   }

   private final Flow<Bes2BikeComponent> getInfos(Bes2Component it) {
      Bes2ComponentInformationService infoService = this.getInformationService(it);
      Flow basicComponentFlow = FlowKt.combine(
         infoService.getComponentType(),
         infoService.getSoftwareVersion(),
         infoService.getHardwareVersion(),
         infoService.getConnectedState(),
         new ReleaseSetServiceBes2.getInfos$basicComponentFlow$1(it, null)
      );
      return infoService instanceof Bes2MotorInformationService
         ? FlowKt.combine(
            basicComponentFlow,
            ((Bes2MotorInformationService)infoService).getProductLine(),
            ((Bes2MotorInformationService)infoService).getApplicationId(),
            new ReleaseSetServiceBes2.getInfos$1(it, null)
         )
         : basicComponentFlow;
   }

   public final boolean isUpdatable(@NotNull Bes2Component it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return Intrinsics.areEqual(it, Display.INSTANCE) ? this.getDisplay().isUpdatable() : true;
   }

   public static final long access$getNewInfoDebounceDelay$cp() {
      return newInfoDebounceDelay;
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   public static final Bes2IbdUpdateFacade access$getObcApi$p(ReleaseSetServiceBes2 $this) {
      return $this.obcApi;
   }

   public static final MutableStateFlow access$get_availableReleaseSets$p(ReleaseSetServiceBes2 $this) {
      return $this._availableReleaseSets;
   }

   public static final Flow access$getComponentInfos(ReleaseSetServiceBes2 $this) {
      return $this.getComponentInfos();
   }

   static {
      Bes2Component[] var0 = new Bes2Component[]{Display.INSTANCE, BatteryOne.INSTANCE, BatteryTwo.INSTANCE, ABS.INSTANCE, Motor.INSTANCE};
      UPDATABLE_COMPONENTS = CollectionsKt.listOf(var0);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J7\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\u000f\u0018\u00010\u00070\u000e\"\u0004\b\u0000\u0010\u000f2\u0014\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000f0\u00070\u000eH\u0000\u00a2\u0006\u0002\b\u0011R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "UPDATABLE_COMPONENTS",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
            "newInfoDebounceDelay",
            "",
            "getNewInfoDebounceDelay",
            "()J",
            "ensureAllNotNull",
            "Lkotlinx/coroutines/flow/Flow;",
            "T",
            "flow",
            "ensureAllNotNull$bdp_feature",
            "bdp-feature"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public final long getNewInfoDebounceDelay() {
         return ReleaseSetServiceBes2.access$getNewInfoDebounceDelay$cp();
      }

      @NotNull
      public final <T> Flow<List<T>> ensureAllNotNull$bdp_feature(@NotNull Flow<? extends List<? extends T>> flow) {
         Intrinsics.checkNotNullParameter(flow, "flow");
         Flow $this$map$iv = flow;
         int $i$f$map = 0;
         Flow $this$unsafeTransform$iv$iv = $this$map$iv;
         int $i$f$unsafeTransform = 0;
         int $i$f$unsafeFlow = 0;
         return new ReleaseSetServiceBes2$Companion$ensureAllNotNull$$inlined$map$1<>($this$unsafeTransform$iv$iv);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u008a@",
      d2 = {
            "<anonymous>",
            "Lkotlin/Pair;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;",
            "",
            "infos",
            "applicationId"
      }
   )
   static final class doInit$1
      extends SuspendLambda
      implements Function3<List<? extends Bes2BikeComponent>, String, Continuation<? super Pair<? extends List<? extends Bes2BikeComponent>, ? extends String>>, Object> {
      int label;
      Object L$0;
      Object L$1;

      doInit$1(Continuation<? super ReleaseSetServiceBes2.doInit$1> $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               List infos = (List)this.L$0;
               String applicationId = (String)this.L$1;
               return TuplesKt.to(infos, applicationId);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @Nullable List<? extends Bes2BikeComponent> p1,
         @Nullable String p2,
         @Nullable Continuation<? super Pair<? extends List<? extends Bes2BikeComponent>, String>> p3
      ) {
         ReleaseSetServiceBes2.doInit$1 var4 = new ReleaseSetServiceBes2.doInit$1(p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes2.kt",
      l = {111, 115, 117},
      i = {1, 1, 1},
      s = {"L$0", "L$1", "L$2"},
      n = {"$this$transformLatest", "infos", "applicationId"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*`\u0012\\\u0012Z\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007 \u0005*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0006 \u0005*,\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007 \u0005*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0006\u0018\u00010\u00030\u00030\u00022\u001c\u0010\b\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lkotlinx/coroutines/flow/FlowCollector;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
            "kotlin.jvm.PlatformType",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;",
            ""
      }
   )
   static final class doInit$2
      extends SuspendLambda
      implements Function3<FlowCollector<? super Either<ComponentUpdateCheckStatus, List<? extends IbdUpdateReleaseSetInfoBes2>>>, Pair<? extends List<? extends Bes2BikeComponent>, ? extends String>, Continuation<? super Unit>, Object> {
      Object L$2;
      int label;
      private Object L$0;
      Object L$1;
      final ReleaseSetServiceBes2 this$0;

      doInit$2(ReleaseSetServiceBes2 $receiver, Continuation<? super ReleaseSetServiceBes2.doInit$2> $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         FlowCollector $this$transformLatest;
         List infos;
         String applicationId;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$transformLatest = (FlowCollector)this.L$0;
               Pair var3 = (Pair)this.L$1;
               infos = (List)var3.component1();
               applicationId = (String)var3.component2();
               if (infos == null) {
                  Either var8 = Either.left(ComponentUpdateCheckStatus.NO_BIKE_CONNECTED);
                  Continuation var10 = this;
                  this.L$0 = null;
                  this.label = 1;
                  if ($this$transformLatest.emit(var8, var10) == var6) {
                     return var6;
                  }

                  return Unit.INSTANCE;
               }

               Either var10001 = Either.left(ComponentUpdateCheckStatus.CHECKING_FOR_UPDATES);
               Continuation var10002 = this;
               this.L$0 = $this$transformLatest;
               this.L$1 = infos;
               this.L$2 = applicationId;
               this.label = 2;
               if ($this$transformLatest.emit(var10001, var10002) == var6) {
                  return var6;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            case 2:
               applicationId = (String)this.L$2;
               infos = (List)this.L$1;
               $this$transformLatest = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            case 3:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         ReleaseSetServiceBes2.access$getLOGGER$cp().info("Getting new release sets for bike {} | {}", infos, applicationId);
         Either var7 = ReleaseSetServiceBes2.access$getObcApi$p(this.this$0)
            .getReleaseSets(infos, applicationId)
            .observeLeft(EitherUtils.log(ReleaseSetServiceBes2.access$getLOGGER$cp(), "Error fetching release sets"))
            .mapLeft(ReleaseSetServiceBes2.doInit$2::invokeSuspend$lambda$0)
            .mapRight(ReleaseSetServiceBes2.doInit$2::invokeSuspend$lambda$2);
         Continuation var9 = this;
         this.L$0 = null;
         this.L$1 = null;
         this.L$2 = null;
         this.label = 3;
         return $this$transformLatest.emit(var7, var9) == var6 ? var6 : Unit.INSTANCE;
      }

      @Nullable
      public final Object invoke(
         @NotNull FlowCollector<? super Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>>> p1,
         @NotNull Pair<? extends List<? extends Bes2BikeComponent>, String> p2,
         @Nullable Continuation<? super Unit> p3
      ) {
         ReleaseSetServiceBes2.doInit$2 var4 = new ReleaseSetServiceBes2.doInit$2(this.this$0, p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }

      private static final ComponentUpdateCheckStatus invokeSuspend$lambda$0(ErrorResult it) {
         Intrinsics.checkNotNullExpressionValue(it, "it");
         return ReleaseSetUtil.mapErrorResult(it);
      }

      private static final List invokeSuspend$lambda$2(List $infos, String $applicationId, List rs) {
         Intrinsics.checkNotNullExpressionValue(rs, "rs");
         Iterable $this$map$iv = rs;
         int $i$f$map = 0;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            IbdUpdateReleaseSetBes2 it = (IbdUpdateReleaseSetBes2)item$iv$iv;
            Collection var12 = destination$iv$iv;
            int $i$a$$map$ReleaseSetServiceBes2$doInit$2$2$1 = 0;
            var12.add(new IbdUpdateReleaseSetInfoBes2(it, $infos, $applicationId));
         }

         return (List)destination$iv$iv;
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012^\u0010\u0002\u001aZ\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007 \u0005*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0006 \u0005*,\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007 \u0005*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0006\u0018\u00010\u00030\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
            "kotlin.jvm.PlatformType",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;"
      }
   )
   static final class doInit$3
      extends SuspendLambda
      implements Function2<Either<ComponentUpdateCheckStatus, List<? extends IbdUpdateReleaseSetInfoBes2>>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ReleaseSetServiceBes2 this$0;

      doInit$3(ReleaseSetServiceBes2 $receiver, Continuation<? super ReleaseSetServiceBes2.doInit$3> $completion) {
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
               Either it = (Either)this.L$0;
               it.observeRight(ReleaseSetServiceBes2.doInit$3::invokeSuspend$lambda$0);
               MutableStateFlow var10000 = ReleaseSetServiceBes2.access$get_availableReleaseSets$p(this.this$0);
               Intrinsics.checkNotNullExpressionValue(it, "it");
               var10000.setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ReleaseSetServiceBes2.doInit$3 var3 = new ReleaseSetServiceBes2.doInit$3(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ReleaseSetServiceBes2.doInit$3)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final void invokeSuspend$lambda$0(List it) {
         ReleaseSetServiceBes2.access$getLOGGER$cp().info("New release set info available: {}", it);
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2$getInfos$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponentMotor;",
            "basicComponent",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;",
            "productLine",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
            "applicationId",
            ""
      }
   )
   static final class getInfos$1
      extends SuspendLambda
      implements Function4<Bes2BikeComponent, Bes2DuProductLine, String, Continuation<? super Bes2BikeComponentMotor>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      final Bes2Component $it;

      getInfos$1(Bes2Component $it, Continuation<? super ReleaseSetServiceBes2.getInfos$1> $completion) {
         super(4, $completion);
         this.$it = $it;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2BikeComponent basicComponent = (Bes2BikeComponent)this.L$0;
               Bes2DuProductLine productLine = (Bes2DuProductLine)this.L$1;
               String applicationId = (String)this.L$2;
               return basicComponent != null && productLine != null && applicationId != null
                  ? new Bes2BikeComponentMotor(
                     this.$it,
                     basicComponent.getComponentType(),
                     basicComponent.getSoftwareVersion(),
                     basicComponent.getHardwareVersion(),
                     productLine,
                     applicationId,
                     basicComponent.getConnectedState()
                  )
                  : (Bes2BikeComponentMotor)null;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @Nullable Bes2BikeComponent p1, @Nullable Bes2DuProductLine p2, @Nullable String p3, @Nullable Continuation<? super Bes2BikeComponentMotor> p4
      ) {
         ReleaseSetServiceBes2.getInfos$1 var5 = new ReleaseSetServiceBes2.getInfos$1(this.$it, p4);
         var5.L$0 = p1;
         var5.L$1 = p2;
         var5.L$2 = p3;
         return var5.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2$getInfos$basicComponentFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;",
            "type",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "swVersion",
            "Lcom/vdurmont/semver4j/Semver;",
            "hwVersion",
            "connectedState",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;"
      }
   )
   static final class getInfos$basicComponentFlow$1
      extends SuspendLambda
      implements Function5<Bes2ComponentType, Semver, Semver, EConnectedState, Continuation<? super Bes2BikeComponent>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      final Bes2Component $it;

      getInfos$basicComponentFlow$1(Bes2Component $it, Continuation<? super ReleaseSetServiceBes2.getInfos$basicComponentFlow$1> $completion) {
         super(5, $completion);
         this.$it = $it;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2ComponentType type = (Bes2ComponentType)this.L$0;
               Semver swVersion = (Semver)this.L$1;
               Semver hwVersion = (Semver)this.L$2;
               EConnectedState connectedState = (EConnectedState)this.L$3;
               return type != null && swVersion != null && hwVersion != null
                  ? new Bes2BikeComponent(this.$it, type, swVersion, hwVersion, connectedState)
                  : (Bes2BikeComponent)null;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @Nullable Bes2ComponentType p1,
         @Nullable Semver p2,
         @Nullable Semver p3,
         @NotNull EConnectedState p4,
         @Nullable Continuation<? super Bes2BikeComponent> p5
      ) {
         ReleaseSetServiceBes2.getInfos$basicComponentFlow$1 var6 = new ReleaseSetServiceBes2.getInfos$basicComponentFlow$1(this.$it, p5);
         var6.L$0 = p1;
         var6.L$1 = p2;
         var6.L$2 = p3;
         var6.L$3 = p4;
         return var6.invokeSuspend(Unit.INSTANCE);
      }
   }
}
