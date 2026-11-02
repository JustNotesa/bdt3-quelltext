package com.bosch.ebike.diagnostic.feature.diagnostic.overview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2;
import com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BasicComponentInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2CombiningBikeService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ProductNameService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.google.inject.name.Named;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002BK\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00162\u0006\u0010#\u001a\u00020$H\u0002J&\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00152\u0006\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020)2\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010*\u001a\u00020+H\u0014J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010'\u001a\u00020\u0003H\u0016J \u0010-\u001a\u00020&2\u0006\u0010'\u001a\u00020 2\u0006\u0010.\u001a\u00020)2\u0006\u0010#\u001a\u00020$H\u0002J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020&0\u00152\u0006\u00100\u001a\u00020 H\u0002J\u0016\u00101\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001502*\u00020 H\u0002J\u0016\u00103\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001502*\u00020 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00064",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSourceBes2;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2CombiningBikeService;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSource;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentIdBes2;",
         "bes2Bike",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;",
         "display",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "battery1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2",
         "abs",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "productNameService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ProductNameService;",
         "releaseSetService",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ProductNameService;Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;)V",
         "configuredComponents",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "getConfiguredComponents",
         "()Lkotlinx/coroutines/flow/Flow;",
         "odometer",
         "",
         "getOdometer",
         "checkIfUpdateIsAvailableForComponent",
         "",
         "component",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "componentRuntimeStates",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
         "service",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasicComponentInformationService;",
         "createComponent",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/Bes2DiagnosticOverviewComponent;",
         "base",
         "type",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "doInit",
         "",
         "getOverviewFlow",
         "readComponent",
         "fallbackType",
         "toDiagnosticComponent",
         "comp",
         "componentRuntimeStatesDependencies",
         "",
         "readComponentDependencies",
         "bdp-feature"
   }
)
public final class DiagnosticOverviewSourceBes2 extends Bes2CombiningBikeService implements DiagnosticOverviewSource<DiagnosticOverviewComponentIdBes2> {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.common.common.data.EConnectedState.values().length];
         mapping[com.bosch.ebike.diagnostic.common.common.data.EConnectedState.DISCONNECTED.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.common.common.data.EConnectedState.APPLICATION.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.common.common.data.EConnectedState.BOOTLOADER.ordinal()] = 3;
         $EnumSwitchMapping$0 = mapping;
      }
   }

   @NotNull
   private final Bes2BikeInformationService bes2Bike;
   @NotNull
   private final Bes2ProductNameService productNameService;
   @NotNull
   private final ReleaseSetServiceBes2 releaseSetService;

   @Inject
   public DiagnosticOverviewSourceBes2(
      @NotNull Bes2BikeInformationService bes2Bike,
      @NotNull Bes2DisplayInformationService display,
      @NotNull Bes2MotorInformationService motor,
      @Named("BBP1") @NotNull Bes2BatteryInformationService battery1,
      @Named("BBP2") @NotNull Bes2BatteryInformationService battery2,
      @NotNull Bes2AbsInformationService abs,
      @NotNull Bes2ProductNameService productNameService,
      @NotNull ReleaseSetServiceBes2 releaseSetService
   ) {
      super(CollectionsKt.listOf(new Bes2CombiningBikeService[]{bes2Bike, releaseSetService}), display, motor, battery1, battery2, abs);
      Intrinsics.checkNotNullParameter(bes2Bike, "bes2Bike");
      Intrinsics.checkNotNullParameter(display, "display");
      Intrinsics.checkNotNullParameter(motor, "motor");
      Intrinsics.checkNotNullParameter(battery1, "battery1");
      Intrinsics.checkNotNullParameter(battery2, "battery2");
      Intrinsics.checkNotNullParameter(abs, "abs");
      Intrinsics.checkNotNullParameter(productNameService, "productNameService");
      Intrinsics.checkNotNullParameter(releaseSetService, "releaseSetService");
      this.bes2Bike = bes2Bike;
      this.productNameService = productNameService;
      this.releaseSetService = releaseSetService;
   }

   @NotNull
   @Override
   public Flow<List<DiagnosticOverviewComponent>> getConfiguredComponents() {
      Flow $this$flatMapLatest$iv = this.bes2Bike.getConfiguredComponents();
      return FlowKt.transformLatest($this$flatMapLatest$iv, new DiagnosticOverviewSourceBes2$special$$inlined$flatMapLatest$1(null, this));
   }

   private final Flow<Bes2DiagnosticOverviewComponent> toDiagnosticComponent(Bes2Component comp) {
      return this.createComponent(comp, this.getFallbackTypeVariant(comp), this.getInformationService(comp));
   }

   private final Flow<Bes2DiagnosticOverviewComponent> createComponent(Bes2Component base, TYPE_VARIANT type, Bes2BasicComponentInformationService service) {
      Iterable flows$iv = this.readComponentDependencies(base);
      Collection $this$toTypedArray$iv$iv = CollectionsKt.toList(flows$iv);
      Collection thisCollection$iv$iv = $this$toTypedArray$iv$iv;
      Object[] flowArrayRaw = thisCollection$iv$iv.toArray(new Flow[0]);
      if (flowArrayRaw == null) {
         throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      }

      Flow[] flowArray$iv = (Flow[])flowArrayRaw;
      return new DiagnosticOverviewSourceBes2$createComponent$$inlined$combine$1(flowArray$iv, this, base, type, service);
   }

   private final Set<Flow<?>> readComponentDependencies(Bes2Component $this$readComponentDependencies) {
      Bes2ComponentInformationService service = this.getInformationService($this$readComponentDependencies);
      Flow<?>[] dependencies = new Flow<?>[]{
         service.getTypeVariant(),
         service.getConnectedState(),
         this.productNameService.productNames($this$readComponentDependencies),
         service.getSerialNumber(),
         service.getIssues()
      };
      return SetsKt.<Flow<?>>plus(SetsKt.<Flow<?>>setOf(dependencies), this.componentRuntimeStatesDependencies($this$readComponentDependencies));
   }

   private final Bes2DiagnosticOverviewComponent readComponent(Bes2Component base, TYPE_VARIANT fallbackType, Bes2BasicComponentInformationService service) {
      Bes2DiagnosticOverviewComponent diagnosticComponent;
      String idStr = base.toString();
      TYPE_VARIANT type = service.getTypeVariant().getValue();
      if (type == null) {
         type = fallbackType;
      }

      boolean connected = EConnectedState.Companion.isConnected(service.getConnectedState().getValue());
      ProductName productName = this.productNameService.getProductNameNow(base);
      List runtimeStates = this.componentRuntimeStates(service);
      List issues = service.getIssues().getValue();
      if (issues == null) {
         issues = CollectionsKt.emptyList();
      }

      boolean updateAvailable = this.checkIfUpdateIsAvailableForComponent(base);
      String serialNumber = service.getSerialNumber().getValue();
      if (serialNumber == null) {
         serialNumber = "";
      }

      diagnosticComponent = new Bes2DiagnosticOverviewComponent(base, idStr, type, connected, null, productName, runtimeStates, issues, updateAvailable, serialNumber);
      return diagnosticComponent;
   }

   private final boolean checkIfUpdateIsAvailableForComponent(Bes2Component component) {
      Either releaseSets = (Either)this.releaseSetService.getAvailableReleaseSets().getValue();
      Object updateAvailable = releaseSets
         .mapRight(($a0) -> checkIfUpdateIsAvailableForComponent$lambda$6(component, (List)$a0))
         .observeLeft(($a0) -> checkIfUpdateIsAvailableForComponent$lambda$7((ComponentUpdateCheckStatus)$a0))
         .orElse(false);
      Intrinsics.checkNotNullExpressionValue(updateAvailable, "releaseSetService.availa\u2026, it)\n    }.orElse(false)");
      return (Boolean)updateAvailable;
   }

   private final Set<Flow<?>> componentRuntimeStatesDependencies(Bes2Component $this$componentRuntimeStatesDependencies) {
      Bes2ComponentInformationService service = this.getInformationService($this$componentRuntimeStatesDependencies);
      Bes2ComponentInformationService componentInfoService = service;
      Set componentSpecificDependenciesRaw;
      if (componentInfoService instanceof Bes2MotorInformationService) {
         StateFlow[] motorSpecificFlows = new StateFlow[]{((Bes2MotorInformationService)service).getApplicationId(), ((Bes2MotorInformationService)service).getLocked()};
         componentSpecificDependenciesRaw = SetsKt.setOf(motorSpecificFlows);
      } else {
         componentSpecificDependenciesRaw = componentInfoService instanceof Bes2BatteryInformationService ? SetsKt.setOf(((Bes2BatteryInformationService)service).getDeactivated()) : SetsKt.emptySet();
      }

      Set componentSpecificDependencies = componentSpecificDependenciesRaw;
      StateFlow[] commonFlows = new StateFlow[]{service.getConnectedState(), service.isSampleHardware(), service.isSampleSoftware()};
      return SetsKt.plus(SetsKt.setOf(commonFlows), componentSpecificDependencies);
   }

   private final List<ComponentRuntimeState> componentRuntimeStates(Bes2BasicComponentInformationService service) {
      List fromConnectionState;
      List fromSampleHw;
      List fromSampleSw;
      List fromNotConfiguredRaw;
      label57: {
         fromConnectionState = switch (DiagnosticOverviewSourceBes2.WhenMappings.$EnumSwitchMapping$0[service.getConnectedState().getValue().ordinal()]) {
            case 1 -> CollectionsKt.listOf(ComponentRuntimeState.MISSING);
            case 2 -> CollectionsKt.emptyList();
            case 3 -> CollectionsKt.listOf(ComponentRuntimeState.UNPROGRAMMED);
            default -> throw new NoWhenBranchMatchedException();
         };
         fromSampleHw = Intrinsics.areEqual(service.isSampleHardware().getValue(), true)
            ? CollectionsKt.listOf(ComponentRuntimeState.SAMPLE_HW)
            : CollectionsKt.emptyList();
         fromSampleSw = Intrinsics.areEqual(service.isSampleSoftware().getValue(), true)
            ? CollectionsKt.listOf(ComponentRuntimeState.SAMPLE_SW)
            : CollectionsKt.emptyList();
         if (service instanceof Bes2MotorInformationService) {
            CharSequence fromLocked = ((Bes2MotorInformationService)service).getApplicationId().getValue();
            if ((fromLocked == null || fromLocked.length() == 0) && service.getConnectedState().getValue() == EConnectedState.APPLICATION) {
               fromNotConfiguredRaw = CollectionsKt.listOf(ComponentRuntimeState.NOT_CONFIGURED);
               break label57;
            }
         }

         fromNotConfiguredRaw = CollectionsKt.emptyList();
      }

      List fromNotConfigured = fromNotConfiguredRaw;
      List fromLocked = service instanceof Bes2MotorInformationService
            && Intrinsics.areEqual(((Bes2MotorInformationService)service).getLocked().getValue(), true)
         ? CollectionsKt.listOf(ComponentRuntimeState.LOCKED)
         : CollectionsKt.emptyList();
      List fromDeactivated = service instanceof Bes2BatteryInformationService
            && Intrinsics.areEqual(((Bes2BatteryInformationService)service).getDeactivated().getValue(), true)
         ? CollectionsKt.listOf(ComponentRuntimeState.DEACTIVATED)
         : CollectionsKt.emptyList();
      return CollectionsKt.plus(
         CollectionsKt.plus(
            CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(fromConnectionState, fromSampleHw), fromSampleSw), fromNotConfigured), fromLocked
         ),
         fromDeactivated
      );
   }

   @NotNull
   public Flow<DiagnosticOverviewComponent> getOverviewFlow(@NotNull DiagnosticOverviewComponentIdBes2 base) {
      Intrinsics.checkNotNullParameter(base, "base");
      return (Flow<DiagnosticOverviewComponent>)(Object)this.toDiagnosticComponent(base.getBase());
   }

   @NotNull
   @Override
   public Flow<Long> getOdometer() {
      Flow $this$map$iv = this.getMotor().getOdometer();
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      return new DiagnosticOverviewSourceBes2$special$$inlined$map$1($this$unsafeTransform$iv$iv);
   }

   @Override
   protected void doInit() {
   }

   private static final Either checkIfUpdateIsAvailableForComponent$lambda$6$lambda$5$lambda$3(IbdUpdateReleaseSetInfoBes2 it) {
      return it.getComponentClassification(false);
   }

   private static final Boolean checkIfUpdateIsAvailableForComponent$lambda$6$lambda$5$lambda$4(Bes2Component $component, Map it) {
      Intrinsics.checkNotNullParameter($component, "$component");
      List componentUpdates = (List)it.get(new IbdUpdateComponentIdBes2($component));
      return componentUpdates != null ? !componentUpdates.isEmpty() : false;
   }

   private static final Boolean checkIfUpdateIsAvailableForComponent$lambda$6(Bes2Component $component, List ibdUpdateInfos) {
      Intrinsics.checkNotNullParameter($component, "$component");
      Intrinsics.checkNotNullExpressionValue(ibdUpdateInfos, "ibdUpdateInfos");
      var $this$any$iv = ibdUpdateInfos;
      boolean updateAvailable;
      if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
         updateAvailable = false;
      } else {
         Iterator iterator = $this$any$iv.iterator();

         while (true) {
            if (!iterator.hasNext()) {
               updateAvailable = false;
               break;
            }

            Object element$iv = iterator.next();
            IbdUpdateReleaseSetInfoBes2 ibdUpdateReleaseSetInfo = (IbdUpdateReleaseSetInfoBes2)element$iv;
            Object releaseSetHasUpdate = ibdUpdateReleaseSetInfo.getWithoutSamegradesExceptComponentInBootloaderMode()
               .andThen(DiagnosticOverviewSourceBes2::checkIfUpdateIsAvailableForComponent$lambda$6$lambda$5$lambda$3)
               .mapRight(($a0) -> checkIfUpdateIsAvailableForComponent$lambda$6$lambda$5$lambda$4($component, (Map)$a0))
               .observeLeft(EitherUtils.log(AbstractService.Companion.getLOGGER(), "Could not resolve release set info"))
               .orElse(false);
            Intrinsics.checkNotNullExpressionValue(releaseSetHasUpdate, "ibdUpdateReleaseSetInfo\n\u2026\n          .orElse(false)");
            if ((Boolean)releaseSetHasUpdate) {
               updateAvailable = true;
               break;
            }
         }
      }

      return updateAvailable;
   }

   private static final void checkIfUpdateIsAvailableForComponent$lambda$7(ComponentUpdateCheckStatus it) {
      AbstractService.Companion.getLOGGER().debug("Could not check for available bes2 component updates. ComponentUpdateCheckStatus: {}", it);
   }

   public static final Flow access$toDiagnosticComponent(DiagnosticOverviewSourceBes2 $this, Bes2Component comp) {
      return $this.toDiagnosticComponent(comp);
   }

   public static final Bes2DiagnosticOverviewComponent access$readComponent(
      DiagnosticOverviewSourceBes2 $this, Bes2Component base, TYPE_VARIANT fallbackType, Bes2BasicComponentInformationService service
   ) {
      return $this.readComponent(base, fallbackType, service);
   }
}
