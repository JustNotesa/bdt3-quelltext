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
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunctionErrorResponse;",
         "",
         "success",
         "",
         "message",
         "",
         "(Ljava/lang/Boolean;Ljava/lang/String;)V",
         "getMessage",
         "()Ljava/lang/String;",
         "getSuccess",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "component1",
         "component2",
         "copy",
         "(Ljava/lang/Boolean;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunctionErrorResponse;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-service-case-SP-client"
   }
)
public final class ExternalFileJunctionErrorResponse {
   @Nullable
   private final Boolean success;
   @Nullable
   private final String message;

   public ExternalFileJunctionErrorResponse(@Json(name = "success") @Nullable Boolean success, @Json(name = "message") @Nullable String message) {
      this.success = success;
      this.message = message;
   }

   public ExternalFileJunctionErrorResponse(Boolean var1, String var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   @Nullable
   public final Boolean getSuccess() {
      return this.success;
   }

   @Nullable
   public final String getMessage() {
      return this.message;
   }

   @Nullable
   public final Boolean component1() {
      return this.success;
   }

   @Nullable
   public final String component2() {
      return this.message;
   }

   @NotNull
   public final ExternalFileJunctionErrorResponse copy(@Json(name = "success") @Nullable Boolean success, @Json(name = "message") @Nullable String message) {
      return new ExternalFileJunctionErrorResponse(success, message);
   }

   public static ExternalFileJunctionErrorResponse copy$default(ExternalFileJunctionErrorResponse var0, Boolean var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.success;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.message;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "ExternalFileJunctionErrorResponse(success=" + this.success + ", message=" + this.message + ")";
   }

   @Override
   public int hashCode() {
      int result = this.success == null ? 0 : this.success.hashCode();
      return result * 31 + (this.message == null ? 0 : this.message.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ExternalFileJunctionErrorResponse var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.success, var2.success) ? false : Intrinsics.areEqual(this.message, var2.message);
      }
   }

   public ExternalFileJunctionErrorResponse() {
      this(null, null, 3, null);
   }
}
