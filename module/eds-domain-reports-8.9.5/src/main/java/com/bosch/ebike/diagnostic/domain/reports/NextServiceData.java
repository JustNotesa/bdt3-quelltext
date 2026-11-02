package com.bosch.ebike.diagnostic.domain.reports;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\bJ2\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\b\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/reports/NextServiceData;",
         "",
         "daysNextService",
         "",
         "metersNextService",
         "meterCurrent",
         "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V",
         "getDaysNextService",
         "()Ljava/lang/Long;",
         "Ljava/lang/Long;",
         "getMeterCurrent",
         "getMetersNextService",
         "component1",
         "component2",
         "component3",
         "copy",
         "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/bosch/ebike/diagnostic/domain/reports/NextServiceData;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-reports"
   }
)
public final class NextServiceData {
   @Nullable
   private final Long daysNextService;
   @Nullable
   private final Long metersNextService;
   @Nullable
   private final Long meterCurrent;

   public NextServiceData(@Nullable Long daysNextService, @Nullable Long metersNextService, @Nullable Long meterCurrent) {
      this.daysNextService = daysNextService;
      this.metersNextService = metersNextService;
      this.meterCurrent = meterCurrent;
   }

   public NextServiceData(Long daysNextService, Long metersNextService, Long meterCurrent, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : daysNextService), ((mask & 2) != 0 ? null : metersNextService), ((mask & 4) != 0 ? null : meterCurrent));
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
   public final Long getMeterCurrent() {
      return this.meterCurrent;
   }

   @Nullable
   public final Long component1() {
      return this.daysNextService;
   }

   @Nullable
   public final Long component2() {
      return this.metersNextService;
   }

   @Nullable
   public final Long component3() {
      return this.meterCurrent;
   }

   @NotNull
   public final NextServiceData copy(@Nullable Long daysNextService, @Nullable Long metersNextService, @Nullable Long meterCurrent) {
      return new NextServiceData(daysNextService, metersNextService, meterCurrent);
   }

   public static NextServiceData copy$default(
      NextServiceData this$0, Long daysNextService, Long metersNextService, Long meterCurrent, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         daysNextService = this$0.daysNextService;
      }

      if ((mask & 2) != 0) {
         metersNextService = this$0.metersNextService;
      }

      if ((mask & 4) != 0) {
         meterCurrent = this$0.meterCurrent;
      }

      return this$0.copy(daysNextService, metersNextService, meterCurrent);
   }

   @NotNull
   @Override
   public String toString() {
      return "NextServiceData(daysNextService="
         + this.daysNextService
         + ", metersNextService="
         + this.metersNextService
         + ", meterCurrent="
         + this.meterCurrent
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.daysNextService == null ? 0 : this.daysNextService.hashCode();
      result = result * 31 + (this.metersNextService == null ? 0 : this.metersNextService.hashCode());
      return result * 31 + (this.meterCurrent == null ? 0 : this.meterCurrent.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof NextServiceData otherNextServiceData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.daysNextService, otherNextServiceData.daysNextService)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.metersNextService, otherNextServiceData.metersNextService) ? false : Intrinsics.areEqual(this.meterCurrent, otherNextServiceData.meterCurrent);
      }
   }

   public NextServiceData() {
      this(null, null, null, 7, null);
   }
}
