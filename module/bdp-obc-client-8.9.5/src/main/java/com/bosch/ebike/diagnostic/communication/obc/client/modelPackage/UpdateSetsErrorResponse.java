package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsErrorResponse;",
         "",
         "errors",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsErrorResponseErrors;",
         "(Ljava/util/List;)V",
         "getErrors",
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
         "bdp-obc-client"
   }
)
public final class UpdateSetsErrorResponse {
   @Nullable
   private final List<UpdateSetsErrorResponseErrors> errors;

   public UpdateSetsErrorResponse(@Json(name = "errors") @Nullable List<UpdateSetsErrorResponseErrors> errors) {
      this.errors = errors;
   }

   public UpdateSetsErrorResponse(List errors, int mask, DefaultConstructorMarker marker) {
      this(
         (List)((mask & 1) != 0 ? null : errors)
      );
   }

   @Nullable
   public final List<UpdateSetsErrorResponseErrors> getErrors() {
      return this.errors;
   }

   @Nullable
   public final List<UpdateSetsErrorResponseErrors> component1() {
      return this.errors;
   }

   @NotNull
   public final UpdateSetsErrorResponse copy(@Json(name = "errors") @Nullable List<UpdateSetsErrorResponseErrors> errors) {
      return new UpdateSetsErrorResponse(errors);
   }

   public static UpdateSetsErrorResponse copy$default(UpdateSetsErrorResponse self, List errors, int mask, Object marker) {
      if ((mask & 1) != 0) {
         errors = self.errors;
      }

      return self.copy(errors);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetsErrorResponse(errors=" + this.errors + ")";
   }

   @Override
   public int hashCode() {
      return this.errors == null ? 0 : this.errors.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof UpdateSetsErrorResponse otherUpdateSetsErrorResponse)
            ? false
            : Intrinsics.areEqual(this.errors, otherUpdateSetsErrorResponse.errors);
      }
   }

   public UpdateSetsErrorResponse() {
      this(null, 1, null);
   }
}
