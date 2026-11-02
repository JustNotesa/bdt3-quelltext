package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview;

import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease4;
import com.bosch.ebike.bes3.messagebus.SpeedManipulationStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController.ForceFlashMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ObcFirmware.Methods.CheckForUpdates;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ReleaseSetAddress;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcherArgumentless;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.InitDone;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentId;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewService;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToIntFunction;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u00104\u001a\u000205H\u0002J\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u0017072\u0006\u00108\u001a\u000209J\u0010\u0010:\u001a\u0002052\b\u0010;\u001a\u0004\u0018\u00010\u001dJ\b\u0010<\u001a\u000205H\u0016J\b\u0010=\u001a\u000205H\u0016R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0010R\u0011\u0010\u001f\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0010R\u0011\u0010!\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0010R\u0011\u0010#\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0010R\u0011\u0010%\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0010R\u0011\u0010'\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0010R\u0019\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00101R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u00102\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006>",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/DiagnosticOverviewModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModuleModel;",
         "service",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "bikeFlashService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;",
         "uiThreadDispatcher",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcherArgumentless;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcherArgumentless;)V",
         "bikeConnected",
         "Ljavafx/beans/property/BooleanProperty;",
         "getBikeConnected",
         "()Ljavafx/beans/property/BooleanProperty;",
         "bikeLocked",
         "getBikeLocked",
         "blePairingFeatureEnabled",
         "getBlePairingFeatureEnabled",
         "configuredComponents",
         "Ljavafx/collections/ObservableList;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "getConfiguredComponents",
         "()Ljavafx/collections/ObservableList;",
         "driveUnitManipulated",
         "getDriveUnitManipulated",
         "forceFlashController",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ForceFlashController;",
         "isIbdAndLoggedIn",
         "mayResetManipulationProperty",
         "getMayResetManipulationProperty",
         "mayResetOwnerShipProperty",
         "getMayResetOwnerShipProperty",
         "mayResetStatisticsProperty",
         "getMayResetStatisticsProperty",
         "mayUpdateBikeSoftwareProperty",
         "getMayUpdateBikeSoftwareProperty",
         "mayUseBleConnectionManagementProperty",
         "getMayUseBleConnectionManagementProperty",
         "odometer",
         "Ljavafx/beans/property/ObjectProperty;",
         "",
         "getOdometer",
         "()Ljavafx/beans/property/ObjectProperty;",
         "orderOfComponentTypes",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "[Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "releaseSetServiceInitialize",
         "getReleaseSetServiceInitialize",
         "checkForUpdates",
         "",
         "getOverviewFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "componentId",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentId;",
         "setForceFlashController",
         "controller",
         "startSubscriptions",
         "stopSubscriptions",
         "bdp-ui"
   }
)
public final class DiagnosticOverviewModel extends BdModuleModel {
   @NotNull
   private final DiagnosticOverviewService service;
   @NotNull
   private final PermissionsService permissionsService;
   @NotNull
   private final SystemStateService systemStateService;
   @NotNull
   private final BikeFlashService bikeFlashService;
   @NotNull
   private final UiThreadDispatcherArgumentless uiThreadDispatcher;
   @NotNull
   private final ObservableList<DiagnosticOverviewComponent> configuredComponents;
   @NotNull
   private final BooleanProperty bikeConnected;
   @NotNull
   private final ObjectProperty<Long> odometer;
   @NotNull
   private final BooleanProperty bikeLocked;
   @NotNull
   private final BooleanProperty blePairingFeatureEnabled;
   @NotNull
   private final BooleanProperty driveUnitManipulated;
   @NotNull
   private final BooleanProperty mayResetStatisticsProperty;
   @NotNull
   private final BooleanProperty mayResetOwnerShipProperty;
   @NotNull
   private final BooleanProperty mayResetManipulationProperty;
   @NotNull
   private final BooleanProperty mayUpdateBikeSoftwareProperty;
   @NotNull
   private final BooleanProperty mayUseBleConnectionManagementProperty;
   @NotNull
   private final BooleanProperty isIbdAndLoggedIn;
   @NotNull
   private final BooleanProperty releaseSetServiceInitialize;
   @NotNull
   private final TYPE_VARIANT[] orderOfComponentTypes;
   @Nullable
   private ForceFlashController forceFlashController;

