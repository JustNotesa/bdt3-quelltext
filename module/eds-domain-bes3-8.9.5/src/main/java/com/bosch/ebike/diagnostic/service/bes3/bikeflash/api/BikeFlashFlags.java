package com.bosch.ebike.diagnostic.service.bes3.bikeflash.api;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\bB-\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0006H\u00c6\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;",
         "",
         "deleteIssuesBeforeFlash",
         "",
         "forceFlash",
         "shutdownWaitTimeMs",
         "",
         "(ZZJ)V",
         "(J)V",
         "checkPreconditions",
         "deleteFilesBeforeUpload",
         "(ZZZZJ)V",
         "getCheckPreconditions",
         "()Z",
         "getDeleteFilesBeforeUpload",
         "getDeleteIssuesBeforeFlash",
         "getForceFlash",
         "getShutdownWaitTimeMs",
         "()J",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bes3"
   }
)
public final class BikeFlashFlags {
   private final boolean checkPreconditions;
   private final boolean deleteFilesBeforeUpload;
   private final boolean deleteIssuesBeforeFlash;
   private final boolean forceFlash;
   private final long shutdownWaitTimeMs;

   public BikeFlashFlags(
      boolean checkPreconditions, boolean deleteFilesBeforeUpload, boolean deleteIssuesBeforeFlash, boolean forceFlash, long shutdownWaitTimeMs
   ) {
      this.checkPreconditions = checkPreconditions;
      this.deleteFilesBeforeUpload = deleteFilesBeforeUpload;
      this.deleteIssuesBeforeFlash = deleteIssuesBeforeFlash;
      this.forceFlash = forceFlash;
      this.shutdownWaitTimeMs = shutdownWaitTimeMs;
   }

   public final boolean getCheckPreconditions() {
      return this.checkPreconditions;
   }

   public final boolean getDeleteFilesBeforeUpload() {
      return this.deleteFilesBeforeUpload;
   }

   public final boolean getDeleteIssuesBeforeFlash() {
      return this.deleteIssuesBeforeFlash;
   }

   public final boolean getForceFlash() {
      return this.forceFlash;
   }

   public final long getShutdownWaitTimeMs() {
      return this.shutdownWaitTimeMs;
   }

   public BikeFlashFlags(boolean deleteIssuesBeforeFlash, boolean forceFlash, long shutdownWaitTimeMs) {
      this(true, true, deleteIssuesBeforeFlash, forceFlash, shutdownWaitTimeMs);
   }

   public BikeFlashFlags(long shutdownWaitTimeMs) {
      this(true, true, false, false, shutdownWaitTimeMs);
   }

   public final boolean component1() {
      return this.checkPreconditions;
   }

   public final boolean component2() {
      return this.deleteFilesBeforeUpload;
   }

   public final boolean component3() {
      return this.deleteIssuesBeforeFlash;
   }

   public final boolean component4() {
      return this.forceFlash;
   }

   public final long component5() {
      return this.shutdownWaitTimeMs;
   }

   @NotNull
   public final BikeFlashFlags copy(
      boolean checkPreconditions, boolean deleteFilesBeforeUpload, boolean deleteIssuesBeforeFlash, boolean forceFlash, long shutdownWaitTimeMs
   ) {
      return new BikeFlashFlags(checkPreconditions, deleteFilesBeforeUpload, deleteIssuesBeforeFlash, forceFlash, shutdownWaitTimeMs);
   }

   public static BikeFlashFlags copy$default(BikeFlashFlags var0, boolean var1, boolean var2, boolean var3, boolean var4, long var5, int var7, Object var8) {
      if ((var7 & 1) != 0) {
         var1 = var0.checkPreconditions;
      }

      if ((var7 & 2) != 0) {
         var2 = var0.deleteFilesBeforeUpload;
      }

      if ((var7 & 4) != 0) {
         var3 = var0.deleteIssuesBeforeFlash;
      }

      if ((var7 & 8) != 0) {
         var4 = var0.forceFlash;
      }

      if ((var7 & 16) != 0) {
         var5 = var0.shutdownWaitTimeMs;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeFlashFlags(checkPreconditions="
         + this.checkPreconditions
         + ", deleteFilesBeforeUpload="
         + this.deleteFilesBeforeUpload
         + ", deleteIssuesBeforeFlash="
         + this.deleteIssuesBeforeFlash
         + ", forceFlash="
         + this.forceFlash
         + ", shutdownWaitTimeMs="
         + this.shutdownWaitTimeMs
         + ")";
   }

   @Override
   public int hashCode() {
      int var10000 = (int)(this.checkPreconditions ? 1 : 0);
      if (this.checkPreconditions) {
         var10000 = 1;
      }

      int result = var10000;
      var10000 = result * 31;
      byte var10001 = (byte)(this.deleteFilesBeforeUpload ? 1 : 0);
      if (this.deleteFilesBeforeUpload) {
         var10001 = 1;
      }

      result = var10000 + var10001;
      var10000 = result * 31;
      var10001 = (byte)(this.deleteIssuesBeforeFlash ? 1 : 0);
      if (this.deleteIssuesBeforeFlash) {
         var10001 = 1;
      }

      result = var10000 + var10001;
      var10000 = result * 31;
      var10001 = (byte)(this.forceFlash ? 1 : 0);
      if (this.forceFlash) {
         var10001 = 1;
      }

      result = var10000 + var10001;
      return result * 31 + Long.hashCode(this.shutdownWaitTimeMs);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeFlashFlags var2)) {
         return false;
      } else if (this.checkPreconditions != var2.checkPreconditions) {
         return false;
      } else if (this.deleteFilesBeforeUpload != var2.deleteFilesBeforeUpload) {
         return false;
      } else if (this.deleteIssuesBeforeFlash != var2.deleteIssuesBeforeFlash) {
         return false;
      } else {
         return this.forceFlash != var2.forceFlash ? false : this.shutdownWaitTimeMs == var2.shutdownWaitTimeMs;
      }
   }
}
