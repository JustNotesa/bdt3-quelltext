package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/FileRestModel;",
         "",
         "url",
         "",
         "propertySize",
         "",
         "(Ljava/lang/String;I)V",
         "getPropertySize",
         "()I",
         "getUrl",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "bdp-obc-bes2-client"
   }
)
public final class FileRestModel {
   @NotNull
   private final String url;
   private final int propertySize;

   public FileRestModel(@Json(name = "url") @NotNull String url, @Json(name = "size") int propertySize) {
      super();
      Intrinsics.checkNotNullParameter(url, "url");
      this.url = url;
      this.propertySize = propertySize;
   }

   @NotNull
   public final String getUrl() {
      return this.url;
   }

   public final int getPropertySize() {
      return this.propertySize;
   }

   @NotNull
   public final String component1() {
      return this.url;
   }

   public final int component2() {
      return this.propertySize;
   }

   @NotNull
   public final FileRestModel copy(@Json(name = "url") @NotNull String url, @Json(name = "size") int propertySize) {
      Intrinsics.checkNotNullParameter(url, "url");
      return new FileRestModel(url, propertySize);
   }

   public static FileRestModel copy$default(FileRestModel self, String url, int propertySize, int mask, Object marker) {
      if ((mask & 1) != 0) {
         url = self.url;
      }

      if ((mask & 2) != 0) {
         propertySize = self.propertySize;
      }

      return self.copy(url, propertySize);
   }

   @NotNull
   @Override
   public String toString() {
      return "FileRestModel(url=" + this.url + ", propertySize=" + this.propertySize + ')';
   }

   @Override
   public int hashCode() {
      int result = this.url.hashCode();
      return result * 31 + Integer.hashCode(this.propertySize);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (!(other instanceof FileRestModel)) {
         return false;
      }

      FileRestModel otherModel = (FileRestModel)other;
      return !Intrinsics.areEqual(this.url, otherModel.url) ? false : this.propertySize == otherModel.propertySize;
   }
}
