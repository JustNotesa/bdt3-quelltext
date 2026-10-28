package com.bosch.ebike.diagnostic.data.softwareupdate;

import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0014BO\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0007\u00a2\u0006\u0002\u0010\u000bJ&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\rJ\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0010H\u0002R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
         "",
         "componentsAtStart",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "componentsAtStartInApplication",
         "coreComponents",
         "",
         "blacklistedComponents",
         "providedArtifacts",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlanEntry;",
         "(Ljava/util/Set;Ljava/util/Set;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V",
         "overallState",
         "",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/ComponentPlanState;",
         "components",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;",
         "stateOfComponent",
         "component",
         "componentInformation",
         "Factory",
         "domain-bike"
   }
)
public final class UpdatePlan {
   @NotNull
   private final Set<IbdUpdateComponentId> componentsAtStart;
   @NotNull
   private final Set<IbdUpdateComponentId> componentsAtStartInApplication;
   @NotNull
   private final List<IbdUpdateComponentId> coreComponents;
   @NotNull
   private final List<IbdUpdateComponentId> blacklistedComponents;
   @NotNull
   private final List<UpdatePlanEntry<?>> providedArtifacts;

   public UpdatePlan(
      @NotNull Set<? extends IbdUpdateComponentId> componentsAtStart,
      @NotNull Set<? extends IbdUpdateComponentId> componentsAtStartInApplication,
      @NotNull List<? extends IbdUpdateComponentId> coreComponents,
      @NotNull List<? extends IbdUpdateComponentId> blacklistedComponents,
      @NotNull List<? extends UpdatePlanEntry<?>> providedArtifacts
   ) {
      super();
      Intrinsics.checkNotNullParameter(componentsAtStart, "componentsAtStart");
      Intrinsics.checkNotNullParameter(componentsAtStartInApplication, "componentsAtStartInApplication");
      Intrinsics.checkNotNullParameter(coreComponents, "coreComponents");
      Intrinsics.checkNotNullParameter(blacklistedComponents, "blacklistedComponents");
      Intrinsics.checkNotNullParameter(providedArtifacts, "providedArtifacts");
      this.componentsAtStart = (Set)componentsAtStart;
      this.componentsAtStartInApplication = (Set)componentsAtStartInApplication;
      this.coreComponents = (List)coreComponents;
      this.blacklistedComponents = (List)blacklistedComponents;
      this.providedArtifacts = (List)providedArtifacts;
   }

   @NotNull
   public final Map<IbdUpdateComponentId, ComponentPlanState> overallState(@NotNull Map<IbdUpdateComponentId, ? extends BikeUpdateComponentInfo> components) {
      Intrinsics.checkNotNullParameter(components, "components");
      Iterable $this$associateWith$iv = SetsKt.minus(this.componentsAtStart, components.keySet());
      int $i$f$associateWith = 0;
      Map result$iv = new LinkedHashMap(
         RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16)
      );
      Iterable $this$associateWithTo$iv$iv = $this$associateWith$iv;
      int $i$f$associateWithTo = 0;

      for (Object element$iv$iv : $this$associateWithTo$iv$iv) {
         Map var10000 = result$iv;
         IbdUpdateComponentId $this$associateByTo$iv$iv$iv = (IbdUpdateComponentId)element$iv$iv;
         Object var22 = element$iv$iv;
         Map var21 = var10000;
         int $i$a$$associateWith$UpdatePlan$overallState$missingComponents$1 = 0;
         ComponentPlanState var23 = ComponentPlanState.MISSING;
         var21.put(var22, var23);
      }

