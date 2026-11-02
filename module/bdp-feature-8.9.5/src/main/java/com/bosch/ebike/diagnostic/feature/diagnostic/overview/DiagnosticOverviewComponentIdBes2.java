package com.bosch.ebike.diagnostic.feature.diagnostic.overview;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentIdBes2;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentId;",
         "base",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;)V",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-feature"
   }
)
public final class DiagnosticOverviewComponentIdBes2 implements DiagnosticOverviewComponentId {
   @NotNull
   private final Bes2Component base;

   public DiagnosticOverviewComponentIdBes2(@NotNull Bes2Component base) {
      super();
      Intrinsics.checkNotNullParameter(base, "base");
      this.base = base;
   }

   @NotNull
   public final Bes2Component getBase() {
      return this.base;
   }

   @NotNull
   public final Bes2Component component1() {
      return this.base;
   }

   @NotNull
   public final DiagnosticOverviewComponentIdBes2 copy(@NotNull Bes2Component base) {
      Intrinsics.checkNotNullParameter(base, "base");
      return new DiagnosticOverviewComponentIdBes2(base);
   }

   public static DiagnosticOverviewComponentIdBes2 copy$default(DiagnosticOverviewComponentIdBes2 instance, Bes2Component baseComponent, int mask, Object marker) {
      if ((mask & 1) != 0) {
         baseComponent = instance.base;
      }

      return instance.copy(baseComponent);
   }

   @NotNull
   @Override
   public String toString() {
      return "DiagnosticOverviewComponentIdBes2(base=" + this.base + ")";
   }

   @Override
   public int hashCode() {
      return this.base.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof DiagnosticOverviewComponentIdBes2 that) ? false : Intrinsics.areEqual(this.base, that.base);
      }
   }
}
