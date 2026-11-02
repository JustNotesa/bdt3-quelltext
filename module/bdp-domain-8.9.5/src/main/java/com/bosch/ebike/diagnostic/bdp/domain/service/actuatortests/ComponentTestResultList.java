package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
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
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000\u00a2\u0006\u0002\u0010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResultList;",
         "",
         "componentTestResultList",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResultList;)V",
         "componentTestResults",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResult;",
         "(Ljava/util/List;)V",
         "getAllResults",
         "getComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "getTestResult",
         "component",
         "bdp-domain"
   }
)
public final class ComponentTestResultList {
   @NotNull
   private final List<ComponentTestResult> componentTestResults;

   public ComponentTestResultList(@NotNull List<ComponentTestResult> componentTestResults) {
      super();
      Intrinsics.checkNotNullParameter(componentTestResults, "componentTestResults");
      this.componentTestResults = componentTestResults;
   }

   public ComponentTestResultList(@NotNull ComponentTestResultList componentTestResultList) {
      this(init$args(componentTestResultList));
   }

   private static List<ComponentTestResult> init$args(ComponentTestResultList componentTestResultList) {
      Intrinsics.checkNotNullParameter(componentTestResultList, "componentTestResultList");
      Iterable $this$map$iv = componentTestResultList.componentTestResults;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         ComponentTestResult it = (ComponentTestResult)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(new ComponentTestResult(it));
      }

      return (List<ComponentTestResult>)destination$iv$iv;
   }

   @NotNull
   public final Collection<Component> getComponents() {
      Iterable $this$map$iv = this.componentTestResults;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         ComponentTestResult it = (ComponentTestResult)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(it.getComponent());
      }

      return destination$iv$iv;
   }

   @Nullable
   public final ComponentTestResult getTestResult(@NotNull Component component) {
      Intrinsics.checkNotNullParameter(component, "component");
      Iterable $this$firstOrNull$iv = this.componentTestResults;
      Iterator iterator = $this$firstOrNull$iv.iterator();

      Object foundResult;
      while (true) {
         if (iterator.hasNext()) {
            Object element$iv = iterator.next();
            ComponentTestResult it = (ComponentTestResult)element$iv;
            if (!Intrinsics.areEqual(it.getComponent(), component)) {
               continue;
            }

            foundResult = element$iv;
            break;
         }

         foundResult = null;
         break;
      }

      return (ComponentTestResult)foundResult;
   }

   @NotNull
   public final List<ComponentTestResult> getAllResults() {
      return this.componentTestResults;
   }
}
