package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate;

import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponentMotor;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;",
         "base",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "componentType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "softwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "hardwareVersion",
         "productLine",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "applicationId",
         "",
         "connectedState",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;)V",
         "getApplicationId",
         "()Ljava/lang/String;",
         "getProductLine",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "eds-domain-obc"
   }
)
public final class Bes2BikeComponentMotor extends Bes2BikeComponent {
   @NotNull
   private final Bes2DuProductLine productLine;
   @NotNull
   private final String applicationId;

   public Bes2BikeComponentMotor(
      @NotNull Bes2Component base,
      @NotNull Bes2ComponentType componentType,
      @NotNull Semver softwareVersion,
      @NotNull Semver hardwareVersion,
      @NotNull Bes2DuProductLine productLine,
      @NotNull String applicationId,
      @NotNull EConnectedState connectedState
   ) {
      super(base, componentType, softwareVersion, hardwareVersion, connectedState);
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(componentType, "componentType");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
      Intrinsics.checkNotNullParameter(productLine, "productLine");
      Intrinsics.checkNotNullParameter(applicationId, "applicationId");
      Intrinsics.checkNotNullParameter(connectedState, "connectedState");
      this.productLine = productLine;
      this.applicationId = applicationId;
   }

   @NotNull
   public final Bes2DuProductLine getProductLine() {
      return this.productLine;
   }

   @NotNull
   public final String getApplicationId() {
      return this.applicationId;
   }
}
