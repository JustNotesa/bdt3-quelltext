package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IdentityDeviceIdentifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004",
   d2 = {"Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestHelper;", "", "()V", "Companion", "bdp-domain"}
)
public final class ComponentTestHelper {
   @NotNull
   public static final ComponentTestHelper.Companion Companion = new ComponentTestHelper.Companion(null);

   @JvmStatic
   @NotNull
   public static final List<ComponentTest> getNewComponentTests(@NotNull ComponentTestList componentTestList, @NotNull List<ComponentTest> addedComponentTests) {
      return Companion.getNewComponentTests(componentTestList, addedComponentTests);
   }

   @JvmStatic
   @NotNull
   public static final ComponentTestList mergeAddedTestsToCurrentList(
      @NotNull ComponentTestList currentComponentTests, @NotNull List<ComponentTest> newTestList
   ) {
      return Companion.mergeAddedTestsToCurrentList(currentComponentTests, newTestList);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rH\u0002J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u001e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007\u00a8\u0006\u0014",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestHelper$Companion;",
            "",
            "()V",
            "getNewComponentTests",
            "",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTest;",
            "componentTestList",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestList;",
            "addedComponentTests",
            "isNewActuatorTest",
            "",
            "existingComponentTests",
            "actuatorTest",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTest;",
            "mergeActuatorTestsOfComponentTests",
            "oldTest",
            "newTest",
            "mergeAddedTestsToCurrentList",
            "currentComponentTests",
            "newTestList",
            "bdp-domain"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @NotNull
      public final List<ComponentTest> getNewComponentTests(@NotNull ComponentTestList componentTestList, @NotNull List<ComponentTest> addedComponentTests) {
         Intrinsics.checkNotNullParameter(componentTestList, "componentTestList");
         Intrinsics.checkNotNullParameter(addedComponentTests, "addedComponentTests");
         List newComponentTests = new ArrayList();

         for (ComponentTest componentTest : addedComponentTests) {
            ComponentTest existingComponentTests = componentTestList.getTestForComponent(componentTest.getComponent());
            if (existingComponentTests != null) {
               List actuatorTests = new ArrayList();
               Iterable $this$forEach$iv = componentTest.getActuatorTests();
               int $i$f$forEach = 0;

               for (Object element$iv : $this$forEach$iv) {
                  ActuatorTest it = (ActuatorTest)element$iv;
                  int $i$a$$forEach$ComponentTestHelper$Companion$getNewComponentTests$1 = 0;
                  if (ComponentTestHelper.Companion.isNewActuatorTest(existingComponentTests, it)) {
                     actuatorTests.add(it);
                  }
               }

               if (!actuatorTests.isEmpty()) {
                  newComponentTests.add(new ComponentTest(componentTest.getComponent(), actuatorTests));
               }
            } else {
               newComponentTests.add(componentTest);
            }
         }

         return newComponentTests;
      }

      private final boolean isNewActuatorTest(ComponentTest existingComponentTests, ActuatorTest actuatorTest) {
         DeviceIdentifier deviceId = actuatorTest.getDeviceId() instanceof IdentityDeviceIdentifier ? null : actuatorTest.getDeviceId();
         return (existingComponentTests != null ? existingComponentTests.getActuatorTestWithId(actuatorTest.getId(), deviceId) : null) == null;
      }

      @JvmStatic
      @NotNull
      public final ComponentTestList mergeAddedTestsToCurrentList(@NotNull ComponentTestList currentComponentTests, @NotNull List<ComponentTest> newTestList) {
         Intrinsics.checkNotNullParameter(currentComponentTests, "currentComponentTests");
         Intrinsics.checkNotNullParameter(newTestList, "newTestList");
         List testsForCurrentComponents = currentComponentTests.getAllComponentTests();
         ArrayList oldTestList = new ArrayList(testsForCurrentComponents);
         ArrayList resultTestList = new ArrayList();
         Iterable $this$map$iv = newTestList;
         int $i$f$map = 0;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            ComponentTest it = (ComponentTest)item$iv$iv;
            Collection var19 = destination$iv$iv;
            int $i$a$$map$ComponentTestHelper$Companion$mergeAddedTestsToCurrentList$componentsOfNewTests$1 = 0;
            var19.add(it.getComponent());
         }

         List componentsOfNewTests = (List)destination$iv$iv;
         $this$map$iv = oldTestList;
         $i$f$map = 0;

         for (Object element$iv : $this$map$iv) {
            ComponentTest oldComponentTest = (ComponentTest)element$iv;
            int $i$a$$forEach$ComponentTestHelper$Companion$mergeAddedTestsToCurrentList$1 = 0;
            if (!componentsOfNewTests.contains(oldComponentTest.getComponent())) {
               resultTestList.add(oldComponentTest);
            }
         }

         $this$map$iv = newTestList;
         $i$f$map = 0;

         for (Object element$iv : $this$map$iv) {
            ComponentTest it = (ComponentTest)element$iv;
            int $i$a$$forEach$ComponentTestHelper$Companion$mergeAddedTestsToCurrentList$2 = 0;
            Iterable var32 = oldTestList;
            Iterator var33 = var32.iterator();

            Object var10000;
            while (true) {
               if (!var33.hasNext()) {
                  var10000 = null;
                  break;
               }

               Object var34 = var33.next();
               ComponentTest oldComponentTest = (ComponentTest)var34;
               int $i$a$$find$ComponentTestHelper$Companion$mergeAddedTestsToCurrentList$2$matchingOldComponentTest$1 = 0;
               if (Intrinsics.areEqual(oldComponentTest.getComponent(), it.getComponent())) {
                  var10000 = var34;
                  break;
               }
            }

            ComponentTest matchingOldComponentTest = (ComponentTest)var10000;
            if (matchingOldComponentTest != null) {
               resultTestList.add(
                  new ComponentTest(
                     matchingOldComponentTest.getComponent(), ComponentTestHelper.Companion.mergeActuatorTestsOfComponentTests(matchingOldComponentTest, it)
                  )
               );
            } else {
               resultTestList.add(it);
            }
         }

         return new ComponentTestList(resultTestList);
      }

