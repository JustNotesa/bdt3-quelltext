package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/ImportError;",
         "",
         "line",
         "",
         "error",
         "",
         "(ILjava/lang/String;)V",
         "getError",
         "()Ljava/lang/String;",
         "getLine",
         "()I",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "bdp-obc-partner-client"
   }
)
public final class ImportError {
   private final int line;
   @NotNull
   private final String error;

   public ImportError(@Json(name = "line") int line, @Json(name = "error") @NotNull String error) {
      super();
      Intrinsics.checkNotNullParameter(error, "error");
      this.line = line;
      this.error = error;
   }

   public final int getLine() {
      return this.line;
   }

   @NotNull
   public final String getError() {
      return this.error;
   }

   public final int component1() {
      return this.line;
   }

   @NotNull
   public final String component2() {
      return this.error;
   }

   @NotNull
   public final ImportError copy(@Json(name = "line") int line, @Json(name = "error") @NotNull String error) {
      Intrinsics.checkNotNullParameter(error, "error");
      return new ImportError(line, error);
   }

   public static ImportError copy$default(ImportError instance, int line, String error, int mask, Object marker) {
      if ((mask & 1) != 0) {
         line = instance.line;
      }

      if ((mask & 2) != 0) {
         error = instance.error;
      }

      return instance.copy(line, error);
   }

   @NotNull
   @Override
   public String toString() {
      return "ImportError(line=" + this.line + ", error=" + this.error + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.line);
      return result * 31 + this.error.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ImportError otherImportError)) {
         return false;
      } else {
         return this.line != otherImportError.line ? false : Intrinsics.areEqual(this.error, otherImportError.error);
      }
   }
}
