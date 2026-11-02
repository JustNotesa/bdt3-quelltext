package com.bosch.ebike.diagnostic.communication.bct.bes3.error;

import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B\u0018\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\tJ\u0019\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0012\u001a\u00020\bH\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0013\u0010\u000eJ*\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\u0006\u0010\u001c\u001a\u00020\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u001c\u0010\u0005\u001a\u00020\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\u00020\b\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctIssue;",
         "",
         "byteArray6bytes",
         "",
         "([B)V",
         "issueId",
         "Lkotlin/UInt;",
         "numberOfOccurrences",
         "Lkotlin/UShort;",
         "(ISLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getIssueId-pVg5ArA",
         "()I",
         "I",
         "getNumberOfOccurrences-Mh2AYeg",
         "()S",
         "S",
         "component1",
         "component1-pVg5ArA",
         "component2",
         "component2-Mh2AYeg",
         "copy",
         "copy-s_vtm1Y",
         "(IS)Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctIssue;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toByteArray",
         "toString",
         "",
         "eds-communication-bct"
   }
)
public final class Bes3BctIssue {
   private final int issueId;
   private final short numberOfOccurrences;

   private Bes3BctIssue(int issueId, short numberOfOccurrences) {
      this.issueId = issueId;
      this.numberOfOccurrences = numberOfOccurrences;
   }

   public final int getIssueId$pVg5ArA() {
      return this.issueId;
   }

   public final short getNumberOfOccurrences$Mh2AYeg() {
      return this.numberOfOccurrences;
   }

   @NotNull
   public final byte[] toByteArray() {
      return ArraysKt.plus(
         ConversionsKt.toByteArray(KotlinBruecke.UInt_box$impl(this.issueId)),
         ConversionsKt.toByteArray(KotlinBruecke.UShort_box$impl(this.numberOfOccurrences))
      );
   }

   @ExperimentalUnsignedTypes
   public Bes3BctIssue(@NotNull byte[] byteArray6bytes) {
      // Anweisungen vor this(...) in Hilfsmethoden verlagert (gleiche Reihenfolge)
      this(
         $issueIdFrom(byteArray6bytes),
         KotlinBruecke.UShort_constructor$impl((short)ConversionsKt.byteArrayToUInt$default(ArraysKt.copyOfRange(byteArray6bytes, 4, 6), null, 2, null)),
         null
      );
   }

   private static int $issueIdFrom(byte[] byteArray6bytes) {
      Intrinsics.checkNotNullParameter(byteArray6bytes, "byteArray6bytes");
      return ConversionsKt.byteArrayToUInt$default(ArraysKt.copyOfRange(byteArray6bytes, 0, 4), null, 2, null);
   }

   public final int component1$pVg5ArA() {
      return this.issueId;
   }

   public final short component2$Mh2AYeg() {
      return this.numberOfOccurrences;
   }

   @NotNull
   public final Bes3BctIssue copy$s_vtm1Y(int issueId, short numberOfOccurrences) {
      return new Bes3BctIssue(issueId, numberOfOccurrences, null);
   }

   public static Bes3BctIssue copy$s_vtm1Y$default(Bes3BctIssue this$0, int issueId, short numberOfOccurrences, int mask, Object marker) {
      if ((mask & 1) != 0) {
         issueId = this$0.issueId;
      }

      if ((mask & 2) != 0) {
         numberOfOccurrences = this$0.numberOfOccurrences;
      }

      return this$0.copy$s_vtm1Y(issueId, numberOfOccurrences);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes3BctIssue(issueId="
         + KotlinBruecke.UInt_toString$impl(this.issueId)
         + ", numberOfOccurrences="
         + KotlinBruecke.UShort_toString$impl(this.numberOfOccurrences)
         + ")";
   }

   @Override
   public int hashCode() {
      int result = KotlinBruecke.UInt_hashCode$impl(this.issueId);
      return result * 31 + KotlinBruecke.UShort_hashCode$impl(this.numberOfOccurrences);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes3BctIssue otherBes3BctIssue)) {
         return false;
      } else {
         return this.issueId != otherBes3BctIssue.issueId ? false : this.numberOfOccurrences == otherBes3BctIssue.numberOfOccurrences;
      }
   }

   public Bes3BctIssue(int issueId, short numberOfOccurrences, DefaultConstructorMarker $constructor_marker) {
      this(issueId, numberOfOccurrences);
   }
}
