package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Methods.IsServiceBookNonEmptyForId;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Methods.UpdateSystemIdInCloud;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J0\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0\u0013H\u0002J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0002J\u0006\u0010\u0017\u001a\u00020\u000eJ\u0006\u0010\u0018\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/idconflict/ResolveIdConflictModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "serviceBookWillBeDeactivated",
         "Ljavafx/beans/property/BooleanProperty;",
         "getServiceBookWillBeDeactivated",
         "()Ljavafx/beans/property/BooleanProperty;",
         "serviceBookWillBeTransferred",
         "getServiceBookWillBeTransferred",
         "atLeastOneServiceBookEntryExists",
         "",
         "brcBikeId",
         "Ljava/util/UUID;",
         "bduBikeId",
         "onEntryChecksDone",
         "Lkotlin/Function1;",
         "",
         "isEmptyId",
         "id",
         "updateServiceBookProperties",
         "updateSystemIdInCloud",
         "Companion",
         "bdp-ui"
   }
)
public final class ResolveIdConflictModel extends BdModel {
   @NotNull
   public static final ResolveIdConflictModel.Companion Companion = new ResolveIdConflictModel.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final BooleanProperty serviceBookWillBeTransferred;
   @NotNull
   private final BooleanProperty serviceBookWillBeDeactivated;
   public static final long MAX_ODOMETER_VALUE_METERS_BDU_CONSIDERED_NEW = 5000L;
   private static final Logger LOGGER = LoggerFactory.getLogger(ResolveIdConflictModel.class);

