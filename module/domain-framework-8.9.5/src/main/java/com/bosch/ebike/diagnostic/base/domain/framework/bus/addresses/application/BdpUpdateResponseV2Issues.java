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
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u00c6\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2Issues;",
         "",
         "version",
         "",
         "minBdpVersion",
         "texts",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2IssuesTexts;",
         "pdfs",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2IssuesPdfs;",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2IssuesTexts;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2IssuesPdfs;)V",
         "getMinBdpVersion",
         "()Ljava/lang/String;",
         "getPdfs",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2IssuesPdfs;",
         "getTexts",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2IssuesTexts;",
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
public final class BdpUpdateResponseV2Issues {
   @Nullable
   private final String version;
   @Nullable
   private final String minBdpVersion;
   @Nullable
   private final BdpUpdateResponseV2IssuesTexts texts;
   @Nullable
   private final BdpUpdateResponseV2IssuesPdfs pdfs;

   public BdpUpdateResponseV2Issues(
      @Nullable String version, @Nullable String minBdpVersion, @Nullable BdpUpdateResponseV2IssuesTexts texts, @Nullable BdpUpdateResponseV2IssuesPdfs pdfs
   ) {
      this.version = version;
      this.minBdpVersion = minBdpVersion;
      this.texts = texts;
      this.pdfs = pdfs;
   }

   public BdpUpdateResponseV2Issues(
      String var1, String var2, BdpUpdateResponseV2IssuesTexts var3, BdpUpdateResponseV2IssuesPdfs var4, int var5, DefaultConstructorMarker var6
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
   public final String getVersion() {
      return this.version;
   }

   @Nullable
   public final String getMinBdpVersion() {
      return this.minBdpVersion;
   }

   @Nullable
   public final BdpUpdateResponseV2IssuesTexts getTexts() {
      return this.texts;
   }

   @Nullable
   public final BdpUpdateResponseV2IssuesPdfs getPdfs() {
      return this.pdfs;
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
   public final BdpUpdateResponseV2IssuesTexts component3() {
      return this.texts;
   }

   @Nullable
   public final BdpUpdateResponseV2IssuesPdfs component4() {
      return this.pdfs;
   }

   @NotNull
   public final BdpUpdateResponseV2Issues copy(
      @Nullable String version, @Nullable String minBdpVersion, @Nullable BdpUpdateResponseV2IssuesTexts texts, @Nullable BdpUpdateResponseV2IssuesPdfs pdfs
   ) {
      return new BdpUpdateResponseV2Issues(version, minBdpVersion, texts, pdfs);
   }

   public static BdpUpdateResponseV2Issues copy$default(
      BdpUpdateResponseV2Issues var0, String var1, String var2, BdpUpdateResponseV2IssuesTexts var3, BdpUpdateResponseV2IssuesPdfs var4, int var5, Object var6
   ) {
      if ((var5 & 1) != 0) {
         var1 = var0.version;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.minBdpVersion;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.texts;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.pdfs;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "BdpUpdateResponseV2Issues(version="
         + this.version
         + ", minBdpVersion="
         + this.minBdpVersion
         + ", texts="
         + this.texts
         + ", pdfs="
         + this.pdfs
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.version == null ? 0 : this.version.hashCode();
      result = result * 31 + (this.minBdpVersion == null ? 0 : this.minBdpVersion.hashCode());
      result = result * 31 + (this.texts == null ? 0 : this.texts.hashCode());
      return result * 31 + (this.pdfs == null ? 0 : this.pdfs.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BdpUpdateResponseV2Issues var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.version, var2.version)) {
         return false;
      } else if (!Intrinsics.areEqual(this.minBdpVersion, var2.minBdpVersion)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.texts, var2.texts) ? false : Intrinsics.areEqual(this.pdfs, var2.pdfs);
      }
   }

   public BdpUpdateResponseV2Issues() {
      this(null, null, null, null, 15, null);
   }
}
