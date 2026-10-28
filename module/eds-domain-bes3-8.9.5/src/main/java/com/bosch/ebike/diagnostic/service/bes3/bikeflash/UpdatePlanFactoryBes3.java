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
      Factory var14 = Factory.INSTANCE;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component p0 = (Bes3Component)item$iv$iv;
         Collection var15 = destination$iv$iv;
         int $i$a$$map$UpdatePlanFactoryBes3$constructIbdBes3$1 = 0;
         var15.add(new IbdUpdateComponentIdBes3(p0));
      }

      Set var10001 = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
      $this$map$iv = componentsAtStartInApplication;
      Set var49 = var10001;
      var14 = var14;
      $i$f$map = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component var40 = (Bes3Component)item$iv$iv;
         Collection var16 = destination$iv$iv;
         int $i$a$$map$UpdatePlanFactoryBes3$constructIbdBes3$2 = 0;
         var16.add(new IbdUpdateComponentIdBes3(var40));
      }

      List var52 = (List)destination$iv$iv;
      Set var10002 = CollectionsKt.toSet(var52);
      $this$map$iv = coreComponents;
      Set var53 = var10002;
      var49 = var49;
      var14 = var14;
      $i$f$map = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component var41 = (Bes3Component)item$iv$iv;
         Collection var17 = destination$iv$iv;
         int $i$a$$map$UpdatePlanFactoryBes3$constructIbdBes3$3 = 0;
         var17.add(new IbdUpdateComponentIdBes3(var41));
      }

      List var55 = (List)destination$iv$iv;
      $this$map$iv = blacklistedComponents;
      var55 = var55;
      Set var54 = var53;
      var49 = var49;
      var14 = var14;
      $i$f$map = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component var42 = (Bes3Component)item$iv$iv;
         Collection var18 = destination$iv$iv;
         int $i$a$$map$UpdatePlanFactoryBes3$constructIbdBes3$4 = 0;
         var18.add(new IbdUpdateComponentIdBes3(var42));
      }

      List var57 = (List)destination$iv$iv;
      return var14.constructIbd(var49, var54, var55, var57);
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
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component it = (Bes3Component)item$iv$iv;
         Collection var15 = destination$iv$iv;
         int $i$a$$map$UpdatePlanFactoryBes3$constructOemBes3$1 = 0;
         var15.add(new IbdUpdateComponentIdBes3(it));
      }

      Set var10000 = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
      $this$map$iv = componentsAtStartInApplication;
      Set var61 = var10000;
      $i$f$map = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component var53 = (Bes3Component)item$iv$iv;
         Collection var16 = destination$iv$iv;
         int $i$a$$map$UpdatePlanFactoryBes3$constructOemBes3$2 = 0;
         var16.add(new IbdUpdateComponentIdBes3(var53));
      }

      Set var10001 = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
      $this$map$iv = coreComponents;
      Set var65 = var10001;
      var61 = var61;
      $i$f$map = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component var54 = (Bes3Component)item$iv$iv;
         Collection var17 = destination$iv$iv;
         int $i$a$$map$UpdatePlanFactoryBes3$constructOemBes3$3 = 0;
         var17.add(new IbdUpdateComponentIdBes3(var54));
      }

      List var68 = (List)destination$iv$iv;
      $this$map$iv = blacklistedComponents;
      var68 = var68;
      var65 = var65;
      var61 = var61;
      $i$f$map = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component var55 = (Bes3Component)item$iv$iv;
         Collection var18 = destination$iv$iv;
         int $i$a$$map$UpdatePlanFactoryBes3$constructOemBes3$4 = 0;
         var18.add(new IbdUpdateComponentIdBes3(var55));
      }

      List var71 = (List)destination$iv$iv;
      $this$map$iv = firmwares;
      var71 = var71;
      var68 = var68;
      var65 = var65;
      var61 = var61;
      $i$f$map = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Firmware var56 = (Firmware)item$iv$iv;
         Collection var19 = destination$iv$iv;
         int $i$a$$map$UpdatePlanFactoryBes3$constructOemBes3$5 = 0;
         var19.add(
            new UpdatePlanEntryBes3(
               new Semver(var56.getMinimumRequiredOemSoftwareVersion()),
               new Semver(var56.getHardwareSoftwareVersion()),
               new Regex(Bike.convertProductCodeToRegex(var56.getProductCode()))
            )
         );
      }

      List var73 = (List)destination$iv$iv;
      List var20 = var73;
      List var21 = var71;
      List var22 = var68;
      Set var23 = var65;
      Set var24 = var61;
      return new UpdatePlan(var24, var23, var22, var21, var20);
   }
}