   @Inject
   public ResolveIdConflictModel(@NotNull Bus bus) {
      super();
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.bus = bus;
      this.serviceBookWillBeTransferred = new SimpleBooleanProperty(false);
      this.serviceBookWillBeDeactivated = new SimpleBooleanProperty(false);
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final BooleanProperty getServiceBookWillBeTransferred() {
      return this.serviceBookWillBeTransferred;
   }

   @NotNull
   public final BooleanProperty getServiceBookWillBeDeactivated() {
      return this.serviceBookWillBeDeactivated;
   }

   public final void updateServiceBookProperties() {
      Long odometer = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOdometer());
      UUID brcBikeId = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBikeId());
      UUID bduBikeId = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
      this.atLeastOneServiceBookEntryExists(brcBikeId, bduBikeId, new ResolveIdConflictModel.updateServiceBookProperties$1(this, brcBikeId, odometer));
   }

   public final void updateSystemIdInCloud() {
      LOGGER.debug("Informing cloud about bikeId change.");
      this.bus.rpcAsync(UpdateSystemIdInCloud.INSTANCE, Unit.INSTANCE, ResolveIdConflictModel.updateSystemIdInCloud$1.INSTANCE);
   }

   private final boolean isEmptyId(UUID id) {
      return id == null || UUID.fromString("00000000-0000-0000-0000-000000000000").equals(id);
   }

   private final void atLeastOneServiceBookEntryExists(UUID brcBikeId, UUID bduBikeId, Function1<? super Boolean, Unit> onEntryChecksDone) {
      CompletableFuture<Either<ErrorResult, Boolean>> entriesExistFuture;
      if (brcBikeId != null) {
         entriesExistFuture = this.bus.rpcAsync(IsServiceBookNonEmptyForId.INSTANCE, brcBikeId);
      } else {
         entriesExistFuture = CompletableFuture.completedFuture(Either.right(false));
         Intrinsics.checkNotNullExpressionValue(entriesExistFuture, "completedFuture(\n      Either.right(false))");
      }

      CompletableFuture<Either<ErrorResult, Boolean>> brcEntriesExistFuture = entriesExistFuture;
      if (bduBikeId != null) {
         entriesExistFuture = this.bus.rpcAsync(IsServiceBookNonEmptyForId.INSTANCE, bduBikeId);
      } else {
         entriesExistFuture = CompletableFuture.completedFuture(Either.right(false));
         Intrinsics.checkNotNullExpressionValue(entriesExistFuture, "completedFuture(\n      Either.right(false))");
      }

      CompletableFuture<Either<ErrorResult, Boolean>> bduEntriesExistFuture = entriesExistFuture;
      // Kotlin-Methodenreferenz mit eingefangenem onEntryChecksDone: im Bytecode ein invokedynamic
      // accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/BiConsumer; -> hier als Lambda.
      brcEntriesExistFuture.thenAcceptBoth(
         bduEntriesExistFuture,
         (brcEntriesExistResult, bduEntriesExistResult) -> ResolveIdConflictModel.atLeastOneServiceBookEntryExists$lambda$0(
            onEntryChecksDone, brcEntriesExistResult, bduEntriesExistResult
         )
      );
   }

   private static final void atLeastOneServiceBookEntryExists$lambda$0(
      Function1 $onEntryChecksDone, Either<ErrorResult, Boolean> brcEntriesExistResult, Either<ErrorResult, Boolean> bduEntriesExistResult
   ) {
      boolean entriesExist;
      label12: {
         Intrinsics.checkNotNullParameter($onEntryChecksDone, "$onEntryChecksDone");
         Boolean entriesExistForBrc = brcEntriesExistResult.orElse(false);
         Boolean entriesExistForBdu = bduEntriesExistResult.orElse(false);
         Intrinsics.checkNotNullExpressionValue(entriesExistForBdu, "entriesExistForBdu");
         if (!entriesExistForBdu) {
            Intrinsics.checkNotNullExpressionValue(entriesExistForBrc, "entriesExistForBrc");
            if (!entriesExistForBrc) {
               entriesExist = false;
               break label12;
            }
         }

         entriesExist = true;
      }

      $onEntryChecksDone.invoke(entriesExist);
   }

   public static final boolean access$isEmptyId(ResolveIdConflictModel $this, UUID id) {
      return $this.isEmptyId(id);
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   private static final Logger access$getLOGGER$cp$ResolveIdConflictModel() {
      return LOGGER;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/idconflict/ResolveIdConflictModel$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "MAX_ODOMETER_VALUE_METERS_BDU_CONSIDERED_NEW",
            "",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "entriesExist", "", "invoke"}
   )
   static final class updateServiceBookProperties$1 extends Lambda<Unit> implements Function1<Boolean, Unit> {
      final ResolveIdConflictModel this$0;
      final UUID $brcBikeId;
      final Long $odometer;

      updateServiceBookProperties$1(ResolveIdConflictModel $receiver, UUID $brcBikeId, Long $odometer) {
         super(1);
         this.this$0 = $receiver;
         this.$brcBikeId = $brcBikeId;
         this.$odometer = $odometer;
      }

      public final void invoke(boolean entriesExist) {
         boolean brcIsNew = ResolveIdConflictModel.access$isEmptyId(this.this$0, this.$brcBikeId);
         boolean bduIsNewRaw;
         if (this.$odometer != null) {
            long it = this.$odometer.longValue();
            bduIsNewRaw = it <= 5000L;
         } else {
            bduIsNewRaw = false;
         }

         boolean bduIsNew = bduIsNewRaw;
         boolean brcOrBduIsNew = brcIsNew || bduIsNew;
         this.this$0.getServiceBookWillBeDeactivated().setValue(entriesExist && !brcOrBduIsNew);
         this.this$0.getServiceBookWillBeTransferred().setValue(entriesExist && brcOrBduIsNew);
      }

      // Brücke wie im Original-Bytecode: void invoke(boolean) + Object invoke(Object) -> Unit
      @Override
      public final Unit invoke(Boolean entriesExist) {
         this.invoke(entriesExist.booleanValue());
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "invoke"
      }
   )
   static final class updateSystemIdInCloud$1 extends Lambda<Unit> implements Function1<Either<ErrorResult, Unit>, Unit> {
      public static final ResolveIdConflictModel.updateSystemIdInCloud$1 INSTANCE = new ResolveIdConflictModel.updateSystemIdInCloud$1();

      updateSystemIdInCloud$1() {
         super(1);
      }

      // Original: void invoke(..) + Brücke Object invoke(..) -> Unit; in Java eine Methode
      public final Unit invoke(@NotNull Either<ErrorResult, Unit> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         it.handle(ResolveIdConflictModel.updateSystemIdInCloud$1::invoke$lambda$0, ResolveIdConflictModel.updateSystemIdInCloud$1::invoke$lambda$1);
         return Unit.INSTANCE;
      }

      private static final void invoke$lambda$0(ErrorResult it) {
         ResolveIdConflictModel.access$getLOGGER$cp$ResolveIdConflictModel().error("Error on Informing OBC about bikeId change.");
      }

      private static final void invoke$lambda$1(Unit it) {
         ResolveIdConflictModel.access$getLOGGER$cp$ResolveIdConflictModel().info("Successfully informed OBC about bikeId change.");
      }
   }
}
