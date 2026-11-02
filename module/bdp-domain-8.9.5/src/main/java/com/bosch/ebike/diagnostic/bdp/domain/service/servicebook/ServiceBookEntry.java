package com.bosch.ebike.diagnostic.bdp.domain.service.servicebook;

import java.time.ZonedDateTime;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0002\u0010\u0012J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010 J\t\u0010'\u001a\u00020\tH\u00c6\u0003J\t\u0010(\u001a\u00020\u000bH\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\t\u0010*\u001a\u00020\u000fH\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003Jf\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00c6\u0001\u00a2\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00101\u001a\u000202H\u00d6\u0001J\t\u00103\u001a\u00020\rH\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#\u00a8\u00064",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "",
         "entryType",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryType;",
         "date",
         "Ljava/time/ZonedDateTime;",
         "odometer",
         "",
         "dealerInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DealerInformation;",
         "ebikeInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EBikeInformation;",
         "toolVersion",
         "",
         "entryDetails",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetails;",
         "entryId",
         "Ljava/util/UUID;",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryType;Ljava/time/ZonedDateTime;Ljava/lang/Long;Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DealerInformation;Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EBikeInformation;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetails;Ljava/util/UUID;)V",
         "getDate",
         "()Ljava/time/ZonedDateTime;",
         "getDealerInformation",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DealerInformation;",
         "getEbikeInformation",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EBikeInformation;",
         "getEntryDetails",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetails;",
         "getEntryId",
         "()Ljava/util/UUID;",
         "getEntryType",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryType;",
         "getOdometer",
         "()Ljava/lang/Long;",
         "Ljava/lang/Long;",
         "getToolVersion",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryType;Ljava/time/ZonedDateTime;Ljava/lang/Long;Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DealerInformation;Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EBikeInformation;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetails;Ljava/util/UUID;)Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-domain"
   }
)
public final class ServiceBookEntry {
   @NotNull
   private final EntryType entryType;
   @Nullable
   private final ZonedDateTime date;
   @Nullable
   private final Long odometer;
   @NotNull
   private final DealerInformation dealerInformation;
   @NotNull
   private final EBikeInformation ebikeInformation;
   @Nullable
   private final String toolVersion;
   @NotNull
   private final EntryDetails entryDetails;
   @Nullable
   private final UUID entryId;

   public ServiceBookEntry(
      @NotNull EntryType entryType,
      @Nullable ZonedDateTime date,
      @Nullable Long odometer,
      @NotNull DealerInformation dealerInformation,
      @NotNull EBikeInformation ebikeInformation,
      @Nullable String toolVersion,
      @NotNull EntryDetails entryDetails,
      @Nullable UUID entryId
   ) {
      super();
      Intrinsics.checkNotNullParameter(entryType, "entryType");
      Intrinsics.checkNotNullParameter(dealerInformation, "dealerInformation");
      Intrinsics.checkNotNullParameter(ebikeInformation, "ebikeInformation");
      Intrinsics.checkNotNullParameter(entryDetails, "entryDetails");
      this.entryType = entryType;
      this.date = date;
      this.odometer = odometer;
      this.dealerInformation = dealerInformation;
      this.ebikeInformation = ebikeInformation;
      this.toolVersion = toolVersion;
      this.entryDetails = entryDetails;
      this.entryId = entryId;
   }

   @NotNull
   public final EntryType getEntryType() {
      return this.entryType;
   }

   @Nullable
   public final ZonedDateTime getDate() {
      return this.date;
   }

   @Nullable
   public final Long getOdometer() {
      return this.odometer;
   }

   @NotNull
   public final DealerInformation getDealerInformation() {
      return this.dealerInformation;
   }

   @NotNull
   public final EBikeInformation getEbikeInformation() {
      return this.ebikeInformation;
   }

   @Nullable
   public final String getToolVersion() {
      return this.toolVersion;
   }

   @NotNull
   public final EntryDetails getEntryDetails() {
      return this.entryDetails;
   }

   @Nullable
   public final UUID getEntryId() {
      return this.entryId;
   }

   @NotNull
   public final EntryType component1() {
      return this.entryType;
   }

   @Nullable
   public final ZonedDateTime component2() {
      return this.date;
   }

   @Nullable
   public final Long component3() {
      return this.odometer;
   }

