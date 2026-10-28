package com.bosch.ebike.diagnostic.common.bus;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0005\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "ArgType",
         "ResultType",
         "Lcom/bosch/ebike/diagnostic/common/bus/Addressable;",
         "()V",
         "toString",
         "",
         "eds-common-bus"
   }
)
public abstract class Method<ArgType, ResultType> extends Addressable {
   @NotNull
   @Override
   public String toString() {
      return "Method(baseAddress=" + this.getBaseAddress() + ")";
   }
}
