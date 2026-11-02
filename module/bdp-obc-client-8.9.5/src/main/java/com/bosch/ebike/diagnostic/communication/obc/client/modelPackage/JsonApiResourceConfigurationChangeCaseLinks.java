package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/JsonApiResourceConfigurationChangeCaseLinks;",
         "",
         "downloadPreviousConfig",
         "",
         "downloadUpdatedConfig",
         "(Ljava/lang/String;Ljava/lang/String;)V",
         "getDownloadPreviousConfig",
         "()Ljava/lang/String;",
         "getDownloadUpdatedConfig",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-client"
   }
)
public final class JsonApiResourceConfigurationChangeCaseLinks {
   @Nullable
   private final String downloadPreviousConfig;
   @Nullable
   private final String downloadUpdatedConfig;

   public JsonApiResourceConfigurationChangeCaseLinks(
      @Json(name = "download-previous-config") @Nullable String downloadPreviousConfig,
      @Json(name = "download-updated-config") @Nullable String downloadUpdatedConfig
   ) {
      this.downloadPreviousConfig = downloadPreviousConfig;
      this.downloadUpdatedConfig = downloadUpdatedConfig;
   }

   public JsonApiResourceConfigurationChangeCaseLinks(
      String downloadPreviousConfig, String downloadUpdatedConfig, int mask, DefaultConstructorMarker marker
   ) {
      this(
         (String)((mask & 1) != 0 ? null : downloadPreviousConfig),
         (String)((mask & 2) != 0 ? null : downloadUpdatedConfig)
      );
   }

   @Nullable
   public final String getDownloadPreviousConfig() {
      return this.downloadPreviousConfig;
   }

   @Nullable
   public final String getDownloadUpdatedConfig() {
      return this.downloadUpdatedConfig;
   }

   @Nullable
   public final String component1() {
      return this.downloadPreviousConfig;
   }

   @Nullable
   public final String component2() {
      return this.downloadUpdatedConfig;
   }

   @NotNull
   public final JsonApiResourceConfigurationChangeCaseLinks copy(
      @Json(name = "download-previous-config") @Nullable String downloadPreviousConfig,
      @Json(name = "download-updated-config") @Nullable String downloadUpdatedConfig
   ) {
      return new JsonApiResourceConfigurationChangeCaseLinks(downloadPreviousConfig, downloadUpdatedConfig);
   }

   public static JsonApiResourceConfigurationChangeCaseLinks copy$default(
      JsonApiResourceConfigurationChangeCaseLinks self, String downloadPreviousConfig, String downloadUpdatedConfig, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         downloadPreviousConfig = self.downloadPreviousConfig;
      }

      if ((mask & 2) != 0) {
         downloadUpdatedConfig = self.downloadUpdatedConfig;
      }

      return self.copy(downloadPreviousConfig, downloadUpdatedConfig);
   }

   @NotNull
   @Override
   public String toString() {
      return "JsonApiResourceConfigurationChangeCaseLinks(downloadPreviousConfig="
         + this.downloadPreviousConfig
         + ", downloadUpdatedConfig="
         + this.downloadUpdatedConfig
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.downloadPreviousConfig == null ? 0 : this.downloadPreviousConfig.hashCode();
      return result * 31 + (this.downloadUpdatedConfig == null ? 0 : this.downloadUpdatedConfig.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof JsonApiResourceConfigurationChangeCaseLinks otherJsonApiResourceConfigurationChangeCaseLinks)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.downloadPreviousConfig, otherJsonApiResourceConfigurationChangeCaseLinks.downloadPreviousConfig)
            ? false
            : Intrinsics.areEqual(this.downloadUpdatedConfig, otherJsonApiResourceConfigurationChangeCaseLinks.downloadUpdatedConfig);
      }
   }

   public JsonApiResourceConfigurationChangeCaseLinks() {
      this(null, null, 3, null);
   }
}
