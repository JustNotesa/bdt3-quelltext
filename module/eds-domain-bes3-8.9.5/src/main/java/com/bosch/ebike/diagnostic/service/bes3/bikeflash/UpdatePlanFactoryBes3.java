package com.bosch.ebike.diagnostic.service.bes3.bikeflash;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlanEntryBes3;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan.Factory;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006JL\u0010\u000b\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/UpdatePlanFactoryBes3;",
         "",
         "()V",
         "constructIbdBes3",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
         "componentsAtStart",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
         "componentsAtStartInApplication",
         "coreComponents",
         "blacklistedComponents",
         "constructOemBes3",
         "firmwares",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Firmware;",
         "eds-domain-bes3"
   }
)
public final class UpdatePlanFactoryBes3 {
   @NotNull
   public static final UpdatePlanFactoryBes3 INSTANCE = new UpdatePlanFactoryBes3();

   private UpdatePlanFactoryBes3() {
   }

   @NotNull
   public final UpdatePlan constructIbdBes3(
      @NotNull Set<? extends Bes3Component> componentsAtStart,
      @NotNull Set<? extends Bes3Component> componentsAtStartInApplication,
      @NotNull Set<? extends Bes3Component> coreComponents,
      @NotNull Set<? extends Bes3Component> blacklistedComponents
   ) {
      Intrinsics.checkNotNullParameter(componentsAtStart, "componentsAtStart");
      Intrinsics.checkNotNullParameter(componentsAtStartInApplication, "componentsAtStartInApplication");
      Intrinsics.checkNotNullParameter(coreComponents, "coreComponents");
      Intrinsics.checkNotNullParameter(blacklistedComponents, "blacklistedComponents");
      Iterable $this$map$iv = componentsAtStart;
      Factory factory = Factory.INSTANCE;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component p0 = (Bes3Component)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(new IbdUpdateComponentIdBes3(p0));
      }

      Set componentsAtStartIdsRaw = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
      $this$map$iv = componentsAtStartInApplication;
      Set componentsAtStartIds = componentsAtStartIdsRaw;
      factory = factory;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component component = (Bes3Component)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(new IbdUpdateComponentIdBes3(component));
      }

      List componentsAtStartInApplicationList = (List)destination$iv$iv;
      Set componentsAtStartInApplicationIdsRaw = CollectionsKt.toSet(componentsAtStartInApplicationList);
      $this$map$iv = coreComponents;
      Set componentsAtStartInApplicationIds = componentsAtStartInApplicationIdsRaw;
      componentsAtStartIds = componentsAtStartIds;
      factory = factory;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component component = (Bes3Component)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(new IbdUpdateComponentIdBes3(component));
      }

      List coreComponentIds = (List)destination$iv$iv;
      $this$map$iv = blacklistedComponents;
      coreComponentIds = coreComponentIds;
      Set componentsAtStartInApplicationIdsCopy = componentsAtStartInApplicationIds;
      componentsAtStartIds = componentsAtStartIds;
      factory = factory;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component component = (Bes3Component)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(new IbdUpdateComponentIdBes3(component));
      }

      List blacklistedComponentIds = (List)destination$iv$iv;
      return factory.constructIbd(componentsAtStartIds, componentsAtStartInApplicationIdsCopy, coreComponentIds, blacklistedComponentIds);
   }

   @NotNull
   public final UpdatePlan constructOemBes3(
      @NotNull Set<? extends Bes3Component> componentsAtStart,
      @NotNull Set<? extends Bes3Component> componentsAtStartInApplication,
      @NotNull Set<? extends Bes3Component> coreComponents,
      @NotNull Set<? extends Bes3Component> blacklistedComponents,
      @NotNull List<? extends Firmware> firmwares
   ) {
      Intrinsics.checkNotNullParameter(componentsAtStart, "componentsAtStart");
      Intrinsics.checkNotNullParameter(componentsAtStartInApplication, "componentsAtStartInApplication");
      Intrinsics.checkNotNullParameter(coreComponents, "coreComponents");
      Intrinsics.checkNotNullParameter(blacklistedComponents, "blacklistedComponents");
      Intrinsics.checkNotNullParameter(firmwares, "firmwares");
      Iterable $this$map$iv = componentsAtStart;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component it = (Bes3Component)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(new IbdUpdateComponentIdBes3(it));
      }

      Set componentsAtStartIdsRaw = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
      $this$map$iv = componentsAtStartInApplication;
      Set componentsAtStartIds = componentsAtStartIdsRaw;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component component = (Bes3Component)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(new IbdUpdateComponentIdBes3(component));
      }

      Set componentsAtStartInApplicationIdsRaw = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
      $this$map$iv = coreComponents;
      Set componentsAtStartInApplicationIds = componentsAtStartInApplicationIdsRaw;
      componentsAtStartIds = componentsAtStartIds;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component component = (Bes3Component)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(new IbdUpdateComponentIdBes3(component));
      }

      List coreComponentIds = (List)destination$iv$iv;
      $this$map$iv = blacklistedComponents;
      coreComponentIds = coreComponentIds;
      componentsAtStartInApplicationIds = componentsAtStartInApplicationIds;
      componentsAtStartIds = componentsAtStartIds;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component component = (Bes3Component)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(new IbdUpdateComponentIdBes3(component));
      }

      List blacklistedComponentIds = (List)destination$iv$iv;
      $this$map$iv = firmwares;
      blacklistedComponentIds = blacklistedComponentIds;
      coreComponentIds = coreComponentIds;
      componentsAtStartInApplicationIds = componentsAtStartInApplicationIds;
      componentsAtStartIds = componentsAtStartIds;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Firmware firmware = (Firmware)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(
            new UpdatePlanEntryBes3(
               new Semver(firmware.getMinimumRequiredOemSoftwareVersion()),
               new Semver(firmware.getHardwareSoftwareVersion()),
               new Regex(Bike.convertProductCodeToRegex(firmware.getProductCode()))
            )
         );
      }

      List updatePlanEntries = (List)destination$iv$iv;
      List updatePlanEntriesCopy = updatePlanEntries;
      List blacklistedComponentIdsCopy = blacklistedComponentIds;
      List coreComponentIdsCopy = coreComponentIds;
      Set componentsAtStartInApplicationIdsCopy = componentsAtStartInApplicationIds;
      Set componentsAtStartIdsCopy = componentsAtStartIds;
      return new UpdatePlan(componentsAtStartIdsCopy, componentsAtStartInApplicationIdsCopy, coreComponentIdsCopy, blacklistedComponentIdsCopy, updatePlanEntriesCopy);
   }
}
