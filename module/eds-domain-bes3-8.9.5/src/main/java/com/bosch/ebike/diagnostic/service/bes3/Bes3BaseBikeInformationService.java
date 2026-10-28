package com.bosch.ebike.diagnostic.service.bes3;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BasAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp1Adapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp2Adapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp3Adapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BcmAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BduAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BhuAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BikeAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BrcAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3ComponentAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BduApplicationWithName;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BduAssistMode;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.OemSpeedSourceConfiguration;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.PowerPortsConfigurable;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfigurationEnum;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3OemBikeLightConfiguration;
import com.bosch.ebike.diagnostic.service.bes3.data.SpeedSourceLegacyConverter;
import com.bosch.ebike.diagnostic.service.bes3.data.TimeFormatLegacyConverter;
import com.bosch.ebike.diagnostic.service.bes3.data.UnitSystemLegacyConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 /2\u00020\u0001:\u0001/BO\b\u0013\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014B]\b\u0004\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0018J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020!J\b\u0010\"\u001a\u00020#H\u0002J\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160%J\u0018\u0010'\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160%J\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160%J\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160%J\u0010\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020,2\b\b\u0002\u0010+\u001a\u00020,J\u0010\u0010.\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,H\u0002R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00060",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BaseBikeInformationService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BikeAdapter;",
         "brc",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;",
         "bdu",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BduAdapter;",
         "bbp1",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp1Adapter;",
         "bbp2",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp2Adapter;",
         "bbp3",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp3Adapter;",
         "bas",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BasAdapter;",
         "bhu",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BhuAdapter;",
         "bcm",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BcmAdapter;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BikeAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BduAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp1Adapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp2Adapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp3Adapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BasAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BhuAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BcmAdapter;)V",
         "additionalDependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "(Ljava/util/List;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BikeAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BduAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp1Adapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp2Adapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp3Adapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BasAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BhuAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BcmAdapter;)V",
         "allMessageBusAdapters",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3ComponentAdapter;",
         "doInit",
         "",
         "getAdapter",
         "forComponent",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
         "getComponentAdapter",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "getConnectModuleReadiness",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/EConnectModuleReadiness;",
         "getMessageBusComponents",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "getMessageBusComponentsConnected",
         "getMessageBusComponentsConnectedInApplication",
         "getMessageBusComponentsConnectedInBootloader",
         "readLightConfiguration",
         "data",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "readOemConfiguration",
         "readPortConfigurationValues",
         "Companion",
         "eds-domain-bes3"
   }
)
public class Bes3BaseBikeInformationService extends AbstractService {
   @NotNull
   public static final Bes3BaseBikeInformationService.Companion Companion = new Bes3BaseBikeInformationService.Companion(null);
   @NotNull
   private final Bes3BikeAdapter bike;
   @NotNull
   private final Bes3BrcAdapter brc;
   @NotNull
   private final Bes3BduAdapter bdu;
   @NotNull
   private final Bes3Bbp1Adapter bbp1;
   @NotNull
   private final Bes3Bbp2Adapter bbp2;
   @NotNull
   private final Bes3Bbp3Adapter bbp3;
   @NotNull
   private final Bes3BasAdapter bas;
   @NotNull
   private final Bes3BhuAdapter bhu;
   @NotNull
   private final Bes3BcmAdapter bcm;
   @NotNull
   private final List<Bes3ComponentAdapter> allMessageBusAdapters;

