package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.math.BigDecimal;
import java.net.URI;
import java.time.OffsetDateTime;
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
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nH\u00c6\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Bdp;",
         "",
         "version",
         "",
         "downloadUrl",
         "Ljava/net/URI;",
         "downloadSize",
         "Ljava/math/BigDecimal;",
         "releaseNotes",
         "uploadTime",
         "Ljava/time/OffsetDateTime;",
         "(Ljava/lang/String;Ljava/net/URI;Ljava/math/BigDecimal;Ljava/net/URI;Ljava/time/OffsetDateTime;)V",
         "getDownloadSize",
         "()Ljava/math/BigDecimal;",
         "getDownloadUrl",
         "()Ljava/net/URI;",
         "getReleaseNotes",
         "getUploadTime",
         "()Ljava/time/OffsetDateTime;",
         "getVersion",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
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
public final class BdpUpdateResponseV2Bdp {
   @NotNull
   private final String version;
   @NotNull
   private final URI downloadUrl;
   @Nullable
   private final BigDecimal downloadSize;
   @Nullable
   private final URI releaseNotes;
   @Nullable
   private final OffsetDateTime uploadTime;

   public BdpUpdateResponseV2Bdp(
      @NotNull String version, @NotNull URI downloadUrl, @Nullable BigDecimal downloadSize, @Nullable URI releaseNotes, @Nullable OffsetDateTime uploadTime
   ) {
      super();
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
      this.version = version;
      this.downloadUrl = downloadUrl;
      this.downloadSize = downloadSize;
      this.releaseNotes = releaseNotes;
      this.uploadTime = uploadTime;
   }

   public BdpUpdateResponseV2Bdp(String var1, URI var2, BigDecimal var3, URI var4, OffsetDateTime var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 4) != 0) {
         var3 = null;
      }

      if ((var6 & 8) != 0) {
         var4 = null;
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      this(var1, var2, var3, var4, var5);
   }

   @NotNull
   public final String getVersion() {
      return this.version;
   }

   @NotNull
   public final URI getDownloadUrl() {
      return this.downloadUrl;
   }

   @Nullable
   public final BigDecimal getDownloadSize() {
      return this.downloadSize;
   }

   @Nullable
   public final URI getReleaseNotes() {
      return this.releaseNotes;
   }

   @Nullable
   public final OffsetDateTime getUploadTime() {
      return this.uploadTime;
   }

   @NotNull
   public final String component1() {
      return this.version;
   }

   @NotNull
   public final URI component2() {
      return this.downloadUrl;
   }

   @Nullable
   public final BigDecimal component3() {
      return this.downloadSize;
   }

   @Nullable
   public final URI component4() {
      return this.releaseNotes;
   }

   @Nullable
   public final OffsetDateTime component5() {
      return this.uploadTime;
   }

   @NotNull
   public final BdpUpdateResponseV2Bdp copy(
      @NotNull String version, @NotNull URI downloadUrl, @Nullable BigDecimal downloadSize, @Nullable URI releaseNotes, @Nullable OffsetDateTime uploadTime
   ) {
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
      return new BdpUpdateResponseV2Bdp(version, downloadUrl, downloadSize, releaseNotes, uploadTime);
   }

   public static BdpUpdateResponseV2Bdp copy$default(
      BdpUpdateResponseV2Bdp var0, String var1, URI var2, BigDecimal var3, URI var4, OffsetDateTime var5, int var6, Object var7
   ) {
      if ((var6 & 1) != 0) {
         var1 = var0.version;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.downloadUrl;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.downloadSize;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.releaseNotes;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.uploadTime;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      return "BdpUpdateResponseV2Bdp(version="
         + this.version
         + ", downloadUrl="
         + this.downloadUrl
         + ", downloadSize="
         + this.downloadSize
         + ", releaseNotes="
         + this.releaseNotes
         + ", uploadTime="
         + this.uploadTime
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.version.hashCode();
      result = result * 31 + this.downloadUrl.hashCode();
      result = result * 31 + (this.downloadSize == null ? 0 : this.downloadSize.hashCode());
      result = result * 31 + (this.releaseNotes == null ? 0 : this.releaseNotes.hashCode());
      return result * 31 + (this.uploadTime == null ? 0 : this.uploadTime.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BdpUpdateResponseV2Bdp var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.version, var2.version)) {
         return false;
      } else if (!Intrinsics.areEqual(this.downloadUrl, var2.downloadUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.downloadSize, var2.downloadSize)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.releaseNotes, var2.releaseNotes) ? false : Intrinsics.areEqual(this.uploadTime, var2.uploadTime);
      }
   }
}
