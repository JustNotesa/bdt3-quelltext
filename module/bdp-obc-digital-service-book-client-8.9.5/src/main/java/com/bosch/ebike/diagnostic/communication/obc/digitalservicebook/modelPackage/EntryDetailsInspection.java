package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspection;",
         "",
         "note",
         "",
         "inspections",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspectionResult;",
         "(Ljava/lang/String;Ljava/util/List;)V",
         "getInspections",
         "()Ljava/util/List;",
         "getNote",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-digital-service-book-client"
   }
)
public final class EntryDetailsInspection {
   @Nullable
   private final String note;
   @Nullable
   private final List<EntryDetailsInspectionResult> inspections;

   public EntryDetailsInspection(
      @Json(name = "note") @Nullable String note, @Json(name = "inspections") @Nullable List<EntryDetailsInspectionResult> inspections
   ) {
      this.note = note;
      this.inspections = inspections;
   }

   public EntryDetailsInspection(String note, List inspections, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : note), ((mask & 2) != 0 ? null : inspections));
   }

   @Nullable
   public final String getNote() {
      return this.note;
   }

   @Nullable
   public final List<EntryDetailsInspectionResult> getInspections() {
      return this.inspections;
   }

   @Nullable
   public final String component1() {
      return this.note;
   }

   @Nullable
   public final List<EntryDetailsInspectionResult> component2() {
      return this.inspections;
   }

   @NotNull
   public final EntryDetailsInspection copy(
      @Json(name = "note") @Nullable String note, @Json(name = "inspections") @Nullable List<EntryDetailsInspectionResult> inspections
   ) {
      return new EntryDetailsInspection(note, inspections);
   }

   public static EntryDetailsInspection copy$default(EntryDetailsInspection instance, String note, List inspections, int mask, Object marker) {
      if ((mask & 1) != 0) {
         note = instance.note;
      }

      if ((mask & 2) != 0) {
         inspections = instance.inspections;
      }

      return instance.copy(note, inspections);
   }

   @NotNull
   @Override
   public String toString() {
      return "EntryDetailsInspection(note=" + this.note + ", inspections=" + this.inspections + ")";
   }

   @Override
   public int hashCode() {
      int result = this.note == null ? 0 : this.note.hashCode();
      return result * 31 + (this.inspections == null ? 0 : this.inspections.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntryDetailsInspection otherEntryDetailsInspection)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.note, otherEntryDetailsInspection.note) ? false : Intrinsics.areEqual(this.inspections, otherEntryDetailsInspection.inspections);
      }
   }

   public EntryDetailsInspection() {
      this(null, null, 3, null);
   }
}