      private final List<ActuatorTest> mergeActuatorTestsOfComponentTests(ComponentTest oldTest, ComponentTest newTest) {
         List newList = new ArrayList();
         List oldActuatorTests = oldTest.getActuatorTests();
         List newActuatorTests = newTest.getActuatorTests();
         Iterable $this$filter$iv = newActuatorTests;
         int $i$f$filter = 0;
         Iterable $this$filterTo$iv$iv = $this$filter$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterTo = 0;

         for (Object element$iv$iv : $this$filterTo$iv$iv) {
            ActuatorTest newActuatorTest = (ActuatorTest)element$iv$iv;
            int $i$a$$filter$ComponentTestHelper$Companion$mergeActuatorTestsOfComponentTests$newTestsToTake$1 = 0;
            var $this$none$iv = oldActuatorTests;
            int $i$f$none = 0;
            boolean var10000;
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
               var10000 = true;
            } else {
               Iterator var18 = $this$none$iv.iterator();

               while (true) {
                  if (!var18.hasNext()) {
                     var10000 = true;
                     break;
                  }

                  Object element$iv = var18.next();
                  ActuatorTest oldActuatorTest = (ActuatorTest)element$iv;
                  int $i$a$$none$ComponentTestHelper$Companion$mergeActuatorTestsOfComponentTests$newTestsToTake$1$1 = 0;
                  if (newActuatorTest.getId() == oldActuatorTest.getId() && Intrinsics.areEqual(newActuatorTest.getDeviceId(), oldActuatorTest.getDeviceId())) {
                     var10000 = false;
                     break;
                  }
               }
            }

            if (var10000) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List newTestsToTake = (List)destination$iv$iv;
         newList.addAll(oldActuatorTests);
         newList.addAll(newTestsToTake);
         return newList;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
