package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsProduct;",
         "",
         "id",
         "",
         "version",
         "",
         "(Ljava/lang/String;I)V",
         "getId",
         "()Ljava/lang/String;",
         "getVersion",
         "()I",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "bdp-obc-client"
   }
)
public final class UpdateSetIbdRequestApplicationsProduct {
   @NotNull
   private final String id;
   private final int version;

   public UpdateSetIbdRequestApplicationsProduct(@Json(name = "id") @NotNull String id, @Json(name = "version") int version) {
      super();
      Intrinsics.checkNotNullParameter(id, "id");
      this.id = id;
      this.version = version;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   public final int getVersion() {
      return this.version;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   public final int component2() {
      return this.version;
   }

   @NotNull
   public final UpdateSetIbdRequestApplicationsProduct copy(@Json(name = "id") @NotNull String id, @Json(name = "version") int version) {
      Intrinsics.checkNotNullParameter(id, "id");
      return new UpdateSetIbdRequestApplicationsProduct(id, version);
   }

   public static UpdateSetIbdRequestApplicationsProduct copy$default(
      UpdateSetIbdRequestApplicationsProduct self, String id, int version, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         id = self.id;
      }

      if ((mask & 2) != 0) {
         version = self.version;
      }

      return self.copy(id, version);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetIbdRequestApplicationsProduct(id=" + this.id + ", version=" + this.version + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      return result * 31 + Integer.hashCode(this.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetIbdRequestApplicationsProduct otherUpdateSetIbdRequestApplicationsProduct)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.id, otherUpdateSetIbdRequestApplicationsProduct.id)
            ? false
            : this.version == otherUpdateSetIbdRequestApplicationsProduct.version;
      }
   }
}
