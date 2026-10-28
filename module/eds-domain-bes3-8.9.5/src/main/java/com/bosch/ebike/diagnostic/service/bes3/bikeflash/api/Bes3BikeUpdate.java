package com.bosch.ebike.diagnostic.service.bes3.bikeflash.api;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.InstallationMethod;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/Bes3BikeUpdate;",
         "",
         "progress",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "details",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/TransferDetails;",
         "installationMethod",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/InstallationMethod;",
         "(Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/TransferDetails;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/InstallationMethod;)V",
         "getDetails",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/TransferDetails;",
         "getInstallationMethod",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/InstallationMethod;",
         "getProgress",
         "()Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "eds-domain-bes3"
   }
)
public final class Bes3BikeUpdate {
   @NotNull
   private final SubscribableProgress progress;
   @NotNull
   private final TransferDetails details;
   @NotNull
   private final InstallationMethod installationMethod;

   public Bes3BikeUpdate(@NotNull SubscribableProgress progress, @NotNull TransferDetails details, @NotNull InstallationMethod installationMethod) {
      super();
      Intrinsics.checkNotNullParameter(progress, "progress");
      Intrinsics.checkNotNullParameter(details, "details");
      Intrinsics.checkNotNullParameter(installationMethod, "installationMethod");
      this.progress = progress;
      this.details = details;
      this.installationMethod = installationMethod;
   }

   @NotNull
   public final SubscribableProgress getProgress() {
      return this.progress;
   }

   @NotNull
   public final TransferDetails getDetails() {
      return this.details;
   }

   @NotNull
   public final InstallationMethod getInstallationMethod() {
      return this.installationMethod;
   }
}
