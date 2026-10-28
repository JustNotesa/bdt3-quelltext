package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate;

import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;",
         "",
         "base",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "componentType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "softwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "hardwareVersion",
         "connectedState",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;)V",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "getComponentType",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "getConnectedState",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "getHardwareVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getSoftwareVersion",
         "eds-domain-obc"
   }
)
public class Bes2BikeComponent {
   @NotNull
   private final Bes2Component base;
   @NotNull
   private final Bes2ComponentType componentType;
   @NotNull
   private final Semver softwareVersion;
   @NotNull
   private final Semver hardwareVersion;
   @NotNull
   private final EConnectedState connectedState;

   public Bes2BikeComponent(
      @NotNull Bes2Component base,
      @NotNull Bes2ComponentType componentType,
      @NotNull Semver softwareVersion,
      @NotNull Semver hardwareVersion,
      @NotNull EConnectedState connectedState
   ) {
      super();
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(componentType, "componentType");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
      Intrinsics.checkNotNullParameter(connectedState, "connectedState");
      this.base = base;
      this.componentType = componentType;
      this.softwareVersion = softwareVersion;
      this.hardwareVersion = hardwareVersion;
      this.connectedState = connectedState;
   }

   @NotNull
   public final Bes2Component getBase() {
      return this.base;
   }

   @NotNull
   public final Bes2ComponentType getComponentType() {
      return this.componentType;
   }

   @NotNull
   public final Semver getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   public final Semver getHardwareVersion() {
      return this.hardwareVersion;
   }

   @NotNull
   public final EConnectedState getConnectedState() {
      return this.connectedState;
   }
}
