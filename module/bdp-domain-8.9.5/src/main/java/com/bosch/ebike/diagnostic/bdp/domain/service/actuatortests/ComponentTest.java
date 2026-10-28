package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTest;",
         "",
         "component",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "actuatorTests",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTest;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;Ljava/util/List;)V",
         "getActuatorTests",
         "()Ljava/util/List;",
         "getComponent",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "getActuatorTestWithId",
         "actuatorTestId",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "deviceId",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-domain"
   }
)
public final class ComponentTest {
   @NotNull
   private final Component component;
   @NotNull
   private final List<ActuatorTest> actuatorTests;

   public ComponentTest(@NotNull Component component, @NotNull List<ActuatorTest> actuatorTests) {
      super();
      Intrinsics.checkNotNullParameter(component, "component");
      Intrinsics.checkNotNullParameter(actuatorTests, "actuatorTests");
      this.component = component;
      this.actuatorTests = actuatorTests;
   }

   public ComponentTest(Component var1, List var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = CollectionsKt.emptyList();
      }

      this(var1, var2);
   }

   @NotNull
   public final Component getComponent() {
      return this.component;
   }

   @NotNull
   public final List<ActuatorTest> getActuatorTests() {
      return this.actuatorTests;
   }

   @Nullable
   public final ActuatorTest getActuatorTestWithId(@NotNull ActuatorTestId actuatorTestId, @Nullable DeviceIdentifier deviceId) {
      Intrinsics.checkNotNullParameter(actuatorTestId, "actuatorTestId");
      Iterable var3 = this.actuatorTests;
      Iterator var4 = var3.iterator();

      Object var10000;
      while (true) {
         if (!var4.hasNext()) {
            var10000 = null;
            break;
         }

         Object var5 = var4.next();
         ActuatorTest it = (ActuatorTest)var5;
         int $i$a$$find$ComponentTest$getActuatorTestWithId$1 = 0;
         if (it.getId() == actuatorTestId && (deviceId == null || Intrinsics.areEqual(deviceId, it.getDeviceId()))) {
            var10000 = var5;
            break;
         }
      }

      return (ActuatorTest)var10000;
   }

   public static ActuatorTest getActuatorTestWithId$default(ComponentTest var0, ActuatorTestId var1, DeviceIdentifier var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      return var0.getActuatorTestWithId(var1, var2);
   }

   @NotNull
   public final Component component1() {
      return this.component;
   }

   @NotNull
   public final List<ActuatorTest> component2() {
      return this.actuatorTests;
   }

   @NotNull
   public final ComponentTest copy(@NotNull Component component, @NotNull List<ActuatorTest> actuatorTests) {
      Intrinsics.checkNotNullParameter(component, "component");
      Intrinsics.checkNotNullParameter(actuatorTests, "actuatorTests");
      return new ComponentTest(component, actuatorTests);
   }

   public static ComponentTest copy$default(ComponentTest var0, Component var1, List var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.component;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.actuatorTests;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "ComponentTest(component=" + this.component + ", actuatorTests=" + this.actuatorTests + ")";
   }

   @Override
   public int hashCode() {
      int result = this.component.hashCode();
      return result * 31 + this.actuatorTests.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ComponentTest var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.component, var2.component) ? false : Intrinsics.areEqual(this.actuatorTests, var2.actuatorTests);
      }
   }
}
