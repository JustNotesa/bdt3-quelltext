package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.messagebus.internal.Address;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0006H\u00c6\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0016\u0010\u0004\u001a\u00028\u0000X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/NotifyMessage;",
         "T",
         "Lcom/bosch/ebike/messagebus/message/Message;",
         "Lcom/bosch/ebike/messagebus/message/Payloaded;",
         "payload",
         "source",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "(Ljava/lang/Object;Lcom/bosch/ebike/messagebus/internal/Address;)V",
         "getPayload",
         "()Ljava/lang/Object;",
         "Ljava/lang/Object;",
         "getSource",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "component1",
         "component2",
         "copy",
         "(Ljava/lang/Object;Lcom/bosch/ebike/messagebus/internal/Address;)Lcom/bosch/ebike/messagebus/message/NotifyMessage;",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "",
         "MessageBus"
   }
)
public final class NotifyMessage<T> implements Message, Payloaded<T> {
   private final T payload;
   @NotNull
   private final Address source;

   public NotifyMessage(T payload, @NotNull Address source) {
      super();
      Intrinsics.checkNotNullParameter(source, "source");
      this.payload = (T)payload;
      this.source = source;
   }

   @Override
   public T getPayload() {
      return this.payload;
   }

   @NotNull
   @Override
   public Address getSource() {
      return this.source;
   }

   public final T component1() {
      return this.getPayload();
   }

   @NotNull
   public final Address component2() {
      return this.getSource();
   }

   @NotNull
   public final NotifyMessage<T> copy(T payload, @NotNull Address source) {
      Intrinsics.checkNotNullParameter(source, "source");
      return new NotifyMessage<>((T)payload, source);
   }

   public static NotifyMessage copy$default(NotifyMessage $this, Object payload, Address source, int mask, Object marker) {
      if ((mask & 1) != 0) {
         payload = $this.getPayload();
      }

      if ((mask & 2) != 0) {
         source = $this.getSource();
      }

      return $this.copy(payload, source);
   }

   @NotNull
   @Override
   public String toString() {
      return "NotifyMessage(payload=" + this.getPayload() + ", source=" + this.getSource() + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getPayload() == null ? 0 : this.getPayload().hashCode();
      return result * 31 + this.getSource().hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (!(other instanceof NotifyMessage)) {
         return false;
      }

      NotifyMessage otherMessage = (NotifyMessage)other;
      return !Intrinsics.areEqual(this.getPayload(), otherMessage.getPayload()) ? false : Intrinsics.areEqual(this.getSource(), otherMessage.getSource());
   }
}
