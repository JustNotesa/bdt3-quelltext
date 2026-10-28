package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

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
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u00c6\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/UserProfileDto;",
         "",
         "empty",
         "",
         "ibd",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdDto;",
         "oemAccount",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/OemAccountDto;",
         "sp",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/SpDto;",
         "(ZLcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdDto;Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/OemAccountDto;Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/SpDto;)V",
         "getEmpty",
         "()Z",
         "getIbd",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdDto;",
         "getOemAccount",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/OemAccountDto;",
         "getSp",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/SpDto;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-partner-client"
   }
)
public final class UserProfileDto {
   private final boolean empty;
   @Nullable
   private final IbdDto ibd;
   @Nullable
   private final OemAccountDto oemAccount;
   @Nullable
   private final SpDto sp;

   public UserProfileDto(
      @Json(name = "empty") boolean empty,
      @Json(name = "ibd") @Nullable IbdDto ibd,
      @Json(name = "oemAccount") @Nullable OemAccountDto oemAccount,
      @Json(name = "sp") @Nullable SpDto sp
   ) {
      this.empty = empty;
      this.ibd = ibd;
      this.oemAccount = oemAccount;
      this.sp = sp;
   }

   public UserProfileDto(boolean var1, IbdDto var2, OemAccountDto var3, SpDto var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   public final boolean getEmpty() {
      return this.empty;
   }

   @Nullable
   public final IbdDto getIbd() {
      return this.ibd;
   }

   @Nullable
   public final OemAccountDto getOemAccount() {
      return this.oemAccount;
   }

   @Nullable
   public final SpDto getSp() {
      return this.sp;
   }

   public final boolean component1() {
      return this.empty;
   }

   @Nullable
   public final IbdDto component2() {
      return this.ibd;
   }

   @Nullable
   public final OemAccountDto component3() {
      return this.oemAccount;
   }

   @Nullable
   public final SpDto component4() {
      return this.sp;
   }

   @NotNull
   public final UserProfileDto copy(
      @Json(name = "empty") boolean empty,
      @Json(name = "ibd") @Nullable IbdDto ibd,
      @Json(name = "oemAccount") @Nullable OemAccountDto oemAccount,
      @Json(name = "sp") @Nullable SpDto sp
   ) {
      return new UserProfileDto(empty, ibd, oemAccount, sp);
   }

   public static UserProfileDto copy$default(UserProfileDto var0, boolean var1, IbdDto var2, OemAccountDto var3, SpDto var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.empty;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.ibd;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.oemAccount;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.sp;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "UserProfileDto(empty=" + this.empty + ", ibd=" + this.ibd + ", oemAccount=" + this.oemAccount + ", sp=" + this.sp + ")";
   }

   @Override
   public int hashCode() {
      byte var10000 = this.empty;
      if (this.empty) {
         var10000 = 1;
      }

      int result = var10000;
      result = result * 31 + (this.ibd == null ? 0 : this.ibd.hashCode());
      result = result * 31 + (this.oemAccount == null ? 0 : this.oemAccount.hashCode());
      return result * 31 + (this.sp == null ? 0 : this.sp.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UserProfileDto var2)) {
         return false;
      } else if (this.empty != var2.empty) {
         return false;
      } else if (!Intrinsics.areEqual(this.ibd, var2.ibd)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.oemAccount, var2.oemAccount) ? false : Intrinsics.areEqual(this.sp, var2.sp);
      }
   }
}
