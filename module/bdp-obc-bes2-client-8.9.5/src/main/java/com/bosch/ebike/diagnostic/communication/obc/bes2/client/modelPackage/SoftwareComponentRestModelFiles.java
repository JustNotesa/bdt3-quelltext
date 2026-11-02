package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J+\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModelFiles;",
         "",
         "hexFile",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/FileRestModel;",
         "rsaFile",
         "fileSegmentSize",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/FileRestModel;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/FileRestModel;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/FileRestModel;)V",
         "getFileSegmentSize",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/FileRestModel;",
         "getHexFile",
         "getRsaFile",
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
         "",
         "bdp-obc-bes2-client"
   }
)
public final class SoftwareComponentRestModelFiles {
   @NotNull
   private final FileRestModel hexFile;
   @Nullable
   private final FileRestModel rsaFile;
   @Nullable
   private final FileRestModel fileSegmentSize;

   public SoftwareComponentRestModelFiles(
      @Json(name = "hexFile") @NotNull FileRestModel hexFile,
      @Json(name = "rsaFile") @Nullable FileRestModel rsaFile,
      @Json(name = "fileSegmentSize") @Nullable FileRestModel fileSegmentSize
   ) {
      super();
      Intrinsics.checkNotNullParameter(hexFile, "hexFile");
      this.hexFile = hexFile;
      this.rsaFile = rsaFile;
      this.fileSegmentSize = fileSegmentSize;
   }

   public SoftwareComponentRestModelFiles(FileRestModel hexFile, FileRestModel rsaFile, FileRestModel fileSegmentSize, int mask, DefaultConstructorMarker marker) {
      this(hexFile, ((mask & 2) != 0 ? null : rsaFile), ((mask & 4) != 0 ? null : fileSegmentSize));
   }

   @NotNull
   public final FileRestModel getHexFile() {
      return this.hexFile;
   }

   @Nullable
   public final FileRestModel getRsaFile() {
      return this.rsaFile;
   }

   @Nullable
   public final FileRestModel getFileSegmentSize() {
      return this.fileSegmentSize;
   }

   @NotNull
   public final FileRestModel component1() {
      return this.hexFile;
   }

   @Nullable
   public final FileRestModel component2() {
      return this.rsaFile;
   }

   @Nullable
   public final FileRestModel component3() {
      return this.fileSegmentSize;
   }

   @NotNull
   public final SoftwareComponentRestModelFiles copy(
      @Json(name = "hexFile") @NotNull FileRestModel hexFile,
      @Json(name = "rsaFile") @Nullable FileRestModel rsaFile,
      @Json(name = "fileSegmentSize") @Nullable FileRestModel fileSegmentSize
   ) {
      Intrinsics.checkNotNullParameter(hexFile, "hexFile");
      return new SoftwareComponentRestModelFiles(hexFile, rsaFile, fileSegmentSize);
   }

   public static SoftwareComponentRestModelFiles copy$default(
      SoftwareComponentRestModelFiles self, FileRestModel hexFile, FileRestModel rsaFile, FileRestModel fileSegmentSize, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         hexFile = self.hexFile;
      }

      if ((mask & 2) != 0) {
         rsaFile = self.rsaFile;
      }

      if ((mask & 4) != 0) {
         fileSegmentSize = self.fileSegmentSize;
      }

      return self.copy(hexFile, rsaFile, fileSegmentSize);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareComponentRestModelFiles(hexFile=" + this.hexFile + ", rsaFile=" + this.rsaFile + ", fileSegmentSize=" + this.fileSegmentSize + ')';
   }

   @Override
   public int hashCode() {
      int result = this.hexFile.hashCode();
      result = result * 31 + (this.rsaFile == null ? 0 : this.rsaFile.hashCode());
      return result * 31 + (this.fileSegmentSize == null ? 0 : this.fileSegmentSize.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoftwareComponentRestModelFiles)) {
         return false;
      } else {
         SoftwareComponentRestModelFiles otherFiles = (SoftwareComponentRestModelFiles)other;
         if (!Intrinsics.areEqual(this.hexFile, otherFiles.hexFile)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.rsaFile, otherFiles.rsaFile) ? false : Intrinsics.areEqual(this.fileSegmentSize, otherFiles.fileSegmentSize);
         }
      }
   }
}