      Map missingComponents = result$iv;
      Iterable $this$associateWith$ivx = CollectionsKt.minus(this.coreComponents, this.componentsAtStartInApplication);
      int $i$f$associateWithx = 0;
      LinkedHashMap result$ivx = new LinkedHashMap(
         RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$ivx, 10)), 16)
      );
      Iterable $this$associateWithTo$iv$ivx = $this$associateWith$ivx;
      int $i$f$associateWithTox = 0;

      for (Object element$iv$iv : $this$associateWithTo$iv$ivx) {
         Map var48 = result$ivx;
         IbdUpdateComponentId var39 = (IbdUpdateComponentId)element$iv$iv;
         Object var44 = element$iv$iv;
         Map var42 = var48;
         int $i$a$$associateWith$UpdatePlan$overallState$missingCoreComponents$1 = 0;
         ComponentPlanState var46 = ComponentPlanState.CORE_COMPONENT_NOT_CONFIGURED;
         var42.put(var44, var46);
      }

      Map missingCoreComponents = result$ivx;
      result$iv = components;
      int $i$f$mapValues = 0;
      Map var32 = result$iv;
      Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(result$iv.size()));
      int $i$f$mapValuesTo = 0;
      Iterable $this$associateByTo$iv$iv$iv = var32.entrySet();
      int $i$f$associateByTo = 0;

      for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
         Entry it$iv$iv = (Entry)element$iv$iv$iv;
         Map var15 = destination$iv$iv;
         int $i$a$$associateByTo$MapsKt__MapsKt$mapValuesTo$1$iv$iv = 0;
         Object var10001 = it$iv$iv.getKey();
         Entry var17 = (Entry)element$iv$iv$iv;
         Object var45 = var10001;
         Map var43 = var15;
         int $i$a$$mapValues$UpdatePlan$overallState$knownComponentStates$1 = 0;
         IbdUpdateComponentId c = (IbdUpdateComponentId)var17.getKey();
         BikeUpdateComponentInfo i = (BikeUpdateComponentInfo)var17.getValue();
         ComponentPlanState var47 = this.stateOfComponent(c, i);
         var43.put(var45, var47);
      }

      Map knownComponentStates = destination$iv$iv;
      return MapsKt.plus(MapsKt.plus(missingComponents, knownComponentStates), missingCoreComponents);
   }

   private final ComponentPlanState stateOfComponent(IbdUpdateComponentId component, BikeUpdateComponentInfo componentInformation) {
      boolean var53;
      BikeUpdateComponentInfo isAdded = componentInformation;
      label143:
      if (isAdded instanceof BikeUpdateComponentInfoBes2) {
         Iterable $this$all$iv = this.providedArtifacts;
         int $i$f$filterIsInstance = 0;
         Iterable $this$filterTo$iv$iv = $this$all$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterIsInstanceTo = 0;

         for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (element$iv$iv instanceof IUpdatePlanEntryBes2) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$all$iv = (Iterable & List)destination$iv$iv;
         $i$f$filterIsInstance = 0;
         $this$filterTo$iv$iv = $this$all$iv;
         destination$iv$iv = new ArrayList();
         $i$f$filterIsInstanceTo = 0;

         for (Object element$iv$iv : $this$filterTo$iv$iv) {
            IUpdatePlanEntryBes2 it = (IUpdatePlanEntryBes2)element$iv$iv;
            int $i$a$$filter$UpdatePlan$stateOfComponent$isUpToDate$matchingArtifacts$1 = 0;
            if (it.isApplicable(component, (BikeUpdateComponentInfoBes2)componentInformation)) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List matchingArtifacts = (List)destination$iv$iv;
         if (!matchingArtifacts.isEmpty()) {
            $this$all$iv = matchingArtifacts;
            $i$f$filterIsInstance = 0;
            if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
               var53 = true;
            } else {
               Iterator var29 = $this$all$iv.iterator();

               while (true) {
                  if (!var29.hasNext()) {
                     var53 = true;
                     break;
                  }

                  Object element$iv = var29.next();
                  IUpdatePlanEntryBes2 it = (IUpdatePlanEntryBes2)element$iv;
                  int $i$a$$all$UpdatePlan$stateOfComponent$isUpToDate$1 = 0;
                  if (!it.isUpToDate((BikeUpdateComponentInfoBes2)componentInformation)) {
                     var53 = false;
                     break;
                  }
               }
            }

            if (var53) {
               var53 = true;
               break label143;
            }
         }

         var53 = false;
      } else {
         label148: {
            if (!(isAdded instanceof BikeUpdateComponentInfoBes3)) {
               throw new NoWhenBranchMatchedException();
            }

            Iterable $this$all$iv = this.providedArtifacts;
            int $i$f$filterIsInstance = 0;
            Iterable var30 = $this$all$iv;
            var destination$iv$iv = new ArrayList();
            int $i$f$filterIsInstanceTo = 0;

            for (Object element$iv$iv : var30) {
               if (element$iv$iv instanceof IUpdatePlanEntryBes3) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            $this$all$iv = (Iterable & List)destination$iv$iv;
            $i$f$filterIsInstance = 0;
            var30 = $this$all$iv;
            destination$iv$iv = new ArrayList();
            $i$f$filterIsInstanceTo = 0;

            for (Object element$iv$iv : var30) {
               IUpdatePlanEntryBes3 it = (IUpdatePlanEntryBes3)element$iv$iv;
               int $i$a$$filter$UpdatePlan$stateOfComponent$isUpToDate$matchingArtifacts$2 = 0;
               if (it.isApplicable(component, (BikeUpdateComponentInfoBes3)componentInformation)) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            List matchingArtifacts = (List)destination$iv$iv;
            if (!matchingArtifacts.isEmpty()) {
               $this$all$iv = matchingArtifacts;
               $i$f$filterIsInstance = 0;
               if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                  var53 = true;
               } else {
                  Iterator var32 = $this$all$iv.iterator();

                  while (true) {
                     if (!var32.hasNext()) {
                        var53 = true;
                        break;
                     }

                     Object element$iv = var32.next();
                     IUpdatePlanEntryBes3 it = (IUpdatePlanEntryBes3)element$iv;
                     int $i$a$$all$UpdatePlan$stateOfComponent$isUpToDate$2 = 0;
                     if (!it.isUpToDate((BikeUpdateComponentInfoBes3)componentInformation)) {
                        var53 = false;
                        break;
                     }
                  }
               }

               if (var53) {
                  var53 = true;
                  break label148;
               }
            }

            var53 = false;
         }
      }

      boolean isUpToDate = var53;
      boolean isAddedx = !this.componentsAtStart.contains(component);
      boolean isBlacklisted = this.blacklistedComponents.contains(component);
      return isBlacklisted && isAddedx
         ? ComponentPlanState.ADDITIONAL_COMPONENT_NOT_CONFIGURED
         : (
            isUpToDate && isAddedx
               ? ComponentPlanState.ADDED_BUT_UP_TO_DATE
               : (isUpToDate ? ComponentPlanState.UP_TO_DATE : (isAddedx ? ComponentPlanState.ADDED_OUT_OF_DATE : ComponentPlanState.OUT_OF_DATE))
         );
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan$Factory;",
            "",
            "()V",
            "constructIbd",
            "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
            "componentsAtStart",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
            "componentsAtStartInApplication",
            "coreComponents",
            "",
            "blacklistedComponents",
            "domain-bike"
      }
   )
   public static final class Factory {
      @NotNull
      public static final UpdatePlan.Factory INSTANCE = new UpdatePlan.Factory();

      private Factory() {
      }

      @NotNull
      public final UpdatePlan constructIbd(
         @NotNull Set<? extends IbdUpdateComponentId> componentsAtStart,
         @NotNull Set<? extends IbdUpdateComponentId> componentsAtStartInApplication,
         @NotNull List<? extends IbdUpdateComponentId> coreComponents,
         @NotNull List<? extends IbdUpdateComponentId> blacklistedComponents
      ) {
         Intrinsics.checkNotNullParameter(componentsAtStart, "componentsAtStart");
         Intrinsics.checkNotNullParameter(componentsAtStartInApplication, "componentsAtStartInApplication");
         Intrinsics.checkNotNullParameter(coreComponents, "coreComponents");
         Intrinsics.checkNotNullParameter(blacklistedComponents, "blacklistedComponents");
         UpdatePlanEntry[] var5 = new UpdatePlanEntry[]{new IbdUpdateAllOkBes2(componentsAtStart), new IbdUpdateAllOkBes3(componentsAtStart)};
         return new UpdatePlan(componentsAtStart, componentsAtStartInApplication, coreComponents, blacklistedComponents, (List)(CollectionsKt.listOf(var5)));
      }
   }
}
