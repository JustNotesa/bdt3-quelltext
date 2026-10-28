package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000\u00a2\u0006\u0002\u0010\u0003B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResult;",
         "",
         "componentTestResult",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResult;)V",
         "component",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "actuatorTestResults",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestResult;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;Ljava/util/List;)V",
         "getActuatorTestResults",
         "()Ljava/util/List;",
         "getComponent",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "getTestResult",
         "actuatorTestId",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "deviceId",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "actuatorTestStepId",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepId;",
         "bdp-domain"
   }
)
public final class ComponentTestResult {
   @NotNull
   private final Component component;
   @NotNull
   private final List<ActuatorTestResult> actuatorTestResults;

   public ComponentTestResult(@NotNull Component component, @NotNull List<ActuatorTestResult> actuatorTestResults) {
      super();
      Intrinsics.checkNotNullParameter(component, "component");
      Intrinsics.checkNotNullParameter(actuatorTestResults, "actuatorTestResults");
      this.component = component;
      this.actuatorTestResults = actuatorTestResults;
   }

   @NotNull
   public final Component getComponent() {
      return this.component;
   }

   @NotNull
   public final List<ActuatorTestResult> getActuatorTestResults() {
      return this.actuatorTestResults;
   }

   public ComponentTestResult(@NotNull ComponentTestResult componentTestResult) {
      this(init$check(componentTestResult).component, init$args(componentTestResult));
   }

   private static ComponentTestResult init$check(ComponentTestResult componentTestResult) {
      Intrinsics.checkNotNullParameter(componentTestResult, "componentTestResult");
      return componentTestResult;
   }

   private static List init$args(ComponentTestResult componentTestResult) {
      Iterable $this$map$iv = componentTestResult.actuatorTestResults;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         ActuatorTestResult it = (ActuatorTestResult)item$iv$iv;
         Collection var13 = destination$iv$iv;
         int $i$a$$map$ComponentTestResult$1 = 0;
         var13.add(it.getDeepCopy());
      }

      return (List)destination$iv$iv;
   }

   @Nullable
   public final ActuatorTestResult getTestResult(@NotNull ActuatorTestStepId actuatorTestStepId, @Nullable DeviceIdentifier deviceId) {
      Intrinsics.checkNotNullParameter(actuatorTestStepId, "actuatorTestStepId");
      Iterable $this$firstOrNull$iv = this.actuatorTestResults;
      int $i$f$firstOrNull = 0;
      Iterator var5 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (!var5.hasNext()) {
            var10000 = null;
            break;
         }

         Object element$iv = var5.next();
         ActuatorTestResult it = (ActuatorTestResult)element$iv;
         int $i$a$$firstOrNull$ComponentTestResult$getTestResult$1 = 0;
         if (it.getStepResults().get(actuatorTestStepId) != null && (deviceId == null || Intrinsics.areEqual(it.getDeviceId(), deviceId))) {
            var10000 = element$iv;
            break;
         }
      }

      return (ActuatorTestResult)var10000;
   }

   @Nullable
   public final ActuatorTestResult getTestResult(@NotNull ActuatorTestId actuatorTestId, @Nullable DeviceIdentifier deviceId) {
      Intrinsics.checkNotNullParameter(actuatorTestId, "actuatorTestId");
      Iterable $this$firstOrNull$iv = this.actuatorTestResults;
      int $i$f$firstOrNull = 0;
      Iterator var5 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (!var5.hasNext()) {
            var10000 = null;
            break;
         }

         Object element$iv = var5.next();
         ActuatorTestResult it = (ActuatorTestResult)element$iv;
         int $i$a$$firstOrNull$ComponentTestResult$getTestResult$2 = 0;
         if (it.getActuatorTestId() == actuatorTestId && (deviceId == null || Intrinsics.areEqual(it.getDeviceId(), deviceId))) {
            var10000 = element$iv;
            break;
         }
      }

      return (ActuatorTestResult)var10000;
   }
}
