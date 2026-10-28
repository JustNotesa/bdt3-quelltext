package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage;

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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0003J8\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunctionCollectionResponse;",
         "",
         "success",
         "",
         "input",
         "response",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunction;",
         "(Ljava/lang/Boolean;Ljava/lang/Object;Ljava/util/List;)V",
         "getInput",
         "()Ljava/lang/Object;",
         "getResponse",
         "()Ljava/util/List;",
         "getSuccess",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "component1",
         "component2",
         "component3",
         "copy",
         "(Ljava/lang/Boolean;Ljava/lang/Object;Ljava/util/List;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunctionCollectionResponse;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-service-case-SP-client"
   }
)
public final class ExternalFileJunctionCollectionResponse {
   @Nullable
   private final Boolean success;
   @Nullable
   private final Object input;
   @Nullable
   private final List<ExternalFileJunction> response;

   public ExternalFileJunctionCollectionResponse(
      @Json(name = "success") @Nullable Boolean success,
      @Json(name = "input") @Nullable Object input,
      @Json(name = "response") @Nullable List<ExternalFileJunction> response
   ) {
      this.success = success;
      this.input = input;
      this.response = response;
   }

   public ExternalFileJunctionCollectionResponse(Boolean var1, Object var2, List var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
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
   public final List<ExternalFileJunction> getResponse() {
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
   public final List<ExternalFileJunction> component3() {
      return this.response;
   }

   @NotNull
   public final ExternalFileJunctionCollectionResponse copy(
      @Json(name = "success") @Nullable Boolean success,
      @Json(name = "input") @Nullable Object input,
      @Json(name = "response") @Nullable List<ExternalFileJunction> response
   ) {
      return new ExternalFileJunctionCollectionResponse(success, input, response);
   }

   public static ExternalFileJunctionCollectionResponse copy$default(
      ExternalFileJunctionCollectionResponse var0, Boolean var1, Object var2, List var3, int var4, Object var5
   ) {
      if ((var4 & 1) != 0) {
         var1 = var0.success;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.input;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.response;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "ExternalFileJunctionCollectionResponse(success=" + this.success + ", input=" + this.input + ", response=" + this.response + ")";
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
      } else if (!(other instanceof ExternalFileJunctionCollectionResponse var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.success, var2.success)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.input, var2.input) ? false : Intrinsics.areEqual(this.response, var2.response);
      }
   }

   public ExternalFileJunctionCollectionResponse() {
      this(null, null, null, 7, null);
   }
}
