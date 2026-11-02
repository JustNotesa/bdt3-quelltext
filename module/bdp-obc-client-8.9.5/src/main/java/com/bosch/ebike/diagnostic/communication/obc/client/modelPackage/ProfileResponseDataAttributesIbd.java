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
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesIbd;",
         "",
         "loggedInUser",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesIbdLoggedInUser;",
         "shop",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesIbdShop;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesIbdLoggedInUser;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesIbdShop;)V",
         "getLoggedInUser",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesIbdLoggedInUser;",
         "getShop",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesIbdShop;",
         "component1",
         "component2",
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
public final class ProfileResponseDataAttributesIbd {
   @Nullable
   private final ProfileResponseDataAttributesIbdLoggedInUser loggedInUser;
   @Nullable
   private final ProfileResponseDataAttributesIbdShop shop;

   public ProfileResponseDataAttributesIbd(
      @Json(name = "loggedInUser") @Nullable ProfileResponseDataAttributesIbdLoggedInUser loggedInUser,
      @Json(name = "shop") @Nullable ProfileResponseDataAttributesIbdShop shop
   ) {
      this.loggedInUser = loggedInUser;
      this.shop = shop;
   }

   public ProfileResponseDataAttributesIbd(
      ProfileResponseDataAttributesIbdLoggedInUser loggedInUser, ProfileResponseDataAttributesIbdShop shop, int mask, DefaultConstructorMarker marker
   ) {
      this(
         (ProfileResponseDataAttributesIbdLoggedInUser)((mask & 1) != 0 ? null : loggedInUser),
         (ProfileResponseDataAttributesIbdShop)((mask & 2) != 0 ? null : shop)
      );
   }

   @Nullable
   public final ProfileResponseDataAttributesIbdLoggedInUser getLoggedInUser() {
      return this.loggedInUser;
   }

   @Nullable
   public final ProfileResponseDataAttributesIbdShop getShop() {
      return this.shop;
   }

   @Nullable
   public final ProfileResponseDataAttributesIbdLoggedInUser component1() {
      return this.loggedInUser;
   }

   @Nullable
   public final ProfileResponseDataAttributesIbdShop component2() {
      return this.shop;
   }

   @NotNull
   public final ProfileResponseDataAttributesIbd copy(
      @Json(name = "loggedInUser") @Nullable ProfileResponseDataAttributesIbdLoggedInUser loggedInUser,
      @Json(name = "shop") @Nullable ProfileResponseDataAttributesIbdShop shop
   ) {
      return new ProfileResponseDataAttributesIbd(loggedInUser, shop);
   }

   public static ProfileResponseDataAttributesIbd copy$default(
      ProfileResponseDataAttributesIbd self,
      ProfileResponseDataAttributesIbdLoggedInUser loggedInUser,
      ProfileResponseDataAttributesIbdShop shop,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         loggedInUser = self.loggedInUser;
      }

      if ((mask & 2) != 0) {
         shop = self.shop;
      }

      return self.copy(loggedInUser, shop);
   }

   @NotNull
   @Override
   public String toString() {
      return "ProfileResponseDataAttributesIbd(loggedInUser=" + this.loggedInUser + ", shop=" + this.shop + ")";
   }

   @Override
   public int hashCode() {
      int result = this.loggedInUser == null ? 0 : this.loggedInUser.hashCode();
      return result * 31 + (this.shop == null ? 0 : this.shop.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ProfileResponseDataAttributesIbd otherProfileResponseDataAttributesIbd)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.loggedInUser, otherProfileResponseDataAttributesIbd.loggedInUser) ? false : Intrinsics.areEqual(this.shop, otherProfileResponseDataAttributesIbd.shop);
      }
   }

   public ProfileResponseDataAttributesIbd() {
      this(null, null, 3, null);
   }
}
