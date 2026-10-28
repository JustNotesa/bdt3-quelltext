package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.net.URI;
import java.util.Map;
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
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0003JQ\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Manual;",
         "",
         "version",
         "",
         "minBdpVersion",
         "ibd",
         "",
         "Ljava/net/URI;",
         "oem",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V",
         "getIbd",
         "()Ljava/util/Map;",
         "getMinBdpVersion",
         "()Ljava/lang/String;",
         "getOem",
         "getVersion",
         "component1",
         "component2",
         "component3",
         "component4",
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
public final class BdpUpdateResponseV2Manual {
   @Nullable
   private final String version;
   @Nullable
   private final String minBdpVersion;
   @Nullable
   private final Map<String, URI> ibd;
   @Nullable
   private final Map<String, URI> oem;

   public BdpUpdateResponseV2Manual(@Nullable String version, @Nullable String minBdpVersion, @Nullable Map<String, URI> ibd, @Nullable Map<String, URI> oem) {
      this.version = version;
      this.minBdpVersion = minBdpVersion;
      this.ibd = ibd;
      this.oem = oem;
   }

   public BdpUpdateResponseV2Manual(String var1, String var2, Map var3, Map var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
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
   public final Map<String, URI> getIbd() {
      return this.ibd;
   }

   @Nullable
   public final Map<String, URI> getOem() {
      return this.oem;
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
   public final Map<String, URI> component3() {
      return this.ibd;
   }

   @Nullable
   public final Map<String, URI> component4() {
      return this.oem;
   }

   @NotNull
   public final BdpUpdateResponseV2Manual copy(
      @Nullable String version, @Nullable String minBdpVersion, @Nullable Map<String, URI> ibd, @Nullable Map<String, URI> oem
   ) {
      return new BdpUpdateResponseV2Manual(version, minBdpVersion, ibd, oem);
   }

   public static BdpUpdateResponseV2Manual copy$default(BdpUpdateResponseV2Manual var0, String var1, String var2, Map var3, Map var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.version;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.minBdpVersion;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.ibd;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.oem;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "BdpUpdateResponseV2Manual(version=" + this.version + ", minBdpVersion=" + this.minBdpVersion + ", ibd=" + this.ibd + ", oem=" + this.oem + ")";
   }

   @Override
   public int hashCode() {
      int result = this.version == null ? 0 : this.version.hashCode();
      result = result * 31 + (this.minBdpVersion == null ? 0 : this.minBdpVersion.hashCode());
      result = result * 31 + (this.ibd == null ? 0 : this.ibd.hashCode());
      return result * 31 + (this.oem == null ? 0 : this.oem.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BdpUpdateResponseV2Manual var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.version, var2.version)) {
         return false;
      } else if (!Intrinsics.areEqual(this.minBdpVersion, var2.minBdpVersion)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.ibd, var2.ibd) ? false : Intrinsics.areEqual(this.oem, var2.oem);
      }
   }

   public BdpUpdateResponseV2Manual() {
      this(null, null, null, null, 15, null);
   }
}
