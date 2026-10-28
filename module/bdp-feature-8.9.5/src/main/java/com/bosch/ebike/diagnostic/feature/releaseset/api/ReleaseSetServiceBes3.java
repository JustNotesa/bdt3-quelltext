package com.bosch.ebike.diagnostic.feature.releaseset.api;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.BduApplications;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.BikeInformation;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.IbdUpdateFacade.Methods.GetAvailableReleaseSets;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes3;
import com.bosch.ebike.diagnostic.feature.releaseset.ReleaseSetUtil;
import com.bosch.ebike.diagnostic.service.bes3.Bes3ProductNameService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.functions.Function6;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CoroutineScope;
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
   d1 = "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0002%&B\u0017\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\u0010\u0010\u001b\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cH\u0002J\u001c\u0010\u001e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!\u0018\u00010\u001f0\u0013H\u0002J\u0018\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u00132\u0006\u0010#\u001a\u00020 H\u0002J\b\u0010$\u001a\u00020\u001aH\u0016R&\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R,\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\n0\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes3;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "productNameService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ProductNameService;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ProductNameService;)V",
         "_availableReleaseSets",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;",
         "availableReleaseSets",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getAvailableReleaseSets",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "bduApplications",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;",
         "getBduApplications",
         "()Lkotlinx/coroutines/flow/Flow;",
         "triggerUpdateAgain",
         "",
         "doInit",
         "",
         "getBdpVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "kotlin.jvm.PlatformType",
         "getComponentInfos",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "getInfos",
         "c",
         "triggerUpdateCheck",
         "Companion",
         "InternalBikeInfos",
         "bdp-feature"
   }
)
public final class ReleaseSetServiceBes3 extends AbstractService implements ReleaseSetService {
   @NotNull
   public static final ReleaseSetServiceBes3.Companion Companion = new ReleaseSetServiceBes3.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final Bes3ProductNameService productNameService;
   @NotNull
   private final MutableStateFlow<Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes3>>> _availableReleaseSets;
   @NotNull
   private final MutableStateFlow<Boolean> triggerUpdateAgain;
   private static final Logger LOGGER = LoggerFactory.getLogger(ReleaseSetServiceBes3.class);
   @JvmField
   @NotNull
   public static final List<Component> UPDATABLE_COMPONENTS;
   private static final long newInfoDebounceDelay = 50L;

   @Inject
   private ReleaseSetServiceBes3(Bus bus, Bes3ProductNameService productNameService) {
      super(CollectionsKt.emptyList());
      this.bus = bus;
      this.productNameService = productNameService;
      com.bosch.ebike.diagnostic.common.service.AbstractService.Companion var10001 = AbstractService.Companion;
      Either var10002 = Either.left(ComponentUpdateCheckStatus.PENDING);
      Intrinsics.checkNotNullExpressionValue(var10002, "left(ComponentUpdateCheckStatus.PENDING)");
      this._availableReleaseSets = var10001.state(var10002);
      this.triggerUpdateAgain = AbstractService.Companion.state(false);
   }

   @NotNull
   @Override
   public StateFlow getAvailableReleaseSets() {
      return FlowKt.asStateFlow(this._availableReleaseSets);
   }

