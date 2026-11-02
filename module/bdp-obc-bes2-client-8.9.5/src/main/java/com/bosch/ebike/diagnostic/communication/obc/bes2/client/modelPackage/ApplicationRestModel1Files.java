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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00c6\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\bH\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/ApplicationRestModel1Files;",
         "",
         "hexFile",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/FileRestModel;",
         "rsaFile",
         "",
         "fileSegmentSize",
         "",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/FileRestModel;Ljava/lang/String;Ljava/util/List;)V",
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
public final class ApplicationRestModel1Files {
   @NotNull
   private final FileRestModel hexFile;
   @NotNull
   private final String rsaFile;
   @Nullable
   private final List<Integer> fileSegmentSize;

   public ApplicationRestModel1Files(
      @Json(name = "hexFile") @NotNull FileRestModel hexFile,
      @Json(name = "rsaFile") @NotNull String rsaFile,
      @Json(name = "fileSegmentSize") @Nullable List<Integer> fileSegmentSize
   ) {
      super();
      Intrinsics.checkNotNullParameter(hexFile, "hexFile");
      Intrinsics.checkNotNullParameter(rsaFile, "rsaFile");
      this.hexFile = hexFile;
      this.rsaFile = rsaFile;
      this.fileSegmentSize = fileSegmentSize;
   }

   public ApplicationRestModel1Files(FileRestModel hexFile, String rsaFile, List fileSegmentSize, int mask, DefaultConstructorMarker marker) {
      this(hexFile, rsaFile, ((mask & 4) != 0 ? null : fileSegmentSize));
   }

   @NotNull
   public final FileRestModel getHexFile() {
      return this.hexFile;
   }

   @NotNull
   public final String getRsaFile() {
      return this.rsaFile;
   }

   @Nullable
   public final List<Integer> getFileSegmentSize() {
      return this.fileSegmentSize;
   }

   @NotNull
   public final FileRestModel component1() {
      return this.hexFile;
   }

   @NotNull
   public final String component2() {
      return this.rsaFile;
   }

   @Nullable
   public final List<Integer> component3() {
      return this.fileSegmentSize;
   }

   @NotNull
   public final ApplicationRestModel1Files copy(
      @Json(name = "hexFile") @NotNull FileRestModel hexFile,
      @Json(name = "rsaFile") @NotNull String rsaFile,
      @Json(name = "fileSegmentSize") @Nullable List<Integer> fileSegmentSize
   ) {
      Intrinsics.checkNotNullParameter(hexFile, "hexFile");
      Intrinsics.checkNotNullParameter(rsaFile, "rsaFile");
      return new ApplicationRestModel1Files(hexFile, rsaFile, fileSegmentSize);
   }

   public static ApplicationRestModel1Files copy$default(ApplicationRestModel1Files self, FileRestModel hexFile, String rsaFile, List fileSegmentSize, int mask, Object marker) {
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
      return "ApplicationRestModel1Files(hexFile=" + this.hexFile + ", rsaFile=" + this.rsaFile + ", fileSegmentSize=" + this.fileSegmentSize + ')';
   }

   @Override
   public int hashCode() {
      int result = this.hexFile.hashCode();
      result = result * 31 + this.rsaFile.hashCode();
      return result * 31 + (this.fileSegmentSize == null ? 0 : this.fileSegmentSize.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ApplicationRestModel1Files)) {
         return false;
      } else {
         ApplicationRestModel1Files otherFiles = (ApplicationRestModel1Files)other;
         if (!Intrinsics.areEqual(this.hexFile, otherFiles.hexFile)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.rsaFile, otherFiles.rsaFile) ? false : Intrinsics.areEqual(this.fileSegmentSize, otherFiles.fileSegmentSize);
         }
      }
   }
}
