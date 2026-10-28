package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsFactory;",
         "",
         "brcFactory",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/RemoteControlTestFactory;",
         "bduFactory",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DriveUnitTestFactory;",
         "bbpFactory",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/BatteryTestFactory;",
         "basFactory",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/BasTestFactory;",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/RemoteControlTestFactory;Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DriveUnitTestFactory;Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/BatteryTestFactory;Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/BasTestFactory;)V",
         "getComponentTests",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTest;",
         "components",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "bdp-domain"
   }
)
@ExperimentalUnsignedTypes
public final class ComponentTestsFactory {
   @NotNull
   private final RemoteControlTestFactory brcFactory;
   @NotNull
   private final DriveUnitTestFactory bduFactory;
   @NotNull
   private final BatteryTestFactory bbpFactory;
   @NotNull
   private final BasTestFactory basFactory;

   @Inject
   public ComponentTestsFactory(
      @NotNull RemoteControlTestFactory brcFactory,
      @NotNull DriveUnitTestFactory bduFactory,
      @NotNull BatteryTestFactory bbpFactory,
      @NotNull BasTestFactory basFactory
   ) {
      super();
      Intrinsics.checkNotNullParameter(brcFactory, "brcFactory");
      Intrinsics.checkNotNullParameter(bduFactory, "bduFactory");
      Intrinsics.checkNotNullParameter(bbpFactory, "bbpFactory");
      Intrinsics.checkNotNullParameter(basFactory, "basFactory");
      this.brcFactory = brcFactory;
      this.bduFactory = bduFactory;
      this.bbpFactory = bbpFactory;
      this.basFactory = basFactory;
   }

   @NotNull
   public final List<ComponentTest> getComponentTests(@NotNull List<? extends Component> components) {
      Intrinsics.checkNotNullParameter(components, "components");
      Iterable $this$mapNotNull$iv = components;
      int $i$f$mapNotNull = 0;
      Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int $i$a$$forEach$CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = 0;
         Component component = (Component)element$iv$iv;
         int $i$a$$mapNotNull$ComponentTestsFactory$getComponentTests$result$1 = 0;
         Component var16 = component;
         ComponentTest var10000 = Intrinsics.areEqual(var16, RemoteControl.INSTANCE)
            ? this.brcFactory.createComponentTest()
            : (
               Intrinsics.areEqual(var16, DriveUnit.INSTANCE)
                  ? this.bduFactory.createComponentTest()
                  : (
                     var16 instanceof Battery
                        ? this.bbpFactory.createComponentTest(((Battery)component).getId())
                        : (Intrinsics.areEqual(var16, AntiLockBrakeSystem.INSTANCE) ? this.basFactory.createComponentTest() : null)
                  )
            );
         if (var10000 != null) {
            Object it$iv$iv = var10000;
            int $i$a$$let$CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      return (List<ComponentTest>)destination$iv$iv;
   }
}
