package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/UpdateSetJsonApiResponse;",
         "",
         "data",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/JsonApiResourceUpdateSetRestModel;",
         "(Ljava/util/List;)V",
         "getData",
         "()Ljava/util/List;",
         "component1",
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
public final class UpdateSetJsonApiResponse {
   @NotNull
   private final List<JsonApiResourceUpdateSetRestModel> data;

   public UpdateSetJsonApiResponse(@Json(name = "data") @NotNull List<JsonApiResourceUpdateSetRestModel> data) {
      super();
      Intrinsics.checkNotNullParameter(data, "data");
      this.data = data;
   }

   @NotNull
   public final List<JsonApiResourceUpdateSetRestModel> getData() {
      return this.data;
   }

   @NotNull
   public final List<JsonApiResourceUpdateSetRestModel> component1() {
      return this.data;
   }

   @NotNull
   public final UpdateSetJsonApiResponse copy(@Json(name = "data") @NotNull List<JsonApiResourceUpdateSetRestModel> data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return new UpdateSetJsonApiResponse(data);
   }

   public static UpdateSetJsonApiResponse copy$default(UpdateSetJsonApiResponse self, List data, int mask, Object marker) {
      if ((mask & 1) != 0) {
         data = self.data;
      }

      return self.copy(data);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetJsonApiResponse(data=" + this.data + ')';
   }

   @Override
   public int hashCode() {
      return this.data.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (!(other instanceof UpdateSetJsonApiResponse)) {
         return false;
      }

      UpdateSetJsonApiResponse otherResponse = (UpdateSetJsonApiResponse)other;
      return Intrinsics.areEqual(this.data, otherResponse.data);
   }
}
