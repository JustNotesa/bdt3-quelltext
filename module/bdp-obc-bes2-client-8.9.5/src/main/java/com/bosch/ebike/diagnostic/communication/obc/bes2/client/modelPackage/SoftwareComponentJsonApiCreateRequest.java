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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentJsonApiCreateRequest;",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentCreateJsonApiResource;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentCreateJsonApiResource;)V",
         "getData",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentCreateJsonApiResource;",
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
public final class SoftwareComponentJsonApiCreateRequest {
   @NotNull
   private final SoftwareComponentCreateJsonApiResource data;

   public SoftwareComponentJsonApiCreateRequest(@Json(name = "data") @NotNull SoftwareComponentCreateJsonApiResource data) {
      super();
      Intrinsics.checkNotNullParameter(data, "data");
      this.data = data;
   }

   @NotNull
   public final SoftwareComponentCreateJsonApiResource getData() {
      return this.data;
   }

   @NotNull
   public final SoftwareComponentCreateJsonApiResource component1() {
      return this.data;
   }

   @NotNull
   public final SoftwareComponentJsonApiCreateRequest copy(@Json(name = "data") @NotNull SoftwareComponentCreateJsonApiResource data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return new SoftwareComponentJsonApiCreateRequest(data);
   }

   public static SoftwareComponentJsonApiCreateRequest copy$default(
      SoftwareComponentJsonApiCreateRequest self, SoftwareComponentCreateJsonApiResource data, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         data = self.data;
      }

      return self.copy(data);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareComponentJsonApiCreateRequest(data=" + this.data + ')';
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

      if (!(other instanceof SoftwareComponentJsonApiCreateRequest)) {
         return false;
      }

      SoftwareComponentJsonApiCreateRequest otherRequest = (SoftwareComponentJsonApiCreateRequest)other;
      return Intrinsics.areEqual(this.data, otherRequest.data);
   }
}
