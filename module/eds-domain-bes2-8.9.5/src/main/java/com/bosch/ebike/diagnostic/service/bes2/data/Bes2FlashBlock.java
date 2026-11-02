package com.bosch.ebike.diagnostic.service.bes2.data;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashBlock;",
         "",
         "address",
         "",
         "data",
         "size",
         "",
         "([B[BI)V",
         "getAddress",
         "()[B",
         "getData",
         "getSize",
         "()I",
         "setSize",
         "(I)V",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "",
         "eds-domain-bes2"
   }
)
public final class Bes2FlashBlock {
   @NotNull
   private final byte[] address;
   @NotNull
   private final byte[] data;
   private int size;

   public Bes2FlashBlock(@NotNull byte[] address, @NotNull byte[] data, int size) {
      super();
      Intrinsics.checkNotNullParameter(address, "address");
      Intrinsics.checkNotNullParameter(data, "data");
      this.address = address;
      this.data = data;
      this.size = size;
   }

   @NotNull
   public final byte[] getAddress() {
      return this.address;
   }

   @NotNull
   public final byte[] getData() {
      return this.data;
   }

   public final int getSize() {
      return this.size;
   }

   public final void setSize(int $set$$$) {
      this.size = $set$$$;
   }

   @NotNull
   public final byte[] component1() {
      return this.address;
   }

   @NotNull
   public final byte[] component2() {
      return this.data;
   }

   public final int component3() {
      return this.size;
   }

   @NotNull
   public final Bes2FlashBlock copy(@NotNull byte[] address, @NotNull byte[] data, int size) {
      Intrinsics.checkNotNullParameter(address, "address");
      Intrinsics.checkNotNullParameter(data, "data");
      return new Bes2FlashBlock(address, data, size);
   }

   public static Bes2FlashBlock copy$default(Bes2FlashBlock this$0, byte[] address, byte[] data, int size, int mask, Object marker) {
      if ((mask & 1) != 0) {
         address = this$0.address;
      }

      if ((mask & 2) != 0) {
         data = this$0.data;
      }

      if ((mask & 4) != 0) {
         size = this$0.size;
      }

      return this$0.copy(address, data, size);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2FlashBlock(address=" + Arrays.toString(this.address) + ", data=" + Arrays.toString(this.data) + ", size=" + this.size + ")";
   }

   @Override
   public int hashCode() {
      int result = Arrays.hashCode(this.address);
      result = result * 31 + Arrays.hashCode(this.data);
      return result * 31 + Integer.hashCode(this.size);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2FlashBlock otherBes2FlashBlock)) {
         return false;
      } else if (!Intrinsics.areEqual(this.address, otherBes2FlashBlock.address)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.data, otherBes2FlashBlock.data) ? false : this.size == otherBes2FlashBlock.size;
      }
   }
}
