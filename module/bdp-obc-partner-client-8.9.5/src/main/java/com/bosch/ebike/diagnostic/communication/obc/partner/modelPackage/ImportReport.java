package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/ImportReport;",
         "",
         "total",
         "",
         "processed",
         "errorCount",
         "errors",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/ImportError;",
         "(IIILjava/util/List;)V",
         "getErrorCount",
         "()I",
         "getErrors",
         "()Ljava/util/List;",
         "getProcessed",
         "getTotal",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "",
         "bdp-obc-partner-client"
   }
)
public final class ImportReport {
   private final int total;
   private final int processed;
   private final int errorCount;
   @NotNull
   private final List<ImportError> errors;

   public ImportReport(
      @Json(name = "total") int total,
      @Json(name = "processed") int processed,
      @Json(name = "errorCount") int errorCount,
      @Json(name = "errors") @NotNull List<ImportError> errors
   ) {
      super();
      Intrinsics.checkNotNullParameter(errors, "errors");
      this.total = total;
      this.processed = processed;
      this.errorCount = errorCount;
      this.errors = errors;
   }

   public final int getTotal() {
      return this.total;
   }

   public final int getProcessed() {
      return this.processed;
   }

   public final int getErrorCount() {
      return this.errorCount;
   }

   @NotNull
   public final List<ImportError> getErrors() {
      return this.errors;
   }

   public final int component1() {
      return this.total;
   }

   public final int component2() {
      return this.processed;
   }

   public final int component3() {
      return this.errorCount;
   }

   @NotNull
   public final List<ImportError> component4() {
      return this.errors;
   }

   @NotNull
   public final ImportReport copy(
      @Json(name = "total") int total,
      @Json(name = "processed") int processed,
      @Json(name = "errorCount") int errorCount,
      @Json(name = "errors") @NotNull List<ImportError> errors
   ) {
      Intrinsics.checkNotNullParameter(errors, "errors");
      return new ImportReport(total, processed, errorCount, errors);
   }

   public static ImportReport copy$default(ImportReport instance, int total, int processed, int errorCount, List errors, int mask, Object marker) {
      if ((mask & 1) != 0) {
         total = instance.total;
      }

      if ((mask & 2) != 0) {
         processed = instance.processed;
      }

      if ((mask & 4) != 0) {
         errorCount = instance.errorCount;
      }

      if ((mask & 8) != 0) {
         errors = instance.errors;
      }

      return instance.copy(total, processed, errorCount, errors);
   }

   @NotNull
   @Override
   public String toString() {
      return "ImportReport(total=" + this.total + ", processed=" + this.processed + ", errorCount=" + this.errorCount + ", errors=" + this.errors + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.total);
      result = result * 31 + Integer.hashCode(this.processed);
      result = result * 31 + Integer.hashCode(this.errorCount);
      return result * 31 + this.errors.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ImportReport otherImportReport)) {
         return false;
      } else if (this.total != otherImportReport.total) {
         return false;
      } else if (this.processed != otherImportReport.processed) {
         return false;
      } else {
         return this.errorCount != otherImportReport.errorCount ? false : Intrinsics.areEqual(this.errors, otherImportReport.errors);
      }
   }
}