   protected Bes3BaseBikeInformationService(
      @NotNull List<? extends IService> additionalDependencies,
      @NotNull Bes3BikeAdapter bike,
      @NotNull Bes3BrcAdapter brc,
      @NotNull Bes3BduAdapter bdu,
      @NotNull Bes3Bbp1Adapter bbp1,
      @NotNull Bes3Bbp2Adapter bbp2,
      @NotNull Bes3Bbp3Adapter bbp3,
      @NotNull Bes3BasAdapter bas,
      @NotNull Bes3BhuAdapter bhu,
      @NotNull Bes3BcmAdapter bcm
   ) {
      super(buildDependencies(additionalDependencies, bike, brc, bdu, bbp1, bbp2, bbp3, bas, bhu, bcm));
      this.bike = bike;
      this.brc = brc;
      this.bdu = bdu;
      this.bbp1 = bbp1;
      this.bbp2 = bbp2;
      this.bbp3 = bbp3;
      this.bas = bas;
      this.bhu = bhu;
      this.bcm = bcm;
      Bes3ComponentAdapter[] var11 = new Bes3ComponentAdapter[]{this.brc, this.bdu, this.bbp1, this.bbp2, this.bbp3, this.bhu, this.bas, this.bcm};
      this.allMessageBusAdapters = CollectionsKt.listOf(var11);
   }

   // REKONSTRUIERT aus Bytecode: die Prüfungen und das Zusammenstellen der Abhängigkeiten passieren
   // im Original vor dem Aufruf des Super-Konstruktors; in Java muss super() der erste Ausdruck sein,
   // deshalb wandert der komplette Block in diese Hilfsmethode.
   private static List<IService> buildDependencies(
      List<? extends IService> additionalDependencies,
      Bes3BikeAdapter bike,
      Bes3BrcAdapter brc,
      Bes3BduAdapter bdu,
      Bes3Bbp1Adapter bbp1,
      Bes3Bbp2Adapter bbp2,
      Bes3Bbp3Adapter bbp3,
      Bes3BasAdapter bas,
      Bes3BhuAdapter bhu,
      Bes3BcmAdapter bcm
   ) {
      Intrinsics.checkNotNullParameter(additionalDependencies, "additionalDependencies");
      Intrinsics.checkNotNullParameter(bike, "bike");
      Intrinsics.checkNotNullParameter(brc, "brc");
      Intrinsics.checkNotNullParameter(bdu, "bdu");
      Intrinsics.checkNotNullParameter(bbp1, "bbp1");
      Intrinsics.checkNotNullParameter(bbp2, "bbp2");
      Intrinsics.checkNotNullParameter(bbp3, "bbp3");
      Intrinsics.checkNotNullParameter(bas, "bas");
      Intrinsics.checkNotNullParameter(bhu, "bhu");
      Intrinsics.checkNotNullParameter(bcm, "bcm");
      return CollectionsKt.plus(additionalDependencies, CollectionsKt.listOf(new IService[]{bike, brc, bdu, bbp1, bbp2, bbp3, bas, bhu, bcm}));
   }

