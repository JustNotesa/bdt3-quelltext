package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/BdpPermissionsDto;",
         "",
         "permissions",
         "",
         "",
         "(Ljava/util/List;)V",
         "getPermissions",
         "()Ljava/util/List;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-partner-client"
   }
)
public final class BdpPermissionsDto {
   @NotNull
   private final List<String> permissions;

   public BdpPermissionsDto(@Json(name = "permissions") @NotNull List<String> permissions) {
      super();
      Intrinsics.checkNotNullParameter(permissions, "permissions");
      this.permissions = permissions;
   }

   @NotNull
   public final List<String> getPermissions() {
      return this.permissions;
   }

   @NotNull
   public final List<String> component1() {
      return this.permissions;
   }

   @NotNull
   public final BdpPermissionsDto copy(@Json(name = "permissions") @NotNull List<String> permissions) {
      Intrinsics.checkNotNullParameter(permissions, "permissions");
      return new BdpPermissionsDto(permissions);
   }

   public static BdpPermissionsDto copy$default(BdpPermissionsDto self, List permissions, int mask, Object marker) {
      if ((mask & 1) != 0) {
         permissions = self.permissions;
      }

      return self.copy(permissions);
   }

   @NotNull
   @Override
   public String toString() {
      return "BdpPermissionsDto(permissions=" + this.permissions + ")";
   }

   @Override
   public int hashCode() {
      return this.permissions.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof BdpPermissionsDto otherBdpPermissionsDto) ? false : Intrinsics.areEqual(this.permissions, otherBdpPermissionsDto.permissions);
      }
   }
}
