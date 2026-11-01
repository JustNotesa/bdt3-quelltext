package com.bosch.ebike.messagebus.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0006\u001a\u00020\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u0003H\u00c2\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\n\u0010\bJ \u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0019\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "",
         "rawAddress",
         "Lkotlin/UShort;",
         "(SLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "S",
         "build",
         "build-Mh2AYeg",
         "()S",
         "component1",
         "component1-Mh2AYeg",
         "copy",
         "copy-xj2QHRw",
         "(S)Lcom/bosch/ebike/messagebus/internal/Address;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "Companion",
         "MessageBus"
   }
)
public final class Address {
   @NotNull
   public static final Address.Companion Companion = new Address.Companion(null);
   private final short rawAddress;

   private Address(short rawAddress) {
      this.rawAddress = rawAddress;
   }

   public final short build$Mh2AYeg() {
      return this.rawAddress;
   }

   private final short component1$Mh2AYeg() {
      return this.rawAddress;
   }

   @NotNull
   public final Address copy$xj2QHRw(short rawAddress) {
      return new Address(rawAddress, null);
   }

   public static Address copy$xj2QHRw$default(Address $this, short rawAddress, int mask, Object marker) {
      if ((mask & 1) != 0) {
         rawAddress = $this.rawAddress;
      }

      return $this.copy$xj2QHRw(rawAddress);
   }

   @NotNull
   @Override
   public String toString() {
      return "Address(rawAddress=" + KotlinBruecke.UShort_toString$impl(this.rawAddress) + ")";
   }

   @Override
   public int hashCode() {
      return KotlinBruecke.UShort_hashCode$impl(this.rawAddress);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (!(other instanceof Address)) {
         return false;
      }

      Address otherAddress = (Address)other;
      return this.rawAddress == otherAddress.rawAddress;
   }

   public Address(short rawAddress, DefaultConstructorMarker $constructor_marker) {
      this(rawAddress);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/messagebus/internal/Address$Companion;",
            "",
            "()V",
            "fromRawAddress",
            "Lcom/bosch/ebike/messagebus/internal/Address;",
            "address",
            "Lkotlin/UShort;",
            "fromRawAddress-xj2QHRw",
            "(S)Lcom/bosch/ebike/messagebus/internal/Address;",
            "MessageBus"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Address fromRawAddress$xj2QHRw(short address) {
         return new Address(address, null);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
