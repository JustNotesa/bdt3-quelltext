package com.bosch.ebike.diagnostic.data.softwareupdate;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/IApplicationUpdateDetails;",
         "",
         "appId",
         "",
         "getAppId",
         "()Ljava/lang/String;",
         "longName",
         "getLongName",
         "versions",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;",
         "getVersions",
         "()Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;",
         "domain-bike"
   }
)
public interface IApplicationUpdateDetails {
   @Nullable
   String getLongName();

   @Nullable
   String getAppId();

   @NotNull
   SoftwareUpdateVersions getVersions();
}
