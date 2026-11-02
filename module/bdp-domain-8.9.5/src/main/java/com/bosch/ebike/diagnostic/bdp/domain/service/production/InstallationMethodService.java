package com.bosch.ebike.diagnostic.bdp.domain.service.production;

import com.bosch.ebike.bes3.messagebus.RemoteControlStaticFeatureProperties;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.InstallationMethod;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.util.List;
import javax.inject.Singleton;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\b\u0010\r\u001a\u00020\bH\u0002J\b\u0010\u000e\u001a\u00020\bH\u0002J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0006\u0010\u0010\u001a\u00020\bJ\b\u0010\u0011\u001a\u00020\bH\u0002J\b\u0010\u0012\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/production/InstallationMethodService;",
         "",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "basConfiguredAndAvailableAgree",
         "",
         "configurationData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "determineInstallationMethod",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/InstallationMethod;",
         "duConnected",
         "ifDualBatThenBothBatteriesAreMy241",
         "isBcmConfiguredAndAvailableAgree",
         "isDualBatUpdatePossible",
         "isNoComponentInBootloader",
         "isUserInRoleOem",
         "Companion",
         "bdp-domain"
   }
)
@ExperimentalUnsignedTypes
public final class InstallationMethodService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] switchMapping = new int[com.bosch.ebike.diagnostic.common.common.data.EConnectedState.values().length];
         switchMapping[com.bosch.ebike.diagnostic.common.common.data.EConnectedState.DISCONNECTED.ordinal()] = 1;
         $EnumSwitchMapping$0 = switchMapping;
      }
   }

   @NotNull
   public static final InstallationMethodService.Companion Companion = new InstallationMethodService.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final Settings settings;
   private static final Logger LOGGER = LoggerFactory.getLogger(InstallationMethodService.class);
   @NotNull
   private static final Semver BBP_MY_24_1_VERSION = new Semver("8.5.3");

   @Inject
   public InstallationMethodService(@NotNull Bus bus, @NotNull Settings settings) {
      super();
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(settings, "settings");
      this.bus = bus;
      this.settings = settings;
   }

   @NotNull
   public final InstallationMethod determineInstallationMethod(@NotNull ConfigurationData configurationData) {
      Intrinsics.checkNotNullParameter(configurationData, "configurationData");
      InstallationMethod installationMethod = this.isUserInRoleOem()
            && this.settings.get(Setting.ShortenedFlashingEnabled)
            && this.isNoComponentInBootloader()
            && this.duConnected()
            && this.isBcmConfiguredAndAvailableAgree(configurationData)
            && this.basConfiguredAndAvailableAgree(configurationData)
            && this.isDualBatUpdatePossible()
            && this.ifDualBatThenBothBatteriesAreMy241()
         ? InstallationMethod.SHORTEN
         : InstallationMethod.NORMAL;
      LOGGER.info("Installation method for next bike update set to {}", installationMethod);
      return installationMethod;
   }

   private final boolean isUserInRoleOem() {
      RoleType currentRole = this.bus.read(CurrentRole.INSTANCE);
      return currentRole != null ? currentRole.isOem() : false;
   }

   private final boolean isNoComponentInBootloader() {
      Object noComponentInBootloader = this.bus
         .rpcSync(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsInBootloader())
         .mapRight(InstallationMethodService::isNoComponentInBootloader$lambda$0)
         .orElse(false);
      Intrinsics.checkNotNullExpressionValue(noComponentInBootloader, "bus.rpcSync(Bike.Methods\u2026isEmpty() }.orElse(false)");
      return (Boolean)noComponentInBootloader;
   }

   private final boolean duConnected() {
      return this.bus.read(DriveUnit.INSTANCE.getDataPoints().getConnectedState()) == EConnectedState.APPLICATION;
   }

   public final boolean isDualBatUpdatePossible() {
      EConnectedState battery1ConnectedState = this.bus.read(Components.INSTANCE.Battery(1).getDataPoints().getConnectedState());
      boolean dualBatUpdatePossible;
      if ((battery1ConnectedState == null ? -1 : InstallationMethodService.WhenMappings.$EnumSwitchMapping$0[battery1ConnectedState.ordinal()]) == 1) {
         dualBatUpdatePossible = true;
      } else {
         RemoteControlStaticFeatureProperties brcStaticFeatures = this.bus
            .read(RemoteControl.INSTANCE.getDataPoints().getRemoteControlStaticFeatureProperties());
         dualBatUpdatePossible = brcStaticFeatures != null ? brcStaticFeatures.getDualBatterySoftwareUpdate() : false;
      }

      return dualBatUpdatePossible;
   }

   private final boolean ifDualBatThenBothBatteriesAreMy241() {
      if (!EConnectedState.Companion.isConnected(this.bus.read(Components.INSTANCE.Battery(1).getDataPoints().getConnectedState()))) {
         return true;
      }

      Semver swVersion = this.bus.read(Components.INSTANCE.Battery(0).getDataPoints().getSoftwareVersion());
      if (swVersion == null) {
         return false;
      }

      Semver bbp1SwVersion = swVersion;
      swVersion = this.bus.read(Components.INSTANCE.Battery(1).getDataPoints().getSoftwareVersion());
      if (swVersion == null) {
         return false;
      }

      Semver bbp2SwVersion = swVersion;
      return bbp1SwVersion.withClearedSuffixAndBuild().compareTo(BBP_MY_24_1_VERSION) >= 0
         && bbp2SwVersion.withClearedSuffixAndBuild().compareTo(BBP_MY_24_1_VERSION) >= 0;
   }

   private final boolean isBcmConfiguredAndAvailableAgree(ConfigurationData configurationData) {
      boolean bcmConfigured = configurationData.getConnectModuleReadiness() == EConnectModuleReadiness.READY_ASSEMBLED;
      Boolean bcmAvailable = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getConnectModuleAvailable());
      boolean bcmConnected = bcmAvailable != null ? bcmAvailable.equals(true) : false;
      return !bcmConfigured || bcmConnected;
   }

   private final boolean basConfiguredAndAvailableAgree(ConfigurationData configurationData) {
      Boolean basConfigured = configurationData.getAbsBuiltIn();
      Boolean basAvailable = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getAntiLockBrakeSystemAvailable());
      boolean basConnected = basAvailable != null ? basAvailable.equals(true) : false;
      return !basConfigured || basConnected;
   }

   private static final Boolean isNoComponentInBootloader$lambda$0(List it) {
      return it.isEmpty();
   }

   public static final Semver access$getBBP_MY_24_1_VERSION$cp() {
      return BBP_MY_24_1_VERSION;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/production/InstallationMethodService$Companion;",
            "",
            "()V",
            "BBP_MY_24_1_VERSION",
            "Lcom/vdurmont/semver4j/Semver;",
            "getBBP_MY_24_1_VERSION",
            "()Lcom/vdurmont/semver4j/Semver;",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-domain"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Semver getBBP_MY_24_1_VERSION() {
         return InstallationMethodService.access$getBBP_MY_24_1_VERSION$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
