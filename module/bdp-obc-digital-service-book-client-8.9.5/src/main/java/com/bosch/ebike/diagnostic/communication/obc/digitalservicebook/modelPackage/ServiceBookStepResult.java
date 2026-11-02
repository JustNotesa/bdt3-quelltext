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
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookStepResult;",
         "",
         "value",
         "",
         "(Ljava/lang/String;ILjava/lang/String;)V",
         "getValue",
         "()Ljava/lang/String;",
         "toString",
         "nOTTESTED",
         "sUCCESS",
         "fAILURE",
         "Companion",
         "bdp-obc-digital-service-book-client"
   }
)
public enum ServiceBookStepResult {
   @Json(name = "NOT_TESTED")
   nOTTESTED("NOT_TESTED"),
   @Json(name = "SUCCESS")
   sUCCESS("SUCCESS"),
   @Json(name = "FAILURE")
   fAILURE("FAILURE");

   @NotNull
   public static final ServiceBookStepResult.Companion Companion = new ServiceBookStepResult.Companion(null);
   @NotNull
   private final String value;
   private static final ServiceBookStepResult[] $VALUES = $values();

   ServiceBookStepResult(String value) {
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

   private static final ServiceBookStepResult[] $values() {
      return new ServiceBookStepResult[]{nOTTESTED, sUCCESS, fAILURE};
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookStepResult$Companion;",
            "",
            "()V",
            "decode",
            "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookStepResult;",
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
         return data instanceof ServiceBookStepResult ? String.valueOf(data) : null;
      }

      @Nullable
      public final ServiceBookStepResult decode(@Nullable Object data) {
         Object result;
         if (data != null) {
            Object it = data;
            String normalizedDataRaw = String.valueOf(it).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(normalizedDataRaw, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String normalizedData = normalizedDataRaw;
            Object[] $this$firstOrNull$iv = ServiceBookStepResult.values();
            int index = 0;
            int valuesLength = $this$firstOrNull$iv.length;

            while (true) {
               if (index >= valuesLength) {
                  result = null;
                  break;
               }

               Object element$iv;
               boolean matches;
               label26: {
                  element$iv = $this$firstOrNull$iv[index];
                  ServiceBookStepResult value = (ServiceBookStepResult)element$iv;
                  if (it != value) {
                     String valueLowerCaseRaw = String.valueOf(value).toLowerCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(valueLowerCaseRaw, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                     if (!Intrinsics.areEqual(normalizedData, valueLowerCaseRaw)) {
                        matches = false;
                        break label26;
                     }
                  }

                  matches = true;
               }

               if (matches) {
                  result = element$iv;
                  break;
               }

               index++;
            }
         } else {
            result = null;
         }

         return (ServiceBookStepResult)result;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
