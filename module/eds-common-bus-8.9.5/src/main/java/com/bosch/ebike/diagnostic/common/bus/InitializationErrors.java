package com.bosch.ebike.diagnostic.common.bus;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.net.URI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/bus/InitializationErrors;",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "addressBook",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;)V",
         "getAddressBook",
         "()Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "baseAddress",
         "Ljava/net/URI;",
         "getBaseAddress",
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
public final class InitializationErrors extends DataPoint<List<ErrorResult>> {
   @NotNull
   private final AddressBook addressBook;
   @NotNull
   private final URI baseAddress;

   public InitializationErrors(@NotNull AddressBook addressBook) {
      super();
      Intrinsics.checkNotNullParameter(addressBook, "addressBook");
      this.addressBook = addressBook;
      this.baseAddress = this.addressBook.getAddress();
   }

   @NotNull
   public final AddressBook getAddressBook() {
      return this.addressBook;
   }

   @NotNull
   @Override
   public URI getBaseAddress() {
      return this.baseAddress;
   }

   @NotNull
   public final AddressBook component1() {
      return this.addressBook;
   }

   @NotNull
   public final InitializationErrors copy(@NotNull AddressBook addressBook) {
      Intrinsics.checkNotNullParameter(addressBook, "addressBook");
      return new InitializationErrors(addressBook);
   }

   public static InitializationErrors copy$default(InitializationErrors this$0, AddressBook addressBook, int mask, Object marker) {
      if ((mask & 1) != 0) {
         addressBook = this$0.addressBook;
      }

      return this$0.copy(addressBook);
   }

   @NotNull
   @Override
   public String toString() {
      return "InitializationErrors(addressBook=" + this.addressBook + ")";
   }

   @Override
   public int hashCode() {
      return this.addressBook.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof InitializationErrors otherInitializationErrors) ? false : Intrinsics.areEqual(this.addressBook, otherInitializationErrors.addressBook);
      }
   }
}
