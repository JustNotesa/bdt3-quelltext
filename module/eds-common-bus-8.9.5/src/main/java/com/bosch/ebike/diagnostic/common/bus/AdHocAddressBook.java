package com.bosch.ebike.diagnostic.common.bus;

import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/bus/AdHocAddressBook;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "address",
         "Ljava/net/URI;",
         "(Ljava/net/URI;)V",
         "getAddress",
         "()Ljava/net/URI;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "",
         "eds-common-bus"
   }
)
public final class AdHocAddressBook extends AddressBook {
   @NotNull
   private final URI address;

   public AdHocAddressBook(@NotNull URI address) {
      super();
      Intrinsics.checkNotNullParameter(address, "address");
      this.address = address;
   }

   @NotNull
   @Override
   public URI getAddress() {
      return this.address;
   }

   @NotNull
   public final URI component1() {
      return this.getAddress();
   }

   @NotNull
   public final AdHocAddressBook copy(@NotNull URI address) {
      Intrinsics.checkNotNullParameter(address, "address");
      return new AdHocAddressBook(address);
   }

   public static AdHocAddressBook copy$default(AdHocAddressBook this$0, URI address, int mask, Object marker) {
      if ((mask & 1) != 0) {
         address = this$0.getAddress();
      }

      return this$0.copy(address);
   }

   @NotNull
   @Override
   public String toString() {
      return "AdHocAddressBook(address=" + this.getAddress() + ")";
   }

   @Override
   public int hashCode() {
      return this.getAddress().hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof AdHocAddressBook otherAdHocAddressBook) ? false : Intrinsics.areEqual(this.getAddress(), otherAdHocAddressBook.getAddress());
      }
   }
}
