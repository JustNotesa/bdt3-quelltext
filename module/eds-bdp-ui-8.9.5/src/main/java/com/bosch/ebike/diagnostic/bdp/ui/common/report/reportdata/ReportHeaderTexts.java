package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ReportHeaderTexts;",
         "",
         "creationDateLabel",
         "",
         "creationDate",
         "toolVersionLabel",
         "toolVersion",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getCreationDate",
         "()Ljava/lang/String;",
         "getCreationDateLabel",
         "getToolVersion",
         "getToolVersionLabel",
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
         "eds-bdp-ui"
   }
)
public final class ReportHeaderTexts {
   @NotNull
   private final String creationDateLabel;
   @NotNull
   private final String creationDate;
   @NotNull
   private final String toolVersionLabel;
   @NotNull
   private final String toolVersion;

   public ReportHeaderTexts(@NotNull String creationDateLabel, @NotNull String creationDate, @NotNull String toolVersionLabel, @NotNull String toolVersion) {
      super();
      Intrinsics.checkNotNullParameter(creationDateLabel, "creationDateLabel");
      Intrinsics.checkNotNullParameter(creationDate, "creationDate");
      Intrinsics.checkNotNullParameter(toolVersionLabel, "toolVersionLabel");
      Intrinsics.checkNotNullParameter(toolVersion, "toolVersion");
      this.creationDateLabel = creationDateLabel;
      this.creationDate = creationDate;
      this.toolVersionLabel = toolVersionLabel;
      this.toolVersion = toolVersion;
   }

   @NotNull
   public final String getCreationDateLabel() {
      return this.creationDateLabel;
   }

   @NotNull
   public final String getCreationDate() {
      return this.creationDate;
   }

   @NotNull
   public final String getToolVersionLabel() {
      return this.toolVersionLabel;
   }

   @NotNull
   public final String getToolVersion() {
      return this.toolVersion;
   }

   @NotNull
   public final String component1() {
      return this.creationDateLabel;
   }

   @NotNull
   public final String component2() {
      return this.creationDate;
   }

   @NotNull
   public final String component3() {
      return this.toolVersionLabel;
   }

   @NotNull
   public final String component4() {
      return this.toolVersion;
   }

   @NotNull
   public final ReportHeaderTexts copy(
      @NotNull String creationDateLabel, @NotNull String creationDate, @NotNull String toolVersionLabel, @NotNull String toolVersion
   ) {
      Intrinsics.checkNotNullParameter(creationDateLabel, "creationDateLabel");
      Intrinsics.checkNotNullParameter(creationDate, "creationDate");
      Intrinsics.checkNotNullParameter(toolVersionLabel, "toolVersionLabel");
      Intrinsics.checkNotNullParameter(toolVersion, "toolVersion");
      return new ReportHeaderTexts(creationDateLabel, creationDate, toolVersionLabel, toolVersion);
   }

   public static ReportHeaderTexts copy$default(ReportHeaderTexts this$0, String creationDateLabel, String creationDate, String toolVersionLabel, String toolVersion, int mask, Object marker) {
      if ((mask & 1) != 0) {
         creationDateLabel = this$0.creationDateLabel;
      }

      if ((mask & 2) != 0) {
         creationDate = this$0.creationDate;
      }

      if ((mask & 4) != 0) {
         toolVersionLabel = this$0.toolVersionLabel;
      }

      if ((mask & 8) != 0) {
         toolVersion = this$0.toolVersion;
      }

      return this$0.copy(creationDateLabel, creationDate, toolVersionLabel, toolVersion);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReportHeaderTexts(creationDateLabel="
         + this.creationDateLabel
         + ", creationDate="
         + this.creationDate
         + ", toolVersionLabel="
         + this.toolVersionLabel
         + ", toolVersion="
         + this.toolVersion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.creationDateLabel.hashCode();
      result = result * 31 + this.creationDate.hashCode();
      result = result * 31 + this.toolVersionLabel.hashCode();
      return result * 31 + this.toolVersion.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReportHeaderTexts otherReportHeaderTexts)) {
         return false;
      } else if (!Intrinsics.areEqual(this.creationDateLabel, otherReportHeaderTexts.creationDateLabel)) {
         return false;
      } else if (!Intrinsics.areEqual(this.creationDate, otherReportHeaderTexts.creationDate)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.toolVersionLabel, otherReportHeaderTexts.toolVersionLabel) ? false : Intrinsics.areEqual(this.toolVersion, otherReportHeaderTexts.toolVersion);
      }
   }
}
