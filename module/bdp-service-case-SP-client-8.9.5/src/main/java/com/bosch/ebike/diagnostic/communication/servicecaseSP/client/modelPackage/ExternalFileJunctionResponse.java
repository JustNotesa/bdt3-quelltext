package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage;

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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunctionResponse;",
         "",
         "success",
         "",
         "input",
         "response",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunction;",
         "(Ljava/lang/Boolean;Ljava/lang/Object;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunction;)V",
         "getInput",
         "()Ljava/lang/Object;",
         "getResponse",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunction;",
         "getSuccess",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "component1",
         "component2",
         "component3",
         "copy",
         "(Ljava/lang/Boolean;Ljava/lang/Object;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunction;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunctionResponse;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-service-case-SP-client"
   }
)
public final class ExternalFileJunctionResponse {
   @Nullable
   private final Boolean success;
   @Nullable
   private final Object input;
   @Nullable
   private final ExternalFileJunction response;

   public ExternalFileJunctionResponse(
      @Json(name = "success") @Nullable Boolean success,
      @Json(name = "input") @Nullable Object input,
      @Json(name = "response") @Nullable ExternalFileJunction response
   ) {
      this.success = success;
      this.input = input;
      this.response = response;
   }

   public ExternalFileJunctionResponse(Boolean success, Object input, ExternalFileJunction response, int mask, DefaultConstructorMarker marker) {
      this(
         (Boolean)((mask & 1) != 0 ? null : success),
         (Object)((mask & 2) != 0 ? null : input),
         (ExternalFileJunction)((mask & 4) != 0 ? null : response)
      );
   }

   @Nullable
   public final Boolean getSuccess() {
      return this.success;
   }

   @Nullable
   public final Object getInput() {
      return this.input;
   }

   @Nullable
   public final ExternalFileJunction getResponse() {
      return this.response;
   }

   @Nullable
   public final Boolean component1() {
      return this.success;
   }

   @Nullable
   public final Object component2() {
      return this.input;
   }

   @Nullable
   public final ExternalFileJunction component3() {
      return this.response;
   }

   @NotNull
   public final ExternalFileJunctionResponse copy(
      @Json(name = "success") @Nullable Boolean success,
      @Json(name = "input") @Nullable Object input,
      @Json(name = "response") @Nullable ExternalFileJunction response
   ) {
      return new ExternalFileJunctionResponse(success, input, response);
   }

   public static ExternalFileJunctionResponse copy$default(
      ExternalFileJunctionResponse self, Boolean success, Object input, ExternalFileJunction response, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         success = self.success;
      }

      if ((mask & 2) != 0) {
         input = self.input;
      }

      if ((mask & 4) != 0) {
         response = self.response;
      }

      return self.copy(success, input, response);
   }

   @NotNull
   @Override
   public String toString() {
      return "ExternalFileJunctionResponse(success=" + this.success + ", input=" + this.input + ", response=" + this.response + ")";
   }

   @Override
   public int hashCode() {
      int result = this.success == null ? 0 : this.success.hashCode();
      result = result * 31 + (this.input == null ? 0 : this.input.hashCode());
      return result * 31 + (this.response == null ? 0 : this.response.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ExternalFileJunctionResponse otherExternalFileJunctionResponse)) {
         return false;
      } else if (!Intrinsics.areEqual(this.success, otherExternalFileJunctionResponse.success)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.input, otherExternalFileJunctionResponse.input) ? false : Intrinsics.areEqual(this.response, otherExternalFileJunctionResponse.response);
      }
   }

   public ExternalFileJunctionResponse() {
      this(null, null, null, 7, null);
   }
}
