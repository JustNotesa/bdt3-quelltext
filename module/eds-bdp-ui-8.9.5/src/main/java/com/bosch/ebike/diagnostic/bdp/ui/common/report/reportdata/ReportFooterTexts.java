package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ReportFooterTexts;",
         "",
         "heading",
         "",
         "text",
         "(Ljava/lang/String;Ljava/lang/String;)V",
         "getHeading",
         "()Ljava/lang/String;",
         "getText",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "eds-bdp-ui"
   }
)
public final class ReportFooterTexts {
   @NotNull
   private final String heading;
   @NotNull
   private final String text;

   public ReportFooterTexts(@NotNull String heading, @NotNull String text) {
      super();
      Intrinsics.checkNotNullParameter(heading, "heading");
      Intrinsics.checkNotNullParameter(text, "text");
      this.heading = heading;
      this.text = text;
   }

   @NotNull
   public final String getHeading() {
      return this.heading;
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   @NotNull
   public final String component1() {
      return this.heading;
   }

   @NotNull
   public final String component2() {
      return this.text;
   }

   @NotNull
   public final ReportFooterTexts copy(@NotNull String heading, @NotNull String text) {
      Intrinsics.checkNotNullParameter(heading, "heading");
      Intrinsics.checkNotNullParameter(text, "text");
      return new ReportFooterTexts(heading, text);
   }

   public static ReportFooterTexts copy$default(ReportFooterTexts this$0, String heading, String text, int mask, Object marker) {
      if ((mask & 1) != 0) {
         heading = this$0.heading;
      }

      if ((mask & 2) != 0) {
         text = this$0.text;
      }

      return this$0.copy(heading, text);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReportFooterTexts(heading=" + this.heading + ", text=" + this.text + ")";
   }

   @Override
   public int hashCode() {
      int result = this.heading.hashCode();
      return result * 31 + this.text.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReportFooterTexts otherReportFooterTexts)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.heading, otherReportFooterTexts.heading) ? false : Intrinsics.areEqual(this.text, otherReportFooterTexts.text);
      }
   }
}
