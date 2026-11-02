package com.bosch.ebike.diagnostic.service.bes2.data;

import com.vdurmont.semver4j.Semver;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\nH\u00c6\u0003J9\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;",
         "",
         "version",
         "Lcom/vdurmont/semver4j/Semver;",
         "blocks",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashBlock;",
         "checksum",
         "",
         "isEncrypted",
         "",
         "(Lcom/vdurmont/semver4j/Semver;Ljava/util/List;[BZ)V",
         "getBlocks",
         "()Ljava/util/List;",
         "getChecksum",
         "()[B",
         "dataSize",
         "",
         "getDataSize",
         "()I",
         "()Z",
         "getVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "other",
         "hashCode",
         "toString",
         "",
         "eds-domain-bes2"
   }
)
public final class Bes2FlashDataSet {
   @NotNull
   private final Semver version;
   @NotNull
   private final List<Bes2FlashBlock> blocks;
   @Nullable
   private final byte[] checksum;
   private final boolean isEncrypted;

   public Bes2FlashDataSet(@NotNull Semver version, @NotNull List<Bes2FlashBlock> blocks, @Nullable byte[] checksum, boolean isEncrypted) {
      super();
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(blocks, "blocks");
      this.version = version;
      this.blocks = blocks;
      this.checksum = checksum;
      this.isEncrypted = isEncrypted;
   }

   @NotNull
   public final Semver getVersion() {
      return this.version;
   }

   @NotNull
   public final List<Bes2FlashBlock> getBlocks() {
      return this.blocks;
   }

   @Nullable
   public final byte[] getChecksum() {
      return this.checksum;
   }

   public final boolean isEncrypted() {
      return this.isEncrypted;
   }

   public final int getDataSize() {
      int dataSize = 0;

      for (Bes2FlashBlock block : this.blocks) {
         dataSize += block.getSize();
      }

      return dataSize;
   }

   @NotNull
   public final Semver component1() {
      return this.version;
   }

   @NotNull
   public final List<Bes2FlashBlock> component2() {
      return this.blocks;
   }

   @Nullable
   public final byte[] component3() {
      return this.checksum;
   }

   public final boolean component4() {
      return this.isEncrypted;
   }

   @NotNull
   public final Bes2FlashDataSet copy(@NotNull Semver version, @NotNull List<Bes2FlashBlock> blocks, @Nullable byte[] checksum, boolean isEncrypted) {
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(blocks, "blocks");
      return new Bes2FlashDataSet(version, blocks, checksum, isEncrypted);
   }

   public static Bes2FlashDataSet copy$default(Bes2FlashDataSet this$0, Semver version, List blocks, byte[] checksum, boolean isEncrypted, int mask, Object marker) {
      if ((mask & 1) != 0) {
         version = this$0.version;
      }

      if ((mask & 2) != 0) {
         blocks = this$0.blocks;
      }

      if ((mask & 4) != 0) {
         checksum = this$0.checksum;
      }

      if ((mask & 8) != 0) {
         isEncrypted = this$0.isEncrypted;
      }

      return this$0.copy(version, blocks, checksum, isEncrypted);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2FlashDataSet(version="
         + this.version
         + ", blocks="
         + this.blocks
         + ", checksum="
         + Arrays.toString(this.checksum)
         + ", isEncrypted="
         + this.isEncrypted
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.version.hashCode();
      result = result * 31 + this.blocks.hashCode();
      result = result * 31 + (this.checksum == null ? 0 : Arrays.hashCode(this.checksum));
      int resultTimes31 = result * 31;
      byte booleanFlag = (byte)(this.isEncrypted ? 1 : 0);
      if (this.isEncrypted) {
         booleanFlag = 1;
      }

      return resultTimes31 + booleanFlag;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2FlashDataSet otherBes2FlashDataSet)) {
         return false;
      } else if (!Intrinsics.areEqual(this.version, otherBes2FlashDataSet.version)) {
         return false;
      } else if (!Intrinsics.areEqual(this.blocks, otherBes2FlashDataSet.blocks)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.checksum, otherBes2FlashDataSet.checksum) ? false : this.isEncrypted == otherBes2FlashDataSet.isEncrypted;
      }
   }
}
