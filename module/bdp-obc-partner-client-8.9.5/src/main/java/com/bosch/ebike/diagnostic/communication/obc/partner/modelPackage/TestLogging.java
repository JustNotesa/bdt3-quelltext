package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\nH\u00c6\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020\nH\u00d6\u0001J\t\u0010!\u001a\u00020\"H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/TestLogging;",
         "",
         "start",
         "Ljava/time/OffsetDateTime;",
         "end",
         "step1",
         "step2",
         "step3",
         "step4",
         "deltaNano",
         "",
         "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;I)V",
         "getDeltaNano",
         "()I",
         "getEnd",
         "()Ljava/time/OffsetDateTime;",
         "getStart",
         "getStep1",
         "getStep2",
         "getStep3",
         "getStep4",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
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
public final class TestLogging {
   @NotNull
   private final OffsetDateTime start;
   @NotNull
   private final OffsetDateTime end;
   @NotNull
   private final OffsetDateTime step1;
   @NotNull
   private final OffsetDateTime step2;
   @NotNull
   private final OffsetDateTime step3;
   @NotNull
   private final OffsetDateTime step4;
   private final int deltaNano;

   public TestLogging(
      @Json(name = "start") @NotNull OffsetDateTime start,
      @Json(name = "end") @NotNull OffsetDateTime end,
      @Json(name = "step1") @NotNull OffsetDateTime step1,
      @Json(name = "step2") @NotNull OffsetDateTime step2,
      @Json(name = "step3") @NotNull OffsetDateTime step3,
      @Json(name = "step4") @NotNull OffsetDateTime step4,
      @Json(name = "deltaNano") int deltaNano
   ) {
      super();
      Intrinsics.checkNotNullParameter(start, "start");
      Intrinsics.checkNotNullParameter(end, "end");
      Intrinsics.checkNotNullParameter(step1, "step1");
      Intrinsics.checkNotNullParameter(step2, "step2");
      Intrinsics.checkNotNullParameter(step3, "step3");
      Intrinsics.checkNotNullParameter(step4, "step4");
      this.start = start;
      this.end = end;
      this.step1 = step1;
      this.step2 = step2;
      this.step3 = step3;
      this.step4 = step4;
      this.deltaNano = deltaNano;
   }

   @NotNull
   public final OffsetDateTime getStart() {
      return this.start;
   }

   @NotNull
   public final OffsetDateTime getEnd() {
      return this.end;
   }

   @NotNull
   public final OffsetDateTime getStep1() {
      return this.step1;
   }

   @NotNull
   public final OffsetDateTime getStep2() {
      return this.step2;
   }

   @NotNull
   public final OffsetDateTime getStep3() {
      return this.step3;
   }

   @NotNull
   public final OffsetDateTime getStep4() {
      return this.step4;
   }

   public final int getDeltaNano() {
      return this.deltaNano;
   }

   @NotNull
   public final OffsetDateTime component1() {
      return this.start;
   }

   @NotNull
   public final OffsetDateTime component2() {
      return this.end;
   }

   @NotNull
   public final OffsetDateTime component3() {
      return this.step1;
   }

   @NotNull
   public final OffsetDateTime component4() {
      return this.step2;
   }

   @NotNull
   public final OffsetDateTime component5() {
      return this.step3;
   }

   @NotNull
   public final OffsetDateTime component6() {
      return this.step4;
   }

   public final int component7() {
      return this.deltaNano;
   }

   @NotNull
   public final TestLogging copy(
      @Json(name = "start") @NotNull OffsetDateTime start,
      @Json(name = "end") @NotNull OffsetDateTime end,
      @Json(name = "step1") @NotNull OffsetDateTime step1,
      @Json(name = "step2") @NotNull OffsetDateTime step2,
      @Json(name = "step3") @NotNull OffsetDateTime step3,
      @Json(name = "step4") @NotNull OffsetDateTime step4,
      @Json(name = "deltaNano") int deltaNano
   ) {
      Intrinsics.checkNotNullParameter(start, "start");
      Intrinsics.checkNotNullParameter(end, "end");
      Intrinsics.checkNotNullParameter(step1, "step1");
      Intrinsics.checkNotNullParameter(step2, "step2");
      Intrinsics.checkNotNullParameter(step3, "step3");
      Intrinsics.checkNotNullParameter(step4, "step4");
      return new TestLogging(start, end, step1, step2, step3, step4, deltaNano);
   }

   public static TestLogging copy$default(
      TestLogging var0,
      OffsetDateTime var1,
      OffsetDateTime var2,
      OffsetDateTime var3,
      OffsetDateTime var4,
      OffsetDateTime var5,
      OffsetDateTime var6,
      int var7,
      int var8,
      Object var9
   ) {
      if ((var8 & 1) != 0) {
         var1 = var0.start;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.end;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.step1;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.step2;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.step3;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.step4;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.deltaNano;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   @NotNull
   @Override
   public String toString() {
      return "TestLogging(start="
         + this.start
         + ", end="
         + this.end
         + ", step1="
         + this.step1
         + ", step2="
         + this.step2
         + ", step3="
         + this.step3
         + ", step4="
         + this.step4
         + ", deltaNano="
         + this.deltaNano
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.start.hashCode();
      result = result * 31 + this.end.hashCode();
      result = result * 31 + this.step1.hashCode();
      result = result * 31 + this.step2.hashCode();
      result = result * 31 + this.step3.hashCode();
      result = result * 31 + this.step4.hashCode();
      return result * 31 + Integer.hashCode(this.deltaNano);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TestLogging var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.start, var2.start)) {
         return false;
      } else if (!Intrinsics.areEqual(this.end, var2.end)) {
         return false;
      } else if (!Intrinsics.areEqual(this.step1, var2.step1)) {
         return false;
      } else if (!Intrinsics.areEqual(this.step2, var2.step2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.step3, var2.step3)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.step4, var2.step4) ? false : this.deltaNano == var2.deltaNano;
      }
   }
}