   @Inject
   public DiagnosticOverviewModel(
      @NotNull DiagnosticOverviewService service,
      @NotNull PermissionsService permissionsService,
      @NotNull SystemStateService systemStateService,
      @NotNull BikeFlashService bikeFlashService,
      @NotNull UiThreadDispatcherArgumentless uiThreadDispatcher
   ) {
      super();
      Intrinsics.checkNotNullParameter(service, "service");
      Intrinsics.checkNotNullParameter(permissionsService, "permissionsService");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      Intrinsics.checkNotNullParameter(bikeFlashService, "bikeFlashService");
      Intrinsics.checkNotNullParameter(uiThreadDispatcher, "uiThreadDispatcher");
      this.service = service;
      this.permissionsService = permissionsService;
      this.systemStateService = systemStateService;
      this.bikeFlashService = bikeFlashService;
      this.uiThreadDispatcher = uiThreadDispatcher;
      ObservableList observableArrayList = FXCollections.observableArrayList();
      Intrinsics.checkNotNullExpressionValue(observableArrayList, "observableArrayList()");
      this.configuredComponents = observableArrayList;
      this.bikeConnected = new SimpleBooleanProperty();
      this.odometer = new SimpleObjectProperty<>();
      this.bikeLocked = new SimpleBooleanProperty(false);
      this.blePairingFeatureEnabled = new SimpleBooleanProperty();
      this.driveUnitManipulated = new SimpleBooleanProperty();
      this.mayResetStatisticsProperty = new SimpleBooleanProperty(false);
      this.mayResetOwnerShipProperty = new SimpleBooleanProperty(false);
      this.mayResetManipulationProperty = new SimpleBooleanProperty(false);
      this.mayUpdateBikeSoftwareProperty = new SimpleBooleanProperty(false);
      this.mayUseBleConnectionManagementProperty = new SimpleBooleanProperty(false);
      this.isIbdAndLoggedIn = new SimpleBooleanProperty(false);
      this.releaseSetServiceInitialize = new SimpleBooleanProperty(false);
      this.orderOfComponentTypes = TYPE_VARIANT.values();
   }

   @NotNull
   public final ObservableList<DiagnosticOverviewComponent> getConfiguredComponents() {
      return this.configuredComponents;
   }

   @NotNull
   public final BooleanProperty getBikeConnected() {
      return this.bikeConnected;
   }

   @NotNull
   public final ObjectProperty<Long> getOdometer() {
      return this.odometer;
   }

   @NotNull
   public final BooleanProperty getBikeLocked() {
      return this.bikeLocked;
   }

   @NotNull
   public final BooleanProperty getBlePairingFeatureEnabled() {
      return this.blePairingFeatureEnabled;
   }

   @NotNull
   public final BooleanProperty getDriveUnitManipulated() {
      return this.driveUnitManipulated;
   }

   @NotNull
   public final BooleanProperty getMayResetStatisticsProperty() {
      return this.mayResetStatisticsProperty;
   }

   @NotNull
   public final BooleanProperty getMayResetOwnerShipProperty() {
      return this.mayResetOwnerShipProperty;
   }

   @NotNull
   public final BooleanProperty getMayResetManipulationProperty() {
      return this.mayResetManipulationProperty;
   }

   @NotNull
   public final BooleanProperty getMayUpdateBikeSoftwareProperty() {
      return this.mayUpdateBikeSoftwareProperty;
   }

   @NotNull
   public final BooleanProperty getMayUseBleConnectionManagementProperty() {
      return this.mayUseBleConnectionManagementProperty;
   }

   @NotNull
   public final BooleanProperty isIbdAndLoggedIn() {
      return this.isIbdAndLoggedIn;
   }

