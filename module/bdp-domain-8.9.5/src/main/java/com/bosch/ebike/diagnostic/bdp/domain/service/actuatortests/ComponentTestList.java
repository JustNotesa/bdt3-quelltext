package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005B\u0019\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0007\u00a2\u0006\u0002\u0010\tJ\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0007H\u00c2\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0007H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\bJ\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestList;",
         "",
         "testList",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTest;",
         "(Ljava/util/List;)V",
         "componentTests",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "(Ljava/util/Map;)V",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "getAllComponentTests",
         "getComponents",
         "getTestForComponent",
         "component",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-domain"
   }
)
public final class ComponentTestList {
   @NotNull
   private final Map<Component, ComponentTest> componentTests;

   public ComponentTestList(@NotNull Map<Component, ComponentTest> componentTests) {
      super();
      Intrinsics.checkNotNullParameter(componentTests, "componentTests");
      this.componentTests = componentTests;
   }

   public ComponentTestList(@NotNull List<ComponentTest> testList) {
      this(init$args(testList));
   }

   private static Map init$args(List<ComponentTest> testList) {
      Intrinsics.checkNotNullParameter(testList, "testList");
      Iterable $this$associateBy$iv = testList;
      int $i$f$associateBy = 0;
      int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
      Iterable $this$associateByTo$iv$iv = $this$associateBy$iv;
      Map destination$iv$iv = new LinkedHashMap(capacity$iv);
      int $i$f$associateByTo = 0;

      for (Object element$iv$iv : $this$associateByTo$iv$iv) {
         ComponentTest it = (ComponentTest)element$iv$iv;
         Map var13 = destination$iv$iv;
         int $i$a$$associateBy$ComponentTestList$1 = 0;
         var13.put(it.getComponent(), element$iv$iv);
      }

      return destination$iv$iv;
   }

   @Nullable
   public final ComponentTest getTestForComponent(@NotNull Component component) {
      Intrinsics.checkNotNullParameter(component, "component");
      return this.componentTests.get(component);
   }

   @NotNull
   public final List<Component> getComponents() {
      return CollectionsKt.toList(this.componentTests.keySet());
   }

   @NotNull
   public final List<ComponentTest> getAllComponentTests() {
      return CollectionsKt.toList(this.componentTests.values());
   }

   private final Map<Component, ComponentTest> component1() {
      return this.componentTests;
   }

   @NotNull
   public final ComponentTestList copy(@NotNull Map<Component, ComponentTest> componentTests) {
      Intrinsics.checkNotNullParameter(componentTests, "componentTests");
      return new ComponentTestList(componentTests);
   }

   public static ComponentTestList copy$default(ComponentTestList var0, Map var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.componentTests;
      }

      return var0.copy(var1);
   }

   @NotNull
   @Override
   public String toString() {
      return "ComponentTestList(componentTests=" + this.componentTests + ")";
   }

   @Override
   public int hashCode() {
      return this.componentTests.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof ComponentTestList var2) ? false : Intrinsics.areEqual(this.componentTests, var2.componentTests);
      }
   }
}
