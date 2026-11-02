package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004",
   d2 = {"Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResultHelper;", "", "()V", "Companion", "bdp-domain"}
)
@ExperimentalUnsignedTypes
public final class ComponentTestResultHelper {
   @NotNull
   public static final ComponentTestResultHelper.Companion Companion = new ComponentTestResultHelper.Companion(null);

   @JvmStatic
   @JvmOverloads
   @NotNull
   public static final ComponentTestResultList createComponentTestResultList(
      @NotNull ComponentTestList componentTestList, @NotNull Function1<? super ComponentTest, ComponentTestResult> createComponentTestResult
   ) {
      return Companion.createComponentTestResultList(componentTestList, createComponentTestResult);
   }

   @JvmStatic
   @NotNull
   public static final ComponentTestResult createComponentTestResult(@NotNull ComponentTest componentTest) {
      return Companion.createComponentTestResult(componentTest);
   }

   @JvmStatic
   @NotNull
   public static final ComponentTestResultList addResultsToList(
      @NotNull ComponentTestResultList componentTestResultList, @NotNull List<ComponentTestResult> testResultsToAdd
   ) {
      return Companion.addResultsToList(componentTestResultList, testResultsToAdd);
   }

   @JvmStatic
   @JvmOverloads
   @NotNull
   public static final ComponentTestResultList createComponentTestResultList(@NotNull ComponentTestList componentTestList) {
      return Companion.createComponentTestResultList(componentTestList);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J&\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u0013H\u0007J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResultHelper$Companion;",
            "",
            "()V",
            "addResultsToList",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResultList;",
            "componentTestResultList",
            "testResultsToAdd",
            "",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResult;",
            "createActuatorTestResult",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestResult;",
            "actuatorTest",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTest;",
            "createComponentTestResult",
            "componentTest",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTest;",
            "createComponentTestResultList",
            "componentTestList",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestList;",
            "Lkotlin/Function1;",
            "mergeActuatorTestResultsOfComponentTestResult",
            "oldTestResult",
            "newTestResult",
            "bdp-domain"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @JvmOverloads
      @NotNull
      public final ComponentTestResultList createComponentTestResultList(
         @NotNull ComponentTestList componentTestList, @NotNull Function1<? super ComponentTest, ComponentTestResult> createComponentTestResult
      ) {
         Intrinsics.checkNotNullParameter(componentTestList, "componentTestList");
         Intrinsics.checkNotNullParameter(createComponentTestResult, "createComponentTestResult");
         Iterable $this$map$iv = componentTestList.getAllComponentTests();
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            ComponentTest it = (ComponentTest)item$iv$iv;
            Collection destination = destination$iv$iv;
            destination.add((ComponentTestResult)createComponentTestResult.invoke(it));
         }

         List resultList = (List)destination$iv$iv;
         return new ComponentTestResultList(resultList);
      }

      public static ComponentTestResultList createComponentTestResultList$default(
         ComponentTestResultHelper.Companion this$0, ComponentTestList componentTestList, Function1 createComponentTestResult, int mask, Object marker
      ) {
         if ((mask & 2) != 0) {
            createComponentTestResult = new ComponentTestResultHelper.Companion.createComponentTestResultList$1(ComponentTestResultHelper.Companion);
         }

         return this$0.createComponentTestResultList(componentTestList, createComponentTestResult);
      }

      @JvmStatic
      @NotNull
      public final ComponentTestResult createComponentTestResult(@NotNull ComponentTest componentTest) {
         Intrinsics.checkNotNullParameter(componentTest, "componentTest");
         Iterable $this$map$iv = componentTest.getActuatorTests();
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            ActuatorTest it = (ActuatorTest)item$iv$iv;
            Collection destination = destination$iv$iv;
            destination.add(ComponentTestResultHelper.Companion.createActuatorTestResult(it));
         }

