package com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl;

import com.bosch.ebike.bes3.messagebus.BootloaderErrorStates;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateAvailableForInstallationEnumType.SoftwareUpdateAvailableForInstallationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014J\u0012\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashLogger;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "mixin",
         "Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;)V",
         "lastBootloaderErrorStates",
         "Lcom/bosch/ebike/bes3/messagebus/BootloaderErrorStates;",
         "doInit",
         "",
         "logBootloaderErrorStates",
         "states",
         "Companion",
         "eds-domain-bes3"
   }
)
public final class BikeFlashLogger extends AbstractService {
   @NotNull
   public static final BikeFlashLogger.Companion Companion = new BikeFlashLogger.Companion(null);
   @NotNull
   private final ParticipantMixin mixin;
   @Nullable
   private BootloaderErrorStates lastBootloaderErrorStates;
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeFlashLogger.class);

   @Inject
   private BikeFlashLogger(ParticipantMixin mixin) {
      super(CollectionsKt.emptyList());
      this.mixin = mixin;
   }

   @Override
   protected void doInit() {
      this.mixin.subscribeToDataPointAndRead(RemoteControl.INSTANCE.getDataPoints().getBootloaderErrorStates(), new BikeFlashLogger.doInit$1(this));
      this.mixin
         .subscribeToDataPointAndRead(RemoteControl.INSTANCE.getDataPoints().getSoftwareUpdateAvailableForInstallation(), BikeFlashLogger.doInit$2.INSTANCE);
   }

   private final synchronized void logBootloaderErrorStates(BootloaderErrorStates states) {
      if (!Intrinsics.areEqual(this.lastBootloaderErrorStates, states)) {
         this.lastBootloaderErrorStates = states;
         if (states != null) {
            LOGGER.info("BootloaderErrorStates: BRC {}", states.getRemoteControlBootloaderErrorState().getValue());
            LOGGER.info("BootloaderErrorStates: BDU {}", states.getDriveUnitBootloaderErrorState().getValue());
            LOGGER.info("BootloaderErrorStates: BP1 {}", states.getBatteryPack1BootloaderErrorState().getValue());
            LOGGER.info("BootloaderErrorStates: BP2 {}", states.getBatteryPack2BootloaderErrorState().getValue());
            LOGGER.info("BootloaderErrorStates: BHU {}", states.getHeadUnitBootloaderErrorState().getValue());
            LOGGER.info("BootloaderErrorStates: BAS {}", states.getAntiLockBrakeSystemBootloaderErrorState().getValue());
            LOGGER.info("BootloaderErrorStates: BCM {}", states.getConnectModuleBootloaderErrorState().getValue());
         }
      }
   }

   public static final void access$logBootloaderErrorStates(BikeFlashLogger $this, BootloaderErrorStates states) {
      $this.logBootloaderErrorStates(states);
   }

   public static final Logger access$getLOGGER$cp$BikeFlashLogger() {
      return LOGGER;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashLogger$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain-bes3"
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
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "states", "Lcom/bosch/ebike/bes3/messagebus/BootloaderErrorStates;", "invoke"}
   )
   static final class doInit$1 extends Lambda implements Function1 {
      final BikeFlashLogger this$0;

      doInit$1(BikeFlashLogger $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@Nullable BootloaderErrorStates states) {
         BikeFlashLogger.access$logBootloaderErrorStates(this.this$0, states);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         this.invoke(((com.bosch.ebike.bes3.messagebus.BootloaderErrorStates)p1));
         return kotlin.Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "",
            "b",
            "Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateAvailableForInstallationEnumType$SoftwareUpdateAvailableForInstallationEnum;",
            "invoke"
      }
   )
   static final class doInit$2 extends Lambda implements Function1 {
      public static final BikeFlashLogger.doInit$2 INSTANCE = new BikeFlashLogger.doInit$2();

      doInit$2() {
         super(1);
      }

      public final void invoke(@Nullable SoftwareUpdateAvailableForInstallationEnum b) {
         BikeFlashLogger.access$getLOGGER$cp$BikeFlashLogger().info("SoftwareUpdateAvailableForInstallation: {}", b);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         this.invoke(((com.bosch.ebike.bes3.messagebus.SoftwareUpdateAvailableForInstallationEnumType.SoftwareUpdateAvailableForInstallationEnum)p1));
         return kotlin.Unit.INSTANCE;
      }
   }
}
