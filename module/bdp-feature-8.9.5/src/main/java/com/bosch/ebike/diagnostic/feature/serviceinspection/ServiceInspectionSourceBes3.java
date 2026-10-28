package com.bosch.ebike.diagnostic.feature.serviceinspection;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryType;
import com.bosch.ebike.diagnostic.feature.serviceinspection.data.BikeIdentifier;
import com.bosch.ebike.diagnostic.feature.util.Bes3FallbackTypeVariant;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.Bes3ProductNameService;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSessionService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0014J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\fJ\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8F\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes3;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bikeInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "bikeSessionService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSessionService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "productNameService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ProductNameService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSessionService;Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ProductNameService;)V",
         "connectedComponents",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;",
         "getConnectedComponents",
         "()Lkotlinx/coroutines/flow/Flow;",
         "doInit",
         "",
         "getBikeIdentifier",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
         "getOemBikeId",
         "",
         "toCategory",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;",
         "it",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
         "toServiceInspectionComponent",
         "comp",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "bdp-feature"
   }
)
public final class ServiceInspectionSourceBes3 extends AbstractService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT.values().length];
         var0[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT.BOSCH_BLE_DEVICE_BHU3200.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3310.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @NotNull
   private final Bes3BusBikeInformationService bikeInformationService;
   @NotNull
   private final BikeSessionService bikeSessionService;
   @NotNull
   private final Bus bus;
   @NotNull
   private final Bes3ProductNameService productNameService;

   @Inject
   public ServiceInspectionSourceBes3(
      @NotNull Bes3BusBikeInformationService bikeInformationService,
      @NotNull BikeSessionService bikeSessionService,
      @NotNull Bus bus,
      @NotNull Bes3ProductNameService productNameService
   ) {
      super(CollectionsKt.listOf(new AbstractService[]{bikeInformationService, bikeSessionService}));
      Intrinsics.checkNotNullParameter(bikeInformationService, "bikeInformationService");
      Intrinsics.checkNotNullParameter(bikeSessionService, "bikeSessionService");
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(productNameService, "productNameService");
      this.bikeInformationService = bikeInformationService;
      this.bikeSessionService = bikeSessionService;
      this.bus = bus;
      this.productNameService = productNameService;
   }

   @NotNull
   public final Flow<List<InspectionCategory>> getConnectedComponents() {
      Flow $this$flatMapLatest$iv = this.bikeInformationService.getConnectedAndReadOutComponents();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$flatMapLatest$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      $this$flatMapLatest$iv = new ServiceInspectionSourceBes3$special$$inlined$map$1($this$unsafeTransform$iv$iv, this);
      $i$f$map = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new ServiceInspectionSourceBes3$special$$inlined$flatMapLatest$1(null));
   }

   private final Flow<InspectionCategory> toServiceInspectionComponent(Diagnosable comp) {
      Diagnosable typeVariant = comp;
      InspectionCategoryType var10000;
      if (typeVariant instanceof Component) {
         var10000 = this.toCategory((Component)comp);
      } else {
         if (!(typeVariant instanceof BleDevice)) {
            String var13 = "implement this diagnosable: " + comp;
            throw new NotImplementedError("An operation is not implemented: " + var13);
         }

         var10000 = this.toCategory((BleDevice)comp);
      }

      InspectionCategoryType category = var10000;
      TYPE_VARIANT var14 = this.bus.read(comp.getDataPoints().getTypeVariant());
      if (var14 == null) {
         var14 = Bes3FallbackTypeVariant.INSTANCE.getFallbackTypeVariant(comp);
      }

      TYPE_VARIANT typeVariantx = var14;
      String serialNumber = this.bus.read(comp.getDataPoints().getSerialNumber());
      Flow var15;
      if (category != null) {
         int $i$a$$let$ServiceInspectionSourceBes3$toServiceInspectionComponent$1 = 0;
         Flow $this$map$iv = this.productNameService.latestKnownProductName(comp);
         int $i$f$map = 0;
         Flow $this$unsafeTransform$iv$iv = $this$map$iv;
         int $i$f$unsafeTransform = 0;
         int $i$f$unsafeFlow = 0;
         var15 = new ServiceInspectionSourceBes3$toServiceInspectionComponent$lambda$4$$inlined$map$1(
            $this$unsafeTransform$iv$iv, category, typeVariantx, serialNumber
         );
      } else {
         var15 = null;
      }

      return var15;
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final InspectionCategoryType toCategory(BleDevice it) {
      TYPE_VARIANT var10000 = (TYPE_VARIANT)this.bus.read(it.getDataPoints().getTypeVariant());
      return switch (var10000 == null ? -1 : ServiceInspectionSourceBes3.WhenMappings.$EnumSwitchMapping$0[var10000.ordinal()]) {
         case 1 -> InspectionCategoryType.HEAD_UNIT_BLE;
         case 2 -> InspectionCategoryType.REMOTE_BLE;
         case 3 -> InspectionCategoryType.REMOTE_BLE;
         default -> null;
      };
   }

   private final InspectionCategoryType toCategory(Component it) {
      Component var2 = it;
      InspectionCategoryType var10000;
      if (Intrinsics.areEqual(var2, RemoteControl.INSTANCE)) {
         var10000 = InspectionCategoryType.REMOTE;
      } else if (Intrinsics.areEqual(var2, DriveUnit.INSTANCE)) {
         var10000 = InspectionCategoryType.DRIVE_UNIT;
      } else if (Intrinsics.areEqual(var2, HeadUnit.INSTANCE)) {
         var10000 = InspectionCategoryType.HEAD_UNIT;
      } else if (var2 instanceof Battery) {
         var10000 = InspectionCategoryType.BATTERY;
      } else if (Intrinsics.areEqual(var2, AntiLockBrakeSystem.INSTANCE)) {
         var10000 = InspectionCategoryType.ABS;
      } else {
         if (!Intrinsics.areEqual(var2, ConnectModule.INSTANCE)) {
            String var3 = "implement this diagnosable: " + it;
            throw new NotImplementedError("An operation is not implemented: " + var3);
         }

         var10000 = InspectionCategoryType.BCM;
      }

      return var10000;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public final Flow<BikeIdentifier> getBikeIdentifier() {
      Flow $this$map$iv = this.bikeSessionService.getBikeSessionFlow();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return (Flow)new ServiceInspectionSourceBes3$getBikeIdentifier$$inlined$map$1($this$unsafeTransform$iv$iv);
   }

   @Nullable
   public final String getOemBikeId() {
      return this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemBikeId());
   }

   public static final Flow access$toServiceInspectionComponent(ServiceInspectionSourceBes3 $this, Diagnosable comp) {
      return $this.toServiceInspectionComponent(comp);
   }
}
