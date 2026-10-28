package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u00c6\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2;",
         "",
         "bdp",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Bdp;",
         "issues",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Issues;",
         "urls",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Urls;",
         "manual",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Manual;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Bdp;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Issues;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Urls;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Manual;)V",
         "getBdp",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Bdp;",
         "getIssues",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Issues;",
         "getManual",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Manual;",
         "getUrls",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Urls;",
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
         "",
         "domain-framework"
   }
)
public final class BdpUpdateResponseV2 {
   @Nullable
   private final BdpUpdateResponseV2Bdp bdp;
   @Nullable
   private final BdpUpdateResponseV2Issues issues;
   @Nullable
   private final BdpUpdateResponseV2Urls urls;
   @Nullable
   private final BdpUpdateResponseV2Manual manual;

   public BdpUpdateResponseV2(
      @Nullable BdpUpdateResponseV2Bdp bdp,
      @Nullable BdpUpdateResponseV2Issues issues,
      @Nullable BdpUpdateResponseV2Urls urls,
      @Nullable BdpUpdateResponseV2Manual manual
   ) {
      this.bdp = bdp;
      this.issues = issues;
      this.urls = urls;
      this.manual = manual;
   }

   public BdpUpdateResponseV2(
      BdpUpdateResponseV2Bdp var1,
      BdpUpdateResponseV2Issues var2,
      BdpUpdateResponseV2Urls var3,
      BdpUpdateResponseV2Manual var4,
      int var5,
      DefaultConstructorMarker var6
   ) {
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
   public final BdpUpdateResponseV2Bdp getBdp() {
      return this.bdp;
   }

   @Nullable
   public final BdpUpdateResponseV2Issues getIssues() {
      return this.issues;
   }

   @Nullable
   public final BdpUpdateResponseV2Urls getUrls() {
      return this.urls;
   }

   @Nullable
   public final BdpUpdateResponseV2Manual getManual() {
      return this.manual;
   }

   @Nullable
   public final BdpUpdateResponseV2Bdp component1() {
      return this.bdp;
   }

   @Nullable
   public final BdpUpdateResponseV2Issues component2() {
      return this.issues;
   }

   @Nullable
   public final BdpUpdateResponseV2Urls component3() {
      return this.urls;
   }

   @Nullable
   public final BdpUpdateResponseV2Manual component4() {
      return this.manual;
   }

   @NotNull
   public final BdpUpdateResponseV2 copy(
      @Nullable BdpUpdateResponseV2Bdp bdp,
      @Nullable BdpUpdateResponseV2Issues issues,
      @Nullable BdpUpdateResponseV2Urls urls,
      @Nullable BdpUpdateResponseV2Manual manual
   ) {
      return new BdpUpdateResponseV2(bdp, issues, urls, manual);
   }

   public static BdpUpdateResponseV2 copy$default(
      BdpUpdateResponseV2 var0,
      BdpUpdateResponseV2Bdp var1,
      BdpUpdateResponseV2Issues var2,
      BdpUpdateResponseV2Urls var3,
      BdpUpdateResponseV2Manual var4,
      int var5,
      Object var6
   ) {
      if ((var5 & 1) != 0) {
         var1 = var0.bdp;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.issues;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.urls;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.manual;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "BdpUpdateResponseV2(bdp=" + this.bdp + ", issues=" + this.issues + ", urls=" + this.urls + ", manual=" + this.manual + ")";
   }

   @Override
   public int hashCode() {
      int result = this.bdp == null ? 0 : this.bdp.hashCode();
      result = result * 31 + (this.issues == null ? 0 : this.issues.hashCode());
      result = result * 31 + (this.urls == null ? 0 : this.urls.hashCode());
      return result * 31 + (this.manual == null ? 0 : this.manual.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BdpUpdateResponseV2 var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bdp, var2.bdp)) {
         return false;
      } else if (!Intrinsics.areEqual(this.issues, var2.issues)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.urls, var2.urls) ? false : Intrinsics.areEqual(this.manual, var2.manual);
      }
   }

   public BdpUpdateResponseV2() {
      this(null, null, null, null, 15, null);
   }
}
