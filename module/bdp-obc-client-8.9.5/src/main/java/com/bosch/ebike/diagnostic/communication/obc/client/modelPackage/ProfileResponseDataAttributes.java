package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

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
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributes;",
         "",
         "ibd",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesIbd;",
         "oem",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesOem;",
         "sp",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesSp;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesIbd;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesOem;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesSp;)V",
         "getIbd",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesIbd;",
         "getOem",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesOem;",
         "getSp",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesSp;",
         "component1",
         "component2",
         "component3",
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
public final class ProfileResponseDataAttributes {
   @Nullable
   private final ProfileResponseDataAttributesIbd ibd;
   @Nullable
   private final ProfileResponseDataAttributesOem oem;
   @Nullable
   private final ProfileResponseDataAttributesSp sp;

   public ProfileResponseDataAttributes(
      @Json(name = "ibd") @Nullable ProfileResponseDataAttributesIbd ibd,
      @Json(name = "oem") @Nullable ProfileResponseDataAttributesOem oem,
      @Json(name = "sp") @Nullable ProfileResponseDataAttributesSp sp
   ) {
      this.ibd = ibd;
      this.oem = oem;
      this.sp = sp;
   }

   public ProfileResponseDataAttributes(
      ProfileResponseDataAttributesIbd ibd,
      ProfileResponseDataAttributesOem oem,
      ProfileResponseDataAttributesSp sp,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         (ProfileResponseDataAttributesIbd)((mask & 1) != 0 ? null : ibd),
         (ProfileResponseDataAttributesOem)((mask & 2) != 0 ? null : oem),
         (ProfileResponseDataAttributesSp)((mask & 4) != 0 ? null : sp)
      );
   }

   @Nullable
   public final ProfileResponseDataAttributesIbd getIbd() {
      return this.ibd;
   }

   @Nullable
   public final ProfileResponseDataAttributesOem getOem() {
      return this.oem;
   }

   @Nullable
   public final ProfileResponseDataAttributesSp getSp() {
      return this.sp;
   }

   @Nullable
   public final ProfileResponseDataAttributesIbd component1() {
      return this.ibd;
   }

   @Nullable
   public final ProfileResponseDataAttributesOem component2() {
      return this.oem;
   }

   @Nullable
   public final ProfileResponseDataAttributesSp component3() {
      return this.sp;
   }

   @NotNull
   public final ProfileResponseDataAttributes copy(
      @Json(name = "ibd") @Nullable ProfileResponseDataAttributesIbd ibd,
      @Json(name = "oem") @Nullable ProfileResponseDataAttributesOem oem,
      @Json(name = "sp") @Nullable ProfileResponseDataAttributesSp sp
   ) {
      return new ProfileResponseDataAttributes(ibd, oem, sp);
   }

   public static ProfileResponseDataAttributes copy$default(
      ProfileResponseDataAttributes self,
      ProfileResponseDataAttributesIbd ibd,
      ProfileResponseDataAttributesOem oem,
      ProfileResponseDataAttributesSp sp,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         ibd = self.ibd;
      }

      if ((mask & 2) != 0) {
         oem = self.oem;
      }

      if ((mask & 4) != 0) {
         sp = self.sp;
      }

      return self.copy(ibd, oem, sp);
   }

   @NotNull
   @Override
   public String toString() {
      return "ProfileResponseDataAttributes(ibd=" + this.ibd + ", oem=" + this.oem + ", sp=" + this.sp + ")";
   }

   @Override
   public int hashCode() {
      int result = this.ibd == null ? 0 : this.ibd.hashCode();
      result = result * 31 + (this.oem == null ? 0 : this.oem.hashCode());
      return result * 31 + (this.sp == null ? 0 : this.sp.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ProfileResponseDataAttributes otherProfileResponseDataAttributes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ibd, otherProfileResponseDataAttributes.ibd)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.oem, otherProfileResponseDataAttributes.oem) ? false : Intrinsics.areEqual(this.sp, otherProfileResponseDataAttributes.sp);
      }
   }

   public ProfileResponseDataAttributes() {
      this(null, null, null, 7, null);
   }
}
