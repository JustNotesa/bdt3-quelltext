package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

import com.squareup.moshi.Json;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookInspectionResult;",
         "",
         "value",
         "",
         "(Ljava/lang/String;ILjava/lang/String;)V",
         "getValue",
         "()Ljava/lang/String;",
         "toString",
         "nOTCHECKED",
         "cHECKEDANDOK",
         "cHECKEDANDNOTOK",
         "cHECKEDANDREPAIRED",
         "Companion",
         "bdp-obc-digital-service-book-client"
   }
)
public enum ServiceBookInspectionResult {
   @Json(name = "NOT_CHECKED")
   nOTCHECKED("NOT_CHECKED"),
   @Json(name = "CHECKED_AND_OK")
   cHECKEDANDOK("CHECKED_AND_OK"),
   @Json(name = "CHECKED_AND_NOT_OK")
   cHECKEDANDNOTOK("CHECKED_AND_NOT_OK"),
   @Json(name = "CHECKED_AND_REPAIRED")
   cHECKEDANDREPAIRED("CHECKED_AND_REPAIRED");

   @NotNull
   public static final ServiceBookInspectionResult.Companion Companion = new ServiceBookInspectionResult.Companion(null);
   @NotNull
   private final String value;
   private static final ServiceBookInspectionResult[] $VALUES = $values();

   ServiceBookInspectionResult(String value) {
      this.value = value;
   }

   @NotNull
   public final String getValue() {
      return this.value;
   }

   @NotNull
   @Override
   public String toString() {
      return this.value;
   }

   private static final ServiceBookInspectionResult[] $values() {
      return new ServiceBookInspectionResult[]{nOTCHECKED, cHECKEDANDOK, cHECKEDANDNOTOK, cHECKEDANDREPAIRED};
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookInspectionResult$Companion;",
            "",
            "()V",
            "decode",
            "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookInspectionResult;",
            "data",
            "encode",
            "",
            "bdp-obc-digital-service-book-client"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @Nullable
      public final String encode(@Nullable Object data) {
         return data instanceof ServiceBookInspectionResult ? String.valueOf(data) : null;
      }

      @Nullable
      public final ServiceBookInspectionResult decode(@Nullable Object data) {
         Object var13;
         if (data != null) {
            Object it = data;
            int $i$a$$let$ServiceBookInspectionResult$Companion$decode$1 = 0;
            String var10000 = String.valueOf(it).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String normalizedData = var10000;
            Object[] $this$firstOrNull$iv = ServiceBookInspectionResult.values();
            int $i$f$firstOrNull = 0;
            int var7 = 0;
            int var8 = $this$firstOrNull$iv.length;

            while (true) {
               if (var7 >= var8) {
                  var13 = null;
                  break;
               }

               Object element$iv;
               boolean var12;
               label26: {
                  element$iv = $this$firstOrNull$iv[var7];
                  ServiceBookInspectionResult value = (ServiceBookInspectionResult)element$iv;
                  int $i$a$$firstOrNull$ServiceBookInspectionResult$Companion$decode$1$1 = 0;
                  if (it != value) {
                     String var10001 = String.valueOf(value).toLowerCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var10001, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                     if (!Intrinsics.areEqual(normalizedData, var10001)) {
                        var12 = false;
                        break label26;
                     }
                  }

                  var12 = true;
               }

               if (var12) {
                  var13 = element$iv;
                  break;
               }

               var7++;
            }
         } else {
            var13 = null;
         }

         return (ServiceBookInspectionResult)var13;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
