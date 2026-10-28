package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u00c6\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020\tH\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTestStep;",
         "",
         "testName",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTestName;",
         "overallResult",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookOverallResult;",
         "stepResults",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTestStepStepResults;",
         "note",
         "",
         "productName",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTestName;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookOverallResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTestStepStepResults;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;)V",
         "getNote",
         "()Ljava/lang/String;",
         "getOverallResult",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookOverallResult;",
         "getProductName",
         "getStepResults",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTestStepStepResults;",
         "getTestName",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTestName;",
         "getTypeVariant",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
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
public final class EntryDetailsActuatorTestStep {
   @NotNull
   private final ServiceBookTestName testName;
   @NotNull
   private final ServiceBookOverallResult overallResult;
   @NotNull
   private final EntryDetailsActuatorTestStepStepResults stepResults;
   @Nullable
   private final String note;
   @Nullable
   private final String productName;
   @Nullable
   private final ServiceBookTypeVariant typeVariant;

   public EntryDetailsActuatorTestStep(
      @Json(name = "testName") @NotNull ServiceBookTestName testName,
      @Json(name = "overallResult") @NotNull ServiceBookOverallResult overallResult,
      @Json(name = "stepResults") @NotNull EntryDetailsActuatorTestStepStepResults stepResults,
      @Json(name = "note") @Nullable String note,
      @Json(name = "productName") @Nullable String productName,
      @Json(name = "typeVariant") @Nullable ServiceBookTypeVariant typeVariant
   ) {
      super();
      Intrinsics.checkNotNullParameter(testName, "testName");
      Intrinsics.checkNotNullParameter(overallResult, "overallResult");
      Intrinsics.checkNotNullParameter(stepResults, "stepResults");
      this.testName = testName;
      this.overallResult = overallResult;
      this.stepResults = stepResults;
      this.note = note;
      this.productName = productName;
      this.typeVariant = typeVariant;
   }

   public EntryDetailsActuatorTestStep(
      ServiceBookTestName var1,
      ServiceBookOverallResult var2,
      EntryDetailsActuatorTestStepStepResults var3,
      String var4,
      String var5,
      ServiceBookTypeVariant var6,
      int var7,
      DefaultConstructorMarker var8
   ) {
      if ((var7 & 8) != 0) {
         var4 = null;
      }

      if ((var7 & 16) != 0) {
         var5 = null;
      }

      if ((var7 & 32) != 0) {
         var6 = null;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   @NotNull
   public final ServiceBookTestName getTestName() {
      return this.testName;
   }

   @NotNull
   public final ServiceBookOverallResult getOverallResult() {
      return this.overallResult;
   }

   @NotNull
   public final EntryDetailsActuatorTestStepStepResults getStepResults() {
      return this.stepResults;
   }

   @Nullable
   public final String getNote() {
      return this.note;
   }

   @Nullable
   public final String getProductName() {
      return this.productName;
   }

   @Nullable
   public final ServiceBookTypeVariant getTypeVariant() {
      return this.typeVariant;
   }

   @NotNull
   public final ServiceBookTestName component1() {
      return this.testName;
   }

   @NotNull
   public final ServiceBookOverallResult component2() {
      return this.overallResult;
   }

   @NotNull
   public final EntryDetailsActuatorTestStepStepResults component3() {
      return this.stepResults;
   }

   @Nullable
   public final String component4() {
      return this.note;
   }

   @Nullable
   public final String component5() {
      return this.productName;
   }

   @Nullable
   public final ServiceBookTypeVariant component6() {
      return this.typeVariant;
   }

   @NotNull
   public final EntryDetailsActuatorTestStep copy(
      @Json(name = "testName") @NotNull ServiceBookTestName testName,
      @Json(name = "overallResult") @NotNull ServiceBookOverallResult overallResult,
      @Json(name = "stepResults") @NotNull EntryDetailsActuatorTestStepStepResults stepResults,
      @Json(name = "note") @Nullable String note,
      @Json(name = "productName") @Nullable String productName,
      @Json(name = "typeVariant") @Nullable ServiceBookTypeVariant typeVariant
   ) {
      Intrinsics.checkNotNullParameter(testName, "testName");
      Intrinsics.checkNotNullParameter(overallResult, "overallResult");
      Intrinsics.checkNotNullParameter(stepResults, "stepResults");
      return new EntryDetailsActuatorTestStep(testName, overallResult, stepResults, note, productName, typeVariant);
   }

   public static EntryDetailsActuatorTestStep copy$default(
      EntryDetailsActuatorTestStep var0,
      ServiceBookTestName var1,
      ServiceBookOverallResult var2,
      EntryDetailsActuatorTestStepStepResults var3,
      String var4,
      String var5,
      ServiceBookTypeVariant var6,
      int var7,
      Object var8
   ) {
      if ((var7 & 1) != 0) {
         var1 = var0.testName;
      }

      if ((var7 & 2) != 0) {
         var2 = var0.overallResult;
      }

      if ((var7 & 4) != 0) {
         var3 = var0.stepResults;
      }

      if ((var7 & 8) != 0) {
         var4 = var0.note;
      }

      if ((var7 & 16) != 0) {
         var5 = var0.productName;
      }

      if ((var7 & 32) != 0) {
         var6 = var0.typeVariant;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6);
   }

   @NotNull
   @Override
   public String toString() {
      return "EntryDetailsActuatorTestStep(testName="
         + this.testName
         + ", overallResult="
         + this.overallResult
         + ", stepResults="
         + this.stepResults
         + ", note="
         + this.note
         + ", productName="
         + this.productName
         + ", typeVariant="
         + this.typeVariant
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.testName.hashCode();
      result = result * 31 + this.overallResult.hashCode();
      result = result * 31 + this.stepResults.hashCode();
      result = result * 31 + (this.note == null ? 0 : this.note.hashCode());
      result = result * 31 + (this.productName == null ? 0 : this.productName.hashCode());
      return result * 31 + (this.typeVariant == null ? 0 : this.typeVariant.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntryDetailsActuatorTestStep var2)) {
         return false;
      } else if (this.testName != var2.testName) {
         return false;
      } else if (this.overallResult != var2.overallResult) {
         return false;
      } else if (!Intrinsics.areEqual(this.stepResults, var2.stepResults)) {
         return false;
      } else if (!Intrinsics.areEqual(this.note, var2.note)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.productName, var2.productName) ? false : this.typeVariant == var2.typeVariant;
      }
   }
}