   @NotNull
   public final BooleanProperty getReleaseSetServiceInitialize() {
      return this.releaseSetServiceInitialize;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.bikeConnected.setValue(true);
      this.odometer.setValue(null);
      this.configuredComponents.clear();
      this.getBus().write(Bike.INSTANCE.getDataPoints().getMainUseCase(), MainUseCase.DIAGNOSIS);
      this.uiThreadDispatcher.setCallback(() -> startSubscriptions$lambda$0(this));
      Flow $this$map$iv = FlowKt.distinctUntilChanged(
         FlowKt.conflate(this.service.getConfiguredComponents()), DiagnosticOverviewModel.startSubscriptions$2.INSTANCE
      );
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.debounce(
               FlowKt.flowOn(new DiagnosticOverviewModel$startSubscriptions$$inlined$map$1($this$unsafeTransform$iv$iv, this), this.getDefault()), 50L
            ),
            new DiagnosticOverviewModel.startSubscriptions$4(this, null)
         ),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.flowOn(this.service.getBikeConnected(), this.getDefault()), new DiagnosticOverviewModel.startSubscriptions$5(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.flowOn(this.service.getOdometer(), this.getDefault()), new DiagnosticOverviewModel.startSubscriptions$6(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_RESET_STATISTICS), new DiagnosticOverviewModel.startSubscriptions$7(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_RESET_OWNERSHIP), new DiagnosticOverviewModel.startSubscriptions$8(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            this.permissionsService.hasPermission(Permission.SERVICE_RESET_MANIPULATION), new DiagnosticOverviewModel.startSubscriptions$9(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            this.permissionsService.hasPermission(Permission.SERVICE_BIKE_SOFTWARE_UPDATE), new DiagnosticOverviewModel.startSubscriptions$10(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            this.permissionsService.hasPermission(Permission.SERVICE_BLE_CONNECTION_MANAGEMENT), new DiagnosticOverviewModel.startSubscriptions$11(this, null)
         ),
         this.getScope()
      );
      Bus bus = this.getBus();
      Intrinsics.checkNotNullExpressionValue(bus, "bus");
      FlowKt.launchIn(
         FlowKt.onEach(BusFlowKt.busFlow(bus, new InitDone(ReleaseSetAddress.INSTANCE)), new DiagnosticOverviewModel.startSubscriptions$12(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowOn(
               FlowKt.flowCombine(
                  this.systemStateService.getCurrentContext(), this.systemStateService.isLoggedIn(), new DiagnosticOverviewModel.startSubscriptions$13(null)
               ),
               this.getDefault()
            ),
            new DiagnosticOverviewModel.startSubscriptions$14(this.isIbdAndLoggedIn)
         ),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
      bus = this.getBus();
      Intrinsics.checkNotNullExpressionValue(bus, "bus");
      Flow featurePropertiesFlow = BusFlowKt.busFlow(bus, DriveUnit.INSTANCE.getDataPoints().getFeaturePropertiesRelease1());
      Bus componentLockedBus = this.getBus();
      Intrinsics.checkNotNullExpressionValue(componentLockedBus, "bus");
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowOn(
               FlowKt.combine(
                  featurePropertiesFlow,
                  BusFlowKt.busFlow(componentLockedBus, DriveUnit.INSTANCE.getDataPoints().getComponentLocked()),
                  new DiagnosticOverviewModel.startSubscriptions$15(null)
               ),
               this.getDefault()
            ),
            new DiagnosticOverviewModel.startSubscriptions$16(this, null)
         ),
         this.getScope()
      );
      bus = this.getBus();
      Intrinsics.checkNotNullExpressionValue(bus, "bus");
      FlowKt.launchIn(
         FlowKt.onEach(
            BusFlowKt.busFlow(bus, RemoteControl.INSTANCE.getDataPoints().getRemoteControlFeaturePropertiesRelease4()),
            new DiagnosticOverviewModel.startSubscriptions$17(this, null)
         ),
         this.getScope()
      );
      bus = this.getBus();
      Intrinsics.checkNotNullExpressionValue(bus, "bus");
      FlowKt.launchIn(
         FlowKt.onEach(
            BusFlowKt.busFlow(bus, DriveUnit.INSTANCE.getDataPoints().getSpeedManipulationStatus()),
            new DiagnosticOverviewModel.startSubscriptions$18(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.bikeFlashService.getCurrentProgress(), new DiagnosticOverviewModel.startSubscriptions$19(this, null)), this.getScope());
   }

   private final void checkForUpdates() {
      this.getBus()
         .rpcSync(Bike.INSTANCE.getMethods().getGetBikeComponents())
         .handle(EitherUtils.log(AbstractService.Companion.getLOGGER()), components -> checkForUpdates$lambda$3(this, components));
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      this.driveUnitManipulated.set(false);
   }

   @NotNull
   public final Flow<DiagnosticOverviewComponent> getOverviewFlow(@NotNull DiagnosticOverviewComponentId componentId) {
      Intrinsics.checkNotNullParameter(componentId, "componentId");
      return this.service.getOverviewFlow(componentId);
   }

   public final void setForceFlashController(@Nullable ForceFlashController controller) {
      this.forceFlashController = controller;
   }

   private static final void startSubscriptions$lambda$0(DiagnosticOverviewModel this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.checkForUpdates();
   }

   private static final Object startSubscriptions$set(BooleanProperty $this$startSubscriptions_u24set, boolean p0, Continuation $completion) {
      $this$startSubscriptions_u24set.set(p0);
      return Unit.INSTANCE;
   }

   private static final void checkForUpdates$lambda$3$lambda$2(Either r) {
      Intrinsics.checkNotNullParameter(r, "r");
      r.handleLeft(EitherUtils.log(AbstractService.Companion.getLOGGER(), "Error in async update check"));
   }

   private static final void checkForUpdates$lambda$3(DiagnosticOverviewModel this$0, List components) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(components, "components");
      this$0.getBus()
         .rpcAsync(CheckForUpdates.INSTANCE, new Pair<>(new HashSet<>(components), null), DiagnosticOverviewModel::checkForUpdates$lambda$3$lambda$2);
   }

   public static final UiThreadDispatcherArgumentless access$getUiThreadDispatcher$p(DiagnosticOverviewModel $this) {
      return $this.uiThreadDispatcher;
   }

   public static final CoroutineDispatcher access$getJavaFx(DiagnosticOverviewModel $this) {
      return $this.getJavaFx();
   }

   public static final Object access$startSubscriptions$set(BooleanProperty $receiver, boolean p0, Continuation $completion) {
      return startSubscriptions$set($receiver, p0, $completion);
   }

   public static final ForceFlashController access$getForceFlashController$p(DiagnosticOverviewModel $this) {
      return $this.forceFlashController;
   }

   public static final TYPE_VARIANT[] access$getOrderOfComponentTypes$p(DiagnosticOverviewModel $this) {
      return $this.orderOfComponentTypes;
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 130,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$10"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$10 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$10(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
               Function2 block = new DiagnosticOverviewModel.startSubscriptions$10.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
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
         DiagnosticOverviewModel.startSubscriptions$10 continuation = new DiagnosticOverviewModel.startSubscriptions$10(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$10)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$10$1"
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
         final DiagnosticOverviewModel this$0;
         final boolean $it;

         $1(DiagnosticOverviewModel $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getMayUpdateBikeSoftwareProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$10.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$10.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 134,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$11"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$11 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$11(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
               Function2 block = new DiagnosticOverviewModel.startSubscriptions$11.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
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
         DiagnosticOverviewModel.startSubscriptions$11 continuation = new DiagnosticOverviewModel.startSubscriptions$11(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$11)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$11$1"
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
         final DiagnosticOverviewModel this$0;
         final boolean $it;

         $1(DiagnosticOverviewModel $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getMayUseBleConnectionManagementProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$11.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$11.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 139,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$12"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$12 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$12(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Boolean it = (Boolean)this.L$0;
               CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
               Function2 block = new DiagnosticOverviewModel.startSubscriptions$12.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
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
         DiagnosticOverviewModel.startSubscriptions$12 continuation = new DiagnosticOverviewModel.startSubscriptions$12(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$12)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$12$1"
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
         final DiagnosticOverviewModel this$0;
         final Boolean $it;

         $1(DiagnosticOverviewModel $receiver, Boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getReleaseSetServiceInitialize().set(this.$it != null ? this.$it : false);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$12.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$12.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$13"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "currentContext", "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;", "isLoggedIn"}
   )
   static final class startSubscriptions$13 extends SuspendLambda implements Function3<Context, Boolean, Continuation<? super Boolean>, Object> {
      int label;
      Object L$0;
      boolean Z$0;

      startSubscriptions$13(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Context currentContext = (Context)this.L$0;
               boolean isLoggedIn = this.Z$0;
               return Boxing.boxBoolean(currentContext == Context.IBD && isLoggedIn);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull Context p1, @Nullable Boolean p2, @Nullable Continuation<? super Boolean> p3) {
         DiagnosticOverviewModel.startSubscriptions$13 continuation = new DiagnosticOverviewModel.startSubscriptions$13(p3);
         continuation.L$0 = p1;
         continuation.Z$0 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0000\u001a\u00020\u00012\u0006\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$14 extends AdaptedFunctionReference implements Function2, SuspendFunction {
      startSubscriptions$14(Object receiver) {
         super(2, receiver, BooleanProperty.class, "set", "set(Z)V", 4);
      }

      @Nullable
      public final Object invoke(@Nullable Object p1, @Nullable Object p2) {
         return DiagnosticOverviewModel.access$startSubscriptions$set((BooleanProperty)this.receiver, ((Boolean)p1).booleanValue(), (Continuation)p2);
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$15"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u008a@",
      d2 = {"<anonymous>", "", "featureProperties", "Lcom/bosch/ebike/bes3/messagebus/DriveUnitFeaturePropertiesRelease1;", "locked"}
   )
   static final class startSubscriptions$15
      extends SuspendLambda
      implements Function3<DriveUnitFeaturePropertiesRelease1, Boolean, Continuation<? super Boolean>, Object> {
      int label;
      Object L$0;
      Object L$1;

      startSubscriptions$15(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               DriveUnitFeaturePropertiesRelease1 featureProperties = (DriveUnitFeaturePropertiesRelease1)this.L$0;
               Boolean locked = (Boolean)this.L$1;
               return Boxing.boxBoolean(
                  (featureProperties != null ? featureProperties.getComponentLockingSupport() : false) && (locked != null ? locked : false)
               );
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable DriveUnitFeaturePropertiesRelease1 p1, @Nullable Boolean p2, @Nullable Continuation<? super Boolean> p3) {
         DiagnosticOverviewModel.startSubscriptions$15 continuation = new DiagnosticOverviewModel.startSubscriptions$15(p3);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 149,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$16"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$16 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$16(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
               Function2 block = new DiagnosticOverviewModel.startSubscriptions$16.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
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
         DiagnosticOverviewModel.startSubscriptions$16 continuation = new DiagnosticOverviewModel.startSubscriptions$16(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$16)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$16$1"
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
         final DiagnosticOverviewModel this$0;
         final boolean $it;

         $1(DiagnosticOverviewModel $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getBikeLocked().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$16.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$16.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 153,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$17"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease4;"}
   )
   static final class startSubscriptions$17
      extends SuspendLambda
      implements Function2<RemoteControlFeaturePropertiesRelease4, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$17(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               RemoteControlFeaturePropertiesRelease4 it = (RemoteControlFeaturePropertiesRelease4)this.L$0;
               CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
               Function2 block = new DiagnosticOverviewModel.startSubscriptions$17.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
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
         DiagnosticOverviewModel.startSubscriptions$17 continuation = new DiagnosticOverviewModel.startSubscriptions$17(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable RemoteControlFeaturePropertiesRelease4 p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$17)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$17$1"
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
         final DiagnosticOverviewModel this$0;
         final RemoteControlFeaturePropertiesRelease4 $it;

         $1(DiagnosticOverviewModel $receiver, RemoteControlFeaturePropertiesRelease4 $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0
                     .getBlePairingFeatureEnabled()
                     .setValue(this.$it != null ? Boxing.boxBoolean(this.$it.getBleCentralRole()) : Boxing.boxBoolean(false));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$17.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$17.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 158,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$18"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/SpeedManipulationStatus;"}
   )
   static final class startSubscriptions$18 extends SuspendLambda implements Function2<SpeedManipulationStatus, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$18(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               SpeedManipulationStatus it = (SpeedManipulationStatus)this.L$0;
               CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
               Function2 block = new DiagnosticOverviewModel.startSubscriptions$18.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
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
         DiagnosticOverviewModel.startSubscriptions$18 continuation = new DiagnosticOverviewModel.startSubscriptions$18(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable SpeedManipulationStatus p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$18)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$18$1"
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
         final DiagnosticOverviewModel this$0;
         final SpeedManipulationStatus $it;

         $1(DiagnosticOverviewModel $receiver, SpeedManipulationStatus $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getDriveUnitManipulated().setValue(this.$it != null ? Boxing.boxBoolean(this.$it.getStatus()) : Boxing.boxBoolean(false));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$18.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$18.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 163,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$19"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/Bes3BikeUpdate;"}
   )
   static final class startSubscriptions$19 extends SuspendLambda implements Function2<Bes3BikeUpdate, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$19(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes3BikeUpdate it = (Bes3BikeUpdate)this.L$0;
               if (it == null) {
                  CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
                  Function2 block = new DiagnosticOverviewModel.startSubscriptions$19.$1(this.this$0, null);
                  Continuation completion = this;
                  this.label = 1;
                  if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
                     return coroutineSuspended;
                  }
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
         DiagnosticOverviewModel.startSubscriptions$19 continuation = new DiagnosticOverviewModel.startSubscriptions$19(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes3BikeUpdate p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$19)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$19$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final DiagnosticOverviewModel this$0;

         $1(DiagnosticOverviewModel $receiver, Continuation $completion) {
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
                  ForceFlashController forceFlashController = DiagnosticOverviewModel.access$getForceFlashController$p(this.this$0);
                  Unit result;
                  if (forceFlashController != null) {
                     forceFlashController.setForceFlashMode(ForceFlashMode.NONE);
                     result = Unit.INSTANCE;
                  } else {
                     result = null;
                  }

                  return result;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$19.$1(this.this$0, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$19.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "",
            "oldList",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
            "newList",
            "invoke",
            "(Ljava/util/List;Ljava/util/List;)Ljava/lang/Boolean;"
      }
   )
   static final class startSubscriptions$2
      extends Lambda<Boolean>
      implements Function2<List<? extends DiagnosticOverviewComponent>, List<? extends DiagnosticOverviewComponent>, Boolean> {
      public static final DiagnosticOverviewModel.startSubscriptions$2 INSTANCE = new DiagnosticOverviewModel.startSubscriptions$2();

      startSubscriptions$2() {
         super(2);
      }

      @NotNull
      public final Boolean invoke(@NotNull List<? extends DiagnosticOverviewComponent> oldList, @NotNull List<? extends DiagnosticOverviewComponent> newList) {
         Intrinsics.checkNotNullParameter(oldList, "oldList");
         Intrinsics.checkNotNullParameter(newList, "newList");
         if (oldList.size() != newList.size()) {
            return false;
         }

         var $this$all$iv = CollectionsKt.zip(oldList, newList);
         boolean result;
         if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
            result = true;
         } else {
            Iterator iterator = $this$all$iv.iterator();

            while (true) {
               if (!iterator.hasNext()) {
                  result = true;
                  break;
               }

               Object element$iv = iterator.next();
               Pair pair = (Pair)element$iv;
               DiagnosticOverviewComponent comp1 = (DiagnosticOverviewComponent)pair.component1();
               DiagnosticOverviewComponent comp2 = (DiagnosticOverviewComponent)pair.component2();
               if (!comp1.equalsIgnoringProductName(comp2)) {
                  result = false;
                  break;
               }
            }
         }

         return result;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "",
            "comp",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
            "kotlin.jvm.PlatformType",
            "applyAsInt"
      }
   )
   static final class startSubscriptions$3$1<T> implements ToIntFunction {
      final DiagnosticOverviewModel this$0;

      startSubscriptions$3$1(DiagnosticOverviewModel $receiver) {
         this.this$0 = $receiver;
      }

      public final int applyAsInt(DiagnosticOverviewComponent comp) {
         return ArraysKt.indexOf(DiagnosticOverviewModel.access$getOrderOfComponentTypes$p(this.this$0), comp.getType());
      }

      public int applyAsInt(Object o) {
         return this.applyAsInt((DiagnosticOverviewComponent)o);
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;", "kotlin.jvm.PlatformType", ""}
   )
   static final class startSubscriptions$4 extends SuspendLambda implements Function2<List<DiagnosticOverviewComponent>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$4(DiagnosticOverviewModel $receiver, Continuation $completion) {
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
               List it = (List)this.L$0;
               this.this$0.getConfiguredComponents().setAll(it);
               DiagnosticOverviewModel.access$getUiThreadDispatcher$p(this.this$0).callOnThread();
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         DiagnosticOverviewModel.startSubscriptions$4 continuation = new DiagnosticOverviewModel.startSubscriptions$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(List<DiagnosticOverviewComponent> p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 112,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$5 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$5(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
               Function2 block = new DiagnosticOverviewModel.startSubscriptions$5.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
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
         DiagnosticOverviewModel.startSubscriptions$5 continuation = new DiagnosticOverviewModel.startSubscriptions$5(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$5$1"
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
         final DiagnosticOverviewModel this$0;
         final boolean $it;

         $1(DiagnosticOverviewModel $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getBikeConnected().set(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$5.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$5.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 114,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$6"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$6 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$6(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Long it = (Long)this.L$0;
               CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
               Function2 block = new DiagnosticOverviewModel.startSubscriptions$6.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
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
         DiagnosticOverviewModel.startSubscriptions$6 continuation = new DiagnosticOverviewModel.startSubscriptions$6(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Long p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$6)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$6$1"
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
         final DiagnosticOverviewModel this$0;
         final Long $it;

         $1(DiagnosticOverviewModel $receiver, Long $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getOdometer().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$6.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$6.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 118,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$7"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$7 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$7(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
               Function2 block = new DiagnosticOverviewModel.startSubscriptions$7.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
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
         DiagnosticOverviewModel.startSubscriptions$7 continuation = new DiagnosticOverviewModel.startSubscriptions$7(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$7)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$7$1"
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
         final DiagnosticOverviewModel this$0;
         final boolean $it;

         $1(DiagnosticOverviewModel $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getMayResetStatisticsProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$7.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$7.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 122,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$8"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$8 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$8(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
               Function2 block = new DiagnosticOverviewModel.startSubscriptions$8.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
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
         DiagnosticOverviewModel.startSubscriptions$8 continuation = new DiagnosticOverviewModel.startSubscriptions$8(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$8)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$8$1"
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
         final DiagnosticOverviewModel this$0;
         final boolean $it;

         $1(DiagnosticOverviewModel $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getMayResetOwnerShipProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$8.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$8.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "DiagnosticOverviewModel.kt",
      l = 126,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$9"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$9 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final DiagnosticOverviewModel this$0;

      startSubscriptions$9(DiagnosticOverviewModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = DiagnosticOverviewModel.access$getJavaFx(this.this$0);
               Function2 block = new DiagnosticOverviewModel.startSubscriptions$9.$1(this.this$0, it, null);
               Continuation completion = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, completion) == coroutineSuspended) {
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
         DiagnosticOverviewModel.startSubscriptions$9 continuation = new DiagnosticOverviewModel.startSubscriptions$9(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewModel.startSubscriptions$9)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "DiagnosticOverviewModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewModel$startSubscriptions$9$1"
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
         final DiagnosticOverviewModel this$0;
         final boolean $it;

         $1(DiagnosticOverviewModel $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getMayResetManipulationProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new DiagnosticOverviewModel.startSubscriptions$9.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((DiagnosticOverviewModel.startSubscriptions$9.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
