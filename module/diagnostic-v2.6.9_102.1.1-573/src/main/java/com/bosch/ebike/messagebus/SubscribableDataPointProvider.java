package com.bosch.ebike.messagebus;

import kotlin.Metadata;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0013\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\rR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/messagebus/SubscribableDataPointProvider;",
         "T",
         "Lcom/bosch/ebike/messagebus/DataPointProvider;",
         "()V",
         "updates",
         "Lkotlinx/coroutines/channels/Channel;",
         "valuePublisher",
         "Lkotlinx/coroutines/flow/Flow;",
         "getValuePublisher",
         "()Lkotlinx/coroutines/flow/Flow;",
         "updateValue",
         "",
         "newValue",
         "(Ljava/lang/Object;)V",
         "MessageBus"
   }
)
public abstract class SubscribableDataPointProvider<T> implements DataPointProvider<T> {
   @NotNull
   private final Channel<T> updates = KotlinBruecke.ChannelKt_Channel$default(Integer.MAX_VALUE, null, null, 6, null);

   @NotNull
   public Flow<T> getValuePublisher() {
      return FlowKt.distinctUntilChanged(FlowKt.consumeAsFlow(this.updates));
   }

   public final void updateValue(T newValue) {
      KotlinBruecke.Channel_trySend$JP2dKIU(this.updates, newValue);
   }
}
