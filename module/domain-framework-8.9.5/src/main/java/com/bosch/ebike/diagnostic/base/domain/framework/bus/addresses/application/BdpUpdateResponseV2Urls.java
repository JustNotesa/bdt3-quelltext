package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Urls;",
         "",
         "version",
         "",
         "minBdpVersion",
         "downloadUrl",
         "Ljava/net/URI;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/net/URI;)V",
         "getDownloadUrl",
         "()Ljava/net/URI;",
         "getMinBdpVersion",
         "()Ljava/lang/String;",
         "getVersion",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-framework"
   }
)
public final class BdpUpdateResponseV2Urls {
   @Nullable
   private final String version;
   @Nullable
   private final String minBdpVersion;
   @Nullable
   private final URI downloadUrl;

   public BdpUpdateResponseV2Urls(@Nullable String version, @Nullable String minBdpVersion, @Nullable URI downloadUrl) {
      this.version = version;
      this.minBdpVersion = minBdpVersion;
      this.downloadUrl = downloadUrl;
   }

   public BdpUpdateResponseV2Urls(String var1, String var2, URI var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   @Nullable
   public final String getVersion() {
      return this.version;
   }

   @Nullable
   public final String getMinBdpVersion() {
      return this.minBdpVersion;
   }

   @Nullable
   public final URI getDownloadUrl() {
      return this.downloadUrl;
   }

   @Nullable
   public final String component1() {
      return this.version;
   }

   @Nullable
   public final String component2() {
      return this.minBdpVersion;
   }

   @Nullable
   public final URI component3() {
      return this.downloadUrl;
   }

   @NotNull
   public final BdpUpdateResponseV2Urls copy(@Nullable String version, @Nullable String minBdpVersion, @Nullable URI downloadUrl) {
      return new BdpUpdateResponseV2Urls(version, minBdpVersion, downloadUrl);
   }

   public static BdpUpdateResponseV2Urls copy$default(BdpUpdateResponseV2Urls var0, String var1, String var2, URI var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.version;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.minBdpVersion;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.downloadUrl;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "BdpUpdateResponseV2Urls(version=" + this.version + ", minBdpVersion=" + this.minBdpVersion + ", downloadUrl=" + this.downloadUrl + ")";
   }

   @Override
   public int hashCode() {
      int result = this.version == null ? 0 : this.version.hashCode();
      result = result * 31 + (this.minBdpVersion == null ? 0 : this.minBdpVersion.hashCode());
      return result * 31 + (this.downloadUrl == null ? 0 : this.downloadUrl.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BdpUpdateResponseV2Urls var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.version, var2.version)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.minBdpVersion, var2.minBdpVersion) ? false : Intrinsics.areEqual(this.downloadUrl, var2.downloadUrl);
      }
   }

   public BdpUpdateResponseV2Urls() {
      this(null, null, null, 7, null);
   }
}
