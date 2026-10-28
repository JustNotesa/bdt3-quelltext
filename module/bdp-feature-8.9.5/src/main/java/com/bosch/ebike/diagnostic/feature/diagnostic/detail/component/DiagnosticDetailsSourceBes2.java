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
         int[] var0 = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.values().length];
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI270.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI275.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI350.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI210.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI215.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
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
      Bes2ComponentInformationService var10000;
      if (Intrinsics.areEqual($this$flatMapLatest$iv, Display.INSTANCE)) {
         var10000 = this.display;
      } else if (Intrinsics.areEqual($this$flatMapLatest$iv, BatteryOne.INSTANCE)) {
         var10000 = this.battery1;
      } else if (Intrinsics.areEqual($this$flatMapLatest$iv, BatteryTwo.INSTANCE)) {
         var10000 = this.battery2;
      } else if (Intrinsics.areEqual($this$flatMapLatest$iv, Motor.INSTANCE)) {
         var10000 = this.motor;
      } else {
         if (!Intrinsics.areEqual($this$flatMapLatest$iv, ABS.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         var10000 = this.abs;
      }

      Bes2ComponentInformationService service = var10000;
      Flow var5 = FlowKt.flowCombine(
         service.getConnectedState(), service.getComponentConnectedAndReadOut(), new DiagnosticDetailsSourceBes2.getDetailsFlow$1(null)
      );
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest(var5, new DiagnosticDetailsSourceBes2$getDetailsFlow$$inlined$flatMapLatest$1(null, this, base));
   }

   private final DiagnosticDetails getDetails(Bes2DiagnosticOverviewComponent comp) {
      Bes2Component var2 = comp.getBase();
      DiagnosticDetails var10000;
      if (Intrinsics.areEqual(var2, Display.INSTANCE)) {
         var10000 = new DiagnosticDetails(comp, this.getDisplayInformationGroups());
      } else if (Intrinsics.areEqual(var2, BatteryOne.INSTANCE)) {
         var10000 = new DiagnosticDetails(comp, this.getBatteryOneInformationGroups());
      } else if (Intrinsics.areEqual(var2, BatteryTwo.INSTANCE)) {
         var10000 = new DiagnosticDetails(comp, this.getBatteryTwoInformationGroups());
      } else if (Intrinsics.areEqual(var2, Motor.INSTANCE)) {
         var10000 = new DiagnosticDetails(comp, this.getMotorInformationGroups());
      } else {
         if (!Intrinsics.areEqual(var2, ABS.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         var10000 = new DiagnosticDetails(comp, this.getBasInformationGroups());
      }

      return var10000;
   }

   private final List<DiagnosticDetailsGroup> getDisplayInformationGroups() {
      DiagnosticDetailsGroup[] var1 = new DiagnosticDetailsGroup[]{
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.MANUFACTURE_INFORMATION, this.getBuiManufactureInformation(this.display)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.getBuiComponentInformation(this.display))
      };
      return CollectionsKt.listOf(var1);
   }

   private final List<DiagnosticDetailsGroup> getMotorInformationGroups() {
      DiagnosticDetailsGroup[] var2 = new DiagnosticDetailsGroup[]{
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.MANUFACTURE_INFORMATION, this.getDetailsForBaseComponent(this.motor)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.getMotorComponentInformation(this.motor))
      };
      List groups = CollectionsKt.mutableListOf(var2);
      if (Intrinsics.areEqual(this.motor.getAutoGearEnabled().getValue(), true)) {
         groups.add(new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.ESHIFT_INFORMATION, this.getGearBoxComponentInformation(this.motor)));
      }

      return groups;
   }

   private final List<DiagnosticDetailsGroup> getBatteryOneInformationGroups() {
      DiagnosticDetailsGroup[] var1 = new DiagnosticDetailsGroup[]{
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.MANUFACTURE_INFORMATION, this.getDetailsForBaseComponent(this.battery1)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.getBbpComponentInformation(this.battery1))
      };
      return CollectionsKt.listOf(var1);
   }

   private final List<DiagnosticDetailsGroup> getBatteryTwoInformationGroups() {
      DiagnosticDetailsGroup[] var1 = new DiagnosticDetailsGroup[]{
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.MANUFACTURE_INFORMATION, this.getDetailsForBaseComponent(this.battery2)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.getBbpComponentInformation(this.battery2))
      };
      return CollectionsKt.listOf(var1);
   }

   private final List<DiagnosticDetailsGroup> getBasInformationGroups() {
      DiagnosticDetailsGroup[] var1 = new DiagnosticDetailsGroup[]{
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.MANUFACTURE_INFORMATION, this.getBasManufactureInformation(this.abs)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.getBasComponentInformation(this.abs))
      };
      return CollectionsKt.listOf(var1);
   }

   private final List<DiagnosticDetail<?>> getDetailsForBaseComponent(Bes2BasicComponentInformationService service) {
      RoleType var10000 = this.bus.read(CurrentRole.INSTANCE);
      if (var10000 == null) {
         var10000 = RoleType.UNKNOWN;
      }

      RoleType currentRole = var10000;
      boolean isOemOrSp = currentRole.isOem() || currentRole.isSp();
      List manufacturingDateIfNotIbd = isOemOrSp
         ? CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.ManufacturingDateUnformatted.INSTANCE, service.getManufacturingDate().getValue()))
         : CollectionsKt.emptyList();
      List componentTypeIfNotIbd = isOemOrSp
         ? CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.ComponentType.INSTANCE, service.getComponentType().getValue()))
         : CollectionsKt.emptyList();
      DiagnosticDetail[] var6 = new DiagnosticDetail[]{
         new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(PartNumber.INSTANCE), service.getPartNumber().getValue()),
         new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(ProductCode.INSTANCE), service.getProductCode().getValue()),
         new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(SerialNumber.INSTANCE), service.getSerialNumber().getValue())
      };
      Collection var9 = CollectionsKt.plus(CollectionsKt.listOf(var6), manufacturingDateIfNotIbd);
      Bes2ComponentType var10001 = service.getComponentType().getValue();
      List var10;
      switch (var10001 == null ? -1 : DiagnosticDetailsSourceBes2.WhenMappings.$EnumSwitchMapping$0[var10001.ordinal()]) {
         case 1:
         case 2:
            DiagnosticDetail[] var8 = new DiagnosticDetail[]{
               new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(HardwareVersion.INSTANCE), service.getHardwareVersion().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.BackendSoftwareVersion.INSTANCE, service.getSoftwareVersion().getValue())
            };
            var10 = CollectionsKt.listOf(var8);
            break;
         default:
            DiagnosticDetail[] var7 = new DiagnosticDetail[]{
               new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(HardwareVersion.INSTANCE), service.getHardwareVersion().getValue()),
               new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(SoftwareVersion.INSTANCE), service.getSoftwareVersion().getValue())
            };
            var10 = CollectionsKt.listOf(var7);
      }

      return CollectionsKt.plus(CollectionsKt.plus(var9, var10), componentTypeIfNotIbd);
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final List<DiagnosticDetail<?>> getBuiManufactureInformation(Bes2DisplayInformationService service) {
      Bes2ComponentType var10000 = (Bes2ComponentType)service.getComponentType().getValue();
      List componentSpecificManufactureInformation = switch (var10000 == null
         ? -1
         : DiagnosticDetailsSourceBes2.WhenMappings.$EnumSwitchMapping$0[var10000.ordinal()]) {
         case 1, 2 -> {
            DiagnosticDetail[] var3 = new DiagnosticDetail[]{
               new DiagnosticDetail<>(DiagnosticDetailId.FrontendSoftwareVersion.INSTANCE, service.getFrontendSoftwareVersion().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.MapSoftwareVersion.INSTANCE, service.getMapSoftwareVersion().getValue())
            };
            yield CollectionsKt.listOf(var3);
         }
         case 3 -> CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.MapSoftwareVersion.INSTANCE, service.getMapSoftwareVersion().getValue()));
         default -> CollectionsKt.emptyList();
      };
      return CollectionsKt.plus(this.getDetailsForBaseComponent(service), componentSpecificManufactureInformation);
   }

   private final List<DiagnosticDetail<?>> getBasManufactureInformation(Bes2AbsInformationService service) {
      RoleType var10000 = this.bus.read(CurrentRole.INSTANCE);
      if (var10000 == null) {
         var10000 = RoleType.UNKNOWN;
      }

      RoleType currentRole = var10000;
      boolean isOemOrSp = currentRole.isOem() || currentRole.isSp();
      List manufacturingDateIfNotIbd = isOemOrSp
         ? CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.AbsManufactureDate.INSTANCE, service.getManufacturingDate().getValue()))
         : CollectionsKt.emptyList();
      List componentTypeIfNotIbd = isOemOrSp
         ? CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.ComponentType.INSTANCE, service.getComponentType().getValue()))
         : CollectionsKt.emptyList();
      DiagnosticDetail[] var6 = new DiagnosticDetail[]{
         new DiagnosticDetail<>(DiagnosticDetailId.AbsPartNumberKit.INSTANCE, service.getPartNumberKit().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AbsPartNumberHydraulicUnit.INSTANCE, service.getPartNumberHydraulicUnit().getValue()),
         new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(ProductCode.INSTANCE), service.getProductCode().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AbsSerialNumber.INSTANCE, service.getSerialNumber().getValue())
      };
      Collection var8 = CollectionsKt.plus(CollectionsKt.listOf(var6), manufacturingDateIfNotIbd);
      var6 = new DiagnosticDetail[]{
         new DiagnosticDetail<>(DiagnosticDetailId.AbsHardwareVersion.INSTANCE, service.getHardwareVersion().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AbsSoftwareVersion.INSTANCE, service.getSoftwareVersion().getValue())
      };
      return CollectionsKt.plus(CollectionsKt.plus(var8, CollectionsKt.listOf(var6)), componentTypeIfNotIbd);
   }

   private final List<DiagnosticDetail<?>> getBbpComponentInformation(Bes2BatteryInformationService service) {
      DiagnosticDetail presentCellVoltage = new DiagnosticDetail<>(
         DiagnosticDetailId.PresentCellVoltage.INSTANCE, service.getInternalBatteryVoltage().getValue()
      );
      DiagnosticDetail minimumCellVoltage = new DiagnosticDetail<>(DiagnosticDetailId.MinimumCellVoltage.INSTANCE, service.getMinimumCellVoltage().getValue());
      DiagnosticDetail deliveredAhOverLifetime = new DiagnosticDetail<>(
         DiagnosticDetailId.DeliveredAhOverLifetime.INSTANCE, service.getProvidedChargeTotal().getValue()
      );
      DiagnosticDetailId var10002 = DiagnosticDetailId.DurationInThermalProtection.INSTANCE;
      UInt var10003 = service.getPackThermalProtectionDuration().getValue();
      DiagnosticDetail durationInThermalProtection = new DiagnosticDetail<>(
         var10002, var10003 != null ? KotlinBruecke.UInt_unbox$impl(var10003) & 4294967295L : null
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
      var10002 = DiagnosticDetailId.StateOfChargeBbp.INSTANCE;
      Byte var15 = service.getStateOfCharge().getValue();
      DiagnosticDetail stateOfCharge = new DiagnosticDetail<>(var10002, var15 != null ? (short)var15.byteValue() : null);
      DiagnosticDetail batteryCode = new DiagnosticDetail<>(DiagnosticDetailId.BatteryCode.INSTANCE, service.getBatteryCode().getValue());
      DiagnosticDetail[] var13 = new DiagnosticDetail[]{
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
      return CollectionsKt.listOf(var13);
   }

   private final List<DiagnosticDetail<?>> getMotorComponentInformation(Bes2MotorInformationService base) {
      DiagnosticDetail[] var2 = new DiagnosticDetail[]{
         new DiagnosticDetail<>(DiagnosticDetailId.EbikeDisablerFunction.INSTANCE, base.getLockingEnabled().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.StatusDisablerFunction.INSTANCE, base.getLocked().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.EbikeRecoveryIdentifier.INSTANCE, base.getDisablerRecoveryIdentifier().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AutoGearEnabled.INSTANCE, base.getAutoGearEnabled().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AutoDownShift.INSTANCE, base.getAutoDownShift().getValue()),
         null
      };
      DiagnosticDetailId var10004 = DiagnosticDetailId.DefaultGear.INSTANCE;
      Byte var10005 = base.getDefaultGear().getValue();
      var2[5] = new DiagnosticDetail<>(var10004, var10005 != null ? Integer.valueOf(var10005) : null);
      return CollectionsKt.listOf(var2);
   }

   private final List<DiagnosticDetail<?>> getGearBoxComponentInformation(Bes2MotorInformationService base) {
      DiagnosticDetail[] var2 = new DiagnosticDetail[7];
      var2[0] = new DiagnosticDetail<>(DiagnosticDetailId.GearboxHwVersion.INSTANCE, base.getGearBoxHwVersion().getValue());
      DiagnosticDetailId var10004 = DiagnosticDetailId.GearboxProductId.INSTANCE;
      Byte var10005 = base.getGearBoxProductId().getValue();
      var2[1] = new DiagnosticDetail<>(var10004, var10005 != null ? Integer.valueOf(var10005) : null);
      var2[2] = new DiagnosticDetail<>(DiagnosticDetailId.GearboxSerialNumber.INSTANCE, base.getGearBoxSerialNumber().getValue());
      var2[3] = new DiagnosticDetail<>(DiagnosticDetailId.GearboxSwVersion.INSTANCE, base.getGearBoxSwVersion().getValue());
      var2[4] = new DiagnosticDetail<>(DiagnosticDetailId.GearboxVendorId.INSTANCE, base.getGearBoxVendorId().getValue());
      var2[5] = new DiagnosticDetail<>(DiagnosticDetailId.GearboxType.INSTANCE, base.getGearBoxType().getValue());
      var10004 = DiagnosticDetailId.NumberOfGears.INSTANCE;
      var10005 = base.getNumberOfGears().getValue();
      var2[6] = new DiagnosticDetail<>(var10004, var10005 != null ? Integer.valueOf(var10005) : null);
      return CollectionsKt.listOf(var2);
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final List<DiagnosticDetail<?>> getBuiComponentInformation(Bes2DisplayInformationService base) {
      Bes2ComponentType var10000 = (Bes2ComponentType)base.getComponentType().getValue();
      return switch (var10000 == null ? -1 : DiagnosticDetailsSourceBes2.WhenMappings.$EnumSwitchMapping$0[var10000.ordinal()]) {
         case 1, 2, 3 -> {
            DiagnosticDetailId var10002 = DiagnosticDetailId.NyonBatteryChargeValue.INSTANCE;
            Byte var10003 = base.getNyonBatteryChargeValue().getValue();
            yield CollectionsKt.listOf(new DiagnosticDetail<>(var10002, var10003 != null ? Integer.valueOf(var10003) : null));
         }
         case 4, 5 -> CollectionsKt.listOf(
            new DiagnosticDetail<>(DiagnosticDetailId.PurionBatteryChargeState.INSTANCE, base.getPurionBatteryChargeState().getValue())
         );
         default -> CollectionsKt.emptyList();
      };
   }

   private final List<DiagnosticDetail<?>> getBasComponentInformation(Bes2AbsInformationService base) {
      RoleType var10000 = this.bus.read(CurrentRole.INSTANCE);
      List var32;
      if (var10000 != null ? var10000.isIbd() : false) {
         var32 = CollectionsKt.emptyList();
      } else {
         DiagnosticDetailId var10002 = DiagnosticDetailId.AbsNumberOfSoftwareUpdates.INSTANCE;
         UShort var10003 = base.getNumberOfSoftwareUpdates().getValue();
         var32 = CollectionsKt.listOf(new DiagnosticDetail<>(var10002, var10003 != null ? KotlinBruecke.UShort_unbox$impl(var10003) & 65535 : null));
      }

      List numberOfSoftwareUpdatesIfNotIbd = var32;
      Bes2AbsSpeedCounter var33 = base.getSpeedEventCounter().getValue();
      Triple var34;
      if (var33 != null) {
         Bes2AbsSpeedCounter it = var33;
         int $i$a$$let$DiagnosticDetailsSourceBes2$getBasComponentInformation$1 = 0;
         short[] numberOfRearWheelLiftEventsDetail = it.getWscEvents$amswpOA();
         int var10 = KotlinBruecke.UInt_constructor$impl(0);
         int var11 = 0;

         for (int var12 = KotlinBruecke.UShortArray_getSize$impl(numberOfRearWheelLiftEventsDetail); var11 < var12; var11++) {
            short var13 = KotlinBruecke.UShortArray_get$Mh2AYeg(numberOfRearWheelLiftEventsDetail, var11);
            short var14 = var13;
            int var15 = var10;
            int var16 = KotlinBruecke.UInt_constructor$impl(var14 & 65535);
            var10 = KotlinBruecke.UInt_constructor$impl(var15 + var16);
         }

         int slip = var10;
         short[] var23 = it.getRlcEvents$amswpOA();
         var11 = KotlinBruecke.UInt_constructor$impl(0);
         int var27 = 0;

         for (int var28 = KotlinBruecke.UShortArray_getSize$impl(var23); var27 < var28; var27++) {
            short var29 = KotlinBruecke.UShortArray_get$Mh2AYeg(var23, var27);
            short var30 = var29;
            int var31 = var11;
            int var18 = KotlinBruecke.UInt_constructor$impl(var30 & 65535);
            var11 = KotlinBruecke.UInt_constructor$impl(var31 + var18);
         }

         int lift = var11;
         var34 = new Triple<>(
            KotlinBruecke.UInt_box$impl(slip), KotlinBruecke.UInt_box$impl(lift), KotlinBruecke.UInt_box$impl(KotlinBruecke.UInt_constructor$impl(slip + lift))
         );
      } else {
         var34 = new Triple(null, null, null);
      }

      Triple var3 = var34;
      UInt slipEvents = (UInt)var3.component1();
      UInt liftEvents = (UInt)var3.component2();
      UInt breakEvents = (UInt)var3.component3();
      DiagnosticDetail numberOfAbsControlsDetail = new DiagnosticDetail<>(
         DiagnosticDetailId.NumberOfAbsControls.INSTANCE, breakEvents != null ? KotlinBruecke.UInt_unbox$impl(breakEvents) : null
      );
      DiagnosticDetail numberOfFrontWheelSlipEventsDetail = new DiagnosticDetail<>(
         DiagnosticDetailId.NumberOfFrontWheelSlipEvents.INSTANCE, slipEvents != null ? KotlinBruecke.UInt_unbox$impl(slipEvents) : null
      );
      DiagnosticDetail numberOfRearWheelLiftEventsDetail = new DiagnosticDetail<>(
         DiagnosticDetailId.NumberOfRearWheelLiftEvents.INSTANCE, liftEvents != null ? KotlinBruecke.UInt_unbox$impl(liftEvents) : null
      );
      DiagnosticDetail[] var24 = new DiagnosticDetail[]{
         numberOfAbsControlsDetail,
         numberOfFrontWheelSlipEventsDetail,
         numberOfRearWheelLiftEventsDetail,
         new DiagnosticDetail<>(DiagnosticDetailId.AbsSynchronizationStatus.INSTANCE, base.getAbsSynchronizationStatus().getValue())
      };
      Collection var35 = CollectionsKt.plus(CollectionsKt.listOf(var24), numberOfSoftwareUpdatesIfNotIbd);
      var24 = new DiagnosticDetail[]{
         new DiagnosticDetail<>(DiagnosticDetailId.AbsVariantId.INSTANCE, base.getAbsVariantId().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.AbsVariantChecksum.INSTANCE, base.getAbsVariantChecksum().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.WssTestStatusFront.INSTANCE, base.getWssTestStatusFront().getValue()),
         new DiagnosticDetail<>(DiagnosticDetailId.WssTestStatusBack.INSTANCE, base.getWssTestStatusBack().getValue())
      };
      return CollectionsKt.plus(var35, CollectionsKt.listOf(var24));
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
         DiagnosticDetailsSourceBes2.getDetailsFlow$1 var4 = new DiagnosticDetailsSourceBes2.getDetailsFlow$1(p3);
         var4.L$0 = p1;
         var4.Z$0 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }

      @Override
      public final Object invoke(EConnectedState p1, Boolean p2, Continuation<? super Boolean> p3) {
         return this.invoke(p1, p2.booleanValue(), p3);
      }
   }
}
