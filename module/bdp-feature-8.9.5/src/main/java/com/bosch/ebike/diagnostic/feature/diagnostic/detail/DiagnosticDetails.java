package com.bosch.ebike.diagnostic.feature.diagnostic.detail;

import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetails;",
         "",
         "base",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "groups",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailsGroup;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;Ljava/util/List;)V",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "getGroups",
         "()Ljava/util/List;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-feature"
   }
)
public final class DiagnosticDetails {
   @NotNull
   private final DiagnosticOverviewComponent base;
   @NotNull
   private final List<DiagnosticDetailsGroup> groups;

   public DiagnosticDetails(@NotNull DiagnosticOverviewComponent base, @NotNull List<DiagnosticDetailsGroup> groups) {
      super();
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(groups, "groups");
      this.base = base;
      this.groups = groups;
   }

   @NotNull
   public final DiagnosticOverviewComponent getBase() {
      return this.base;
   }

   @NotNull
   public final List<DiagnosticDetailsGroup> getGroups() {
      return this.groups;
   }

   @NotNull
   public final DiagnosticOverviewComponent component1() {
      return this.base;
   }

   @NotNull
   public final List<DiagnosticDetailsGroup> component2() {
      return this.groups;
   }

   @NotNull
   public final DiagnosticDetails copy(@NotNull DiagnosticOverviewComponent base, @NotNull List<DiagnosticDetailsGroup> groups) {
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(groups, "groups");
      return new DiagnosticDetails(base, groups);
   }

   public static DiagnosticDetails copy$default(DiagnosticDetails this$0, DiagnosticOverviewComponent base, List groups, int mask, Object marker) {
      if ((mask & 1) != 0) {
         base = this$0.base;
      }

      if ((mask & 2) != 0) {
         groups = this$0.groups;
      }

      return this$0.copy(base, groups);
   }

   @NotNull
   @Override
   public String toString() {
      return "DiagnosticDetails(base=" + this.base + ", groups=" + this.groups + ")";
   }

   @Override
   public int hashCode() {
      int result = this.base.hashCode();
      return result * 31 + this.groups.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DiagnosticDetails otherDetails)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.base, otherDetails.base) ? false : Intrinsics.areEqual(this.groups, otherDetails.groups);
      }
   }
}
