package com.bosch.ebike.diagnostic.domain.securitymodule.api;

import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleModule;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleRegistry;",
         "",
         "addSecurityModuleModule",
         "",
         "module",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleModule;",
         "Companion",
         "eds-domain-securitymodule"
   }
)
public interface SecurityModuleRegistry {
   @NotNull
   SecurityModuleRegistry.Companion Companion = SecurityModuleRegistry.Companion.$$INSTANCE;
   int HIGH_PRIORITY = 0;
   int LOW_PRIORITY = 1000;

   void addSecurityModuleModule(@NotNull SecurityModuleModule module);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleRegistry$Companion;",
            "",
            "()V",
            "HIGH_PRIORITY",
            "",
            "LOW_PRIORITY",
            "eds-domain-securitymodule"
      }
   )
   final class Companion {
      static final SecurityModuleRegistry.Companion $$INSTANCE = new SecurityModuleRegistry.Companion();
      public static final int HIGH_PRIORITY = 0;
      public static final int LOW_PRIORITY = 1000;

      private Companion() {
      }
   }
}
