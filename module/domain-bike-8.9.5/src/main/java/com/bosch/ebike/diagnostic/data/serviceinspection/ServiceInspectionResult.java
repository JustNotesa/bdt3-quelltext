package com.bosch.ebike.diagnostic.data.serviceinspection;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012 \b\u0002\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005\u00a2\u0006\u0002\u0010\tR)\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;",
         "",
         "note",
         "",
         "inspections",
         "",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceAction;",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceActionResult;",
         "(Ljava/lang/String;Ljava/util/Map;)V",
         "getInspections",
         "()Ljava/util/Map;",
         "getNote",
         "()Ljava/lang/String;",
         "setNote",
         "(Ljava/lang/String;)V",
         "domain-bike"
   }
)
public final class ServiceInspectionResult {
   @NotNull
   private String note;
   @NotNull
   private final Map<InspectionCategory, Map<ServiceAction, ServiceActionResult>> inspections;

   public ServiceInspectionResult(
      @NotNull String note, @NotNull Map<InspectionCategory, ? extends Map<ServiceAction, ? extends ServiceActionResult>> inspections
   ) {
      super();
      Intrinsics.checkNotNullParameter(note, "note");
      Intrinsics.checkNotNullParameter(inspections, "inspections");
      this.note = note;
      this.inspections = inspections;
   }

   public ServiceInspectionResult(String var1, Map var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = "";
      }

      if ((var3 & 2) != 0) {
         var2 = new LinkedHashMap();
      }

      this(var1, var2);
   }

   @NotNull
   public final String getNote() {
      return this.note;
   }

   public final void setNote(@NotNull String $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.note = $set$$$;
   }

   @NotNull
   public final Map<InspectionCategory, Map<ServiceAction, ServiceActionResult>> getInspections() {
      return this.inspections;
   }

   public ServiceInspectionResult() {
      this(null, null, 3, null);
   }
}