         List testResults = (List)destination$iv$iv;
         return new ComponentTestResult(componentTest.getComponent(), testResults);
      }

      private final ActuatorTestResult createActuatorTestResult(ActuatorTest actuatorTest) {
         Iterable $this$associate$iv = actuatorTest.getSteps();
         int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
         Iterable $this$associateTo$iv$iv = $this$associate$iv;
         Map destination$iv$iv = new LinkedHashMap(capacity$iv);

         for (Object element$iv$iv : $this$associateTo$iv$iv) {
            Map destination = destination$iv$iv;
            ActuatorTestStep it = (ActuatorTestStep)element$iv$iv;
            Pair stepIdAndResult = new Pair<>(it.getId(), ActuatorTestStepResult.NOT_TESTED);
            destination.put(stepIdAndResult.getFirst(), stepIdAndResult.getSecond());
         }

         Map stepResults = destination$iv$iv;
         return new ActuatorTestResult(actuatorTest.getId(), stepResults, null, null, actuatorTest.getTypeVariant(), actuatorTest.getDeviceId());
      }

      @JvmStatic
      @NotNull
      public final ComponentTestResultList addResultsToList(
         @NotNull ComponentTestResultList componentTestResultList, @NotNull List<ComponentTestResult> testResultsToAdd
      ) {
         Intrinsics.checkNotNullParameter(componentTestResultList, "componentTestResultList");
         Intrinsics.checkNotNullParameter(testResultsToAdd, "testResultsToAdd");
         ArrayList newList = new ArrayList();
         Iterable $this$map$iv = testResultsToAdd;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            ComponentTestResult newTestResults = (ComponentTestResult)item$iv$iv;
            Collection destination = destination$iv$iv;
            destination.add(newTestResults.getComponent());
         }

         List newComponents = (List)destination$iv$iv;
         $this$map$iv = componentTestResultList.getAllResults();

         for (Object element$iv : $this$map$iv) {
            ComponentTestResult previousTestResults = (ComponentTestResult)element$iv;
            if (!newComponents.contains(previousTestResults.getComponent())) {
               newList.add(previousTestResults);
            }
         }

         $this$map$iv = testResultsToAdd;

         for (Object element$iv : $this$map$iv) {
            ComponentTestResult resultToAdd = (ComponentTestResult)element$iv;
            Component component = resultToAdd.getComponent();
            List newTestResults = componentTestResultList.getAllResults();
            Iterator iterator = newTestResults.iterator();

            Object foundComponentTestResult;
            while (true) {
               if (!iterator.hasNext()) {
                  foundComponentTestResult = null;
                  break;
               }

               Object element$ivx = iterator.next();
               ComponentTestResult it = (ComponentTestResult)element$ivx;
               if (Intrinsics.areEqual(it.getComponent(), resultToAdd.getComponent())) {
                  foundComponentTestResult = element$ivx;
                  break;
               }
            }

            ComponentTestResult matchingOldComponentTestResult = (ComponentTestResult)foundComponentTestResult;
            if (matchingOldComponentTestResult != null) {
               newTestResults = ComponentTestResultHelper.Companion.mergeActuatorTestResultsOfComponentTestResult(matchingOldComponentTestResult, resultToAdd);
               newList.add(new ComponentTestResult(component, newTestResults));
            } else {
               newList.add(resultToAdd);
            }
         }

         return new ComponentTestResultList(newList);
      }

      private final List<ActuatorTestResult> mergeActuatorTestResultsOfComponentTestResult(ComponentTestResult oldTestResult, ComponentTestResult newTestResult) {
         List newList = new ArrayList();
         List oldTestResults = oldTestResult.getActuatorTestResults();
         List newTestResults = newTestResult.getActuatorTestResults();
         Iterable $this$filter$iv = newTestResults;
         Iterable $this$filterTo$iv$iv = $this$filter$iv;
         var destination$iv$iv = new ArrayList();

         for (Object element$iv$iv : $this$filterTo$iv$iv) {
            ActuatorTestResult newResult = (ActuatorTestResult)element$iv$iv;
            var $this$none$iv = oldTestResults;
            boolean noMatchingOldTestResult;
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
               noMatchingOldTestResult = true;
            } else {
               Iterator oldResultIterator = $this$none$iv.iterator();

               while (true) {
                  if (!oldResultIterator.hasNext()) {
                     noMatchingOldTestResult = true;
                     break;
                  }

                  Object element$iv = oldResultIterator.next();
                  ActuatorTestResult oldResult = (ActuatorTestResult)element$iv;
                  if (newResult.getActuatorTestId() == oldResult.getActuatorTestId() && Intrinsics.areEqual(newResult.getDeviceId(), oldResult.getDeviceId())) {
                     noMatchingOldTestResult = false;
                     break;
                  }
               }
            }

            if (noMatchingOldTestResult) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List newTestResultsToTake = (List)destination$iv$iv;
         newList.addAll(oldTestResults);
         newList.addAll(newTestResultsToTake);
         return newList;
      }

      @JvmStatic
      @JvmOverloads
      @NotNull
      public final ComponentTestResultList createComponentTestResultList(@NotNull ComponentTestList componentTestList) {
         Intrinsics.checkNotNullParameter(componentTestList, "componentTestList");
         return createComponentTestResultList$default(this, componentTestList, null, 2, null);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Funktionsreferenz Companion::createComponentTestResult (fehlte im Decompilat)
      static final class createComponentTestResultList$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
         createComponentTestResultList$1(Object p0) {
            super(1, p0, com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResultHelper.Companion.class, "createComponentTestResult", "createComponentTestResult(Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTest;)Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResult;", 0);
         }

         public final com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResult invoke(com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTest p0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
            return ((com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResultHelper.Companion)this.receiver).createComponentTestResult(p0);
         }

         // Brückenmethode wie im Kotlin-Bytecode
         public Object invoke(Object p1) {
            return this.invoke((com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTest)p1);
         }
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
