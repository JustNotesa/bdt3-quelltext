package com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0012\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004R\u001c\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpType;",
         "",
         "repr",
         "Lkotlin/UByte;",
         "(Ljava/lang/String;IB)V",
         "getRepr-w2LRezQ",
         "()B",
         "B",
         "Push",
         "Pull",
         "Accept",
         "Payload",
         "Completed",
         "Interrupt",
         "Companion",
         "eds-communication-bike3"
   }
)
public enum LbtpType {
   Push((byte)0),
   Pull((byte)1),
   Accept((byte)2),
   Payload((byte)3),
   Completed((byte)4),
   Interrupt((byte)5);

   @NotNull
   public static final LbtpType.Companion Companion = new LbtpType.Companion(null);
   private final byte repr;
   @NotNull
   private static final Map<UByte, LbtpType> reverse;
   private static final LbtpType[] $VALUES = $values();

   LbtpType(byte repr) {
      this.repr = repr;
   }

   public final byte getRepr$w2LRezQ() {
      return this.repr;
   }

   private static final LbtpType[] $values() {
      return new LbtpType[]{Push, Pull, Accept, Payload, Completed, Interrupt};
   }

   public static final Map access$getReverse$cp() {
      return reverse;
   }

   static {
      Object[] $this$map$iv = values();
      int $i$f$map = 0;
      Object[] $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList($this$map$iv.length);
      int $i$f$mapTo = 0;
      int var5 = 0;

      for (int var6 = $this$mapTo$iv$iv.length; var5 < var6; var5++) {
         Object item$iv$iv = $this$mapTo$iv$iv[var5];
         Object it = item$iv$iv;
         Collection var10 = destination$iv$iv;
         int $i$a$$map$LbtpType$Companion$reverse$1 = 0;
         var10.add(TuplesKt.to(KotlinBruecke.UByte_box$impl(((LbtpType)it).repr), it));
      }

      reverse = MapsKt.toMap(destination$iv$iv);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0005\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpType$Companion;",
            "",
            "()V",
            "reverse",
            "",
            "Lkotlin/UByte;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpType;",
            "decode",
            "value",
            "decode-7apg3OU",
            "(B)Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpType;",
            "eds-communication-bike3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @Nullable
      public final LbtpType decode$7apg3OU(byte value) {
         return (LbtpType)LbtpType.access$getReverse$cp().get(KotlinBruecke.UByte_box$impl(value));
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
