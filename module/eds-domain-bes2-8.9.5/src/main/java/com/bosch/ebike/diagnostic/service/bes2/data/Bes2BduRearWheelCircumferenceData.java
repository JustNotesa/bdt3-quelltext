package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001a\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\f\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0002\b\u000eJ,\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduRearWheelCircumferenceData;",
         "",
         "value",
         "Lkotlin/UShort;",
         "checksum",
         "(SLkotlin/UShort;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getChecksum-XRpZGF0",
         "()Lkotlin/UShort;",
         "getValue-Mh2AYeg",
         "()S",
         "S",
         "component1",
         "component1-Mh2AYeg",
         "component2",
         "component2-XRpZGF0",
         "copy",
         "copy-NspxWvw",
         "(SLkotlin/UShort;)Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduRearWheelCircumferenceData;",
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
public final class Bes2BduRearWheelCircumferenceData {
   private final short value;
   @Nullable
   private final UShort checksum;

   private Bes2BduRearWheelCircumferenceData(short value, UShort checksum) {
      this.value = value;
      this.checksum = checksum;
   }

   public final short getValue$Mh2AYeg() {
      return this.value;
   }

   @Nullable
   public final UShort getChecksum$XRpZGF0() {
      return this.checksum;
   }

   public final short component1$Mh2AYeg() {
      return this.value;
   }

   @Nullable
   public final UShort component2$XRpZGF0() {
      return this.checksum;
   }

   @NotNull
   public final Bes2BduRearWheelCircumferenceData copy$NspxWvw(short value, @Nullable UShort checksum) {
      return new Bes2BduRearWheelCircumferenceData(value, checksum, null);
   }

   public static Bes2BduRearWheelCircumferenceData copy$NspxWvw$default(Bes2BduRearWheelCircumferenceData this$0, short value, UShort checksum, int mask, Object marker) {
      if ((mask & 1) != 0) {
         value = this$0.value;
      }

      if ((mask & 2) != 0) {
         checksum = this$0.checksum;
      }

      return this$0.copy$NspxWvw(value, checksum);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2BduRearWheelCircumferenceData(value=" + KotlinBruecke.UShort_toString$impl(this.value) + ", checksum=" + this.checksum + ")";
   }

   @Override
   public int hashCode() {
      int result = KotlinBruecke.UShort_hashCode$impl(this.value);
      return result * 31 + (this.checksum == null ? 0 : KotlinBruecke.UShort_hashCode$impl(KotlinBruecke.UShort_unbox$impl(this.checksum)));
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2BduRearWheelCircumferenceData otherBes2BduRearWheelCircumferenceData)) {
         return false;
      } else {
         return this.value != otherBes2BduRearWheelCircumferenceData.value ? false : Intrinsics.areEqual(this.checksum, otherBes2BduRearWheelCircumferenceData.checksum);
      }
   }

   public Bes2BduRearWheelCircumferenceData(short value, UShort checksum, DefaultConstructorMarker $constructor_marker) {
      this(value, checksum);
   }
}