   @NotNull
   public final DealerInformation component4() {
      return this.dealerInformation;
   }

   @NotNull
   public final EBikeInformation component5() {
      return this.ebikeInformation;
   }

   @Nullable
   public final String component6() {
      return this.toolVersion;
   }

   @NotNull
   public final EntryDetails component7() {
      return this.entryDetails;
   }

   @Nullable
   public final UUID component8() {
      return this.entryId;
   }

   @NotNull
   public final ServiceBookEntry copy(
      @NotNull EntryType entryType,
      @Nullable ZonedDateTime date,
      @Nullable Long odometer,
      @NotNull DealerInformation dealerInformation,
      @NotNull EBikeInformation ebikeInformation,
      @Nullable String toolVersion,
      @NotNull EntryDetails entryDetails,
      @Nullable UUID entryId
   ) {
      Intrinsics.checkNotNullParameter(entryType, "entryType");
      Intrinsics.checkNotNullParameter(dealerInformation, "dealerInformation");
      Intrinsics.checkNotNullParameter(ebikeInformation, "ebikeInformation");
      Intrinsics.checkNotNullParameter(entryDetails, "entryDetails");
      return new ServiceBookEntry(entryType, date, odometer, dealerInformation, ebikeInformation, toolVersion, entryDetails, entryId);
   }

   public static ServiceBookEntry copy$default(
      ServiceBookEntry this$0,
      EntryType entryType,
      ZonedDateTime date,
      Long odometer,
      DealerInformation dealerInformation,
      EBikeInformation ebikeInformation,
      String toolVersion,
      EntryDetails entryDetails,
      UUID entryId,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         entryType = this$0.entryType;
      }

      if ((mask & 2) != 0) {
         date = this$0.date;
      }

      if ((mask & 4) != 0) {
         odometer = this$0.odometer;
      }

      if ((mask & 8) != 0) {
         dealerInformation = this$0.dealerInformation;
      }

      if ((mask & 16) != 0) {
         ebikeInformation = this$0.ebikeInformation;
      }

      if ((mask & 32) != 0) {
         toolVersion = this$0.toolVersion;
      }

      if ((mask & 64) != 0) {
         entryDetails = this$0.entryDetails;
      }

      if ((mask & 128) != 0) {
         entryId = this$0.entryId;
      }

      return this$0.copy(entryType, date, odometer, dealerInformation, ebikeInformation, toolVersion, entryDetails, entryId);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServiceBookEntry(entryType="
         + this.entryType
         + ", date="
         + this.date
         + ", odometer="
         + this.odometer
         + ", dealerInformation="
         + this.dealerInformation
         + ", ebikeInformation="
         + this.ebikeInformation
         + ", toolVersion="
         + this.toolVersion
         + ", entryDetails="
         + this.entryDetails
         + ", entryId="
         + this.entryId
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.entryType.hashCode();
      result = result * 31 + (this.date == null ? 0 : this.date.hashCode());
      result = result * 31 + (this.odometer == null ? 0 : this.odometer.hashCode());
      result = result * 31 + this.dealerInformation.hashCode();
      result = result * 31 + this.ebikeInformation.hashCode();
      result = result * 31 + (this.toolVersion == null ? 0 : this.toolVersion.hashCode());
      result = result * 31 + this.entryDetails.hashCode();
      return result * 31 + (this.entryId == null ? 0 : this.entryId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServiceBookEntry otherServiceBookEntry)) {
         return false;
      } else if (this.entryType != otherServiceBookEntry.entryType) {
         return false;
      } else if (!Intrinsics.areEqual(this.date, otherServiceBookEntry.date)) {
         return false;
      } else if (!Intrinsics.areEqual(this.odometer, otherServiceBookEntry.odometer)) {
         return false;
      } else if (!Intrinsics.areEqual(this.dealerInformation, otherServiceBookEntry.dealerInformation)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ebikeInformation, otherServiceBookEntry.ebikeInformation)) {
         return false;
      } else if (!Intrinsics.areEqual(this.toolVersion, otherServiceBookEntry.toolVersion)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.entryDetails, otherServiceBookEntry.entryDetails) ? false : Intrinsics.areEqual(this.entryId, otherServiceBookEntry.entryId);
      }
   }
}
