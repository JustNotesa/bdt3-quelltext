package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus;

import com.bosch.ebike.messagebus.SubscribeCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\"\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00040\u0003\u00a8\u0006\u0005",
   d2 = {"toSubscriber", "Lcom/bosch/ebike/messagebus/SubscribeCallback;", "T", "Lkotlin/Function1;", "", "domain-framework"}
)
public final class SuccessSubscriberKt {
   @NotNull
   public static final <T> SubscribeCallback<T> toSubscriber(@NotNull Function1<? super T, Unit> $this$toSubscriber) {
      Intrinsics.checkNotNullParameter($this$toSubscriber, "<this>");
      return new SuccessSubscriberKt.toSubscriber$1<>($this$toSubscriber);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0015\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/SuccessSubscriberKt$toSubscriber$1",
            "Lcom/bosch/ebike/messagebus/SubscribeCallback;",
            "onValue",
            "",
            "newValue",
            "(Ljava/lang/Object;)V",
            "domain-framework"
      }
   )
   public static final class toSubscriber$1<T> extends SubscribeCallback<T> {
      final Function1<T, Unit> $this_toSubscriber;

      toSubscriber$1(Function1<? super T, Unit> $receiver) {
         this.$this_toSubscriber = $receiver;
      }

      @Override
      public void onValue(T newValue) {
         this.$this_toSubscriber.invoke((T)newValue);
      }
   }
}
