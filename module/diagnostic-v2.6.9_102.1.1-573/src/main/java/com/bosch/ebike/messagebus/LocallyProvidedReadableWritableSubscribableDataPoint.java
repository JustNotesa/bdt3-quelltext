package com.bosch.ebike.messagebus;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u0010\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u0016J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\b\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/LocallyProvidedReadableWritableSubscribableDataPoint;",
         "T",
         "Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "getProvider",
         "Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPointProvider;",
         "setProvider",
         "",
         "provider",
         "MessageBus"
   }
)
public interface LocallyProvidedReadableWritableSubscribableDataPoint<T> extends ReadableWritableSubscribableDataPoint<T> {
   default void setProvider(@NotNull ReadableWritableSubscribableDataPointProvider<T> provider) {
      Intrinsics.checkNotNullParameter(provider, "provider");
      this.getAppGateway().registerProvider$MessageBus(this, provider);
   }

   @Nullable
   default ReadableWritableSubscribableDataPointProvider<T> getProvider() {
      return (ReadableWritableSubscribableDataPointProvider<T>)this.getAppGateway().<T>getProvider$MessageBus(this);
   }
}