   private final Flow<Map<Component, IdentificationData>> getComponentInfos() {
      Flow $this$flatMapLatest$iv = this.triggerUpdateAgain;
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new ReleaseSetServiceBes3$getComponentInfos$$inlined$flatMapLatest$1(null, this));
   }

   @Override
   protected void doInit() {
      DriveUnitDataPoints bduDps = DriveUnit.INSTANCE.getDataPoints();
      Flow componentInfos = this.getComponentInfos();
      Bus var10000 = this.bus;
      DataPoint[] brcDps = new DataPoint[]{
         Bike.INSTANCE.getDataPoints().getMainUseCase(), IsLoggedIn.INSTANCE, Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut()
      };
      Flow isUpdateCheckPossible = BusFlowKt.busFlow(
         var10000, (List)CollectionsKt.listOf(brcDps), new ReleaseSetServiceBes3.doInit$isUpdateCheckPossible$1(this, null)
      );
      RemoteControlDataPoints brcDpsx = RemoteControl.INSTANCE.getDataPoints();
      Flow bikeIdFlow = FlowKt.combine(
         BusFlowKt.busFlow(this.bus, brcDpsx.getBikeId()), BusFlowKt.busFlow(this.bus, bduDps.getBikeId()), new ReleaseSetServiceBes3.doInit$bikeIdFlow$1(null)
      );
      Flow oemBikeIdFlow = BusFlowKt.busFlow(this.bus, bduDps.getOemBikeId());
      Flow brandIdentifierFlow = BusFlowKt.busFlow(this.bus, bduDps.getOemBrandIdentifier());
      Flow bikeCategoryFlow = BusFlowKt.busFlow(this.bus, bduDps.getBikeCategory());
      Flow idPairFlow = FlowKt.combine(bikeIdFlow, oemBikeIdFlow, new ReleaseSetServiceBes3.doInit$idPairFlow$1(null));
      Flow requestIfPossible = FlowKt.combine(
         componentInfos, this.getBduApplications(), brandIdentifierFlow, idPairFlow, bikeCategoryFlow, ReleaseSetServiceBes3.doInit$obcData$2.INSTANCE
      );
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = requestIfPossible;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      Flow obcData = new ReleaseSetServiceBes3$doInit$$inlined$map$1($this$unsafeTransform$iv$iv, this);
      requestIfPossible = FlowKt.combine(isUpdateCheckPossible, obcData, new ReleaseSetServiceBes3.doInit$requestIfPossible$1(null));
      FlowKt.launchIn(
         FlowKt.flowOn(
            FlowKt.onEach(
               FlowKt.distinctUntilChanged(
                  FlowKt.flowOn(
                     FlowKt.transformLatest(
                        FlowKt.flowOn(FlowKt.debounce(requestIfPossible, newInfoDebounceDelay), this.getDefault()),
                        new ReleaseSetServiceBes3.doInit$1(this, null)
                     ),
                     this.getIo()
                  )
               ),
               new ReleaseSetServiceBes3.doInit$2(this, null)
            ),
            this.getDefault()
         ),
         this.getScope()
      );
   }

   private final Flow<BduApplications> getBduApplications() {
      Flow $this$map$iv = BusFlowKt.busFlow(this.bus, DriveUnit.INSTANCE.getDataPoints().getComponentConnectedAndFullyReadOut());
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return new ReleaseSetServiceBes3$special$$inlined$map$1($this$unsafeTransform$iv$iv, this);
   }

   private final Flow<IdentificationData> getInfos(Component c) {
      Flow $this$map$iv = BusFlowKt.busFlow(this.bus, c.getDataPoints().getComponentConnectedAndFullyReadOut());
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return new ReleaseSetServiceBes3$getInfos$$inlined$map$1($this$unsafeTransform$iv$iv, this, c);
   }

   private final Semver getBdpVersion() {
      return this.bus.rpcSync(GetCurrentBdpVersion.INSTANCE).orElse(new Semver("0.0.0"));
   }

   @Override
   public void triggerUpdateCheck() {
      MutableStateFlow $this$update$iv = this.triggerUpdateAgain;
      int $i$f$update = 0;

      Object prevValue$iv;
      Object nextValue$iv;
      do {
         prevValue$iv = $this$update$iv.getValue();
         boolean it$bool = (Boolean)prevValue$iv;
         int $i$a$$update$ReleaseSetServiceBes3$triggerUpdateCheck$1 = 0;
         nextValue$iv = !it$bool;
      } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
   }

   private static final Object doInit$lambda$11(Map p0, BduApplications p1, String p2, Pair p3, BikeCategoryEnum p4, Continuation $completion) {
      return new ReleaseSetServiceBes3.InternalBikeInfos(p0, p1, p2, p3, p4);
   }

   public static final long access$getNewInfoDebounceDelay$cp() {
      return newInfoDebounceDelay;
   }

   public static final Bus access$getBus$p(ReleaseSetServiceBes3 $this) {
      return $this.bus;
   }

   public static final Object access$doInit$lambda$11(Map p0, BduApplications p1, String p2, Pair p3, BikeCategoryEnum p4, Continuation $completion) {
      return doInit$lambda$11(p0, p1, p2, p3, p4, $completion);
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   static Logger access$getLOGGER$cp$ReleaseSetServiceBes3() {
      return LOGGER;
   }

   public static final Bes3ProductNameService access$getProductNameService$p(ReleaseSetServiceBes3 $this) {
      return $this.productNameService;
   }

   public static final MutableStateFlow access$get_availableReleaseSets$p(ReleaseSetServiceBes3 $this) {
      return $this._availableReleaseSets;
   }

   public static final Flow access$getInfos(ReleaseSetServiceBes3 $this, Component c) {
      return $this.getInfos(c);
   }

   public static final Semver access$getBdpVersion(ReleaseSetServiceBes3 $this) {
      return $this.getBdpVersion();
   }

   static {
      Component[] var0 = new Component[]{
         RemoteControl.INSTANCE,
         DriveUnit.INSTANCE,
         Components.INSTANCE.Battery(0),
         Components.INSTANCE.Battery(1),
         HeadUnit.INSTANCE,
         AntiLockBrakeSystem.INSTANCE,
         ConnectModule.INSTANCE
      };
      UPDATABLE_COMPONENTS = CollectionsKt.listOf(var0);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J.\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\u0010\u0018\u00010\u000f0\u000e\"\u0004\b\u0000\u0010\u0010*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\u000f0\u000eH\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes3$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "UPDATABLE_COMPONENTS",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "newInfoDebounceDelay",
            "",
            "getNewInfoDebounceDelay",
            "()J",
            "ensureAllNotNull",
            "Lkotlinx/coroutines/flow/Flow;",
            "Lkotlin/sequences/Sequence;",
            "T",
            "bdp-feature"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public final long getNewInfoDebounceDelay() {
         return ReleaseSetServiceBes3.access$getNewInfoDebounceDelay$cp();
      }

      private final <T> Flow<Sequence<T>> ensureAllNotNull(Flow<? extends Sequence<? extends T>> $this$ensureAllNotNull) {
         Flow $this$map$iv = $this$ensureAllNotNull;
         int $i$f$map = 0;
         Flow $this$unsafeTransform$iv$iv = $this$map$iv;
         int $i$f$unsafeTransform = 0;
         int $i$f$unsafeFlow = 0;
         return (Flow)new ReleaseSetServiceBes3$Companion$ensureAllNotNull$$inlined$map$1($this$unsafeTransform$iv$iv);
      }

      public static final Flow access$ensureAllNotNull(ReleaseSetServiceBes3.Companion $this, Flow $receiver) {
         return $this.ensureAllNotNull($receiver);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0004\b\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\b\u0010\u0002\u001a\u0004\u0018\u0001H\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
         d2 = {"<anonymous>", "T", "elem", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}
      )
      static final class ensureAllNotNull$1$2<T> extends Lambda<T> implements Function1<T, T> {
         public static final ReleaseSetServiceBes3.Companion.ensureAllNotNull$1$2 INSTANCE = new ReleaseSetServiceBes3.Companion.ensureAllNotNull$1$2();

         ensureAllNotNull$1$2() {
            super(1);
         }

         @NotNull
         @Override
         public final T invoke(@Nullable T elem) {
            Intrinsics.checkNotNull(elem);
            return (T)elem;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BQ\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0016\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0002\u0010\u000fJ\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0019\u0010\u001d\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000bH\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J_\u0010\u001f\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020\tH\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R!\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006&",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes3$InternalBikeInfos;",
            "",
            "components",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "applications",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;",
            "brandId",
            "",
            "idPair",
            "Lkotlin/Pair;",
            "Ljava/util/UUID;",
            "bikeCategory",
            "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
            "(Ljava/util/Map;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;Ljava/lang/String;Lkotlin/Pair;Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;)V",
            "getApplications",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;",
            "getBikeCategory",
            "()Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
            "getBrandId",
            "()Ljava/lang/String;",
            "getComponents",
            "()Ljava/util/Map;",
            "getIdPair",
            "()Lkotlin/Pair;",
            "component1",
            "component2",
            "component3",
            "component4",
            "component5",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toString",
            "bdp-feature"
      }
   )
   static final class InternalBikeInfos {
      @Nullable
      private final Map<Component, IdentificationData> components;
      @Nullable
      private final BduApplications applications;
      @Nullable
      private final String brandId;
      @NotNull
      private final Pair<UUID, String> idPair;
      @Nullable
      private final BikeCategoryEnum bikeCategory;

      public InternalBikeInfos(
         @Nullable Map<Component, ? extends IdentificationData> components,
         @Nullable BduApplications applications,
         @Nullable String brandId,
         @NotNull Pair<UUID, String> idPair,
         @Nullable BikeCategoryEnum bikeCategory
      ) {
         super();
         Intrinsics.checkNotNullParameter(idPair, "idPair");
         this.components = (Map)components;
         this.applications = applications;
         this.brandId = brandId;
         this.idPair = idPair;
         this.bikeCategory = bikeCategory;
      }

      @Nullable
      public final Map<Component, IdentificationData> getComponents() {
         return this.components;
      }

      @Nullable
      public final BduApplications getApplications() {
         return this.applications;
      }

      @Nullable
      public final String getBrandId() {
         return this.brandId;
      }

      @NotNull
      public final Pair<UUID, String> getIdPair() {
         return this.idPair;
      }

      @Nullable
      public final BikeCategoryEnum getBikeCategory() {
         return this.bikeCategory;
      }

      @Nullable
      public final Map<Component, IdentificationData> component1() {
         return this.components;
      }

      @Nullable
      public final BduApplications component2() {
         return this.applications;
      }

      @Nullable
      public final String component3() {
         return this.brandId;
      }

      @NotNull
      public final Pair<UUID, String> component4() {
         return this.idPair;
      }

      @Nullable
      public final BikeCategoryEnum component5() {
         return this.bikeCategory;
      }

      @NotNull
      public final ReleaseSetServiceBes3.InternalBikeInfos copy(
         @Nullable Map<Component, ? extends IdentificationData> components,
         @Nullable BduApplications applications,
         @Nullable String brandId,
         @NotNull Pair<UUID, String> idPair,
         @Nullable BikeCategoryEnum bikeCategory
      ) {
         Intrinsics.checkNotNullParameter(idPair, "idPair");
         return new ReleaseSetServiceBes3.InternalBikeInfos(components, applications, brandId, idPair, bikeCategory);
      }

      public static ReleaseSetServiceBes3.InternalBikeInfos copy$default(
         ReleaseSetServiceBes3.InternalBikeInfos var0, Map var1, BduApplications var2, String var3, Pair var4, BikeCategoryEnum var5, int var6, Object var7
      ) {
         if ((var6 & 1) != 0) {
            var1 = var0.components;
         }

         if ((var6 & 2) != 0) {
            var2 = var0.applications;
         }

         if ((var6 & 4) != 0) {
            var3 = var0.brandId;
         }

         if ((var6 & 8) != 0) {
            var4 = var0.idPair;
         }

         if ((var6 & 16) != 0) {
            var5 = var0.bikeCategory;
         }

         return var0.copy(var1, var2, var3, var4, var5);
      }

      @NotNull
      @Override
      public String toString() {
         return "InternalBikeInfos(components="
            + this.components
            + ", applications="
            + this.applications
            + ", brandId="
            + this.brandId
            + ", idPair="
            + this.idPair
            + ", bikeCategory="
            + this.bikeCategory
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.components == null ? 0 : this.components.hashCode();
         result = result * 31 + (this.applications == null ? 0 : this.applications.hashCode());
         result = result * 31 + (this.brandId == null ? 0 : this.brandId.hashCode());
         result = result * 31 + this.idPair.hashCode();
         return result * 31 + (this.bikeCategory == null ? 0 : this.bikeCategory.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ReleaseSetServiceBes3.InternalBikeInfos var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.components, var2.components)) {
            return false;
         } else if (!Intrinsics.areEqual(this.applications, var2.applications)) {
            return false;
         } else if (!Intrinsics.areEqual(this.brandId, var2.brandId)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.idPair, var2.idPair) ? false : this.bikeCategory == var2.bikeCategory;
         }
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes3.kt",
      l = {166, 170, 173},
      i = {1, 1},
      s = {"L$0", "L$1"},
      n = {"$this$transformLatest", "request"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*`\u0012\\\u0012Z\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007 \u0005*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0006 \u0005*,\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007 \u0005*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0006\u0018\u00010\u00030\u00030\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lkotlinx/coroutines/flow/FlowCollector;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
            "kotlin.jvm.PlatformType",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;",
            "request",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;"
      }
   )
   static final class doInit$1
      extends SuspendLambda
      implements Function3<FlowCollector<? super Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes3>>>, BikeInformation, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      Object L$1;
      final ReleaseSetServiceBes3 this$0;

      doInit$1(ReleaseSetServiceBes3 $receiver, Continuation $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         FlowCollector $this$transformLatest;
         BikeInformation request;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$transformLatest = (FlowCollector)this.L$0;
               request = (BikeInformation)this.L$1;
               if (request == null) {
                  Either var7 = Either.left(ComponentUpdateCheckStatus.NO_BIKE_CONNECTED);
                  Continuation var9 = this;
                  this.L$0 = null;
                  this.label = 1;
                  if ($this$transformLatest.emit(var7, var9) == var5) {
                     return var5;
                  }

                  return Unit.INSTANCE;
               }

               Either var10001 = Either.left(ComponentUpdateCheckStatus.CHECKING_FOR_UPDATES);
               Continuation var10002 = this;
               this.L$0 = $this$transformLatest;
               this.L$1 = request;
               this.label = 2;
               if ($this$transformLatest.emit(var10001, var10002) == var5) {
                  return var5;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            case 2:
               request = (BikeInformation)this.L$1;
               $this$transformLatest = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            case 3:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         ReleaseSetServiceBes3.access$getLOGGER$cp$ReleaseSetServiceBes3().info("Getting new release sets for bike {}", request);
         Either result = ReleaseSetServiceBes3.access$getBus$p(this.this$0).rpcSync(GetAvailableReleaseSets.INSTANCE, request);
         BikeInformation request$final = request;
         Either var6 = result.observeLeft(EitherUtils.log(ReleaseSetServiceBes3.access$getLOGGER$cp$ReleaseSetServiceBes3(), "Error fetching release sets"))
            .mapLeft(($a0) -> invokeSuspend$lambda$0((ErrorResult)$a0))
            .mapRight(($a0) -> invokeSuspend$lambda$3(request$final, this.this$0, (Set)$a0));
         Continuation var8 = this;
         this.L$0 = null;
         this.L$1 = null;
         this.label = 3;
         return $this$transformLatest.emit(var6, var8) == var5 ? var5 : Unit.INSTANCE;
      }

      @Nullable
      public final Object invoke(
         @NotNull FlowCollector<? super Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes3>>> p1,
         @Nullable BikeInformation p2,
         @Nullable Continuation<? super Unit> p3
      ) {
         ReleaseSetServiceBes3.doInit$1 var4 = new ReleaseSetServiceBes3.doInit$1(this.this$0, p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }

      private static final ComponentUpdateCheckStatus invokeSuspend$lambda$0(ErrorResult it) {
         Intrinsics.checkNotNullExpressionValue(it, "it");
         return ReleaseSetUtil.mapErrorResult(it);
      }

      private static final List invokeSuspend$lambda$3(BikeInformation $request, ReleaseSetServiceBes3 this$0, Set rs) {
         Intrinsics.checkNotNullExpressionValue(rs, "rs");
         Iterable $this$map$iv = rs;
         int $i$f$map = 0;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            IbdUpdateReleaseSetBes3 it = (IbdUpdateReleaseSetBes3)item$iv$iv;
            Collection var33 = destination$iv$iv;
            int $i$a$$map$ReleaseSetServiceBes3$doInit$1$2$1 = 0;
            IbdUpdateReleaseSetInfoBes3.Companion var10000 = IbdUpdateReleaseSetInfoBes3.Companion;
            Map $this$mapValues$iv = $request.getIdentificationData();
            BikeInformation var13 = $request;
            IbdUpdateReleaseSetBes3 var14 = it;
            IbdUpdateReleaseSetInfoBes3.Companion var15 = var10000;
            int $i$f$mapValues = 0;
            Map $this$mapValuesTo$iv$iv = $this$mapValues$iv;
            Map destination$iv$ivx = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
            int $i$f$mapValuesTo = 0;
            Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
            int $i$f$associateByTo = 0;

            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
               Entry it$iv$iv = (Entry)element$iv$iv$iv;
               Map var25 = destination$iv$ivx;
               int $i$a$$associateByTo$MapsKt__MapsKt$mapValuesTo$1$iv$iv = 0;
               Object var10001 = it$iv$iv.getKey();
               Entry var27 = (Entry)element$iv$iv$iv;
               Object var28 = var10001;
               Map var29 = var25;
               int $i$a$$mapValues$ReleaseSetServiceBes3$doInit$1$2$1$1 = 0;
               Component component = (Component)var27.getKey();
               ProductName var32 = ReleaseSetServiceBes3.access$getProductNameService$p(this$0).getProductNameNow(component);
               var29.put(var28, var32);
            }

            Map var34 = destination$iv$ivx;
            var33.add(var15.fromReleaseInformation(var14, var13, var34));
         }

         return (List)destination$iv$iv;
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3$doInit$2"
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
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;"
      }
   )
   static final class doInit$2
      extends SuspendLambda
      implements Function2<Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes3>>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ReleaseSetServiceBes3 this$0;

      doInit$2(ReleaseSetServiceBes3 $receiver, Continuation $completion) {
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
               it.observeRight(($a0) -> invokeSuspend$lambda$0((List)$a0));
               MutableStateFlow var10000 = ReleaseSetServiceBes3.access$get_availableReleaseSets$p(this.this$0);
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
         ReleaseSetServiceBes3.doInit$2 var3 = new ReleaseSetServiceBes3.doInit$2(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes3>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ReleaseSetServiceBes3.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final void invokeSuspend$lambda$0(List it) {
         ReleaseSetServiceBes3.access$getLOGGER$cp$ReleaseSetServiceBes3().info("New release set info available: {}", it);
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3$doInit$bikeIdFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u008a@",
      d2 = {"<anonymous>", "Ljava/util/UUID;", "brcBikeId", "bduBikeId"}
   )
   static final class doInit$bikeIdFlow$1 extends SuspendLambda implements Function3<UUID, UUID, Continuation<? super UUID>, Object> {
      int label;
      Object L$0;
      Object L$1;

      doInit$bikeIdFlow$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               UUID brcBikeId = (UUID)this.L$0;
               UUID bduBikeId = (UUID)this.L$1;
               UUID var10000 = bduBikeId;
               if (bduBikeId == null) {
                  var10000 = brcBikeId;
               }

               return var10000;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable UUID p1, @Nullable UUID p2, @Nullable Continuation<? super UUID> p3) {
         ReleaseSetServiceBes3.doInit$bikeIdFlow$1 var4 = new ReleaseSetServiceBes3.doInit$bikeIdFlow$1(p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3$doInit$idPairFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "Lkotlin/Pair;", "Ljava/util/UUID;", "", "bikeId", "oemBikeId"}
   )
   static final class doInit$idPairFlow$1
      extends SuspendLambda
      implements Function3<UUID, String, Continuation<? super Pair<UUID, String>>, Object> {
      int label;
      Object L$0;
      Object L$1;

      doInit$idPairFlow$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               UUID bikeId = (UUID)this.L$0;
               String oemBikeId = (String)this.L$1;
               return new Pair<>(bikeId, oemBikeId);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable UUID p1, @Nullable String p2, @Nullable Continuation<? super Pair<UUID, String>> p3) {
         ReleaseSetServiceBes3.doInit$idPairFlow$1 var4 = new ReleaseSetServiceBes3.doInit$idPairFlow$1(p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3$doInit$isUpdateCheckPossible$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doInit$isUpdateCheckPossible$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
      int label;
      final ReleaseSetServiceBes3 this$0;

      doInit$isUpdateCheckPossible$1(ReleaseSetServiceBes3 $receiver, Continuation $completion) {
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
               return Boxing.boxBoolean(
                  ReleaseSetServiceBes3.access$getBus$p(this.this$0).read(Bike.INSTANCE.getDataPoints().getMainUseCase()) == MainUseCase.DIAGNOSIS
                     && Intrinsics.areEqual(ReleaseSetServiceBes3.access$getBus$p(this.this$0).read(IsLoggedIn.INSTANCE), Boxing.boxBoolean(true))
                     && Intrinsics.areEqual(
                        ReleaseSetServiceBes3.access$getBus$p(this.this$0).read(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut()),
                        Boxing.boxBoolean(true)
                     )
               );
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new ReleaseSetServiceBes3.doInit$isUpdateCheckPossible$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Boolean> p2) {
         return ((ReleaseSetServiceBes3.doInit$isUpdateCheckPossible$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3$doInit$requestIfPossible$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;", "isPossible", "", "data"}
   )
   static final class doInit$requestIfPossible$1
      extends SuspendLambda
      implements Function3<Boolean, BikeInformation, Continuation<? super BikeInformation>, Object> {
      int label;
      boolean Z$0;
      Object L$0;

      doInit$requestIfPossible$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean isPossible = this.Z$0;
               BikeInformation data = (BikeInformation)this.L$0;
               return isPossible ? data : (BikeInformation)null;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable BikeInformation p2, @Nullable Continuation<? super BikeInformation> p3) {
         ReleaseSetServiceBes3.doInit$requestIfPossible$1 var4 = new ReleaseSetServiceBes3.doInit$requestIfPossible$1(p3);
         var4.Z$0 = p1;
         var4.L$0 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }

      @Override
      public final Object invoke(Boolean p1, BikeInformation p2, Continuation<? super BikeInformation> p3) {
         return this.invoke(p1.booleanValue(), p2, p3);
      }
   }

   @DebugMetadata(
      f = "ReleaseSetServiceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3$getComponentInfos$1$connectedComponentsFiltered$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@",
      d2 = {"<anonymous>", "", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;", "components", "canAsk", ""}
   )
   static final class getComponentInfos$1$connectedComponentsFiltered$1
      extends SuspendLambda
      implements Function3<List<? extends Component>, Boolean, Continuation<? super List<? extends Component>>, Object> {
      int label;
      Object L$0;
      boolean Z$0;

      getComponentInfos$1$connectedComponentsFiltered$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               List components = (List)this.L$0;
               boolean canAsk = this.Z$0;
               return canAsk ? components : CollectionsKt.minus(components, Components.INSTANCE.Battery(1));
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull List<? extends Component> p1, boolean p2, @Nullable Continuation<? super List<? extends Component>> p3) {
         ReleaseSetServiceBes3.getComponentInfos$1$connectedComponentsFiltered$1 var4 = new ReleaseSetServiceBes3.getComponentInfos$1$connectedComponentsFiltered$1(
            p3
         );
         var4.L$0 = p1;
         var4.Z$0 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }

      @Override
      public final Object invoke(List<? extends Component> p1, Boolean p2, Continuation<? super List<? extends Component>> p3) {
         return this.invoke(p1, p2.booleanValue(), p3);
      }
   }

   // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Konstruktorreferenz ::InternalBikeInfos (suspend, adaptiert)
   // Function6 roh: sonst kollidiert kotlin.Function<Object> (aus Function6) mit dem rohen kotlin.Function aus FunctionBase
   static final class doInit$obcData$2 extends AdaptedFunctionReference implements Function6, SuspendFunction {
      public static final ReleaseSetServiceBes3.doInit$obcData$2 INSTANCE = new ReleaseSetServiceBes3.doInit$obcData$2();

      doInit$obcData$2() {
         super(
            6,
            ReleaseSetServiceBes3.InternalBikeInfos.class,
            "<init>",
            "<init>(Ljava/util/Map;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;Ljava/lang/String;Lkotlin/Pair;Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;)V",
            4
         );
      }

      @Nullable
      public final Object invoke(
         @NotNull Map<Component, ? extends IdentificationData> p0,
         @Nullable BduApplications p1,
         @Nullable String p2,
         @NotNull Pair<? extends UUID, ? extends String> p3,
         @Nullable BikeCategoryEnum p4,
         @NotNull Continuation<? super ReleaseSetServiceBes3.InternalBikeInfos> $completion
      ) {
         return ReleaseSetServiceBes3.access$doInit$lambda$11(p0, p1, p2, p3, p4, $completion);
      }

      @Override
      public Object invoke(Object p0, Object p1, Object p2, Object p3, Object p4, Object p5) {
         return this.invoke(
            (Map<Component, ? extends IdentificationData>)p0,
            (BduApplications)p1,
            (String)p2,
            (Pair<? extends UUID, ? extends String>)p3,
            (BikeCategoryEnum)p4,
            (Continuation<? super ReleaseSetServiceBes3.InternalBikeInfos>)p5
         );
      }
   }
}
