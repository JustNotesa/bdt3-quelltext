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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J-\u0010\u0011\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountLicenseOverviewDto;",
         "",
         "licenseBindings",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/LicenseDto;",
         "maxAmountOfLicenses",
         "",
         "contactsCertifiedForBdp",
         "(Ljava/util/List;II)V",
         "getContactsCertifiedForBdp",
         "()I",
         "getLicenseBindings",
         "()Ljava/util/List;",
         "getMaxAmountOfLicenses",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "",
         "bdp-obc-partner-client"
   }
)
public final class IbdAccountLicenseOverviewDto {
   @NotNull
   private final List<LicenseDto> licenseBindings;
   private final int maxAmountOfLicenses;
   private final int contactsCertifiedForBdp;

   public IbdAccountLicenseOverviewDto(
      @Json(name = "licenseBindings") @NotNull List<LicenseDto> licenseBindings,
      @Json(name = "maxAmountOfLicenses") int maxAmountOfLicenses,
      @Json(name = "contactsCertifiedForBdp") int contactsCertifiedForBdp
   ) {
      super();
      Intrinsics.checkNotNullParameter(licenseBindings, "licenseBindings");
      this.licenseBindings = licenseBindings;
      this.maxAmountOfLicenses = maxAmountOfLicenses;
      this.contactsCertifiedForBdp = contactsCertifiedForBdp;
   }

   @NotNull
   public final List<LicenseDto> getLicenseBindings() {
      return this.licenseBindings;
   }

   public final int getMaxAmountOfLicenses() {
      return this.maxAmountOfLicenses;
   }

   public final int getContactsCertifiedForBdp() {
      return this.contactsCertifiedForBdp;
   }

   @NotNull
   public final List<LicenseDto> component1() {
      return this.licenseBindings;
   }

   public final int component2() {
      return this.maxAmountOfLicenses;
   }

   public final int component3() {
      return this.contactsCertifiedForBdp;
   }

   @NotNull
   public final IbdAccountLicenseOverviewDto copy(
      @Json(name = "licenseBindings") @NotNull List<LicenseDto> licenseBindings,
      @Json(name = "maxAmountOfLicenses") int maxAmountOfLicenses,
      @Json(name = "contactsCertifiedForBdp") int contactsCertifiedForBdp
   ) {
      Intrinsics.checkNotNullParameter(licenseBindings, "licenseBindings");
      return new IbdAccountLicenseOverviewDto(licenseBindings, maxAmountOfLicenses, contactsCertifiedForBdp);
   }

   public static IbdAccountLicenseOverviewDto copy$default(
      IbdAccountLicenseOverviewDto self, List licenseBindings, int maxAmountOfLicenses, int contactsCertifiedForBdp, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         licenseBindings = self.licenseBindings;
      }

      if ((mask & 2) != 0) {
         maxAmountOfLicenses = self.maxAmountOfLicenses;
      }

      if ((mask & 4) != 0) {
         contactsCertifiedForBdp = self.contactsCertifiedForBdp;
      }

      return self.copy(licenseBindings, maxAmountOfLicenses, contactsCertifiedForBdp);
   }

   @NotNull
   @Override
   public String toString() {
      return "IbdAccountLicenseOverviewDto(licenseBindings="
         + this.licenseBindings
         + ", maxAmountOfLicenses="
         + this.maxAmountOfLicenses
         + ", contactsCertifiedForBdp="
         + this.contactsCertifiedForBdp
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.licenseBindings.hashCode();
      result = result * 31 + Integer.hashCode(this.maxAmountOfLicenses);
      return result * 31 + Integer.hashCode(this.contactsCertifiedForBdp);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IbdAccountLicenseOverviewDto otherIbdAccountLicenseOverviewDto)) {
         return false;
      } else if (!Intrinsics.areEqual(this.licenseBindings, otherIbdAccountLicenseOverviewDto.licenseBindings)) {
         return false;
      } else {
         return this.maxAmountOfLicenses != otherIbdAccountLicenseOverviewDto.maxAmountOfLicenses ? false : this.contactsCertifiedForBdp == otherIbdAccountLicenseOverviewDto.contactsCertifiedForBdp;
      }
   }
}
