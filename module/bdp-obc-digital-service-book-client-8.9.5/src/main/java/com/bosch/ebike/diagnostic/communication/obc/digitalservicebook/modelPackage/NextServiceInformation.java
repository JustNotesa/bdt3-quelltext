package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/NextServiceInformation;",
         "",
         "daysNextService",
         "",
         "metersNextService",
         "(Ljava/lang/Long;Ljava/lang/Long;)V",
         "getDaysNextService",
         "()Ljava/lang/Long;",
         "Ljava/lang/Long;",
         "getMetersNextService",
         "component1",
         "component2",
         "copy",
         "(Ljava/lang/Long;Ljava/lang/Long;)Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/NextServiceInformation;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-digital-service-book-client"
   }
)
public final class NextServiceInformation {
   @Nullable
   private final Long daysNextService;
   @Nullable
   private final Long metersNextService;

   public NextServiceInformation(
      @Json(name = "daysNextService") @Nullable Long daysNextService, @Json(name = "metersNextService") @Nullable Long metersNextService
   ) {
      this.daysNextService = daysNextService;
      this.metersNextService = metersNextService;
   }

   public NextServiceInformation(Long daysNextService, Long metersNextService, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : daysNextService), ((mask & 2) != 0 ? null : metersNextService));
   }

   @Nullable
   public final Long getDaysNextService() {
      return this.daysNextService;
   }

   @Nullable
   public final Long getMetersNextService() {
      return this.metersNextService;
   }

   @Nullable
   public final Long component1() {
      return this.daysNextService;
   }

   @Nullable
   public final Long component2() {
      return this.metersNextService;
   }

   @NotNull
   public final NextServiceInformation copy(
      @Json(name = "daysNextService") @Nullable Long daysNextService, @Json(name = "metersNextService") @Nullable Long metersNextService
   ) {
      return new NextServiceInformation(daysNextService, metersNextService);
   }

   public static NextServiceInformation copy$default(NextServiceInformation instance, Long daysNextService, Long metersNextService, int mask, Object marker) {
      if ((mask & 1) != 0) {
         daysNextService = instance.daysNextService;
      }

      if ((mask & 2) != 0) {
         metersNextService = instance.metersNextService;
      }

      return instance.copy(daysNextService, metersNextService);
   }

   @NotNull
   @Override
   public String toString() {
      return "NextServiceInformation(daysNextService=" + this.daysNextService + ", metersNextService=" + this.metersNextService + ")";
   }

   @Override
   public int hashCode() {
      int result = this.daysNextService == null ? 0 : this.daysNextService.hashCode();
      return result * 31 + (this.metersNextService == null ? 0 : this.metersNextService.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof NextServiceInformation otherServiceInformation)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.daysNextService, otherServiceInformation.daysNextService) ? false : Intrinsics.areEqual(this.metersNextService, otherServiceInformation.metersNextService);
      }
   }

   public NextServiceInformation() {
      this(null, null, 3, null);
   }
}
