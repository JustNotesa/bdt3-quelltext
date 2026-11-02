package com.bosch.ebike.diagnostic.feature.diagnostic.detail;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u001b\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailsGroup;",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailsGroupType;",
         "details",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailsGroupType;Ljava/util/List;)V",
         "getDetails",
         "()Ljava/util/List;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailsGroupType;",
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
public final class DiagnosticDetailsGroup {
   @NotNull
   private final DiagnosticDetailsGroupType type;
   @NotNull
   private final List<DiagnosticDetail<?>> details;

   public DiagnosticDetailsGroup(@NotNull DiagnosticDetailsGroupType type, @NotNull List<? extends DiagnosticDetail<?>> details) {
      super();
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(details, "details");
      this.type = type;
      this.details = (List)details;
   }

   @NotNull
   public final DiagnosticDetailsGroupType getType() {
      return this.type;
   }

   @NotNull
   public final List<DiagnosticDetail<?>> getDetails() {
      return this.details;
   }

   @NotNull
   public final DiagnosticDetailsGroupType component1() {
      return this.type;
   }

   @NotNull
   public final List<DiagnosticDetail<?>> component2() {
      return this.details;
   }

   @NotNull
   public final DiagnosticDetailsGroup copy(@NotNull DiagnosticDetailsGroupType type, @NotNull List<? extends DiagnosticDetail<?>> details) {
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(details, "details");
      return new DiagnosticDetailsGroup(type, details);
   }

   public static DiagnosticDetailsGroup copy$default(DiagnosticDetailsGroup this$0, DiagnosticDetailsGroupType type, List details, int mask, Object marker) {
      if ((mask & 1) != 0) {
         type = this$0.type;
      }

      if ((mask & 2) != 0) {
         details = this$0.details;
      }

      return this$0.copy(type, details);
   }

   @NotNull
   @Override
   public String toString() {
      return "DiagnosticDetailsGroup(type=" + this.type + ", details=" + this.details + ")";
   }

   @Override
   public int hashCode() {
      int result = this.type.hashCode();
      return result * 31 + this.details.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DiagnosticDetailsGroup otherGroup)) {
         return false;
      } else {
         return this.type != otherGroup.type ? false : Intrinsics.areEqual(this.details, otherGroup.details);
      }
   }
}
