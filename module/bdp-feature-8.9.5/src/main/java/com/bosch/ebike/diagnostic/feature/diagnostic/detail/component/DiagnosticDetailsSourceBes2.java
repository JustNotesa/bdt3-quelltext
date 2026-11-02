package com.bosch.ebike.diagnostic.feature.diagnostic.detail.component;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.PartNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ProductCode;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SerialNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SoftwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetails;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailsGroup;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailsGroupType;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.Bes2DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BasicComponentInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsSpeedCounter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.ABS;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryOne;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryTwo;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Display;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Motor;
import com.google.inject.name.Named;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B;\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\b\u0010\u001b\u001a\u00020\u001cH\u0014J\u001a\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001e2\u0006\u0010 \u001a\u00020\u000eH\u0002J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001eH\u0002J\u001a\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001e2\u0006\u0010$\u001a\u00020\u000eH\u0002J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u001eH\u0002J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0\u001eH\u0002J\u001a\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001e2\u0006\u0010$\u001a\u00020\u000bH\u0002J\u001a\u0010(\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001e2\u0006\u0010 \u001a\u00020\u0007H\u0002J\u001a\u0010)\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001e2\u0006\u0010$\u001a\u00020\u0007H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0003H\u0002J\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020+0.2\u0006\u0010 \u001a\u00020\u0003H\u0016J\u001a\u0010/\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001e2\u0006\u0010$\u001a\u000200H\u0002J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\"0\u001eH\u0002J\u001a\u00102\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001e2\u0006\u0010 \u001a\u00020\tH\u0002J\u001a\u00103\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001e2\u0006\u0010 \u001a\u00020\tH\u0002J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00020\"0\u001eH\u0002R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u00a8\u00065",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSourceBes2;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSource;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/Bes2DiagnosticOverviewComponent;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "display",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "battery1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2",
         "abs",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;)V",
         "getAbs",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "getBattery1",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "getBattery2",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "getDisplay",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "getMotor",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "doInit",
         "",
         "getBasComponentInformation",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "base",
         "getBasInformationGroups",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailsGroup;",
         "getBasManufactureInformation",
         "service",
         "getBatteryOneInformationGroups",
         "getBatteryTwoInformationGroups",
         "getBbpComponentInformation",
         "getBuiComponentInformation",
         "getBuiManufactureInformation",
         "getDetails",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetails;",
         "comp",
         "getDetailsFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "getDetailsForBaseComponent",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasicComponentInformationService;",
         "getDisplayInformationGroups",
         "getGearBoxComponentInformation",
         "getMotorComponentInformation",
         "getMotorInformationGroups",
         "bdp-feature"
   }
)
public final class DiagnosticDetailsSourceBes2 extends AbstractService implements DiagnosticDetailsSource<Bes2DiagnosticOverviewComponent> {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] componentTypeMapping = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.values().length];
         componentTypeMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI270.ordinal()] = 1;
         componentTypeMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI275.ordinal()] = 2;
         componentTypeMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI350.ordinal()] = 3;
         componentTypeMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI210.ordinal()] = 4;
         componentTypeMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI215.ordinal()] = 5;
         $EnumSwitchMapping$0 = componentTypeMapping;
      }
   }

   @NotNull
   private final Bus bus;
   @NotNull
   private final Bes2DisplayInformationService display;
   @NotNull
   private final Bes2MotorInformationService motor;
   @NotNull
   private final Bes2BatteryInformationService battery1;
   @NotNull
   private final Bes2BatteryInformationService battery2;
   @NotNull
   private final Bes2AbsInformationService abs;

   @Inject
   public DiagnosticDetailsSourceBes2(
      @NotNull Bus bus,
      @NotNull Bes2DisplayInformationService display,
      @NotNull Bes2MotorInformationService motor,
      @Named("BBP1") @NotNull Bes2BatteryInformationService battery1,
      @Named("BBP2") @NotNull Bes2BatteryInformationService battery2,
      @NotNull Bes2AbsInformationService abs
   ) {
      super(CollectionsKt.listOf(new Bes2ComponentInformationService[]{display, motor, battery1, battery2, abs}));
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(display, "display");
      Intrinsics.checkNotNullParameter(motor, "motor");
      Intrinsics.checkNotNullParameter(battery1, "battery1");
      Intrinsics.checkNotNullParameter(battery2, "battery2");
      Intrinsics.checkNotNullParameter(abs, "abs");
      this.bus = bus;
      this.display = display;
      this.motor = motor;
      this.battery1 = battery1;
      this.battery2 = battery2;
      this.abs = abs;
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final Bes2DisplayInformationService getDisplay() {
      return this.display;
   }

   @NotNull
   public final Bes2MotorInformationService getMotor() {
      return this.motor;
   }

   @NotNull
   public final Bes2BatteryInformationService getBattery1() {
      return this.battery1;
   }

   @NotNull
   public final Bes2BatteryInformationService getBattery2() {
      return this.battery2;
   }

   @NotNull
   public final Bes2AbsInformationService getAbs() {
      return this.abs;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public Flow<DiagnosticDetails> getDetailsFlow(@NotNull Bes2DiagnosticOverviewComponent base) {
      Intrinsics.checkNotNullParameter(base, "base");
      Bes2Component $this$flatMapLatest$iv = base.getBase();
      Bes2ComponentInformationService componentServiceRaw;
      if (Intrinsics.areEqual($this$flatMapLatest$iv, Display.INSTANCE)) {
         componentServiceRaw = this.display;
      } else if (Intrinsics.areEqual($this$flatMapLatest$iv, BatteryOne.INSTANCE)) {
         componentServiceRaw = this.battery1;
      } else if (Intrinsics.areEqual($this$flatMapLatest$iv, BatteryTwo.INSTANCE)) {
         componentServiceRaw = this.battery2;
      } else if (Intrinsics.areEqual($this$flatMapLatest$iv, Motor.INSTANCE)) {
         componentServiceRaw = this.motor;
      } else {
         if (!Intrinsics.areEqual($this$flatMapLatest$iv, ABS.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         componentServiceRaw = this.abs;
      }

      Bes2ComponentInformationService service = componentServiceRaw;
      Flow combinedFlow = FlowKt.flowCombine(
         service.getConnectedState(), service.getComponentConnectedAndReadOut(), new DiagnosticDetailsSourceBes2.getDetailsFlow$1(null)
      );
      return FlowKt.transformLatest(combinedFlow, new DiagnosticDetailsSourceBes2$getDetailsFlow$$inlined$flatMapLatest$1(null, this, base));
   }

   private final DiagnosticDetails getDetails(Bes2DiagnosticOverviewComponent comp) {
      Bes2Component component = comp.getBase();
      DiagnosticDetails detailsRaw;
      if (Intrinsics.areEqual(component, Display.INSTANCE)) {
         detailsRaw = new DiagnosticDetails(comp, this.getDisplayInformationGroups());
      } else if (Intrinsics.areEqual(component, BatteryOne.INSTANCE)) {
         detailsRaw = new DiagnosticDetails(comp, this.getBatteryOneInformationGroups());
      } else if (Intrinsics.areEqual(component, BatteryTwo.INSTANCE)) {
         detailsRaw = new DiagnosticDetails(comp, this.getBatteryTwoInformationGroups());
      } else if (Intrinsics.areEqual(component, Motor.INSTANCE)) {
         detailsRaw = new DiagnosticDetails(comp, this.getMotorInformationGroups());
      } else {
         if (!Intrinsics.areEqual(component, ABS.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         detailsRaw = new DiagnosticDetails(comp, this.getBasInformationGroups());
      }

      return detailsRaw;
   }

   private final List<DiagnosticDetailsGroup> getDisplayInformationGroups() {
      DiagnosticDetailsGroup[] groups = new DiagnosticDetailsGroup[]{
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.MANUFACTURE_INFORMATION, this.getBuiManufactureInformation(this.display)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.getBuiComponentInformation(this.display))
      };
      return CollectionsKt.listOf(groups);
   }

   private final List<DiagnosticDetailsGroup> getMotorInformationGroups() {
      DiagnosticDetailsGroup[] groupsArray = new DiagnosticDetailsGroup[]{
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.MANUFACTURE_INFORMATION, this.getDetailsForBaseComponent(this.motor)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.getMotorComponentInformation(this.motor))
      };
      List groups = CollectionsKt.mutableListOf(groupsArray);
      if (Intrinsics.areEqual(this.motor.getAutoGearEnabled().getValue(), true)) {
         groups.add(new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.ESHIFT_INFORMATION, this.getGearBoxComponentInformation(this.motor)));
      }

      return groups;
   }

   private final List<DiagnosticDetailsGroup> getBatteryOneInformationGroups() {
      DiagnosticDetailsGroup[] groups = new DiagnosticDetailsGroup[]{
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.MANUFACTURE_INFORMATION, this.getDetailsForBaseComponent(this.battery1)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.getBbpComponentInformation(this.battery1))
      };
      return CollectionsKt.listOf(groups);
   }

   private final List<DiagnosticDetailsGroup> getBatteryTwoInformationGroups() {
      DiagnosticDetailsGroup[] groups = new DiagnosticDetailsGroup[]{
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.MANUFACTURE_INFORMATION, this.getDetailsForBaseComponent(this.battery2)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.getBbpComponentInformation(this.battery2))
      };
      return CollectionsKt.listOf(groups);
   }

   private final List<DiagnosticDetailsGroup> getBasInformationGroups() {
      DiagnosticDetailsGroup[] groups = new DiagnosticDetailsGroup[]{
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.MANUFACTURE_INFORMATION, this.getBasManufactureInformation(this.abs)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.getBasComponentInformation(this.abs))
      };
      return CollectionsKt.listOf(groups);
   }

   private final List<DiagnosticDetail<?>> getDetailsForBaseComponent(Bes2BasicComponentInformationService service) {
      RoleType role = this.bus.read(CurrentRole.INSTANCE);
      if (role == null) {
         role = RoleType.UNKNOWN;
      }

      RoleType currentRole = role;
      boolean isOemOrSp = currentRole.isOem() || currentRole.isSp();
      List manufacturingDateIfNotIbd = isOemOrSp
         ? CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.ManufacturingDateUnformatted.INSTANCE, service.getManufacturingDate().getValue()))
         : CollectionsKt.emptyList();
      List componentTypeIfNotIbd = isOemOrSp
         ? CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.ComponentType.INSTANCE, service.getComponentType().getValue()))
         : CollectionsKt.emptyList();
      DiagnosticDetail[] hardwareDetails = new DiagnosticDetail[]{
         new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(PartNumber.INSTANCE), service.getPartNumber().getValue()),
         new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(ProductCode.INSTANCE), service.getProductCode().getValue()),
         new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(SerialNumber.INSTANCE), service.getSerialNumber().getValue())
      };
      Collection detailsWithDate = CollectionsKt.plus(CollectionsKt.listOf(hardwareDetails), manufacturingDateIfNotIbd);
      Bes2ComponentType componentType = service.getComponentType().getValue();
      List versionDetails;
      switch (componentType == null ? -1 : DiagnosticDetailsSourceBes2.WhenMappings.$EnumSwitchMapping$0[componentType.ordinal()]) {
         case 1:
         case 2:
            DiagnosticDetail[] backendVersionDetails = new DiagnosticDetail[]{
               new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(HardwareVersion.INSTANCE), service.getHardwareVersion().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.BackendSoftwareVersion.INSTANCE, service.getSoftwareVersion().getValue())
            };
            versionDetails = CollectionsKt.listOf(backendVersionDetails);
            break;
         default:
            DiagnosticDetail[] softwareVersionDetails = new DiagnosticDetail[]{
               new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(HardwareVersion.INSTANCE), service.getHardwareVersion().getValue()),
               new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(SoftwareVersion.INSTANCE), service.getSoftwareVersion().getValue())
            };
            versionDetails = CollectionsKt.listOf(softwareVersionDetails);
      }

      return CollectionsKt.plus(CollectionsKt.plus(detailsWithDate, versionDetails), componentTypeIfNotIbd);
   }

   private final List<DiagnosticDetail<?>> getBuiManufactureInformation(Bes2DisplayInformationService service) {
      Bes2ComponentType componentType = (Bes2ComponentType)service.getComponentType().getValue();
      List componentSpecificManufactureInformation = switch (componentType == null
         ? -1
         : DiagnosticDetailsSourceBes2.WhenMappings.$EnumSwitchMapping$0[componentType.ordinal()]) {
         case 1, 2 -> {
            DiagnosticDetail[] softwareVersionDetails = new DiagnosticDetail[]{
               new DiagnosticDetail<>(DiagnosticDetailId.FrontendSoftwareVersion.INSTANCE, service.getFrontendSoftwareVersion().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.MapSoftwareVersion.INSTANCE, service.getMapSoftwareVersion().getValue())
            };
            yield CollectionsKt.listOf(softwareVersionDetails);
         }
         case 3 -> CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.MapSoftwareVersion.INSTANCE, service.getMapSoftwareVersion().getValue()));
         default -> CollectionsKt.emptyList();
      };
      return CollectionsKt.plus(this.getDetailsForBaseComponent(service), componentSpecificManufactureInformation);
   }

   private final List<DiagnosticDetail<?>> getBasManufactureInformation(Bes2AbsInformationService service) {
      RoleType role = this.bus.read(CurrentRole.INSTANCE);
      if (role == null) {
         role = RoleType.UNKNOWN;
      }

      RoleType currentRole = role;
      boolean isOemOrSp = currentRole.isOem() || currentRole.isSp();
      List manufacturingDateIfNotIbd = isOemOrSp
         ? CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.AbsManufactureDate.INSTANCE, service.getManufacturingDate().getValue()))
         : CollectionsKt.emptyList();
      List componentTypeIfNotIbd = isOemOrSp
         ? CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.ComponentType.INSTANCE, service.getComponentType().getValue()))
         : CollectionsKt.emptyList();
      DiagnosticDetail[] details = new DiagnosticDetail[]{
         new DiagnosticDetail<>(DiagnosticDetailId.AbsPartNumberKit.INSTANCE, service.getPartNumberKit().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AbsPartNumberHydraulicUnit.INSTANCE, service.getPartNumberHydraulicUnit().getValue()),
         new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(ProductCode.INSTANCE), service.getProductCode().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AbsSerialNumber.INSTANCE, service.getSerialNumber().getValue())
      };
      Collection detailsWithDate = CollectionsKt.plus(CollectionsKt.listOf(details), manufacturingDateIfNotIbd);
      details = new DiagnosticDetail[]{
         new DiagnosticDetail<>(DiagnosticDetailId.AbsHardwareVersion.INSTANCE, service.getHardwareVersion().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AbsSoftwareVersion.INSTANCE, service.getSoftwareVersion().getValue())
      };
      return CollectionsKt.plus(CollectionsKt.plus(detailsWithDate, CollectionsKt.listOf(details)), componentTypeIfNotIbd);
   }

   private final List<DiagnosticDetail<?>> getBbpComponentInformation(Bes2BatteryInformationService service) {
      DiagnosticDetail presentCellVoltage = new DiagnosticDetail<>(
         DiagnosticDetailId.PresentCellVoltage.INSTANCE, service.getInternalBatteryVoltage().getValue()
      );
      DiagnosticDetail minimumCellVoltage = new DiagnosticDetail<>(DiagnosticDetailId.MinimumCellVoltage.INSTANCE, service.getMinimumCellVoltage().getValue());
      DiagnosticDetail deliveredAhOverLifetime = new DiagnosticDetail<>(
         DiagnosticDetailId.DeliveredAhOverLifetime.INSTANCE, service.getProvidedChargeTotal().getValue()
      );
      DiagnosticDetailId detailId = DiagnosticDetailId.DurationInThermalProtection.INSTANCE;
      UInt thermalProtectionDuration = service.getPackThermalProtectionDuration().getValue();
      DiagnosticDetail durationInThermalProtection = new DiagnosticDetail<>(
         detailId, thermalProtectionDuration != null ? KotlinBruecke.UInt_unbox$impl(thermalProtectionDuration) & 4294967295L : null
      );
      DiagnosticDetail maximumChargingCurrent = new DiagnosticDetail<>(
         DiagnosticDetailId.MaximumChargingCurrent.INSTANCE, service.getMaxChargeCurrentMarketingValue().getValue()
      );
      DiagnosticDetail currentPackTemperature = new DiagnosticDetail<>(
         DiagnosticDetailId.PresentCellTemperature.INSTANCE, service.getPackTemperatureCelsius().getValue()
      );
      DiagnosticDetail maximumPackTemperature = new DiagnosticDetail<>(
         DiagnosticDetailId.MaximumPackTemperature.INSTANCE, service.getMaxPackTemperatureCelsius().getValue()
      );
      DiagnosticDetail minimumPackTemperature = new DiagnosticDetail<>(
         DiagnosticDetailId.MinimumPackTemperature.INSTANCE, service.getMinPackTemperatureCelsius().getValue()
      );
      DiagnosticDetail numberOfChargeCycles = new DiagnosticDetail<>(
         DiagnosticDetailId.NumberOfChargeCycles.INSTANCE, service.getChargeCycleCountTotal().getValue()
      );
      detailId = DiagnosticDetailId.StateOfChargeBbp.INSTANCE;
      Byte stateOfChargeValue = service.getStateOfCharge().getValue();
      DiagnosticDetail stateOfCharge = new DiagnosticDetail<>(detailId, stateOfChargeValue != null ? (short)stateOfChargeValue.byteValue() : null);
      DiagnosticDetail batteryCode = new DiagnosticDetail<>(DiagnosticDetailId.BatteryCode.INSTANCE, service.getBatteryCode().getValue());
      DiagnosticDetail[] details = new DiagnosticDetail[]{
         presentCellVoltage,
         minimumCellVoltage,
         deliveredAhOverLifetime,
         durationInThermalProtection,
         maximumChargingCurrent,
         currentPackTemperature,
         maximumPackTemperature,
         minimumPackTemperature,
         numberOfChargeCycles,
         stateOfCharge,
         batteryCode
      };
      return CollectionsKt.listOf(details);
   }

   private final List<DiagnosticDetail<?>> getMotorComponentInformation(Bes2MotorInformationService base) {
      DiagnosticDetail[] details = new DiagnosticDetail[]{
         new DiagnosticDetail<>(DiagnosticDetailId.EbikeDisablerFunction.INSTANCE, base.getLockingEnabled().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.StatusDisablerFunction.INSTANCE, base.getLocked().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.EbikeRecoveryIdentifier.INSTANCE, base.getDisablerRecoveryIdentifier().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AutoGearEnabled.INSTANCE, base.getAutoGearEnabled().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AutoDownShift.INSTANCE, base.getAutoDownShift().getValue()),
         null
      };
      DiagnosticDetailId defaultGearId = DiagnosticDetailId.DefaultGear.INSTANCE;
      Byte defaultGearValue = base.getDefaultGear().getValue();
      details[5] = new DiagnosticDetail<>(defaultGearId, defaultGearValue != null ? Integer.valueOf(defaultGearValue) : null);
      return CollectionsKt.listOf(details);
   }

   private final List<DiagnosticDetail<?>> getGearBoxComponentInformation(Bes2MotorInformationService base) {
      DiagnosticDetail[] details = new DiagnosticDetail[7];
      details[0] = new DiagnosticDetail<>(DiagnosticDetailId.GearboxHwVersion.INSTANCE, base.getGearBoxHwVersion().getValue());
      DiagnosticDetailId detailId = DiagnosticDetailId.GearboxProductId.INSTANCE;
      Byte detailValue = base.getGearBoxProductId().getValue();
      details[1] = new DiagnosticDetail<>(detailId, detailValue != null ? Integer.valueOf(detailValue) : null);
      details[2] = new DiagnosticDetail<>(DiagnosticDetailId.GearboxSerialNumber.INSTANCE, base.getGearBoxSerialNumber().getValue());
      details[3] = new DiagnosticDetail<>(DiagnosticDetailId.GearboxSwVersion.INSTANCE, base.getGearBoxSwVersion().getValue());
      details[4] = new DiagnosticDetail<>(DiagnosticDetailId.GearboxVendorId.INSTANCE, base.getGearBoxVendorId().getValue());
      details[5] = new DiagnosticDetail<>(DiagnosticDetailId.GearboxType.INSTANCE, base.getGearBoxType().getValue());
      detailId = DiagnosticDetailId.NumberOfGears.INSTANCE;
      detailValue = base.getNumberOfGears().getValue();
      details[6] = new DiagnosticDetail<>(detailId, detailValue != null ? Integer.valueOf(detailValue) : null);
      return CollectionsKt.listOf(details);
   }

   private final List<DiagnosticDetail<?>> getBuiComponentInformation(Bes2DisplayInformationService base) {
      Bes2ComponentType componentType = (Bes2ComponentType)base.getComponentType().getValue();
      return switch (componentType == null ? -1 : DiagnosticDetailsSourceBes2.WhenMappings.$EnumSwitchMapping$0[componentType.ordinal()]) {
         case 1, 2, 3 -> {
            DiagnosticDetailId nyonBatteryChargeId = DiagnosticDetailId.NyonBatteryChargeValue.INSTANCE;
            Byte nyonBatteryChargeValue = base.getNyonBatteryChargeValue().getValue();
            yield CollectionsKt.listOf(new DiagnosticDetail<>(nyonBatteryChargeId, nyonBatteryChargeValue != null ? Integer.valueOf(nyonBatteryChargeValue) : null));
         }
         case 4, 5 -> CollectionsKt.listOf(
            new DiagnosticDetail<>(DiagnosticDetailId.PurionBatteryChargeState.INSTANCE, base.getPurionBatteryChargeState().getValue())
         );
         default -> CollectionsKt.emptyList();
      };
   }

   private final List<DiagnosticDetail<?>> getBasComponentInformation(Bes2AbsInformationService base) {
      RoleType role = this.bus.read(CurrentRole.INSTANCE);
      List numberOfSoftwareUpdatesDetails;
      if (role != null ? role.isIbd() : false) {
         numberOfSoftwareUpdatesDetails = CollectionsKt.emptyList();
      } else {
         DiagnosticDetailId numberOfSoftwareUpdatesId = DiagnosticDetailId.AbsNumberOfSoftwareUpdates.INSTANCE;
         UShort numberOfSoftwareUpdatesValue = base.getNumberOfSoftwareUpdates().getValue();
         numberOfSoftwareUpdatesDetails = CollectionsKt.listOf(new DiagnosticDetail<>(numberOfSoftwareUpdatesId, numberOfSoftwareUpdatesValue != null ? KotlinBruecke.UShort_unbox$impl(numberOfSoftwareUpdatesValue) & 65535 : null));
      }

      List numberOfSoftwareUpdatesIfNotIbd = numberOfSoftwareUpdatesDetails;
      Bes2AbsSpeedCounter speedEventCounter = base.getSpeedEventCounter().getValue();
      Triple eventCountsRaw;
      if (speedEventCounter != null) {
         Bes2AbsSpeedCounter it = speedEventCounter;
         short[] numberOfRearWheelLiftEventsDetail = it.getWscEvents$amswpOA();
         int slipCount = KotlinBruecke.UInt_constructor$impl(0);
         int counter = 0;

         for (int wscEventCount = KotlinBruecke.UShortArray_getSize$impl(numberOfRearWheelLiftEventsDetail); counter < wscEventCount; counter++) {
            short wscEvent = KotlinBruecke.UShortArray_get$Mh2AYeg(numberOfRearWheelLiftEventsDetail, counter);
            short wscEventValue = wscEvent;
            int slipCountBefore = slipCount;
            int wscEventAmount = KotlinBruecke.UInt_constructor$impl(wscEventValue & 65535);
            slipCount = KotlinBruecke.UInt_constructor$impl(slipCountBefore + wscEventAmount);
         }

         int slip = slipCount;
         short[] rearWheelLiftEvents = it.getRlcEvents$amswpOA();
         counter = KotlinBruecke.UInt_constructor$impl(0);
         int liftEventIndex = 0;

         for (int liftEventCount = KotlinBruecke.UShortArray_getSize$impl(rearWheelLiftEvents); liftEventIndex < liftEventCount; liftEventIndex++) {
            short liftEvent = KotlinBruecke.UShortArray_get$Mh2AYeg(rearWheelLiftEvents, liftEventIndex);
            short liftEventValue = liftEvent;
            int liftCountBefore = counter;
            int liftEventAmount = KotlinBruecke.UInt_constructor$impl(liftEventValue & 65535);
            counter = KotlinBruecke.UInt_constructor$impl(liftCountBefore + liftEventAmount);
         }

         int lift = counter;
         eventCountsRaw = new Triple<>(
            KotlinBruecke.UInt_box$impl(slip), KotlinBruecke.UInt_box$impl(lift), KotlinBruecke.UInt_box$impl(KotlinBruecke.UInt_constructor$impl(slip + lift))
         );
      } else {
         eventCountsRaw = new Triple(null, null, null);
      }

      Triple eventCounts = eventCountsRaw;
      UInt slipEvents = (UInt)eventCounts.component1();
      UInt liftEvents = (UInt)eventCounts.component2();
      UInt breakEvents = (UInt)eventCounts.component3();
      DiagnosticDetail numberOfAbsControlsDetail = new DiagnosticDetail<>(
         DiagnosticDetailId.NumberOfAbsControls.INSTANCE, breakEvents != null ? KotlinBruecke.UInt_unbox$impl(breakEvents) : null
      );
      DiagnosticDetail numberOfFrontWheelSlipEventsDetail = new DiagnosticDetail<>(
         DiagnosticDetailId.NumberOfFrontWheelSlipEvents.INSTANCE, slipEvents != null ? KotlinBruecke.UInt_unbox$impl(slipEvents) : null
      );
      DiagnosticDetail numberOfRearWheelLiftEventsDetail = new DiagnosticDetail<>(
         DiagnosticDetailId.NumberOfRearWheelLiftEvents.INSTANCE, liftEvents != null ? KotlinBruecke.UInt_unbox$impl(liftEvents) : null
      );
      DiagnosticDetail[] absDetails = new DiagnosticDetail[]{
         numberOfAbsControlsDetail,
         numberOfFrontWheelSlipEventsDetail,
         numberOfRearWheelLiftEventsDetail,
         new DiagnosticDetail<>(DiagnosticDetailId.AbsSynchronizationStatus.INSTANCE, base.getAbsSynchronizationStatus().getValue())
      };
      Collection absDetailsWithSoftwareUpdates = CollectionsKt.plus(CollectionsKt.listOf(absDetails), numberOfSoftwareUpdatesIfNotIbd);
      absDetails = new DiagnosticDetail[]{
         new DiagnosticDetail<>(DiagnosticDetailId.AbsVariantId.INSTANCE, base.getAbsVariantId().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AbsVariantChecksum.INSTANCE, base.getAbsVariantChecksum().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.WssTestStatusFront.INSTANCE, base.getWssTestStatusFront().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.WssTestStatusBack.INSTANCE, base.getWssTestStatusBack().getValue())
      };
      return CollectionsKt.plus(absDetailsWithSoftwareUpdates, CollectionsKt.listOf(absDetails));
   }

   public static final DiagnosticDetails access$getDetails(DiagnosticDetailsSourceBes2 $this, Bes2DiagnosticOverviewComponent comp) {
      return $this.getDetails(comp);
   }

   @DebugMetadata(
      f = "DiagnosticDetailsSourceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.component.DiagnosticDetailsSourceBes2$getDetailsFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "connectedState", "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;", "readOut"}
   )
   static final class getDetailsFlow$1 extends SuspendLambda implements Function3<EConnectedState, Boolean, Continuation<? super Boolean>, Object> {
      int label;
      Object L$0;
      boolean Z$0;

      getDetailsFlow$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               EConnectedState connectedState = (EConnectedState)this.L$0;
               boolean readOut = this.Z$0;
               return Boxing.boxBoolean(connectedState == EConnectedState.DISCONNECTED || readOut);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull EConnectedState p1, boolean p2, @Nullable Continuation<? super Boolean> p3) {
         DiagnosticDetailsSourceBes2.getDetailsFlow$1 continuation = new DiagnosticDetailsSourceBes2.getDetailsFlow$1(p3);
         continuation.L$0 = p1;
         continuation.Z$0 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }

      @Override
      public final Object invoke(EConnectedState p1, Boolean p2, Continuation<? super Boolean> p3) {
         return this.invoke(p1, p2.booleanValue(), p3);
      }
   }
}
