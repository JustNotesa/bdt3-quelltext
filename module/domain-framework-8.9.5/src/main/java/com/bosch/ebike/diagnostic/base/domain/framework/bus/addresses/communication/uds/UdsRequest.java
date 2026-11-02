package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;",
         "",
         "receiver",
         "",
         "sender",
         "data",
         "",
         "(SS[B)V",
         "getData",
         "()[B",
         "getReceiver",
         "()S",
         "getSender",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "domain-framework"
   }
)
public final class UdsRequest {
   private final short receiver;
   private final short sender;
   @NotNull
   private final byte[] data;

   public UdsRequest(short receiver, short sender, @NotNull byte[] data) {
      super();
      Intrinsics.checkNotNullParameter(data, "data");
      this.receiver = receiver;
      this.sender = sender;
      this.data = data;
   }

   public final short getReceiver() {
      return this.receiver;
   }

   public final short getSender() {
      return this.sender;
   }

   @NotNull
   public final byte[] getData() {
      return this.data;
   }

   public final short component1() {
      return this.receiver;
   }

   public final short component2() {
      return this.sender;
   }

   @NotNull
   public final byte[] component3() {
      return this.data;
   }

   @NotNull
   public final UdsRequest copy(short receiver, short sender, @NotNull byte[] data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return new UdsRequest(receiver, sender, data);
   }

   public static UdsRequest copy$default(UdsRequest original, short receiver, short sender, byte[] data, int mask, Object marker) {
      if ((mask & 1) != 0) {
         receiver = original.receiver;
      }

      if ((mask & 2) != 0) {
         sender = original.sender;
      }

      if ((mask & 4) != 0) {
         data = original.data;
      }

      return original.copy(receiver, sender, data);
   }

   @NotNull
   @Override
   public String toString() {
      return "UdsRequest(receiver=" + this.receiver + ", sender=" + this.sender + ", data=" + Arrays.toString(this.data) + ")";
   }

   @Override
   public int hashCode() {
      int result = Short.hashCode(this.receiver);
      result = result * 31 + Short.hashCode(this.sender);
      return result * 31 + Arrays.hashCode(this.data);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UdsRequest udsRequest)) {
         return false;
      } else if (this.receiver != udsRequest.receiver) {
         return false;
      } else {
         return this.sender != udsRequest.sender ? false : Intrinsics.areEqual(this.data, udsRequest.data);
      }
   }
}
