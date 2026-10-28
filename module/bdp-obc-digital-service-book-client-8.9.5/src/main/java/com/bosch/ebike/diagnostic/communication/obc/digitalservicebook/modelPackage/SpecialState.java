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
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0001\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/SpecialState;",
         "",
         "value",
         "",
         "(Ljava/lang/String;ILjava/lang/String;)V",
         "getValue",
         "()Ljava/lang/String;",
         "toString",
         "mISSING",
         "rECALLED",
         "sTOLEN",
         "dEACTIVATED",
         "iDCONFLICT",
         "lOCKED",
         "mANIPULATED",
         "uNPROGRAMMED",
         "nOTCONFIGURED",
         "sAMPLESW",
         "sAMPLEHW",
         "nOTACTIVATED",
         "fLIGHTMODE",
         "nONE",
         "Companion",
         "bdp-obc-digital-service-book-client"
   }
)
public enum SpecialState {
   @Json(name = "MISSING")
   mISSING("MISSING"),
   @Json(name = "RECALLED")
   rECALLED("RECALLED"),
   @Json(name = "STOLEN")
   sTOLEN("STOLEN"),
   @Json(name = "DEACTIVATED")
   dEACTIVATED("DEACTIVATED"),
   @Json(name = "ID_CONFLICT")
   iDCONFLICT("ID_CONFLICT"),
   @Json(name = "LOCKED")
   lOCKED("LOCKED"),
   @Json(name = "MANIPULATED")
   mANIPULATED("MANIPULATED"),
   @Json(name = "UNPROGRAMMED")
   uNPROGRAMMED("UNPROGRAMMED"),
   @Json(name = "NOT_CONFIGURED")
   nOTCONFIGURED("NOT_CONFIGURED"),
   @Json(name = "SAMPLE_SW")
   sAMPLESW("SAMPLE_SW"),
   @Json(name = "SAMPLE_HW")
   sAMPLEHW("SAMPLE_HW"),
   @Json(name = "NOT_ACTIVATED")
   nOTACTIVATED("NOT_ACTIVATED"),
   @Json(name = "FLIGHT_MODE")
   fLIGHTMODE("FLIGHT_MODE"),
   @Json(name = "NONE")
   nONE("NONE");

   @NotNull
   public static final SpecialState.Companion Companion = new SpecialState.Companion(null);
   @NotNull
   private final String value;
   private static final SpecialState[] $VALUES = $values();

   SpecialState(String value) {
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

   private static final SpecialState[] $values() {
      return new SpecialState[]{
         mISSING,
         rECALLED,
         sTOLEN,
         dEACTIVATED,
         iDCONFLICT,
         lOCKED,
         mANIPULATED,
         uNPROGRAMMED,
         nOTCONFIGURED,
         sAMPLESW,
         sAMPLEHW,
         nOTACTIVATED,
         fLIGHTMODE,
         nONE
      };
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/SpecialState$Companion;",
            "",
            "()V",
            "decode",
            "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/SpecialState;",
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
         return data instanceof SpecialState ? String.valueOf(data) : null;
      }

      @Nullable
      public final SpecialState decode(@Nullable Object data) {
         Object var13;
         if (data != null) {
            Object it = data;
            int $i$a$$let$SpecialState$Companion$decode$1 = 0;
            String var10000 = String.valueOf(it).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String normalizedData = var10000;
            Object[] $this$firstOrNull$iv = SpecialState.values();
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
                  SpecialState value = (SpecialState)element$iv;
                  int $i$a$$firstOrNull$SpecialState$Companion$decode$1$1 = 0;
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

         return (SpecialState)var13;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
