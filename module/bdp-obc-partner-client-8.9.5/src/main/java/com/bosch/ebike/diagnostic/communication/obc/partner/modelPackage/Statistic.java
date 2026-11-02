package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/Statistic;",
         "",
         "contacts",
         "",
         "accounts",
         "lastContactModifiedOn",
         "Ljava/time/OffsetDateTime;",
         "lastAccountModifiedOn",
         "(JJLjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;)V",
         "getAccounts",
         "()J",
         "getContacts",
         "getLastAccountModifiedOn",
         "()Ljava/time/OffsetDateTime;",
         "getLastContactModifiedOn",
         "component1",
         "component2",
         "component3",
         "component4",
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
public final class Statistic {
   private final long contacts;
   private final long accounts;
   @Nullable
   private final OffsetDateTime lastContactModifiedOn;
   @Nullable
   private final OffsetDateTime lastAccountModifiedOn;

   public Statistic(
      @Json(name = "contacts") long contacts,
      @Json(name = "accounts") long accounts,
      @Json(name = "lastContactModifiedOn") @Nullable OffsetDateTime lastContactModifiedOn,
      @Json(name = "lastAccountModifiedOn") @Nullable OffsetDateTime lastAccountModifiedOn
   ) {
      this.contacts = contacts;
      this.accounts = accounts;
      this.lastContactModifiedOn = lastContactModifiedOn;
      this.lastAccountModifiedOn = lastAccountModifiedOn;
   }

   public Statistic(long contacts, long accounts, OffsetDateTime lastContactModifiedOn, OffsetDateTime lastAccountModifiedOn, int mask, DefaultConstructorMarker marker) {
      this(
         contacts,
         accounts,
         (OffsetDateTime)((mask & 4) != 0 ? null : lastContactModifiedOn),
         (OffsetDateTime)((mask & 8) != 0 ? null : lastAccountModifiedOn)
      );
   }

   public final long getContacts() {
      return this.contacts;
   }

   public final long getAccounts() {
      return this.accounts;
   }

   @Nullable
   public final OffsetDateTime getLastContactModifiedOn() {
      return this.lastContactModifiedOn;
   }

   @Nullable
   public final OffsetDateTime getLastAccountModifiedOn() {
      return this.lastAccountModifiedOn;
   }

   public final long component1() {
      return this.contacts;
   }

   public final long component2() {
      return this.accounts;
   }

   @Nullable
   public final OffsetDateTime component3() {
      return this.lastContactModifiedOn;
   }

   @Nullable
   public final OffsetDateTime component4() {
      return this.lastAccountModifiedOn;
   }

   @NotNull
   public final Statistic copy(
      @Json(name = "contacts") long contacts,
      @Json(name = "accounts") long accounts,
      @Json(name = "lastContactModifiedOn") @Nullable OffsetDateTime lastContactModifiedOn,
      @Json(name = "lastAccountModifiedOn") @Nullable OffsetDateTime lastAccountModifiedOn
   ) {
      return new Statistic(contacts, accounts, lastContactModifiedOn, lastAccountModifiedOn);
   }

   public static Statistic copy$default(Statistic self, long contacts, long accounts, OffsetDateTime lastContactModifiedOn, OffsetDateTime lastAccountModifiedOn, int mask, Object marker) {
      if ((mask & 1) != 0) {
         contacts = self.contacts;
      }

      if ((mask & 2) != 0) {
         accounts = self.accounts;
      }

      if ((mask & 4) != 0) {
         lastContactModifiedOn = self.lastContactModifiedOn;
      }

      if ((mask & 8) != 0) {
         lastAccountModifiedOn = self.lastAccountModifiedOn;
      }

      return self.copy(contacts, accounts, lastContactModifiedOn, lastAccountModifiedOn);
   }

   @NotNull
   @Override
   public String toString() {
      return "Statistic(contacts="
         + this.contacts
         + ", accounts="
         + this.accounts
         + ", lastContactModifiedOn="
         + this.lastContactModifiedOn
         + ", lastAccountModifiedOn="
         + this.lastAccountModifiedOn
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Long.hashCode(this.contacts);
      result = result * 31 + Long.hashCode(this.accounts);
      result = result * 31 + (this.lastContactModifiedOn == null ? 0 : this.lastContactModifiedOn.hashCode());
      return result * 31 + (this.lastAccountModifiedOn == null ? 0 : this.lastAccountModifiedOn.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Statistic otherStatistic)) {
         return false;
      } else if (this.contacts != otherStatistic.contacts) {
         return false;
      } else if (this.accounts != otherStatistic.accounts) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.lastContactModifiedOn, otherStatistic.lastContactModifiedOn)
            ? false
            : Intrinsics.areEqual(this.lastAccountModifiedOn, otherStatistic.lastAccountModifiedOn);
      }
   }
}
