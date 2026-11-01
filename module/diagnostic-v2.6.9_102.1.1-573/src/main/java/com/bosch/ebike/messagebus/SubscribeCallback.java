package com.bosch.ebike.messagebus;

import kotlin.Metadata;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/messagebus/SubscribeCallback;",
         "T",
         "",
         "()V",
         "job",
         "Lkotlinx/coroutines/Job;",
         "getJob$MessageBus",
         "()Lkotlinx/coroutines/Job;",
         "setJob$MessageBus",
         "(Lkotlinx/coroutines/Job;)V",
         "cancelSubscription",
         "",
         "onValue",
         "newValue",
         "(Ljava/lang/Object;)V",
         "MessageBus"
   }
)
public abstract class SubscribeCallback<T> {
   @Nullable
   private Job job;

   @Nullable
   public final Job getJob$MessageBus() {
      return this.job;
   }

   public final void setJob$MessageBus(@Nullable Job $set$$$) {
      this.job = $set$$$;
   }

   public abstract void onValue(T newValue);

   public final void cancelSubscription() {
      if (this.job != null) {
         KotlinBruecke.Job_DefaultImpls_cancel$default(this.job, null, 1, null);
      }
   }
}
