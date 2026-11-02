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

   public static BikeFlashFlags copy$default(BikeFlashFlags this$0, boolean checkPreconditions, boolean deleteFilesBeforeUpload, boolean deleteIssuesBeforeFlash, boolean forceFlash, long shutdownWaitTimeMs, int mask, Object marker) {
      if ((mask & 1) != 0) {
         checkPreconditions = this$0.checkPreconditions;
      }

      if ((mask & 2) != 0) {
         deleteFilesBeforeUpload = this$0.deleteFilesBeforeUpload;
      }

      if ((mask & 4) != 0) {
         deleteIssuesBeforeFlash = this$0.deleteIssuesBeforeFlash;
      }

      if ((mask & 8) != 0) {
         forceFlash = this$0.forceFlash;
      }

      if ((mask & 16) != 0) {
         shutdownWaitTimeMs = this$0.shutdownWaitTimeMs;
      }

      return this$0.copy(checkPreconditions, deleteFilesBeforeUpload, deleteIssuesBeforeFlash, forceFlash, shutdownWaitTimeMs);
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
      int resultTimes31 = (int)(this.checkPreconditions ? 1 : 0);
      if (this.checkPreconditions) {
         resultTimes31 = 1;
      }

      int result = resultTimes31;
      resultTimes31 = result * 31;
      byte booleanFlag = (byte)(this.deleteFilesBeforeUpload ? 1 : 0);
      if (this.deleteFilesBeforeUpload) {
         booleanFlag = 1;
      }

      result = resultTimes31 + booleanFlag;
      resultTimes31 = result * 31;
      booleanFlag = (byte)(this.deleteIssuesBeforeFlash ? 1 : 0);
      if (this.deleteIssuesBeforeFlash) {
         booleanFlag = 1;
      }

      result = resultTimes31 + booleanFlag;
      resultTimes31 = result * 31;
      booleanFlag = (byte)(this.forceFlash ? 1 : 0);
      if (this.forceFlash) {
         booleanFlag = 1;
      }

      result = resultTimes31 + booleanFlag;
      return result * 31 + Long.hashCode(this.shutdownWaitTimeMs);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeFlashFlags otherBikeFlashFlags)) {
         return false;
      } else if (this.checkPreconditions != otherBikeFlashFlags.checkPreconditions) {
         return false;
      } else if (this.deleteFilesBeforeUpload != otherBikeFlashFlags.deleteFilesBeforeUpload) {
         return false;
      } else if (this.deleteIssuesBeforeFlash != otherBikeFlashFlags.deleteIssuesBeforeFlash) {
         return false;
      } else {
         return this.forceFlash != otherBikeFlashFlags.forceFlash ? false : this.shutdownWaitTimeMs == otherBikeFlashFlags.shutdownWaitTimeMs;
      }
   }
}
