package com.bosch.ebike.diagnostic.bdp.domain.service.servicebook;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DealerInformation;",
         "",
         "name",
         "",
         "street",
         "city",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getCity",
         "()Ljava/lang/String;",
         "getName",
         "getStreet",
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
         "bdp-domain"
   }
)
public final class DealerInformation {
   @Nullable
   private final String name;
   @Nullable
   private final String street;
   @Nullable
   private final String city;

   public DealerInformation(@Nullable String name, @Nullable String street, @Nullable String city) {
      this.name = name;
      this.street = street;
      this.city = city;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getStreet() {
      return this.street;
   }

   @Nullable
   public final String getCity() {
      return this.city;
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

   @NotNull
   public final DealerInformation copy(@Nullable String name, @Nullable String street, @Nullable String city) {
      return new DealerInformation(name, street, city);
   }

   public static DealerInformation copy$default(DealerInformation this$0, String name, String street, String city, int mask, Object marker) {
      if ((mask & 1) != 0) {
         name = this$0.name;
      }

      if ((mask & 2) != 0) {
         street = this$0.street;
      }

      if ((mask & 4) != 0) {
         city = this$0.city;
      }

      return this$0.copy(name, street, city);
   }

   @NotNull
   @Override
   public String toString() {
      return "DealerInformation(name=" + this.name + ", street=" + this.street + ", city=" + this.city + ")";
   }

   @Override
   public int hashCode() {
      int result = this.name == null ? 0 : this.name.hashCode();
      result = result * 31 + (this.street == null ? 0 : this.street.hashCode());
      return result * 31 + (this.city == null ? 0 : this.city.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DealerInformation otherDealerInformation)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, otherDealerInformation.name)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.street, otherDealerInformation.street) ? false : Intrinsics.areEqual(this.city, otherDealerInformation.city);
      }
   }
}
