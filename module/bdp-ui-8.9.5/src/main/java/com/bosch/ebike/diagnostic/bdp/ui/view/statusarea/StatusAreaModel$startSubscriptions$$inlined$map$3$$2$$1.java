package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
@DebugMetadata(
   f = "StatusAreaModel.kt",
   l = 224,
   i = {},
   s = {},
   n = {},
   m = "emit",
   c = "com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.StatusAreaModel$startSubscriptions$$inlined$map$3$2"
)
public final class StatusAreaModel$startSubscriptions$$inlined$map$3$$2$$1 extends ContinuationImpl {
   Object result;
   int label;
   Object L$0;
   final StatusAreaModel$startSubscriptions$$inlined$map$3$$2 this$0;

   public StatusAreaModel$startSubscriptions$$inlined$map$3$$2$$1(StatusAreaModel$startSubscriptions$$inlined$map$3$$2 this$0, Continuation $completion) {
      super($completion);
      this.this$0 = this$0;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      this.result = $result;
      this.label |= Integer.MIN_VALUE;
      return this.this$0.emit(null, this);
   }
}