   @Inject
   private Bes3BaseBikeInformationService(
      Bes3BikeAdapter bike,
      Bes3BrcAdapter brc,
      Bes3BduAdapter bdu,
      Bes3Bbp1Adapter bbp1,
      Bes3Bbp2Adapter bbp2,
      Bes3Bbp3Adapter bbp3,
      Bes3BasAdapter bas,
      Bes3BhuAdapter bhu,
      Bes3BcmAdapter bcm
   ) {
      this(CollectionsKt.emptyList(), bike, brc, bdu, bbp1, bbp2, bbp3, bas, bhu, bcm);
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public final Bes3ComponentAdapter getAdapter(@NotNull Bes3Component forComponent) {
      Intrinsics.checkNotNullParameter(forComponent, "forComponent");
      Bes3Component var2 = forComponent;
      Bes3ComponentAdapter var10000;
      if (Intrinsics.areEqual(var2, Bes3Component.AntiLockBrakeSystem.INSTANCE)) {
         var10000 = this.bas;
      } else if (Intrinsics.areEqual(var2, Bes3Component.BatteryOne.INSTANCE)) {
         var10000 = this.bbp1;
      } else if (Intrinsics.areEqual(var2, Bes3Component.BatteryTwo.INSTANCE)) {
         var10000 = this.bbp2;
      } else if (Intrinsics.areEqual(var2, Bes3Component.BatteryThree.INSTANCE)) {
         var10000 = this.bbp3;
      } else if (Intrinsics.areEqual(var2, Bes3Component.ConnectModule.INSTANCE)) {
         var10000 = this.bcm;
      } else if (Intrinsics.areEqual(var2, Bes3Component.Display.INSTANCE)) {
         var10000 = this.bhu;
      } else if (Intrinsics.areEqual(var2, Bes3Component.Motor.INSTANCE)) {
         var10000 = this.bdu;
      } else {
         if (!Intrinsics.areEqual(var2, Bes3Component.RemoteControl.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         var10000 = this.brc;
      }

      return var10000;
   }

   @NotNull
   public final Bes3ComponentAdapter getComponentAdapter(@NotNull Component forComponent) {
      Intrinsics.checkNotNullParameter(forComponent, "forComponent");
      return this.getAdapter(Companion.toBes3Component(forComponent));
   }

   @NotNull
   public final Either<ErrorResult, List<Bes3Component>> getMessageBusComponents() {
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var17;
      try {
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$Bes3BaseBikeInformationService$getMessageBusComponents$1 = 0;
         Iterable $this$map$iv = this.allMessageBusAdapters;
         int $i$f$filter = 0;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterTo = 0;

         for (Object element$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter it = (Bes3ComponentAdapter)element$iv$iv;
            int $i$a$$filter$Bes3BaseBikeInformationService$getMessageBusComponents$1$1 = 0;
            if (it.getConnectedState().getValue().getConnected() || it.getAvailableAtSomePoint().getValue()) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$map$iv = (Iterable & List)destination$iv$iv;
         $i$f$filter = 0;
         $this$mapTo$iv$iv = $this$map$iv;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         $i$f$filterTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter var28 = (Bes3ComponentAdapter)item$iv$iv;
            Collection var16 = destination$iv$iv;
            int $i$a$$map$Bes3BaseBikeInformationService$getMessageBusComponents$1$2 = 0;
            var16.add(var28.getComponentId());
         }

         Either var31 = Either.right((List)destination$iv$iv);
         Intrinsics.checkNotNullExpressionValue(var31, "right(actual())");
         var17 = var31;
      } catch (Throwable e$iv$iv) {
         // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
         // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
         // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
         // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
         // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
         if (e$iv$iv instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String msg$iv$iv = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
            Either var30 = Either.left(new Interrupted(msg$iv$iv));
            Intrinsics.checkNotNullExpressionValue(var30, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            var17 = var30;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
            Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            var17 = var10000;
         }
      }

      return var17;
   }

   @NotNull
   public final Either<ErrorResult, List<Bes3Component>> getMessageBusComponentsConnected() {
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var17;
      try {
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$Bes3BaseBikeInformationService$getMessageBusComponentsConnected$1 = 0;
         Iterable $this$filter$iv = this.allMessageBusAdapters;
         int $i$f$filter = 0;
         Iterable $this$mapTo$iv$iv = $this$filter$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterTo = 0;

         for (Object element$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter it = (Bes3ComponentAdapter)element$iv$iv;
            int $i$a$$filter$Bes3BaseBikeInformationService$getMessageBusComponentsConnected$1$1 = 0;
            if (it.getConnectedState().getValue().getConnected()) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filter$iv = (Iterable & List)destination$iv$iv;
         $i$f$filter = 0;
         $this$mapTo$iv$iv = $this$filter$iv;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filter$iv, 10));
         $i$f$filterTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter var28 = (Bes3ComponentAdapter)item$iv$iv;
            Collection var16 = destination$iv$iv;
            int $i$a$$map$Bes3BaseBikeInformationService$getMessageBusComponentsConnected$1$2 = 0;
            var16.add(var28.getComponentId());
         }

         Either var31 = Either.right((List)destination$iv$iv);
         Intrinsics.checkNotNullExpressionValue(var31, "right(actual())");
         var17 = var31;
      } catch (Throwable e$iv$iv) {
         // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
         // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
         // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
         // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
         // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
         if (e$iv$iv instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String msg$iv$iv = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
            Either var30 = Either.left(new Interrupted(msg$iv$iv));
            Intrinsics.checkNotNullExpressionValue(var30, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            var17 = var30;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
            Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            var17 = var10000;
         }
      }

      return var17;
   }

   @NotNull
   public final Either<ErrorResult, List<Bes3Component>> getMessageBusComponentsConnectedInApplication() {
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var17;
      try {
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$Bes3BaseBikeInformationService$getMessageBusComponentsConnectedInApplication$1 = 0;
         Iterable $this$filter$iv = this.allMessageBusAdapters;
         int $i$f$filter = 0;
         Iterable $this$mapTo$iv$iv = $this$filter$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterTo = 0;

         for (Object element$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter it = (Bes3ComponentAdapter)element$iv$iv;
            int $i$a$$filter$Bes3BaseBikeInformationService$getMessageBusComponentsConnectedInApplication$1$1 = 0;
            if (it.getConnectedState().getValue() == EConnectedState.APPLICATION) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filter$iv = (Iterable & List)destination$iv$iv;
         $i$f$filter = 0;
         $this$mapTo$iv$iv = $this$filter$iv;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filter$iv, 10));
         $i$f$filterTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter var28 = (Bes3ComponentAdapter)item$iv$iv;
            Collection var16 = destination$iv$iv;
            int $i$a$$map$Bes3BaseBikeInformationService$getMessageBusComponentsConnectedInApplication$1$2 = 0;
            var16.add(var28.getComponentId());
         }

         Either var31 = Either.right((List)destination$iv$iv);
         Intrinsics.checkNotNullExpressionValue(var31, "right(actual())");
         var17 = var31;
      } catch (Throwable e$iv$iv) {
         // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
         // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
         // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
         // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
         // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
         if (e$iv$iv instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String msg$iv$iv = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
            Either var30 = Either.left(new Interrupted(msg$iv$iv));
            Intrinsics.checkNotNullExpressionValue(var30, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            var17 = var30;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
            Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            var17 = var10000;
         }
      }

      return var17;
   }

   @NotNull
   public final Either<ErrorResult, List<Bes3Component>> getMessageBusComponentsConnectedInBootloader() {
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var17;
      try {
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$Bes3BaseBikeInformationService$getMessageBusComponentsConnectedInBootloader$1 = 0;
         Iterable $this$filter$iv = this.allMessageBusAdapters;
         int $i$f$filter = 0;
         Iterable $this$mapTo$iv$iv = $this$filter$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterTo = 0;

         for (Object element$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter it = (Bes3ComponentAdapter)element$iv$iv;
            int $i$a$$filter$Bes3BaseBikeInformationService$getMessageBusComponentsConnectedInBootloader$1$1 = 0;
            if (it.getConnectedState().getValue() == EConnectedState.BOOTLOADER) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filter$iv = (Iterable & List)destination$iv$iv;
         $i$f$filter = 0;
         $this$mapTo$iv$iv = $this$filter$iv;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filter$iv, 10));
         $i$f$filterTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter var28 = (Bes3ComponentAdapter)item$iv$iv;
            Collection var16 = destination$iv$iv;
            int $i$a$$map$Bes3BaseBikeInformationService$getMessageBusComponentsConnectedInBootloader$1$2 = 0;
            var16.add(var28.getComponentId());
         }

         Either var31 = Either.right((List)destination$iv$iv);
         Intrinsics.checkNotNullExpressionValue(var31, "right(actual())");
         var17 = var31;
      } catch (Throwable e$iv$iv) {
         // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
         // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
         // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
         // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
         // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
         if (e$iv$iv instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String msg$iv$iv = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
            Either var30 = Either.left(new Interrupted(msg$iv$iv));
            Intrinsics.checkNotNullExpressionValue(var30, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            var17 = var30;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
            Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            var17 = var10000;
         }
      }

      return var17;
   }

   @NotNull
   public final ConfigurationData readOemConfiguration(@NotNull ConfigurationData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      data.setDisplayLanguage(this.brc.getLanguage().getValue());
      data.setTimeFormat(TimeFormatLegacyConverter.INSTANCE.toMessageBus(this.brc.getTimeFormat().getValue()));
      data.setLengthUnit(UnitSystemLegacyConverter.INSTANCE.toMessageBus(this.brc.getUnits().getValue()));
      data.setConnectModuleReadiness(this.getConnectModuleReadiness());
      Double var10000 = this.bdu.getMaximumGearRatio().getValue();
      if (var10000 != null) {
         Double p0 = var10000;
         int $i$a$$let$Bes3BaseBikeInformationService$readOemConfiguration$1 = 0;
         data.setMaxGearTransmissionRatio(p0);
      }

      OemSpeedSourceConfiguration var56 = this.bdu.getOemSpeedSourceConfiguration().getValue();
      if (var56 != null) {
         OemSpeedSourceConfiguration it = var56;
         int $i$a$$let$Bes3BaseBikeInformationService$readOemConfiguration$2 = 0;
         data.setSpeedSource(SpeedSourceLegacyConverter.INSTANCE.toMessageBus(it.getSpeedSource()));
         data.setSecondSpeedSource(SpeedSourceLegacyConverter.INSTANCE.toMessageBus(it.getSecondSpeedSource()));
      }

      ConfigurationData var57 = data;
      BikeCategoryEnum var10001;
      label85: {
         var57 = data;
         Bes3BikeCategory $this$map$iv = this.bdu.getBikeCategory().getValue();
         if ($this$map$iv != null) {
            BikeCategoryEnum $i$f$map = $this$map$iv.toMessageBus();
            if ($i$f$map != null) {
               BikeCategoryEnum var24 = $i$f$map;
               BikeCategoryEnum var36 = var24;
               ConfigurationData var12 = data;
               int $i$a$$also$Bes3BaseBikeInformationService$readOemConfiguration$3 = 0;
               data.setBikeCategoryChecksum(Bike.INSTANCE.calculateBikeCategoryChecksum(var36));
               var57 = var12;
               var10001 = var24;
               break label85;
            }
         }

         var10001 = null;
      }

      var57.setBikeCategory(var10001);
      BduApplicationWithName var58 = this.bdu.getRegioSpeedApplicationAvailable().getValue();
      if (var58 != null) {
         BduApplicationWithName it = var58;
         int $i$a$$let$Bes3BaseBikeInformationService$readOemConfiguration$4 = 0;
         data.setRegioSpeedId(it.getConfigId());
      }

      BduApplicationWithName var59 = this.bdu.getGearshiftApplicationAvailable().getValue();
      if (var59 != null) {
         BduApplicationWithName it = var59;
         int $i$a$$let$Bes3BaseBikeInformationService$readOemConfiguration$5 = 0;
         data.setGearshiftTypeId(it.getConfigId());
      }

      this.readLightConfiguration(data);
      data.setProductionSite(this.bdu.getOemManufacturingLocation().getValue());
      ConfigurationData var60 = data;
      Double var67 = this.bdu.getRearWheelCircumferenceOem().getValue();
      Double var68;
      if (var67 != null) {
         Double var15 = var67;
         double var27 = var15.doubleValue();
         ConfigurationData var48 = data;
         int $i$a$$also$Bes3BaseBikeInformationService$readOemConfiguration$6 = 0;
         data.setRearWheelCircumferenceChecksum(Bike.INSTANCE.calculateRearWheelCircumferenceChecksum(var27));
         var60 = var48;
         var68 = var15;
      } else {
         var68 = null;
      }

      var60.setRearWheelCircumferenceOem(var68);
      BduApplicationWithName var69 = this.bdu.getProductApplicationAvailable().getValue();
      data.setProductApplicationId(var69 != null ? var69.getConfigId() : null);
      Iterable var14 = this.bdu.getAssistModes().getValue();
      ConfigurationData var49 = data;
      int $i$f$map = 0;
      Iterable var28 = var14;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var14, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : var28) {
         BduAssistMode bikeAssistMode = (BduAssistMode)item$iv$iv;
         Collection var13 = destination$iv$iv;
         int $i$a$$map$Bes3BaseBikeInformationService$readOemConfiguration$7 = 0;
         AssistModeData result = new AssistModeData();
         result.setName(bikeAssistMode.getLongName());
         result.setIdInProductionContainer(bikeAssistMode.getConfigId());
         result.setShortName(bikeAssistMode.getShortName());
         result.setStrength(bikeAssistMode.getStrength());
         result.setVersion(bikeAssistMode.getConfigVersion());
         result.setAvailableOnBike(true);
         result.setAvailableOnBrc(bikeAssistMode.getAvailableOnBrc());
         var13.add(result);
      }

      var49.setAssistModes(CollectionsKt.toSet(destination$iv$iv));
      data.setAssistModesConfigurableIbd(!this.bdu.getAddingAssistModesLocked().getValue());
      data.setAbsBuiltIn(this.bdu.getFrontAntiLockBrakeSystemConfigured().getValue());
      data.setRangeExtenderReadiness(this.bdu.getRangeExtenderReady().getValue());
      this.readPortConfigurationValues(data);
      ConfigurationData var61 = data;
      String var70 = this.bas.getAbsCalibration().getValue();
      String var71;
      if (var70 != null) {
         String var17 = var70;
         String var29 = var17;
         var49 = data;
         int $i$a$$also$Bes3BaseBikeInformationService$readOemConfiguration$8 = 0;
         data.setAbsCalibrationChecksum(Bike.INSTANCE.getChecksum(var29));
         var61 = var49;
         var71 = var17;
      } else {
         var71 = null;
      }

      var61.setAbsCalibration(var71);
      ConfigurationData var62 = data;
      String var72 = this.bas.getFrontBrakeFoundation().getValue();
      String var73;
      if (var72 != null) {
         String var18 = var72;
         String var30 = var18;
         var49 = data;
         int $i$a$$also$Bes3BaseBikeInformationService$readOemConfiguration$9 = 0;
         data.setFrontBrakeDiscCalliperChecksum(Bike.INSTANCE.getChecksum(var30));
         var62 = var49;
         var73 = var18;
      } else {
         var73 = null;
      }

      var62.setFrontBrakeDiscCalliper(var73);
      ConfigurationData var63 = data;
      Integer var74 = this.bas.getFrontBrakeDiscDiameter().getValue();
      Integer var75;
      if (var74 != null) {
         Integer var19 = var74;
         int var31 = var19.intValue();
         var49 = data;
         int $i$a$$also$Bes3BaseBikeInformationService$readOemConfiguration$10 = 0;
         data.setFrontBrakeDiscDiameterChecksum(Bike.INSTANCE.getChecksum((short)var31));
         var63 = var49;
         var75 = var19;
      } else {
         var75 = null;
      }

      var63.setFrontBrakeDiscDiameter(var75);
      ConfigurationData var64 = data;
      Double var76 = this.bas.getFrontWheelCircumference().getValue();
      Double var77;
      if (var76 != null) {
         Double var20 = var76;
         double var32 = var20.doubleValue();
         var49 = data;
         $i$f$mapTo = 0;
         data.setFrontWheelCircumferenceChecksum(Bike.INSTANCE.calculateFrontWheelCircumferenceChecksum(var32));
         var64 = var49;
         var77 = var20;
      } else {
         var77 = null;
      }

      var64.setFrontWheelCircumference(var77);
      ConfigurationData var65 = data;
      Integer var78 = this.bas.getBrakeHoseLengthFromFrontAbsToCaliper().getValue();
      Integer var79;
      if (var78 != null) {
         Integer var21 = var78;
         int var33 = var21.intValue();
         var49 = data;
         int $i$a$$also$Bes3BaseBikeInformationService$readOemConfiguration$12 = 0;
         data.setBrakeHoseLengthFromCaliperChecksum(Bike.INSTANCE.getChecksum((short)var33));
         var65 = var49;
         var79 = var21;
      } else {
         var79 = null;
      }

      var65.setBrakeHoseLengthFromCaliper(var79);
      ConfigurationData var66 = data;
      Integer var80 = this.bas.getBrakeHoseLengthFromMasterCylinderToFrontAbs().getValue();
      Integer var81;
      if (var80 != null) {
         Integer var22 = var80;
         int var34 = var22.intValue();
         var49 = data;
         int $i$a$$also$Bes3BaseBikeInformationService$readOemConfiguration$13 = 0;
         data.setBrakeHoseLengthFromMasterCylinderChecksum(Bike.INSTANCE.getChecksum((short)var34));
         var66 = var49;
         var81 = var22;
      } else {
         var81 = null;
      }

      var66.setBrakeHoseLengthFromMasterCylinder(var81);
      return data;
   }

