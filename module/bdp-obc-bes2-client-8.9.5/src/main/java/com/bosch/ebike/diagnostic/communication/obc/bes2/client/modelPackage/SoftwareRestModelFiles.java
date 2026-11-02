package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u00c6\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\bH\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareRestModelFiles;",
         "",
         "hexFile",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/FileRestModel;",
         "fileSegmentSize",
         "",
         "",
         "rsaFile",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/FileRestModel;Ljava/util/List;Ljava/lang/String;)V",
         "getFileSegmentSize",
         "()Ljava/util/List;",
         "getHexFile",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/FileRestModel;",
         "getRsaFile",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "bdp-obc-bes2-client"
   }
)
public final class SoftwareRestModelFiles {
   @NotNull
   private final FileRestModel hexFile;
   @NotNull
   private final List<Integer> fileSegmentSize;
   @Nullable
   private final String rsaFile;

   public SoftwareRestModelFiles(
      @Json(name = "hexFile") @NotNull FileRestModel hexFile,
      @Json(name = "fileSegmentSize") @NotNull List<Integer> fileSegmentSize,
      @Json(name = "rsaFile") @Nullable String rsaFile
   ) {
      super();
      Intrinsics.checkNotNullParameter(hexFile, "hexFile");
      Intrinsics.checkNotNullParameter(fileSegmentSize, "fileSegmentSize");
      this.hexFile = hexFile;
      this.fileSegmentSize = fileSegmentSize;
      this.rsaFile = rsaFile;
   }

   public SoftwareRestModelFiles(FileRestModel hexFile, List fileSegmentSize, String rsaFile, int mask, DefaultConstructorMarker marker) {
      this(hexFile, fileSegmentSize, ((mask & 4) != 0 ? null : rsaFile));
   }

   @NotNull
   public final FileRestModel getHexFile() {
      return this.hexFile;
   }

   @NotNull
   public final List<Integer> getFileSegmentSize() {
      return this.fileSegmentSize;
   }

   @Nullable
   public final String getRsaFile() {
      return this.rsaFile;
   }

   @NotNull
   public final FileRestModel component1() {
      return this.hexFile;
   }

   @NotNull
   public final List<Integer> component2() {
      return this.fileSegmentSize;
   }

   @Nullable
   public final String component3() {
      return this.rsaFile;
   }

   @NotNull
   public final SoftwareRestModelFiles copy(
      @Json(name = "hexFile") @NotNull FileRestModel hexFile,
      @Json(name = "fileSegmentSize") @NotNull List<Integer> fileSegmentSize,
      @Json(name = "rsaFile") @Nullable String rsaFile
   ) {
      Intrinsics.checkNotNullParameter(hexFile, "hexFile");
      Intrinsics.checkNotNullParameter(fileSegmentSize, "fileSegmentSize");
      return new SoftwareRestModelFiles(hexFile, fileSegmentSize, rsaFile);
   }

   public static SoftwareRestModelFiles copy$default(SoftwareRestModelFiles self, FileRestModel hexFile, List fileSegmentSize, String rsaFile, int mask, Object marker) {
      if ((mask & 1) != 0) {
         hexFile = self.hexFile;
      }

      if ((mask & 2) != 0) {
         fileSegmentSize = self.fileSegmentSize;
      }

      if ((mask & 4) != 0) {
         rsaFile = self.rsaFile;
      }

      return self.copy(hexFile, fileSegmentSize, rsaFile);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareRestModelFiles(hexFile=" + this.hexFile + ", fileSegmentSize=" + this.fileSegmentSize + ", rsaFile=" + this.rsaFile + ')';
   }

   @Override
   public int hashCode() {
      int result = this.hexFile.hashCode();
      result = result * 31 + this.fileSegmentSize.hashCode();
      return result * 31 + (this.rsaFile == null ? 0 : this.rsaFile.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoftwareRestModelFiles)) {
         return false;
      } else {
         SoftwareRestModelFiles otherFiles = (SoftwareRestModelFiles)other;
         if (!Intrinsics.areEqual(this.hexFile, otherFiles.hexFile)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.fileSegmentSize, otherFiles.fileSegmentSize) ? false : Intrinsics.areEqual(this.rsaFile, otherFiles.rsaFile);
         }
      }
   }
}
