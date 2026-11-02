package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdUserProfileDto;",
         "",
         "loggedInUser",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdUserProfileLoggedInUserDto;",
         "shop",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdUserProfileShopDto;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdUserProfileLoggedInUserDto;Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdUserProfileShopDto;)V",
         "getLoggedInUser",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdUserProfileLoggedInUserDto;",
         "getShop",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdUserProfileShopDto;",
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
         "bdp-obc-partner-client"
   }
)
public final class IbdUserProfileDto {
   @NotNull
   private final IbdUserProfileLoggedInUserDto loggedInUser;
   @NotNull
   private final IbdUserProfileShopDto shop;

   public IbdUserProfileDto(
      @Json(name = "loggedInUser") @NotNull IbdUserProfileLoggedInUserDto loggedInUser, @Json(name = "shop") @NotNull IbdUserProfileShopDto shop
   ) {
      super();
      Intrinsics.checkNotNullParameter(loggedInUser, "loggedInUser");
      Intrinsics.checkNotNullParameter(shop, "shop");
      this.loggedInUser = loggedInUser;
      this.shop = shop;
   }

   @NotNull
   public final IbdUserProfileLoggedInUserDto getLoggedInUser() {
      return this.loggedInUser;
   }

   @NotNull
   public final IbdUserProfileShopDto getShop() {
      return this.shop;
   }

   @NotNull
   public final IbdUserProfileLoggedInUserDto component1() {
      return this.loggedInUser;
   }

   @NotNull
   public final IbdUserProfileShopDto component2() {
      return this.shop;
   }

   @NotNull
   public final IbdUserProfileDto copy(
      @Json(name = "loggedInUser") @NotNull IbdUserProfileLoggedInUserDto loggedInUser, @Json(name = "shop") @NotNull IbdUserProfileShopDto shop
   ) {
      Intrinsics.checkNotNullParameter(loggedInUser, "loggedInUser");
      Intrinsics.checkNotNullParameter(shop, "shop");
      return new IbdUserProfileDto(loggedInUser, shop);
   }

   public static IbdUserProfileDto copy$default(
      IbdUserProfileDto instance, IbdUserProfileLoggedInUserDto loggedInUser, IbdUserProfileShopDto shop, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         loggedInUser = instance.loggedInUser;
      }

      if ((mask & 2) != 0) {
         shop = instance.shop;
      }

      return instance.copy(loggedInUser, shop);
   }

   @NotNull
   @Override
   public String toString() {
      return "IbdUserProfileDto(loggedInUser=" + this.loggedInUser + ", shop=" + this.shop + ")";
   }

   @Override
   public int hashCode() {
      int result = this.loggedInUser.hashCode();
      return result * 31 + this.shop.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IbdUserProfileDto otherIbdUserProfileDto)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.loggedInUser, otherIbdUserProfileDto.loggedInUser) ? false : Intrinsics.areEqual(this.shop, otherIbdUserProfileDto.shop);
      }
   }
}