   public static ConfigurationData readOemConfiguration$default(Bes3BaseBikeInformationService var0, ConfigurationData var1, int var2, Object var3) {
      if (var3 != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readOemConfiguration");
      }

      if ((var2 & 1) != 0) {
         var1 = new ConfigurationData();
      }

      return var0.readOemConfiguration(var1);
   }

   private final void readLightConfiguration(ConfigurationData data) {
      Bes3OemBikeLightConfiguration bikeConfigOem = this.bdu.getBikeLightConfigurationOem().getValue();
      if (bikeConfigOem != null) {
         data.setLightStatus(bikeConfigOem.getConfiguration().toMessageBus());
         data.setLightConfigurableIbd(bikeConfigOem.getLightConfigurable());
      }

      Bes3BikeLightConfigurationEnum var10000 = this.bdu.getBikeLightConfiguration().getValue();
      if (var10000 != null) {
         Bes3BikeLightConfigurationEnum it = var10000;
         int $i$a$$let$Bes3BaseBikeInformationService$readLightConfiguration$1 = 0;
         data.setLightStatus(it.toMessageBus());
      }

      if (bikeConfigOem != null ? bikeConfigOem.getLightConfigurable() : false) {
         data.setLightAttached(this.bdu.getBikeLightAvailable().getValue());
      } else {
         data.setLightAttached(data.getLightStatus() != BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF);
      }

      Double var7 = this.bdu.getBikeLightPower().getValue();
      if (var7 != null) {
         double it = var7.doubleValue();
         int $i$a$$let$Bes3BaseBikeInformationService$readLightConfiguration$2 = 0;
         data.setLightPower(it);
      }
   }

