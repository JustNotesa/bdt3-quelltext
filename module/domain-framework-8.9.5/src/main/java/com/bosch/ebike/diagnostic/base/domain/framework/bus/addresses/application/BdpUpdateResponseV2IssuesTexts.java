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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\bJ\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u00c6\u0003J\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u00c6\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u00c6\u0003JQ\u0010\u0010\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0004H\u00d6\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2IssuesTexts;",
         "",
         "ibd",
         "",
         "",
         "Ljava/net/URI;",
         "oem",
         "sp",
         "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V",
         "getIbd",
         "()Ljava/util/Map;",
         "getOem",
         "getSp",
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
public final class BdpUpdateResponseV2IssuesTexts {
   @Nullable
   private final Map<String, URI> ibd;
   @Nullable
   private final Map<String, URI> oem;
   @Nullable
   private final Map<String, URI> sp;

   public BdpUpdateResponseV2IssuesTexts(@Nullable Map<String, URI> ibd, @Nullable Map<String, URI> oem, @Nullable Map<String, URI> sp) {
      this.ibd = ibd;
      this.oem = oem;
      this.sp = sp;
   }

   public BdpUpdateResponseV2IssuesTexts(Map var1, Map var2, Map var3, int var4, DefaultConstructorMarker var5) {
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
   public final Map<String, URI> getIbd() {
      return this.ibd;
   }

   @Nullable
   public final Map<String, URI> getOem() {
      return this.oem;
   }

   @Nullable
   public final Map<String, URI> getSp() {
      return this.sp;
   }

   @Nullable
   public final Map<String, URI> component1() {
      return this.ibd;
   }

   @Nullable
   public final Map<String, URI> component2() {
      return this.oem;
   }

   @Nullable
   public final Map<String, URI> component3() {
      return this.sp;
   }

   @NotNull
   public final BdpUpdateResponseV2IssuesTexts copy(@Nullable Map<String, URI> ibd, @Nullable Map<String, URI> oem, @Nullable Map<String, URI> sp) {
      return new BdpUpdateResponseV2IssuesTexts(ibd, oem, sp);
   }

   public static BdpUpdateResponseV2IssuesTexts copy$default(BdpUpdateResponseV2IssuesTexts var0, Map var1, Map var2, Map var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.ibd;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.oem;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.sp;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "BdpUpdateResponseV2IssuesTexts(ibd=" + this.ibd + ", oem=" + this.oem + ", sp=" + this.sp + ")";
   }

   @Override
   public int hashCode() {
      int result = this.ibd == null ? 0 : this.ibd.hashCode();
      result = result * 31 + (this.oem == null ? 0 : this.oem.hashCode());
      return result * 31 + (this.sp == null ? 0 : this.sp.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BdpUpdateResponseV2IssuesTexts var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ibd, var2.ibd)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.oem, var2.oem) ? false : Intrinsics.areEqual(this.sp, var2.sp);
      }
   }

   public BdpUpdateResponseV2IssuesTexts() {
      this(null, null, null, 7, null);
   }
}
