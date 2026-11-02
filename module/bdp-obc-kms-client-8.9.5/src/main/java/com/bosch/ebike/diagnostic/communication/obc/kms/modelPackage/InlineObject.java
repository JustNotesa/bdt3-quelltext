package com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage;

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
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB1\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ:\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject;",
         "",
         "signingRequest",
         "",
         "typeOfCertificate",
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject$TypeOfCertificate;",
         "permissionList",
         "isTestCertificate",
         "",
         "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject$TypeOfCertificate;Ljava/lang/String;Ljava/lang/Boolean;)V",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getPermissionList",
         "()Ljava/lang/String;",
         "getSigningRequest",
         "getTypeOfCertificate",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject$TypeOfCertificate;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject$TypeOfCertificate;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "TypeOfCertificate",
         "bdp-obc-kms-client"
   }
)
public final class InlineObject {
   @NotNull
   private final String signingRequest;
   @NotNull
   private final InlineObject.TypeOfCertificate typeOfCertificate;
   @Nullable
   private final String permissionList;
   @Nullable
   private final Boolean isTestCertificate;

   public InlineObject(
      @Json(name = "signingRequest") @NotNull String signingRequest,
      @Json(name = "typeOfCertificate") @NotNull InlineObject.TypeOfCertificate typeOfCertificate,
      @Json(name = "permissionList") @Nullable String permissionList,
      @Json(name = "isTestCertificate") @Nullable Boolean isTestCertificate
   ) {
      super();
      Intrinsics.checkNotNullParameter(signingRequest, "signingRequest");
      Intrinsics.checkNotNullParameter(typeOfCertificate, "typeOfCertificate");
      this.signingRequest = signingRequest;
      this.typeOfCertificate = typeOfCertificate;
      this.permissionList = permissionList;
      this.isTestCertificate = isTestCertificate;
   }

   public InlineObject(String signingRequest, InlineObject.TypeOfCertificate typeOfCertificate, String permissionList, Boolean isTestCertificate, int mask, DefaultConstructorMarker marker) {
      this(signingRequest, typeOfCertificate, ((mask & 4) != 0 ? null : permissionList), ((mask & 8) != 0 ? null : isTestCertificate));
   }

   @NotNull
   public final String getSigningRequest() {
      return this.signingRequest;
   }

   @NotNull
   public final InlineObject.TypeOfCertificate getTypeOfCertificate() {
      return this.typeOfCertificate;
   }

   @Nullable
   public final String getPermissionList() {
      return this.permissionList;
   }

   @Nullable
   public final Boolean isTestCertificate() {
      return this.isTestCertificate;
   }

   @NotNull
   public final String component1() {
      return this.signingRequest;
   }

   @NotNull
   public final InlineObject.TypeOfCertificate component2() {
      return this.typeOfCertificate;
   }

   @Nullable
   public final String component3() {
      return this.permissionList;
   }

   @Nullable
   public final Boolean component4() {
      return this.isTestCertificate;
   }

   @NotNull
   public final InlineObject copy(
      @Json(name = "signingRequest") @NotNull String signingRequest,
      @Json(name = "typeOfCertificate") @NotNull InlineObject.TypeOfCertificate typeOfCertificate,
      @Json(name = "permissionList") @Nullable String permissionList,
      @Json(name = "isTestCertificate") @Nullable Boolean isTestCertificate
   ) {
      Intrinsics.checkNotNullParameter(signingRequest, "signingRequest");
      Intrinsics.checkNotNullParameter(typeOfCertificate, "typeOfCertificate");
      return new InlineObject(signingRequest, typeOfCertificate, permissionList, isTestCertificate);
   }

   public static InlineObject copy$default(
      InlineObject self, String signingRequest, InlineObject.TypeOfCertificate typeOfCertificate, String permissionList, Boolean isTestCertificate, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         signingRequest = self.signingRequest;
      }

      if ((mask & 2) != 0) {
         typeOfCertificate = self.typeOfCertificate;
      }

      if ((mask & 4) != 0) {
         permissionList = self.permissionList;
      }

      if ((mask & 8) != 0) {
         isTestCertificate = self.isTestCertificate;
      }

      return self.copy(signingRequest, typeOfCertificate, permissionList, isTestCertificate);
   }

   @NotNull
   @Override
   public String toString() {
      return "InlineObject(signingRequest="
         + this.signingRequest
         + ", typeOfCertificate="
         + this.typeOfCertificate
         + ", permissionList="
         + this.permissionList
         + ", isTestCertificate="
         + this.isTestCertificate
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.signingRequest.hashCode();
      result = result * 31 + this.typeOfCertificate.hashCode();
      result = result * 31 + (this.permissionList == null ? 0 : this.permissionList.hashCode());
      return result * 31 + (this.isTestCertificate == null ? 0 : this.isTestCertificate.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof InlineObject otherInlineObject)) {
         return false;
      } else if (!Intrinsics.areEqual(this.signingRequest, otherInlineObject.signingRequest)) {
         return false;
      } else if (this.typeOfCertificate != otherInlineObject.typeOfCertificate) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.permissionList, otherInlineObject.permissionList) ? false : Intrinsics.areEqual(this.isTestCertificate, otherInlineObject.isTestCertificate);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineObject$TypeOfCertificate;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "ibd",
            "oem",
            "sp",
            "bdp-obc-kms-client"
      }
   )
   public enum TypeOfCertificate {
      @Json(name = "ibd")
      ibd("ibd"),
      @Json(name = "oem")
      oem("oem"),
      @Json(name = "sp")
      sp("sp");

      @NotNull
      private final String value;
      private static final InlineObject.TypeOfCertificate[] $VALUES = $values();

      TypeOfCertificate(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final InlineObject.TypeOfCertificate[] $values() {
         return new InlineObject.TypeOfCertificate[]{ibd, oem, sp};
      }
   }
}