   private final void readPortConfigurationValues(ConfigurationData data) {
      if (Bike.hasMultiPurposePort(this.bdu.getProductCode().getValue())) {
         data.setMultiPurposePortConfigurableIbd(this.bdu.getMultiPurposePortConfigurableIbd().getValue());
         data.setMultiPurposePortStatus(this.bdu.getMultiPurposePortStatus().getValue());
      } else {
         data.setLowPowerPortStatus(PowerPortStatus.Companion.of(this.bdu.getLowPowerPortActive().getValue()));
         data.setHighPowerPortStatus(PowerPortStatus.Companion.of(this.bdu.getHighPowerPortActive().getValue()));
         PowerPortsConfigurable var10000 = this.bdu.getPowerPortsConfigurable().getValue();
         if (var10000 != null) {
            PowerPortsConfigurable it = var10000;
            int $i$a$$let$Bes3BaseBikeInformationService$readPortConfigurationValues$1 = 0;
            data.setLowPowerPortConfigurableIbd(it.getLppConfigurable());
            data.setHighPowerPortConfigurableIbd(it.getHppConfigurable());
         }
      }
   }

   private final EConnectModuleReadiness getConnectModuleReadiness() {
      boolean isConnectModuleReady = this.bdu.getConnectModuleReady().getValue();
      EConnectedState[] var3 = new EConnectedState[]{EConnectedState.APPLICATION, EConnectedState.BOOTLOADER};
      boolean isConnectModuleConnected = CollectionsKt.listOf(var3).contains(this.bcm.getConnectedState().getValue());
      return EConnectModuleReadiness.Companion.fromBooleans(isConnectModuleReady, isConnectModuleConnected);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BaseBikeInformationService$Companion;",
            "",
            "()V",
            "convertProductCodeToRegex",
            "Lkotlin/text/Regex;",
            "productCodePattern",
            "",
            "toBes3Component",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "toComponent",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes3Component toBes3Component(@NotNull Component it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Component var2 = it;
         Bes3Component var10000;
         if (Intrinsics.areEqual(var2, RemoteControl.INSTANCE)) {
            var10000 = Bes3Component.RemoteControl.INSTANCE;
         } else if (Intrinsics.areEqual(var2, AntiLockBrakeSystem.INSTANCE)) {
            var10000 = Bes3Component.AntiLockBrakeSystem.INSTANCE;
         } else if (Intrinsics.areEqual(var2, Components.INSTANCE.Battery(0))) {
            var10000 = Bes3Component.BatteryOne.INSTANCE;
         } else if (Intrinsics.areEqual(var2, Components.INSTANCE.Battery(1))) {
            var10000 = Bes3Component.BatteryTwo.INSTANCE;
         } else if (Intrinsics.areEqual(var2, Components.INSTANCE.Battery(2))) {
            var10000 = Bes3Component.BatteryThree.INSTANCE;
         } else if (Intrinsics.areEqual(var2, ConnectModule.INSTANCE)) {
            var10000 = Bes3Component.ConnectModule.INSTANCE;
         } else if (Intrinsics.areEqual(var2, DriveUnit.INSTANCE)) {
            var10000 = Bes3Component.Motor.INSTANCE;
         } else {
            if (!Intrinsics.areEqual(var2, HeadUnit.INSTANCE)) {
               String var3 = "Won't be implemented: " + it + ".toBes3Component()";
               throw new NotImplementedError("An operation is not implemented: " + var3);
            }

            var10000 = Bes3Component.Display.INSTANCE;
         }

         return var10000;
      }

      @NotNull
      public final Component toComponent(@NotNull Bes3Component it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Bes3Component var2 = it;
         Component var10000;
         if (Intrinsics.areEqual(var2, Bes3Component.AntiLockBrakeSystem.INSTANCE)) {
            var10000 = AntiLockBrakeSystem.INSTANCE;
         } else if (Intrinsics.areEqual(var2, Bes3Component.BatteryOne.INSTANCE)) {
            var10000 = Components.INSTANCE.Battery(0);
         } else if (Intrinsics.areEqual(var2, Bes3Component.BatteryTwo.INSTANCE)) {
            var10000 = Components.INSTANCE.Battery(1);
         } else if (Intrinsics.areEqual(var2, Bes3Component.BatteryThree.INSTANCE)) {
            var10000 = Components.INSTANCE.Battery(2);
         } else if (Intrinsics.areEqual(var2, Bes3Component.ConnectModule.INSTANCE)) {
            var10000 = ConnectModule.INSTANCE;
         } else if (Intrinsics.areEqual(var2, Bes3Component.Display.INSTANCE)) {
            var10000 = HeadUnit.INSTANCE;
         } else if (Intrinsics.areEqual(var2, Bes3Component.Motor.INSTANCE)) {
            var10000 = DriveUnit.INSTANCE;
         } else {
            if (!Intrinsics.areEqual(var2, Bes3Component.RemoteControl.INSTANCE)) {
               throw new NoWhenBranchMatchedException();
            }

            var10000 = RemoteControl.INSTANCE;
         }

         return var10000;
      }

      @NotNull
      public final Regex convertProductCodeToRegex(@NotNull String productCodePattern) {
         Intrinsics.checkNotNullParameter(productCodePattern, "productCodePattern");
         return new Regex(
            KotlinBruecke.StringsKt_replace$default(
               KotlinBruecke.StringsKt_replace$default(productCodePattern, "X", ".", false, 4, null), "x", ".", false, 4, null
            )
         );
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
