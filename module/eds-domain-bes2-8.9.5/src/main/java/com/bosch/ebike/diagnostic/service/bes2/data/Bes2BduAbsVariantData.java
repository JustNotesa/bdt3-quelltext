package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0018\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0005J\u0019\u0010\n\u001a\u00020\u0003H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u000b\u0010\u0007J\u0019\u0010\f\u001a\u00020\u0003H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\r\u0010\u0007J*\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u001c\u0010\u0004\u001a\u00020\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduAbsVariantData;",
         "",
         "code",
         "Lkotlin/UByte;",
         "checksum",
         "(BBLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getChecksum-w2LRezQ",
         "()B",
         "B",
         "getCode-w2LRezQ",
         "component1",
         "component1-w2LRezQ",
         "component2",
         "component2-w2LRezQ",
         "copy",
         "copy-YVftJsw",
         "(BB)Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduAbsVariantData;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bes2"
   }
)
public final class Bes2BduAbsVariantData {
   private final byte code;
   private final byte checksum;

   private Bes2BduAbsVariantData(byte code, byte checksum) {
      this.code = code;
      this.checksum = checksum;
   }

   public final byte getCode$w2LRezQ() {
      return this.code;
   }

   public final byte getChecksum$w2LRezQ() {
      return this.checksum;
   }

   public final byte component1$w2LRezQ() {
      return this.code;
   }

   public final byte component2$w2LRezQ() {
      return this.checksum;
   }

   @NotNull
   public final Bes2BduAbsVariantData copy$YVftJsw(byte code, byte checksum) {
      return new Bes2BduAbsVariantData(code, checksum, null);
   }

   public static Bes2BduAbsVariantData copy$YVftJsw$default(Bes2BduAbsVariantData this$0, byte code, byte checksum, int mask, Object marker) {
      if ((mask & 1) != 0) {
         code = this$0.code;
      }

      if ((mask & 2) != 0) {
         checksum = this$0.checksum;
      }

      return this$0.copy$YVftJsw(code, checksum);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2BduAbsVariantData(code="
         + KotlinBruecke.UByte_toString$impl(this.code)
         + ", checksum="
         + KotlinBruecke.UByte_toString$impl(this.checksum)
         + ")";
   }

   @Override
   public int hashCode() {
      int result = KotlinBruecke.UByte_hashCode$impl(this.code);
      return result * 31 + KotlinBruecke.UByte_hashCode$impl(this.checksum);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2BduAbsVariantData otherBes2BduAbsVariantData)) {
         return false;
      } else {
         return this.code != otherBes2BduAbsVariantData.code ? false : this.checksum == otherBes2BduAbsVariantData.checksum;
      }
   }

   public Bes2BduAbsVariantData(byte code, byte checksum, DefaultConstructorMarker $constructor_marker) {
      this(code, checksum);
   }
}
