package com.bosch.ebike.diagnostic.base.domain.framework.util.threading;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016\u00a8\u0006\u0007",
   d2 = {"Lcom/bosch/ebike/diagnostic/base/domain/framework/util/threading/Sleeper;", "", "()V", "threadSleep", "", "duration", "", "domain-framework"}
)
public class Sleeper {
   public void threadSleep(long duration) {
      // Kotlin kennt keine geprüften Ausnahmen; InterruptedException wird unverändert weitergeworfen (sneakyThrow).
      try {
         Thread.sleep(duration);
      } catch (InterruptedException e) {
         throw Sleeper.<RuntimeException>sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
