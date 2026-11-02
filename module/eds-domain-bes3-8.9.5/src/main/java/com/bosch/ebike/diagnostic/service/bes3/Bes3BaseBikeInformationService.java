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
      Bes3ComponentAdapter[] allMessageBusAdaptersArray = new Bes3ComponentAdapter[]{this.brc, this.bdu, this.bbp1, this.bbp2, this.bbp3, this.bhu, this.bas, this.bcm};
      this.allMessageBusAdapters = CollectionsKt.listOf(allMessageBusAdaptersArray);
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
      Bes3Component component = forComponent;
      Bes3ComponentAdapter adapter;
      if (Intrinsics.areEqual(component, Bes3Component.AntiLockBrakeSystem.INSTANCE)) {
         adapter = this.bas;
      } else if (Intrinsics.areEqual(component, Bes3Component.BatteryOne.INSTANCE)) {
         adapter = this.bbp1;
      } else if (Intrinsics.areEqual(component, Bes3Component.BatteryTwo.INSTANCE)) {
         adapter = this.bbp2;
      } else if (Intrinsics.areEqual(component, Bes3Component.BatteryThree.INSTANCE)) {
         adapter = this.bbp3;
      } else if (Intrinsics.areEqual(component, Bes3Component.ConnectModule.INSTANCE)) {
         adapter = this.bcm;
      } else if (Intrinsics.areEqual(component, Bes3Component.Display.INSTANCE)) {
         adapter = this.bhu;
      } else if (Intrinsics.areEqual(component, Bes3Component.Motor.INSTANCE)) {
         adapter = this.bdu;
      } else {
         if (!Intrinsics.areEqual(component, Bes3Component.RemoteControl.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         adapter = this.brc;
      }

      return adapter;
   }

   @NotNull
   public final Bes3ComponentAdapter getComponentAdapter(@NotNull Component forComponent) {
      Intrinsics.checkNotNullParameter(forComponent, "forComponent");
      return this.getAdapter(Companion.toBes3Component(forComponent));
   }

   @NotNull
   public final Either<ErrorResult, List<Bes3Component>> getMessageBusComponents() {
      AbstractService this_$iv = this;

      Either result;
      try {
         Iterable $this$map$iv = this.allMessageBusAdapters;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList();

         for (Object element$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter it = (Bes3ComponentAdapter)element$iv$iv;
            if (it.getConnectedState().getValue().getConnected() || it.getAvailableAtSomePoint().getValue()) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$map$iv = (Iterable & List)destination$iv$iv;
         $this$mapTo$iv$iv = $this$map$iv;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter adapter = (Bes3ComponentAdapter)item$iv$iv;
            Collection destination = destination$iv$iv;
            destination.add(adapter.getComponentId());
         }

         Either rightValue = Either.right((List)destination$iv$iv);
         Intrinsics.checkNotNullExpressionValue(rightValue, "right(actual())");
         result = rightValue;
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
            Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
            Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            result = interruptedResult;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
            Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
            Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            result = exceptionResult;
         }
      }

      return result;
   }

   @NotNull
   public final Either<ErrorResult, List<Bes3Component>> getMessageBusComponentsConnected() {
      AbstractService this_$iv = this;

      Either result;
      try {
         Iterable $this$filter$iv = this.allMessageBusAdapters;
         Iterable $this$mapTo$iv$iv = $this$filter$iv;
         var destination$iv$iv = new ArrayList();

         for (Object element$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter it = (Bes3ComponentAdapter)element$iv$iv;
            if (it.getConnectedState().getValue().getConnected()) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filter$iv = (Iterable & List)destination$iv$iv;
         $this$mapTo$iv$iv = $this$filter$iv;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filter$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter adapter = (Bes3ComponentAdapter)item$iv$iv;
            Collection destination = destination$iv$iv;
            destination.add(adapter.getComponentId());
         }

         Either rightValue = Either.right((List)destination$iv$iv);
         Intrinsics.checkNotNullExpressionValue(rightValue, "right(actual())");
         result = rightValue;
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
            Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
            Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            result = interruptedResult;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
            Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
            Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            result = exceptionResult;
         }
      }

      return result;
   }

   @NotNull
   public final Either<ErrorResult, List<Bes3Component>> getMessageBusComponentsConnectedInApplication() {
      AbstractService this_$iv = this;

      Either result;
      try {
         Iterable $this$filter$iv = this.allMessageBusAdapters;
         Iterable $this$mapTo$iv$iv = $this$filter$iv;
         var destination$iv$iv = new ArrayList();

         for (Object element$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter it = (Bes3ComponentAdapter)element$iv$iv;
            if (it.getConnectedState().getValue() == EConnectedState.APPLICATION) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filter$iv = (Iterable & List)destination$iv$iv;
         $this$mapTo$iv$iv = $this$filter$iv;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filter$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter adapter = (Bes3ComponentAdapter)item$iv$iv;
            Collection destination = destination$iv$iv;
            destination.add(adapter.getComponentId());
         }

         Either rightValue = Either.right((List)destination$iv$iv);
         Intrinsics.checkNotNullExpressionValue(rightValue, "right(actual())");
         result = rightValue;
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
            Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
            Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            result = interruptedResult;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
            Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
            Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            result = exceptionResult;
         }
      }

      return result;
   }

   @NotNull
   public final Either<ErrorResult, List<Bes3Component>> getMessageBusComponentsConnectedInBootloader() {
      AbstractService this_$iv = this;

      Either result;
      try {
         Iterable $this$filter$iv = this.allMessageBusAdapters;
         Iterable $this$mapTo$iv$iv = $this$filter$iv;
         var destination$iv$iv = new ArrayList();

         for (Object element$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter it = (Bes3ComponentAdapter)element$iv$iv;
            if (it.getConnectedState().getValue() == EConnectedState.BOOTLOADER) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filter$iv = (Iterable & List)destination$iv$iv;
         $this$mapTo$iv$iv = $this$filter$iv;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filter$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Bes3ComponentAdapter adapter = (Bes3ComponentAdapter)item$iv$iv;
            Collection destination = destination$iv$iv;
            destination.add(adapter.getComponentId());
         }

         Either rightValue = Either.right((List)destination$iv$iv);
         Intrinsics.checkNotNullExpressionValue(rightValue, "right(actual())");
         result = rightValue;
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
            Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
            Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            result = interruptedResult;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
            Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
            Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            result = exceptionResult;
         }
      }

      return result;
   }

   @NotNull
   public final ConfigurationData readOemConfiguration(@NotNull ConfigurationData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      data.setDisplayLanguage(this.brc.getLanguage().getValue());
      data.setTimeFormat(TimeFormatLegacyConverter.INSTANCE.toMessageBus(this.brc.getTimeFormat().getValue()));
      data.setLengthUnit(UnitSystemLegacyConverter.INSTANCE.toMessageBus(this.brc.getUnits().getValue()));
      data.setConnectModuleReadiness(this.getConnectModuleReadiness());
      Double maximumGearRatio = this.bdu.getMaximumGearRatio().getValue();
      if (maximumGearRatio != null) {
         Double p0 = maximumGearRatio;
         data.setMaxGearTransmissionRatio(p0);
      }

      OemSpeedSourceConfiguration oemSpeedSourceConfiguration = this.bdu.getOemSpeedSourceConfiguration().getValue();
      if (oemSpeedSourceConfiguration != null) {
         OemSpeedSourceConfiguration it = oemSpeedSourceConfiguration;
         data.setSpeedSource(SpeedSourceLegacyConverter.INSTANCE.toMessageBus(it.getSpeedSource()));
         data.setSecondSpeedSource(SpeedSourceLegacyConverter.INSTANCE.toMessageBus(it.getSecondSpeedSource()));
      }

      ConfigurationData bikeCategoryData = data;
      BikeCategoryEnum bikeCategory;
      label85: {
         bikeCategoryData = data;
         Bes3BikeCategory $this$map$iv = this.bdu.getBikeCategory().getValue();
         if ($this$map$iv != null) {
            BikeCategoryEnum $i$f$map = $this$map$iv.toMessageBus();
            if ($i$f$map != null) {
               BikeCategoryEnum bikeCategoryMessageBus = $i$f$map;
               BikeCategoryEnum bikeCategoryValue = bikeCategoryMessageBus;
               ConfigurationData bikeCategoryChecksumData = data;
               data.setBikeCategoryChecksum(Bike.INSTANCE.calculateBikeCategoryChecksum(bikeCategoryValue));
               bikeCategoryData = bikeCategoryChecksumData;
               bikeCategory = bikeCategoryMessageBus;
               break label85;
            }
         }

         bikeCategory = null;
      }

      bikeCategoryData.setBikeCategory(bikeCategory);
      BduApplicationWithName regioSpeedApplication = this.bdu.getRegioSpeedApplicationAvailable().getValue();
      if (regioSpeedApplication != null) {
         BduApplicationWithName it = regioSpeedApplication;
         data.setRegioSpeedId(it.getConfigId());
      }

      BduApplicationWithName gearshiftApplication = this.bdu.getGearshiftApplicationAvailable().getValue();
      if (gearshiftApplication != null) {
         BduApplicationWithName it = gearshiftApplication;
         data.setGearshiftTypeId(it.getConfigId());
      }

      this.readLightConfiguration(data);
      data.setProductionSite(this.bdu.getOemManufacturingLocation().getValue());
      ConfigurationData rearWheelCircumferenceData = data;
      Double rearWheelCircumferenceOemRaw = this.bdu.getRearWheelCircumferenceOem().getValue();
      Double rearWheelCircumferenceOemValue;
      if (rearWheelCircumferenceOemRaw != null) {
         Double rearWheelCircumferenceOem = rearWheelCircumferenceOemRaw;
         double rearWheelCircumferenceOemNumber = rearWheelCircumferenceOem.doubleValue();
         ConfigurationData rearWheelCircumferenceChecksumData = data;
         data.setRearWheelCircumferenceChecksum(Bike.INSTANCE.calculateRearWheelCircumferenceChecksum(rearWheelCircumferenceOemNumber));
         rearWheelCircumferenceData = rearWheelCircumferenceChecksumData;
         rearWheelCircumferenceOemValue = rearWheelCircumferenceOem;
      } else {
         rearWheelCircumferenceOemValue = null;
      }

      rearWheelCircumferenceData.setRearWheelCircumferenceOem(rearWheelCircumferenceOemValue);
      BduApplicationWithName productApplication = this.bdu.getProductApplicationAvailable().getValue();
      data.setProductApplicationId(productApplication != null ? productApplication.getConfigId() : null);
      Iterable assistModes = this.bdu.getAssistModes().getValue();
      ConfigurationData configurationData = data;
      int $i$f$map = 0;
      Iterable assistModesIterable = assistModes;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(assistModes, 10));

      for (Object item$iv$iv : assistModesIterable) {
         BduAssistMode bikeAssistMode = (BduAssistMode)item$iv$iv;
         Collection destination = destination$iv$iv;
         AssistModeData result = new AssistModeData();
         result.setName(bikeAssistMode.getLongName());
         result.setIdInProductionContainer(bikeAssistMode.getConfigId());
         result.setShortName(bikeAssistMode.getShortName());
         result.setStrength(bikeAssistMode.getStrength());
         result.setVersion(bikeAssistMode.getConfigVersion());
         result.setAvailableOnBike(true);
         result.setAvailableOnBrc(bikeAssistMode.getAvailableOnBrc());
         destination.add(result);
      }

      configurationData.setAssistModes(CollectionsKt.toSet(destination$iv$iv));
      data.setAssistModesConfigurableIbd(!this.bdu.getAddingAssistModesLocked().getValue());
      data.setAbsBuiltIn(this.bdu.getFrontAntiLockBrakeSystemConfigured().getValue());
      data.setRangeExtenderReadiness(this.bdu.getRangeExtenderReady().getValue());
      this.readPortConfigurationValues(data);
      ConfigurationData absCalibrationData = data;
      String absCalibrationRaw = this.bas.getAbsCalibration().getValue();
      String absCalibrationValue;
      if (absCalibrationRaw != null) {
         String absCalibration = absCalibrationRaw;
         String absCalibrationChecksumValue = absCalibration;
         configurationData = data;
         data.setAbsCalibrationChecksum(Bike.INSTANCE.getChecksum(absCalibrationChecksumValue));
         absCalibrationData = configurationData;
         absCalibrationValue = absCalibration;
      } else {
         absCalibrationValue = null;
      }

      absCalibrationData.setAbsCalibration(absCalibrationValue);
      ConfigurationData frontBrakeDiscCalliperData = data;
      String frontBrakeFoundationRaw = this.bas.getFrontBrakeFoundation().getValue();
      String frontBrakeFoundationValue;
      if (frontBrakeFoundationRaw != null) {
         String frontBrakeFoundation = frontBrakeFoundationRaw;
         String frontBrakeDiscCalliperChecksumValue = frontBrakeFoundation;
         configurationData = data;
         data.setFrontBrakeDiscCalliperChecksum(Bike.INSTANCE.getChecksum(frontBrakeDiscCalliperChecksumValue));
         frontBrakeDiscCalliperData = configurationData;
         frontBrakeFoundationValue = frontBrakeFoundation;
      } else {
         frontBrakeFoundationValue = null;
      }

      frontBrakeDiscCalliperData.setFrontBrakeDiscCalliper(frontBrakeFoundationValue);
      ConfigurationData frontBrakeDiscDiameterData = data;
      Integer frontBrakeDiscDiameterRaw = this.bas.getFrontBrakeDiscDiameter().getValue();
      Integer frontBrakeDiscDiameterValue;
      if (frontBrakeDiscDiameterRaw != null) {
         Integer frontBrakeDiscDiameter = frontBrakeDiscDiameterRaw;
         int frontBrakeDiscDiameterNumber = frontBrakeDiscDiameter.intValue();
         configurationData = data;
         data.setFrontBrakeDiscDiameterChecksum(Bike.INSTANCE.getChecksum((short)frontBrakeDiscDiameterNumber));
         frontBrakeDiscDiameterData = configurationData;
         frontBrakeDiscDiameterValue = frontBrakeDiscDiameter;
      } else {
         frontBrakeDiscDiameterValue = null;
      }

      frontBrakeDiscDiameterData.setFrontBrakeDiscDiameter(frontBrakeDiscDiameterValue);
      ConfigurationData frontWheelCircumferenceData = data;
      Double frontWheelCircumferenceRaw = this.bas.getFrontWheelCircumference().getValue();
      Double frontWheelCircumferenceValue;
      if (frontWheelCircumferenceRaw != null) {
         Double frontWheelCircumference = frontWheelCircumferenceRaw;
         double frontWheelCircumferenceNumber = frontWheelCircumference.doubleValue();
         configurationData = data;
         data.setFrontWheelCircumferenceChecksum(Bike.INSTANCE.calculateFrontWheelCircumferenceChecksum(frontWheelCircumferenceNumber));
         frontWheelCircumferenceData = configurationData;
         frontWheelCircumferenceValue = frontWheelCircumference;
      } else {
         frontWheelCircumferenceValue = null;
      }

      frontWheelCircumferenceData.setFrontWheelCircumference(frontWheelCircumferenceValue);
      ConfigurationData brakeHoseLengthFromCaliperData = data;
      Integer brakeHoseLengthFromCaliperRaw = this.bas.getBrakeHoseLengthFromFrontAbsToCaliper().getValue();
      Integer brakeHoseLengthFromCaliperValue;
      if (brakeHoseLengthFromCaliperRaw != null) {
         Integer brakeHoseLengthFromCaliper = brakeHoseLengthFromCaliperRaw;
         int brakeHoseLengthFromCaliperNumber = brakeHoseLengthFromCaliper.intValue();
         configurationData = data;
         data.setBrakeHoseLengthFromCaliperChecksum(Bike.INSTANCE.getChecksum((short)brakeHoseLengthFromCaliperNumber));
         brakeHoseLengthFromCaliperData = configurationData;
         brakeHoseLengthFromCaliperValue = brakeHoseLengthFromCaliper;
      } else {
         brakeHoseLengthFromCaliperValue = null;
      }

      brakeHoseLengthFromCaliperData.setBrakeHoseLengthFromCaliper(brakeHoseLengthFromCaliperValue);
      ConfigurationData brakeHoseLengthFromMasterCylinderData = data;
      Integer brakeHoseLengthFromMasterCylinderRaw = this.bas.getBrakeHoseLengthFromMasterCylinderToFrontAbs().getValue();
      Integer brakeHoseLengthFromMasterCylinderValue;
      if (brakeHoseLengthFromMasterCylinderRaw != null) {
         Integer brakeHoseLengthFromMasterCylinder = brakeHoseLengthFromMasterCylinderRaw;
         int brakeHoseLengthFromMasterCylinderNumber = brakeHoseLengthFromMasterCylinder.intValue();
         configurationData = data;
         data.setBrakeHoseLengthFromMasterCylinderChecksum(Bike.INSTANCE.getChecksum((short)brakeHoseLengthFromMasterCylinderNumber));
         brakeHoseLengthFromMasterCylinderData = configurationData;
         brakeHoseLengthFromMasterCylinderValue = brakeHoseLengthFromMasterCylinder;
      } else {
         brakeHoseLengthFromMasterCylinderValue = null;
      }

      brakeHoseLengthFromMasterCylinderData.setBrakeHoseLengthFromMasterCylinder(brakeHoseLengthFromMasterCylinderValue);
      return data;
   }

   public static ConfigurationData readOemConfiguration$default(Bes3BaseBikeInformationService this$0, ConfigurationData data, int mask, Object marker) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readOemConfiguration");
      }

      if ((mask & 1) != 0) {
         data = new ConfigurationData();
      }

      return this$0.readOemConfiguration(data);
   }

   private final void readLightConfiguration(ConfigurationData data) {
      Bes3OemBikeLightConfiguration bikeConfigOem = this.bdu.getBikeLightConfigurationOem().getValue();
      if (bikeConfigOem != null) {
         data.setLightStatus(bikeConfigOem.getConfiguration().toMessageBus());
         data.setLightConfigurableIbd(bikeConfigOem.getLightConfigurable());
      }

      Bes3BikeLightConfigurationEnum bikeLightConfiguration = this.bdu.getBikeLightConfiguration().getValue();
      if (bikeLightConfiguration != null) {
         Bes3BikeLightConfigurationEnum it = bikeLightConfiguration;
         data.setLightStatus(it.toMessageBus());
      }

      if (bikeConfigOem != null ? bikeConfigOem.getLightConfigurable() : false) {
         data.setLightAttached(this.bdu.getBikeLightAvailable().getValue());
      } else {
         data.setLightAttached(data.getLightStatus() != BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF);
      }

      Double bikeLightPower = this.bdu.getBikeLightPower().getValue();
      if (bikeLightPower != null) {
         double it = bikeLightPower.doubleValue();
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
         PowerPortsConfigurable powerPortsConfigurable = this.bdu.getPowerPortsConfigurable().getValue();
         if (powerPortsConfigurable != null) {
            PowerPortsConfigurable it = powerPortsConfigurable;
            data.setLowPowerPortConfigurableIbd(it.getLppConfigurable());
            data.setHighPowerPortConfigurableIbd(it.getHppConfigurable());
         }
      }
   }

   private final EConnectModuleReadiness getConnectModuleReadiness() {
      boolean isConnectModuleReady = this.bdu.getConnectModuleReady().getValue();
      EConnectedState[] connectModuleStates = new EConnectedState[]{EConnectedState.APPLICATION, EConnectedState.BOOTLOADER};
      boolean isConnectModuleConnected = CollectionsKt.listOf(connectModuleStates).contains(this.bcm.getConnectedState().getValue());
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
         Component component = it;
         Bes3Component bes3Component;
         if (Intrinsics.areEqual(component, RemoteControl.INSTANCE)) {
            bes3Component = Bes3Component.RemoteControl.INSTANCE;
         } else if (Intrinsics.areEqual(component, AntiLockBrakeSystem.INSTANCE)) {
            bes3Component = Bes3Component.AntiLockBrakeSystem.INSTANCE;
         } else if (Intrinsics.areEqual(component, Components.INSTANCE.Battery(0))) {
            bes3Component = Bes3Component.BatteryOne.INSTANCE;
         } else if (Intrinsics.areEqual(component, Components.INSTANCE.Battery(1))) {
            bes3Component = Bes3Component.BatteryTwo.INSTANCE;
         } else if (Intrinsics.areEqual(component, Components.INSTANCE.Battery(2))) {
            bes3Component = Bes3Component.BatteryThree.INSTANCE;
         } else if (Intrinsics.areEqual(component, ConnectModule.INSTANCE)) {
            bes3Component = Bes3Component.ConnectModule.INSTANCE;
         } else if (Intrinsics.areEqual(component, DriveUnit.INSTANCE)) {
            bes3Component = Bes3Component.Motor.INSTANCE;
         } else {
            if (!Intrinsics.areEqual(component, HeadUnit.INSTANCE)) {
               String notImplementedMessage = "Won't be implemented: " + it + ".toBes3Component()";
               throw new NotImplementedError("An operation is not implemented: " + notImplementedMessage);
            }

            bes3Component = Bes3Component.Display.INSTANCE;
         }

         return bes3Component;
      }

      @NotNull
      public final Component toComponent(@NotNull Bes3Component it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Bes3Component bes3Component = it;
         Component component;
         if (Intrinsics.areEqual(bes3Component, Bes3Component.AntiLockBrakeSystem.INSTANCE)) {
            component = AntiLockBrakeSystem.INSTANCE;
         } else if (Intrinsics.areEqual(bes3Component, Bes3Component.BatteryOne.INSTANCE)) {
            component = Components.INSTANCE.Battery(0);
         } else if (Intrinsics.areEqual(bes3Component, Bes3Component.BatteryTwo.INSTANCE)) {
            component = Components.INSTANCE.Battery(1);
         } else if (Intrinsics.areEqual(bes3Component, Bes3Component.BatteryThree.INSTANCE)) {
            component = Components.INSTANCE.Battery(2);
         } else if (Intrinsics.areEqual(bes3Component, Bes3Component.ConnectModule.INSTANCE)) {
            component = ConnectModule.INSTANCE;
         } else if (Intrinsics.areEqual(bes3Component, Bes3Component.Display.INSTANCE)) {
            component = HeadUnit.INSTANCE;
         } else if (Intrinsics.areEqual(bes3Component, Bes3Component.Motor.INSTANCE)) {
            component = DriveUnit.INSTANCE;
         } else {
            if (!Intrinsics.areEqual(bes3Component, Bes3Component.RemoteControl.INSTANCE)) {
               throw new NoWhenBranchMatchedException();
            }

            component = RemoteControl.INSTANCE;
         }

         return component;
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
