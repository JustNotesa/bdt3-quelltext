package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/Source;",
         "",
         "pointer",
         "",
         "parameter",
         "(Ljava/lang/String;Ljava/lang/String;)V",
         "getParameter",
         "()Ljava/lang/String;",
         "getPointer",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-bes2-client"
   }
)
public final class Source {
   @Nullable
   private final String pointer;
   @Nullable
   private final String parameter;

   public Source(@Json(name = "pointer") @Nullable String pointer, @Json(name = "parameter") @Nullable String parameter) {
      this.pointer = pointer;
      this.parameter = parameter;
   }

   public Source(String var1, String var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   @Nullable
   public final String getPointer() {
      return this.pointer;
   }

   @Nullable
   public final String getParameter() {
      return this.parameter;
   }

   @Nullable
   public final String component1() {
      return this.pointer;
   }

   @Nullable
   public final String component2() {
      return this.parameter;
   }

   @NotNull
   public final Source copy(@Json(name = "pointer") @Nullable String pointer, @Json(name = "parameter") @Nullable String parameter) {
      return new Source(pointer, parameter);
   }

   public static Source copy$default(Source var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.pointer;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.parameter;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "Source(pointer=" + this.pointer + ", parameter=" + this.parameter + ')';
   }

   @Override
   public int hashCode() {
      int result = this.pointer == null ? 0 : this.pointer.hashCode();
      return result * 31 + (this.parameter == null ? 0 : this.parameter.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (!(other instanceof Source)) {
         return false;
      }

      Source var2 = (Source)other;
      return !Intrinsics.areEqual(this.pointer, var2.pointer) ? false : Intrinsics.areEqual(this.parameter, var2.parameter);
   }

   public Source() {
      this(null, null, 3, null);
   }
}
