package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J]\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020'H\u00d6\u0001J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e\u00a8\u0006)",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ReportUserInputFormData;",
         "",
         "name",
         "",
         "street",
         "city",
         "telephone",
         "email",
         "website",
         "customerNumber",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getCity",
         "()Ljava/lang/String;",
         "setCity",
         "(Ljava/lang/String;)V",
         "getCustomerNumber",
         "setCustomerNumber",
         "getEmail",
         "setEmail",
         "getName",
         "setName",
         "getStreet",
         "setStreet",
         "getTelephone",
         "setTelephone",
         "getWebsite",
         "setWebsite",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "eds-bdp-ui"
   }
)
public final class ReportUserInputFormData {
   @Nullable
   private String name;
   @Nullable
   private String street;
   @Nullable
   private String city;
   @Nullable
   private String telephone;
   @Nullable
   private String email;
   @Nullable
   private String website;
   @Nullable
   private String customerNumber;

   public ReportUserInputFormData(
      @Nullable String name,
      @Nullable String street,
      @Nullable String city,
      @Nullable String telephone,
      @Nullable String email,
      @Nullable String website,
      @Nullable String customerNumber
   ) {
      this.name = name;
      this.street = street;
      this.city = city;
      this.telephone = telephone;
      this.email = email;
      this.website = website;
      this.customerNumber = customerNumber;
   }

   public ReportUserInputFormData(
      String var1, String var2, String var3, String var4, String var5, String var6, String var7, int var8, DefaultConstructorMarker var9
   ) {
      if ((var8 & 1) != 0) {
         var1 = null;
      }

      if ((var8 & 2) != 0) {
         var2 = null;
      }

      if ((var8 & 4) != 0) {
         var3 = null;
      }

      if ((var8 & 8) != 0) {
         var4 = null;
      }

      if ((var8 & 16) != 0) {
         var5 = null;
      }

      if ((var8 & 32) != 0) {
         var6 = null;
      }

      if ((var8 & 64) != 0) {
         var7 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7);
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   public final void setName(@Nullable String $set$$$) {
      this.name = $set$$$;
   }

   @Nullable
   public final String getStreet() {
      return this.street;
   }

   public final void setStreet(@Nullable String $set$$$) {
      this.street = $set$$$;
   }

   @Nullable
   public final String getCity() {
      return this.city;
   }

   public final void setCity(@Nullable String $set$$$) {
      this.city = $set$$$;
   }

   @Nullable
   public final String getTelephone() {
      return this.telephone;
   }

   public final void setTelephone(@Nullable String $set$$$) {
      this.telephone = $set$$$;
   }

   @Nullable
   public final String getEmail() {
      return this.email;
   }

   public final void setEmail(@Nullable String $set$$$) {
      this.email = $set$$$;
   }

   @Nullable
   public final String getWebsite() {
      return this.website;
   }

   public final void setWebsite(@Nullable String $set$$$) {
      this.website = $set$$$;
   }

   @Nullable
   public final String getCustomerNumber() {
      return this.customerNumber;
   }

   public final void setCustomerNumber(@Nullable String $set$$$) {
      this.customerNumber = $set$$$;
   }

   @Nullable
   public final String component1() {
      return this.name;
   }

   @Nullable
   public final String component2() {
      return this.street;
   }

   @Nullable
   public final String component3() {
      return this.city;
   }

   @Nullable
   public final String component4() {
      return this.telephone;
   }

   @Nullable
   public final String component5() {
      return this.email;
   }

   @Nullable
   public final String component6() {
      return this.website;
   }

   @Nullable
   public final String component7() {
      return this.customerNumber;
   }

   @NotNull
   public final ReportUserInputFormData copy(
      @Nullable String name,
      @Nullable String street,
      @Nullable String city,
      @Nullable String telephone,
      @Nullable String email,
      @Nullable String website,
      @Nullable String customerNumber
   ) {
      return new ReportUserInputFormData(name, street, city, telephone, email, website, customerNumber);
   }

   public static ReportUserInputFormData copy$default(
      ReportUserInputFormData var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, int var8, Object var9
   ) {
      if ((var8 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.street;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.city;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.telephone;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.email;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.website;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.customerNumber;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReportUserInputFormData(name="
         + this.name
         + ", street="
         + this.street
         + ", city="
         + this.city
         + ", telephone="
         + this.telephone
         + ", email="
         + this.email
         + ", website="
         + this.website
         + ", customerNumber="
         + this.customerNumber
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.name == null ? 0 : this.name.hashCode();
      result = result * 31 + (this.street == null ? 0 : this.street.hashCode());
      result = result * 31 + (this.city == null ? 0 : this.city.hashCode());
      result = result * 31 + (this.telephone == null ? 0 : this.telephone.hashCode());
      result = result * 31 + (this.email == null ? 0 : this.email.hashCode());
      result = result * 31 + (this.website == null ? 0 : this.website.hashCode());
      return result * 31 + (this.customerNumber == null ? 0 : this.customerNumber.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReportUserInputFormData var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, var2.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.street, var2.street)) {
         return false;
      } else if (!Intrinsics.areEqual(this.city, var2.city)) {
         return false;
      } else if (!Intrinsics.areEqual(this.telephone, var2.telephone)) {
         return false;
      } else if (!Intrinsics.areEqual(this.email, var2.email)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.website, var2.website) ? false : Intrinsics.areEqual(this.customerNumber, var2.customerNumber);
      }
   }

   public ReportUserInputFormData() {
      this(null, null, null, null, null, null, null, 127, null);
   }
}
