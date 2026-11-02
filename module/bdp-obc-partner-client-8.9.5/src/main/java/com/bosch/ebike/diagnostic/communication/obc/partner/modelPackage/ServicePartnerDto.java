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
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/ServicePartnerDto;",
         "",
         "servicePartnerId",
         "",
         "servicePartnerName",
         "affiliatedGroups",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/AffiliatedGroupDto;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V",
         "getAffiliatedGroups",
         "()Ljava/util/List;",
         "getServicePartnerId",
         "()Ljava/lang/String;",
         "getServicePartnerName",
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
         "bdp-obc-partner-client"
   }
)
public final class ServicePartnerDto {
   @NotNull
   private final String servicePartnerId;
   @NotNull
   private final String servicePartnerName;
   @NotNull
   private final List<AffiliatedGroupDto> affiliatedGroups;

   public ServicePartnerDto(
      @Json(name = "servicePartnerId") @NotNull String servicePartnerId,
      @Json(name = "servicePartnerName") @NotNull String servicePartnerName,
      @Json(name = "affiliatedGroups") @NotNull List<AffiliatedGroupDto> affiliatedGroups
   ) {
      super();
      Intrinsics.checkNotNullParameter(servicePartnerId, "servicePartnerId");
      Intrinsics.checkNotNullParameter(servicePartnerName, "servicePartnerName");
      Intrinsics.checkNotNullParameter(affiliatedGroups, "affiliatedGroups");
      this.servicePartnerId = servicePartnerId;
      this.servicePartnerName = servicePartnerName;
      this.affiliatedGroups = affiliatedGroups;
   }

   @NotNull
   public final String getServicePartnerId() {
      return this.servicePartnerId;
   }

   @NotNull
   public final String getServicePartnerName() {
      return this.servicePartnerName;
   }

   @NotNull
   public final List<AffiliatedGroupDto> getAffiliatedGroups() {
      return this.affiliatedGroups;
   }

   @NotNull
   public final String component1() {
      return this.servicePartnerId;
   }

   @NotNull
   public final String component2() {
      return this.servicePartnerName;
   }

   @NotNull
   public final List<AffiliatedGroupDto> component3() {
      return this.affiliatedGroups;
   }

   @NotNull
   public final ServicePartnerDto copy(
      @Json(name = "servicePartnerId") @NotNull String servicePartnerId,
      @Json(name = "servicePartnerName") @NotNull String servicePartnerName,
      @Json(name = "affiliatedGroups") @NotNull List<AffiliatedGroupDto> affiliatedGroups
   ) {
      Intrinsics.checkNotNullParameter(servicePartnerId, "servicePartnerId");
      Intrinsics.checkNotNullParameter(servicePartnerName, "servicePartnerName");
      Intrinsics.checkNotNullParameter(affiliatedGroups, "affiliatedGroups");
      return new ServicePartnerDto(servicePartnerId, servicePartnerName, affiliatedGroups);
   }

   public static ServicePartnerDto copy$default(ServicePartnerDto self, String servicePartnerId, String servicePartnerName, List affiliatedGroups, int mask, Object marker) {
      if ((mask & 1) != 0) {
         servicePartnerId = self.servicePartnerId;
      }

      if ((mask & 2) != 0) {
         servicePartnerName = self.servicePartnerName;
      }

      if ((mask & 4) != 0) {
         affiliatedGroups = self.affiliatedGroups;
      }

      return self.copy(servicePartnerId, servicePartnerName, affiliatedGroups);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServicePartnerDto(servicePartnerId="
         + this.servicePartnerId
         + ", servicePartnerName="
         + this.servicePartnerName
         + ", affiliatedGroups="
         + this.affiliatedGroups
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.servicePartnerId.hashCode();
      result = result * 31 + this.servicePartnerName.hashCode();
      return result * 31 + this.affiliatedGroups.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServicePartnerDto otherServicePartnerDto)) {
         return false;
      } else if (!Intrinsics.areEqual(this.servicePartnerId, otherServicePartnerDto.servicePartnerId)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.servicePartnerName, otherServicePartnerDto.servicePartnerName)
            ? false
            : Intrinsics.areEqual(this.affiliatedGroups, otherServicePartnerDto.affiliatedGroups);
      }
   }
}
